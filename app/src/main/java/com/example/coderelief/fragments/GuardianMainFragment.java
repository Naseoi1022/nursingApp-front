package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;

public class GuardianMainFragment extends Fragment {
    
    private Button btnPatientList, btnChat, btnNotices, btnSchedule;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_guardian_main, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        setupClickListeners();
    }
    
    private void initViews(View view) {
        btnPatientList = view.findViewById(R.id.btn_patient_list);
        btnChat = view.findViewById(R.id.btn_chat);
        btnNotices = view.findViewById(R.id.btn_notices);
        btnSchedule = view.findViewById(R.id.btn_schedule);
    }
    
    private void setupClickListeners() {
        btnPatientList.setOnClickListener(v -> {
            PatientListFragment fragment = new PatientListFragment();
            Bundle args = new Bundle();
            args.putString("user_role", "guardian");
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnChat.setOnClickListener(v -> {
            GuardianChatSelectionFragment fragment = new GuardianChatSelectionFragment();
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnNotices.setOnClickListener(v -> {
            NoticeListFragment fragment = new NoticeListFragment();
            Bundle args = new Bundle();
            args.putString("user_role", "guardian");
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnSchedule.setOnClickListener(v -> {
            ScheduleFragment fragment = new ScheduleFragment();
            Bundle args = new Bundle();
            args.putString("user_role", "guardian");
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
    }
}