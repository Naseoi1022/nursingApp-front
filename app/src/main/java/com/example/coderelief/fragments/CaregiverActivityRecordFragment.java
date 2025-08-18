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

public class CaregiverActivityRecordFragment extends Fragment {
    
    private TextView tvTitle, tvPatientName;
    private TextInputEditText etActivityTitle, etActivityTime, etActivityDescription, etParticipationLevel, etPhotoDescription;
    private Button btnPhotoCapture, btnPhotoGallery, btnSave;
    
    private String patientName;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_caregiver_activity_record, container, false);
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
        etActivityTitle = view.findViewById(R.id.et_activity_title);
        etActivityTime = view.findViewById(R.id.et_activity_time);
        etActivityDescription = view.findViewById(R.id.et_activity_description);
        etParticipationLevel = view.findViewById(R.id.et_participation_level);
        etPhotoDescription = view.findViewById(R.id.et_photo_description);
        btnPhotoCapture = view.findViewById(R.id.btn_photo_capture);
        btnPhotoGallery = view.findViewById(R.id.btn_photo_gallery);
        btnSave = view.findViewById(R.id.btn_save);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            patientName = args.getString("patient_name", "환자");
        } else {
            patientName = "환자";
        }
        
        tvTitle.setText("활동 프로그램 입력");
        tvPatientName.setText(patientName + " 환자 활동 프로그램");
    }
    
    private void setupClickListeners() {
        btnPhotoCapture.setOnClickListener(v -> {
            Toast.makeText(getContext(), "사진 촬영 기능은 준비 중입니다", Toast.LENGTH_SHORT).show();
        });
        
        btnPhotoGallery.setOnClickListener(v -> {
            Toast.makeText(getContext(), "갤러리 선택 기능은 준비 중입니다", Toast.LENGTH_SHORT).show();
        });
        
        btnSave.setOnClickListener(v -> {
            String activityTitle = etActivityTitle.getText() != null ? etActivityTitle.getText().toString().trim() : "";
            String activityTime = etActivityTime.getText() != null ? etActivityTime.getText().toString().trim() : "";
            String activityDescription = etActivityDescription.getText() != null ? etActivityDescription.getText().toString().trim() : "";
            String participationLevel = etParticipationLevel.getText() != null ? etParticipationLevel.getText().toString().trim() : "";
            String photoDescription = etPhotoDescription.getText() != null ? etPhotoDescription.getText().toString().trim() : "";
            
            // Validate required fields
            if (activityTitle.isEmpty() || activityTime.isEmpty()) {
                Toast.makeText(getContext(), "활동 제목과 시간을 입력해주세요", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Save activity record (TODO: implement actual saving)
            saveActivityRecord(activityTitle, activityTime, activityDescription, participationLevel, photoDescription);
        });
    }
    
    private void saveActivityRecord(String activityTitle, String activityTime, String activityDescription, 
                                  String participationLevel, String photoDescription) {
        // TODO: Implement actual save functionality (database/API call)
        
        // For now, show success message and go back
        Toast.makeText(getContext(), patientName + " 환자의 활동 기록이 저장되었습니다", Toast.LENGTH_SHORT).show();
        
        // Go back to previous screen
        if (getActivity() != null) {
            getActivity().getSupportFragmentManager().popBackStack();
        }
    }
}