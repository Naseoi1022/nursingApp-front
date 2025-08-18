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

import com.example.coderelief.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ConsultationFragment extends Fragment {
    
    private TextView tvTitle;
    private TextInputLayout tilName, tilPhone, tilPurpose, tilContent;
    private TextInputEditText etName, etPhone, etPurpose, etContent;
    private Button btnSubmit;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_consultation, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        setupClickListeners();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tilName = view.findViewById(R.id.til_name);
        tilPhone = view.findViewById(R.id.til_phone);
        tilPurpose = view.findViewById(R.id.til_purpose);
        tilContent = view.findViewById(R.id.til_content);
        etName = view.findViewById(R.id.et_name);
        etPhone = view.findViewById(R.id.et_phone);
        etPurpose = view.findViewById(R.id.et_purpose);
        etContent = view.findViewById(R.id.et_content);
        btnSubmit = view.findViewById(R.id.btn_submit);
    }
    
    private void setupClickListeners() {
        btnSubmit.setOnClickListener(v -> {
            // Show success message
            if (getContext() != null) {
                android.widget.Toast.makeText(getContext(), 
                    "상담 신청이 완료되었습니다.", 
                    android.widget.Toast.LENGTH_SHORT).show();
            }
        });
    }
}