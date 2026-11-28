package com.example.tb_riskmap;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProvinceAdapter extends RecyclerView.Adapter<ProvinceAdapter.ViewHolder> {

    private final List<ProvinceData> originalList;
    private List<ProvinceData> filteredList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(ProvinceData province);
    }

    public ProvinceAdapter(List<ProvinceData> provinceList) {
        this.originalList = provinceList;
        this.filteredList = new ArrayList<>(provinceList);
    }

    public ProvinceAdapter(List<ProvinceData> provinceList, OnItemClickListener listener) {
        this.originalList = provinceList;
        this.filteredList = new ArrayList<>(provinceList);
        this.listener = listener;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void filter(String query, int riskFilter) {
        filteredList.clear();
        for (ProvinceData p : originalList) {
            boolean matchesQuery = p.getName().toLowerCase().contains(query.toLowerCase());
            boolean matchesRisk = (riskFilter == -1) || (p.getRiskClass() == riskFilter);
            
            if (matchesQuery && matchesRisk) {
                filteredList.add(p);
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_province, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ProvinceData province = filteredList.get(position);
        holder.tvName.setText(province.getName());
        
        int riskClass = province.getRiskClass();
        String riskText;
        int colorRes;
        
        switch (riskClass) {
            case 0: 
                riskText = "LOW"; 
                colorRes = android.R.color.holo_green_light; 
                break;
            case 1: 
                riskText = "MEDIUM"; 
                colorRes = android.R.color.holo_orange_light; 
                break;
            case 2: 
                riskText = "HIGH"; 
                colorRes = android.R.color.holo_red_light; 
                break;
            default:
                riskText = "UNKNOWN";
                colorRes = android.R.color.darker_gray;
                break;
        }
        
        holder.tvPriority.setText(riskText);
        holder.tvPriority.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), colorRes));
        
        holder.tvRiskSummary.setText(String.format(Locale.getDefault(), "Risk Probability: %.0f%%", province.getRiskScore() * 100));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(province);
            }
        });
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRiskSummary, tvPriority;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_province_name);
            tvRiskSummary = itemView.findViewById(R.id.tv_risk_summary);
            tvPriority = itemView.findViewById(R.id.tv_priority_badge);
        }
    }
}
