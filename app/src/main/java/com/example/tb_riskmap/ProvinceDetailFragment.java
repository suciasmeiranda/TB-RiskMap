package com.example.tb_riskmap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProvinceDetailFragment extends Fragment {

    private ProvinceData province;
    private TextView tvRisk, tvRec;

    public static ProvinceDetailFragment newInstance(String provinceName) {
        ProvinceDetailFragment fragment = new ProvinceDetailFragment();
        Bundle args = new Bundle();
        args.putString("province_name", provinceName);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            String name = getArguments().getString("province_name");
            for (ProvinceData p : ProvinceRepository.getAllProvinces()) {
                if (p.getName().equals(name)) {
                    province = p;
                    break;
                }
            }
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_province_detail, container, false);

        if (province == null) return view;

        view.findViewById(R.id.btn_back).setOnClickListener(v -> {
            if (isAdded()) {
                getParentFragmentManager().popBackStack();
            }
        });

        ((TextView) view.findViewById(R.id.tv_province_name)).setText(province.getName());
        tvRisk = view.findViewById(R.id.tv_risk_level);
        tvRec = view.findViewById(R.id.tv_recommendation_text);

        displayData(view);
        setupClickListeners(view);

        return view;
    }

    private void setupClickListeners(View view) {
        View.OnClickListener listener = v -> showIndicatorDetails(v.getId());
        
        view.findViewById(R.id.stat_hospital).setOnClickListener(listener);
        view.findViewById(R.id.stat_puskesmas).setOnClickListener(listener);
        view.findViewById(R.id.stat_doctor).setOnClickListener(listener);
        view.findViewById(R.id.stat_nurse).setOnClickListener(listener);
        view.findViewById(R.id.stat_sanitation).setOnClickListener(listener);
        view.findViewById(R.id.stat_density).setOnClickListener(listener);
    }

    private void showIndicatorDetails(int viewId) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.BottomSheetDialogTheme);
        View sheetView = LayoutInflater.from(requireContext()).inflate(R.layout.layout_indicator_info, null);

        TextView title = sheetView.findViewById(R.id.info_title);
        TextView message = sheetView.findViewById(R.id.info_message);
        ImageView icon = sheetView.findViewById(R.id.info_icon);

        if (viewId == R.id.stat_hospital) {
            title.setText("Hospitals Indicator");
            message.setText("Shows the number of active hospitals available per 100,000 residents in this region.");
            icon.setImageResource(R.drawable.ic_hospital);
        } else if (viewId == R.id.stat_puskesmas) {
            title.setText("Puskesmas Indicator");
            message.setText("The number of Community Health Centers (Puskesmas) serving every 100,000 residents.");
            icon.setImageResource(R.drawable.ic_puskesmas);
        } else if (viewId == R.id.stat_doctor) {
            title.setText("Doctors Ratio");
            message.setText("The ratio of available Doctors (General & Specialist) per 100,000 residents.");
            icon.setImageResource(R.drawable.ic_doctor);
        } else if (viewId == R.id.stat_nurse) {
            title.setText("Nurses Ratio");
            message.setText("The ratio of professional nursing staff available for every 100,000 residents.");
            icon.setImageResource(R.drawable.ic_nurse);
        } else if (viewId == R.id.stat_sanitation) {
            title.setText("Sanitation Access");
            message.setText("The percentage (%) of households with access to proper and clean sanitation facilities.");
            icon.setImageResource(R.drawable.ic_sanitation);
        } else if (viewId == R.id.stat_density) {
            title.setText("Population Density");
            message.setText("The average number of people inhabiting a 1 square kilometer area (people/km²).");
            icon.setImageResource(R.drawable.ic_density);
        }

        sheetView.findViewById(R.id.btn_close_info).setOnClickListener(v -> bottomSheetDialog.dismiss());

        bottomSheetDialog.setContentView(sheetView);
        bottomSheetDialog.show();
    }

    private void displayData(View view) {
        setupStat(view.findViewById(R.id.stat_hospital), "Hospitals", province.getHospitalPct(), R.drawable.ic_hospital);
        setupStat(view.findViewById(R.id.stat_puskesmas), "Puskesmas", province.getPuskesmasPct(), R.drawable.ic_puskesmas);
        setupStat(view.findViewById(R.id.stat_doctor), "Doctors", province.getDoctorPct(), R.drawable.ic_doctor);
        setupStat(view.findViewById(R.id.stat_nurse), "Nurses", province.getNursePct(), R.drawable.ic_nurse);
        setupStat(view.findViewById(R.id.stat_sanitation), "Sanitation", province.getSanitationPct(), R.drawable.ic_sanitation);
        setupStat(view.findViewById(R.id.stat_density), "Density", province.getDensityPct(), R.drawable.ic_density);

        updateRiskUI();
    }

    private void setupStat(View view, String label, double value, int iconRes) {
        ((TextView) view.findViewById(R.id.tv_label)).setText(label);
        ((ImageView) view.findViewById(R.id.iv_icon)).setImageResource(iconRes);
        
        TextView tvValue = view.findViewById(R.id.tv_value);

        // Denormalization constants
        double MAX_HOSPITALS = 439.0;
        double MAX_PUSKESMAS = 1106.0;
        double MAX_DOCTORS = 26224.0;
        double MAX_NURSES = 75462.0;
        double MAX_DENSITY = 16165.0;

        if (label.equals("Sanitation")) {
            tvValue.setText(String.format(Locale.getDefault(), "%.1f%%", value * 100));
        } else if (label.equals("Hospitals")) {
            tvValue.setText(String.format(Locale.getDefault(), "%.0f", value * MAX_HOSPITALS));
        } else if (label.equals("Puskesmas")) {
            tvValue.setText(String.format(Locale.getDefault(), "%.0f", value * MAX_PUSKESMAS));
        } else if (label.equals("Doctors")) {
            tvValue.setText(String.format(Locale.getDefault(), "%,.0f", value * MAX_DOCTORS));
        } else if (label.equals("Nurses")) {
            tvValue.setText(String.format(Locale.getDefault(), "%,.0f", value * MAX_NURSES));
        } else if (label.equals("Density")) {
            tvValue.setText(String.format(Locale.getDefault(), "%,.0f", value * MAX_DENSITY));
        } else {
            tvValue.setText(String.format(Locale.getDefault(), "%.2f", value));
        }
    }

    private void updateRiskUI() {
        int riskClass = province.getRiskClass();

        if (riskClass == 0) {
            tvRisk.setText("LOW PRIORITY");
            tvRisk.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_green_light));
        } else if (riskClass == 1) {
            tvRisk.setText("MEDIUM PRIORITY");
            tvRisk.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_orange_light));
        } else {
            tvRisk.setText("HIGH PRIORITY");
            tvRisk.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_red_light));
        }

        generateRecommendation(riskClass);
    }

    private void generateRecommendation(int riskClass) {
        List<String> actions = new ArrayList<>();
        
        // Logical thresholds for recommendations
        if (province.getSanitationPct() < 0.75) {
            actions.add("Improve sanitation infrastructure and clean water access");
        }
        if (province.getDoctorPct() < 0.2 || province.getNursePct() < 0.2) {
            actions.add("Increase medical staff deployment (Doctors/Nurses)");
        }
        if (province.getHospitalPct() < 0.2 || province.getPuskesmasPct() < 0.2) {
            actions.add("Expand healthcare facility coverage");
        }
        if (province.getDensityPct() > 0.6) {
            actions.add("Increase active case finding in high-density urban areas");
        }

        StringBuilder sb = new StringBuilder();
        if (riskClass == 2) {
            sb.append("Priority Action Required:\n");
            if (actions.isEmpty()) {
                sb.append("• Immediate TB screening and intensive surveillance required.");
            } else {
                for (String action : actions) {
                    sb.append("• ").append(action).append("\n");
                }
            }
        } else if (riskClass == 1) {
            sb.append("Preventive Action:\n");
            if (actions.isEmpty()) {
                sb.append("• Routine monitoring and community health education.");
            } else {
                sb.append("• Focus on ").append(actions.get(0).toLowerCase()).append(".");
            }
        } else {
            sb.append("Maintain Status Quo: Current indicators show stable conditions. Continue routine surveillance.");
        }
        tvRec.setText(sb.toString().trim());
    }
}
