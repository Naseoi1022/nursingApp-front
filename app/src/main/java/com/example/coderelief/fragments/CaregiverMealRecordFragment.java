package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.R;
import com.google.android.material.textfield.TextInputEditText;

public class CaregiverMealRecordFragment extends Fragment {
    
    private TextView tvTitle, tvPatientName;
    private TextInputEditText etBreakfast, etLunch, etDinner, etMedication, etHealthStatus, etSpecialNotes;
    private Button btnSave;
    
    private String patientName;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_caregiver_meal_record, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        setupClickListeners();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvPatientName = view.findViewById(R.id.tv_patient_name);
        etBreakfast = view.findViewById(R.id.et_breakfast);
        etLunch = view.findViewById(R.id.et_lunch);
        etDinner = view.findViewById(R.id.et_dinner);
        etMedication = view.findViewById(R.id.et_medication);
        etHealthStatus = view.findViewById(R.id.et_health_status);
        etSpecialNotes = view.findViewById(R.id.et_special_notes);
        btnSave = view.findViewById(R.id.btn_save);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            patientName = args.getString("patient_name", "환자");
        } else {
            patientName = "환자";
        }
        
        tvTitle.setText("급여 내역 입력");
        tvPatientName.setText(patientName + " 환자 급여 내역");
    }
    
    private void setupClickListeners() {
        btnSave.setOnClickListener(v -> {
            String breakfast = etBreakfast.getText() != null ? etBreakfast.getText().toString().trim() : "";
            String lunch = etLunch.getText() != null ? etLunch.getText().toString().trim() : "";
            String dinner = etDinner.getText() != null ? etDinner.getText().toString().trim() : "";
            String medication = etMedication.getText() != null ? etMedication.getText().toString().trim() : "";
            String healthStatus = etHealthStatus.getText() != null ? etHealthStatus.getText().toString().trim() : "";
            String specialNotes = etSpecialNotes.getText() != null ? etSpecialNotes.getText().toString().trim() : "";
            
            // Validate required fields
            if (breakfast.isEmpty() || lunch.isEmpty() || dinner.isEmpty()) {
                Toast.makeText(getContext(), "식사 현황을 모두 입력해주세요", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Save meal record (TODO: implement actual saving)
            saveMealRecord(breakfast, lunch, dinner, medication, healthStatus, specialNotes);
        });
    }
    
    private void saveMealRecord(String breakfast, String lunch, String dinner, 
                              String medication, String healthStatus, String specialNotes) {
        // TODO: Implement actual save functionality (database/API call)
        
        // For now, show success message and go back
        Toast.makeText(getContext(), patientName + " 환자의 급여 내역이 저장되었습니다", Toast.LENGTH_SHORT).show();
        
        // Go back to previous screen
        if (getActivity() != null) {
            getActivity().getSupportFragmentManager().popBackStack();
        }
    }
}