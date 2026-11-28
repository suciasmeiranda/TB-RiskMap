package com.example.tb_riskmap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class StatsFragment extends Fragment {

    private ProvinceAdapter adapter;
    private String currentQuery = "";
    private int currentRiskFilter = -1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_stats, container, false);

        LinearLayout chartContainer = view.findViewById(R.id.ll_chart_container);
        setupTop5Chart(inflater, chartContainer);

        RecyclerView rvStats = view.findViewById(R.id.rv_stats_provinces);
        rvStats.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvStats.setNestedScrollingEnabled(false);
        
        adapter = new ProvinceAdapter(ProvinceRepository.getAllProvinces(), province -> {
            if (!isAdded()) return;
            // Navigate to detail
            ProvinceDetailFragment detailFragment = ProvinceDetailFragment.newInstance(province.getName());
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, detailFragment)
                    .addToBackStack(null)
                    .commit();
        });
        
        rvStats.setAdapter(adapter);

        setupSearchAndFilter(view);

        return view;
    }

    private void setupSearchAndFilter(View root) {
        SearchView searchView = root.findViewById(R.id.search_view);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                currentQuery = newText;
                adapter.filter(currentQuery, currentRiskFilter);
                return true;
            }
        });

        ChipGroup chipGroup = root.findViewById(R.id.chip_group_filter);
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                currentRiskFilter = -1;
            } else {
                int id = checkedIds.get(0);
                if (id == R.id.chip_all) currentRiskFilter = -1;
                else if (id == R.id.chip_high) currentRiskFilter = 2;
                else if (id == R.id.chip_medium) currentRiskFilter = 1;
                else if (id == R.id.chip_low) currentRiskFilter = 0;
            }
            adapter.filter(currentQuery, currentRiskFilter);
        });
    }

    private void setupTop5Chart(LayoutInflater inflater, LinearLayout container) {
        List<ProvinceData> provinces = new ArrayList<>(ProvinceRepository.getAllProvinces());
        
        // Sort by risk score
        Collections.sort(provinces, (p1, p2) -> Double.compare(p2.getRiskScore(), p1.getRiskScore()));

        List<ProvinceData> top5 = provinces.subList(0, Math.min(5, provinces.size()));
        double maxScore = top5.get(0).getRiskScore();

        for (ProvinceData p : top5) {
            View barView = inflater.inflate(R.layout.item_bar_chart, container, false);
            TextView tvLabel = barView.findViewById(R.id.tv_bar_label);
            TextView tvValue = barView.findViewById(R.id.tv_bar_value);
            View barFill = barView.findViewById(R.id.view_bar_fill);

            double score = p.getRiskScore();
            tvLabel.setText(p.getName());
            tvValue.setText(String.format(Locale.getDefault(), "%.0f%%", score * 100));

            // Set bar width based on relative score
            float weight = (float) (score / maxScore);
            LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) barFill.getLayoutParams();
            lp.weight = weight;
            barFill.setLayoutParams(lp);
            
            // Add a placeholder view to push the bar if weight < 1
            if (weight < 1) {
                View space = new View(requireContext());
                LinearLayout.LayoutParams spaceLp = new LinearLayout.LayoutParams(0, 1, 1 - weight);
                ((LinearLayout) barFill.getParent()).addView(space, spaceLp);
            }

            container.addView(barView);
        }
    }
}
