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

public class FindCareCenterFragment extends Fragment {
    
    private Button btnDetail1, btnDetail2, btnDetail3;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_find_care_center, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        setupClickListeners();
    }
    
    private void initViews(View view) {
        btnDetail1 = view.findViewById(R.id.btn_detail_1);
        btnDetail2 = view.findViewById(R.id.btn_detail_2);
        btnDetail3 = view.findViewById(R.id.btn_detail_3);
    }
    
    private void setupClickListeners() {
        btnDetail1.setOnClickListener(v -> navigateToCareCenterInfo(1));
        btnDetail2.setOnClickListener(v -> navigateToCareCenterInfo(2));
        btnDetail3.setOnClickListener(v -> navigateToCareCenterInfo(3));
    }
    
    private void navigateToCareCenterInfo(int careCenterId) {
        CareCenterInfoFragment fragment = new CareCenterInfoFragment();
        Bundle args = new Bundle();
        args.putInt("care_center_id", careCenterId);
        fragment.setArguments(args);
        
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
}