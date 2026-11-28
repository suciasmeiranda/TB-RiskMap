package com.example.tb_riskmap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {

    private TextView tvSelectedProvince, tvRiskLevel, tvRiskDesc;
    private TextView tvHospitals, tvPuskesmas, tvDoctors, tvNurses, tvSanitation, tvDensity;
    private MaterialCardView cardHospitals, cardPuskesmas, cardDoctors, cardNurses, cardSanitation, cardDensity;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        tvSelectedProvince = view.findViewById(R.id.tv_selected_province);
        tvRiskLevel = view.findViewById(R.id.tv_risk_level);
        tvRiskDesc = view.findViewById(R.id.tv_risk_desc);
        tvHospitals = view.findViewById(R.id.tv_hospitals);
        tvPuskesmas = view.findViewById(R.id.tv_puskesmas);
        tvDoctors = view.findViewById(R.id.tv_doctors);
        tvNurses = view.findViewById(R.id.tv_nurses);
        tvSanitation = view.findViewById(R.id.tv_sanitation);
        tvDensity = view.findViewById(R.id.tv_density);

        cardHospitals = view.findViewById(R.id.card_hospitals);
        cardPuskesmas = view.findViewById(R.id.card_puskesmas);
        cardDoctors = view.findViewById(R.id.card_doctors);
        cardNurses = view.findViewById(R.id.card_nurses);
        cardSanitation = view.findViewById(R.id.card_sanitation);
        cardDensity = view.findViewById(R.id.card_density);
        
        MaterialButton btnChangeLocation = view.findViewById(R.id.btn_change_location);
        btnChangeLocation.setOnClickListener(v -> showLocationPicker());

        setupClickListeners();
        displayNationalData();

        return view;
    }

    private void showLocationPicker() {
        List<ProvinceData> provinces = ProvinceRepository.getAllProvinces();
        String[] names = new String[provinces.size() + 1];
        names[0] = "Indonesia (National)";
        for (int i = 0; i < provinces.size(); i++) {
            names[i + 1] = provinces.get(i).getName();
        }

        new AlertDialog.Builder(requireContext())
                .setTitle("Select Location")
                .setItems(names, (dialog, which) -> {
                    if (which == 0) {
                        displayNationalData();
                    } else {
                        displayProvinceData(provinces.get(which - 1));
                    }
                })
                .show();
    }

    private void displayProvinceData(ProvinceData province) {
        updateRiskUI(province);
    }

    private void setupClickListeners() {
        View.OnClickListener clickListener = v -> showIndicatorDetails(v.getId());

        cardHospitals.setOnClickListener(clickListener);
        cardPuskesmas.setOnClickListener(clickListener);
        cardDoctors.setOnClickListener(clickListener);
        cardNurses.setOnClickListener(clickListener);
        cardSanitation.setOnClickListener(clickListener);
        cardDensity.setOnClickListener(clickListener);

        // Remove LongClickListeners to keep interaction simple
        cardHospitals.setOnLongClickListener(null);
        cardPuskesmas.setOnLongClickListener(null);
        cardDoctors.setOnLongClickListener(null);
        cardNurses.setOnLongClickListener(null);
        cardSanitation.setOnLongClickListener(null);
        cardDensity.setOnLongClickListener(null);
    }

    private void showIndicatorDetails(int viewId) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.BottomSheetDialogTheme);
        View sheetView = LayoutInflater.from(requireContext()).inflate(R.layout.layout_indicator_info, null);
        
        TextView title = sheetView.findViewById(R.id.info_title);
        TextView message = sheetView.findViewById(R.id.info_message);
        ImageView icon = sheetView.findViewById(R.id.info_icon);
        
        if (viewId == R.id.card_hospitals) {
            title.setText("Hospitals Indicator");
            message.setText("Shows the number of active hospitals available per 100,000 residents in this region.");
            icon.setImageResource(R.drawable.ic_hospital);
        } else if (viewId == R.id.card_puskesmas) {
            title.setText("Puskesmas Indicator");
            message.setText("The number of Community Health Centers (Puskesmas) serving every 100,000 residents.");
            icon.setImageResource(R.drawable.ic_puskesmas);
        } else if (viewId == R.id.card_doctors) {
            title.setText("Doctors Ratio");
            message.setText("The ratio of available Doctors (General & Specialist) per 100,000 residents.");
            icon.setImageResource(R.drawable.ic_doctor);
        } else if (viewId == R.id.card_nurses) {
            title.setText("Nurses Ratio");
            message.setText("The ratio of professional nursing staff available for every 100,000 residents.");
            icon.setImageResource(R.drawable.ic_nurse);
        } else if (viewId == R.id.card_sanitation) {
            title.setText("Sanitation Access");
            message.setText("The percentage (%) of households with access to proper and clean sanitation facilities.");
            icon.setImageResource(R.drawable.ic_sanitation);
        } else if (viewId == R.id.card_density) {
            title.setText("Population Density");
            message.setText("The average number of people inhabiting a 1 square kilometer area (people/km²).");
            icon.setImageResource(R.drawable.ic_density);
        }
        
        sheetView.findViewById(R.id.btn_close_info).setOnClickListener(v -> bottomSheetDialog.dismiss());
        
        bottomSheetDialog.setContentView(sheetView);
        bottomSheetDialog.show();
    }

    private void displayNationalData() {
        ProvinceData highestRisk = ProvinceRepository.getHighestRiskProvince();
        updateRiskUI(highestRisk);
        tvSelectedProvince.setText("Indonesia (National)");
    }

    private void updateRiskUI(ProvinceData province) {
        tvSelectedProvince.setText(province.getName());

        // Define normalization max values from 2024 dataset
        double MAX_HOSPITALS = 439.0;
        double MAX_PUSKESMAS = 1106.0;
        double MAX_DOCTORS = 26224.0;
        double MAX_NURSES = 75462.0;
        double MAX_DENSITY = 16165.0;

        // Display REAL numbers for EVERY province selected
        tvHospitals.setText(String.format(Locale.getDefault(), "%.0f", province.getHospitalPct() * MAX_HOSPITALS));
        tvPuskesmas.setText(String.format(Locale.getDefault(), "%.0f", province.getPuskesmasPct() * MAX_PUSKESMAS));
        tvDoctors.setText(String.format(Locale.getDefault(), "%,.0f", province.getDoctorPct() * MAX_DOCTORS));
        tvNurses.setText(String.format(Locale.getDefault(), "%,.0f", province.getNursePct() * MAX_NURSES));
        tvSanitation.setText(String.format(Locale.getDefault(), "%.1f%%", province.getSanitationPct() * 100));
        tvDensity.setText(String.format(Locale.getDefault(), "%,.0f", province.getDensityPct() * MAX_DENSITY));

        int riskClass = province.getRiskClass();
        String provinceName = province.getName();
        
        switch (riskClass) {
            case 0:
                tvRiskLevel.setText("Low Priority Area: " + provinceName);
                tvRiskLevel.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_green_light));
                tvRiskDesc.setText("Machine Learning suggests " + provinceName + " is currently stable. Keep monitoring.");
                break;
            case 1:
                tvRiskLevel.setText("Medium Priority Area: " + provinceName);
                tvRiskLevel.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_orange_light));
                tvRiskDesc.setText("Warning: " + provinceName + " shows moderate vulnerability. Increase preventive measures.");
                break;
            case 2:
                tvRiskLevel.setText("Critical Alert: " + provinceName);
                tvRiskLevel.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_red_light));
                tvRiskDesc.setText("URGENT: " + provinceName + " has the highest risk index. Immediate intervention required.");
                break;
        }
    }
}
