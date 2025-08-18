package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.R;

public class PatientDetailFragment extends Fragment {
    
    private TextView tvTitle, tvPatientName, tvDetailContent;
    
    private String patientName;
    private String detailType;
    private String userRole;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_patient_detail, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        loadDetailContent();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvPatientName = view.findViewById(R.id.tv_patient_name);
        tvDetailContent = view.findViewById(R.id.tv_detail_content);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            patientName = args.getString("patient_name", "환자");
            detailType = args.getString("detail_type", "meal");
            userRole = args.getString("user_role", "guardian");
        } else {
            patientName = "환자";
            detailType = "meal";
            userRole = "guardian";
        }
    }
    
    private void loadDetailContent() {
        tvPatientName.setText(patientName);
        
        if ("meal".equals(detailType)) {
            tvTitle.setText("오늘의 급여");
            loadMealContent();
        } else {
            tvTitle.setText("오늘의 활동");
            loadActivityContent();
        }
    }
    
    private void loadMealContent() {
        String mealContent = "2024-01-15 급여 현황\n\n" +
                "식사 현황\n" +
                "아침: 완식 (100%)\n" +
                "점심: 반식 (50%)\n" +
                "저녁: 완식 (100%)\n\n" +
                "투약 현황\n" +
                "혈압약: 복용 완료 (09:00)\n" +
                "당뇨약: 복용 완료 (12:00)\n" +
                "심장약: 복용 완료 (18:00)\n\n" +
                "건강상태\n" +
                "체온: 36.5°C (정상)\n" +
                "혈압: 120/80 mmHg (정상)\n" +
                "혈당: 110 mg/dL (정상)\n" +
                "특이사항: 없음";
        tvDetailContent.setText(mealContent);
    }
    
    private void loadActivityContent() {
        String activityContent = "2024-01-15 활동 현황\n\n" +
                "오전 활동\n" +
                "09:00 - 10:30: 미술 치료\n" +
                "참여도: 적극적\n" +
                "작품: 봄 꽃 그리기\n\n" +
                "오후 활동\n" +
                "14:00 - 15:30: 음악 치료\n" +
                "참여도: 보통\n" +
                "활동: 노래 부르기, 악기 연주\n\n" +
                "저녁 활동\n" +
                "19:00 - 20:00: 산책\n" +
                "참여도: 적극적\n" +
                "코스: 요양원 정원 산책\n\n" +
                "※ 참여 사진은 요양원에서 별도로 제공됩니다.";
        tvDetailContent.setText(activityContent);
    }
}