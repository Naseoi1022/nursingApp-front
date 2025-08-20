package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;

/**
 * 보호자 전용 가족(환자) 상세 정보 Fragment
 * coderelief1의 GuardianPatientDetailScreenPreview를 참고하여 구현
 * 보호자가 자신의 가족 정보를 확인하는 화면
 */
public class GuardianPatientDetailFragment extends Fragment {
    
    private TextView tvTitle, tvFamilyName, tvFamilyInfo, tvCareCenterInfo;
    private TextView tvRecentPhotos, tvFamilyNotices;
    private Button btnTodayMeal, btnTodayActivity;
    
    private String patientName;
    private Long patientId;
    private String userRole;
    private String careCenterName;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_guardian_patient_detail, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        loadFamilyInfo();
        setupClickListeners();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvFamilyName = view.findViewById(R.id.tv_family_name);
        tvFamilyInfo = view.findViewById(R.id.tv_family_info);
        tvCareCenterInfo = view.findViewById(R.id.tv_care_center_info);
        tvRecentPhotos = view.findViewById(R.id.tv_recent_photos);
        tvFamilyNotices = view.findViewById(R.id.tv_family_notices);
        btnTodayMeal = view.findViewById(R.id.btn_today_meal);
        btnTodayActivity = view.findViewById(R.id.btn_today_activity);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            patientName = args.getString("patient_name", "가족");
            patientId = args.getLong("patient_id", 0L);
            userRole = args.getString("user_role", "guardian");
            careCenterName = args.getString("care_center_name", "요양원");
        } else {
            patientName = "가족";
            userRole = "guardian";
            careCenterName = "요양원";
        }
    }
    
    private void loadFamilyInfo() {
        tvTitle.setText("가족 상세 정보");
        tvFamilyName.setText(patientName);
        
        // 가족별 정보 표시 (실제로는 patientId로 DB에서 조회)
        String familyInfo = "";
        String careCenterInfo = "";
        String recentPhotos = "";
        String familyNotices = "";
        
        if ("김영희".equals(patientName)) {
            familyInfo = "나이: 80세\n방호실: 101호\n요양등급: 2등급\n입소일: 2023-01-15\n관계: 어머니";
            careCenterInfo = "요양원명: 행복한 노인요양원\n주소: 서울시 강남구 테헤란로 123\n연락처: 02-1234-5678\n담당간호사: 김간호사";
            recentPhotos = "📸 오늘 오전 산책시간 사진\n📸 어제 점심시간 식사 모습\n📸 3일전 물리치료 운동\n\n→ 더 많은 사진은 '오늘의 활동 확인'에서 보실 수 있습니다";
            familyNotices = "• 이번주 토요일 가족면회 가능합니다\n• 혈압약 처방이 변경되었습니다\n• 다음주 생신잔치에 참석하실 수 있습니다\n\n→ 상세한 공지사항은 '채팅하기'에서 문의해주세요";
        } else if ("박철수".equals(patientName)) {
            familyInfo = "나이: 85세\n방호실: 102호\n요양등급: 1등급\n입소일: 2022-08-20\n관계: 아버지";
            careCenterInfo = "요양원명: 사랑채 요양원\n주소: 서울시 서초구 서초대로 456\n연락처: 02-2345-6789\n담당간호사: 이간호사";
            recentPhotos = "📸 오늘 오후 레크리에이션 활동\n📸 어제 아침 체조시간\n📸 이번주 화요일 외부산책\n\n→ 더 많은 사진은 '오늘의 활동 확인'에서 보실 수 있습니다";
            familyNotices = "• 당뇨 관리를 위한 식단 조정이 있었습니다\n• 화요일마다 물리치료 진행됩니다\n• 가족분들께 감사인사를 전하고 싶어하십니다\n\n→ 상세한 공지사항은 '채팅하기'에서 문의해주세요";
        } else if ("이미영".equals(patientName)) {
            familyInfo = "나이: 78세\n방호실: 201호\n요양등급: 3등급\n입소일: 2023-03-10\n관계: 시어머니";
            careCenterInfo = "요양원명: 평안 실버케어\n주소: 서울시 송파구 올림픽로 789\n연락처: 02-3456-7890\n담당간호사: 박간호사";
            recentPhotos = "📸 오늘 오전 원예치료 활동\n📸 어제 손자 면회 후 기쁜 모습\n📸 지난주 음악치료 시간\n\n→ 더 많은 사진은 '오늘의 활동 확인'에서 보실 수 있습니다";
            familyNotices = "• 무릎 관절약 새로 처방받았습니다\n• 면회시간이 오후 2-5시로 연장되었습니다\n• 다음달 나들이 행사에 참여 예정입니다\n\n→ 상세한 공지사항은 '채팅하기'에서 문의해주세요";
        } else {
            familyInfo = "나이: -\n방호실: -\n요양등급: -\n입소일: -\n관계: -";
            careCenterInfo = "요양원명: " + careCenterName + "\n주소: -\n연락처: -\n담당간호사: -";
            recentPhotos = "📸 최근 사진이 준비중입니다\n\n→ '오늘의 활동 확인'에서 사진을 확인해주세요";
            familyNotices = "• 공지사항을 준비중입니다\n\n→ 상세한 공지사항은 '채팅하기'에서 문의해주세요";
        }
        
        tvFamilyInfo.setText(familyInfo);
        tvCareCenterInfo.setText(careCenterInfo);
        tvRecentPhotos.setText(recentPhotos);
        tvFamilyNotices.setText(familyNotices);
    }
    
    private void setupClickListeners() {
        // 오늘의 급여 확인 버튼
        btnTodayMeal.setOnClickListener(v -> {
            PatientDetailFragment fragment = new PatientDetailFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putString("user_role", userRole);
            args.putString("detail_type", "meal"); // 급여 정보 타입
            args.putLong("patient_id", patientId);
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        // 오늘의 활동 확인 버튼
        btnTodayActivity.setOnClickListener(v -> {
            PatientDetailFragment fragment = new PatientDetailFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putString("user_role", userRole);
            args.putString("detail_type", "activity"); // 활동 정보 타입
            args.putLong("patient_id", patientId);
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
    }
}