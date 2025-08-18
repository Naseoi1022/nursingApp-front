package com.example.coderelief.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;

public class CareCenterInfoFragment extends Fragment {
    
    private TextView tvTitle, tvCareCenterName, tvAddress, tvPhone, tvCapacity, tvGrade;
    private TextView tvFacilities;
    private Button btnConsultation;
    
    private int careCenterId;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_care_center_info, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        setupClickListeners();
        
        // TODO: Load care center detail data from database/API
        loadCareCenterData();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvCareCenterName = view.findViewById(R.id.tv_care_center_name);
        tvAddress = view.findViewById(R.id.tv_address);
        tvPhone = view.findViewById(R.id.tv_phone);
        tvCapacity = view.findViewById(R.id.tv_capacity);
        tvGrade = view.findViewById(R.id.tv_grade);
        tvFacilities = view.findViewById(R.id.tv_facilities);
        btnConsultation = view.findViewById(R.id.btn_consultation);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            careCenterId = args.getInt("care_center_id", -1);
        } else {
            careCenterId = -1;
        }
    }
    
    private void setupClickListeners() {
        btnConsultation.setOnClickListener(v -> {
            navigateToConsultation();
        });
    }
    
    private void loadCareCenterData() {
        if (careCenterId == -1) {
            // Invalid care center ID, show error or return
            if (getContext() != null) {
                android.widget.Toast.makeText(getContext(), 
                    "요양원 정보를 불러올 수 없습니다", 
                    android.widget.Toast.LENGTH_SHORT).show();
            }
            return;
        }
        
        // TODO: Load care center data from database/API using careCenterId
        // For now, show placeholder data
        loadPlaceholderData();
    }
    
    private void loadPlaceholderData() {
        // Placeholder data - replace with actual data loading
        tvCareCenterName.setText("안심요양원");
        tvAddress.setText("주소: 서울시 강남구 테헤란로 123");
        tvPhone.setText("전화: 02-1234-5678");
        tvCapacity.setText("운영시간: 24시간");
        tvGrade.setText("정원: 50명");
        
        tvFacilities.setText("전문적인 요양 서비스를 제공하는 시설입니다. 24시간 전문 인력이 상주하여 안전하고 쾌적한 환경에서 요양 서비스를 받으실 수 있습니다.");
    }
    
    private void makePhoneCall() {
        String phoneNumber = extractPhoneNumber(tvPhone.getText().toString());
        if (phoneNumber != null && !phoneNumber.isEmpty()) {
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + phoneNumber));
            
            try {
                startActivity(callIntent);
            } catch (Exception e) {
                if (getContext() != null) {
                    android.widget.Toast.makeText(getContext(), 
                        "전화 앱을 실행할 수 없습니다", 
                        android.widget.Toast.LENGTH_SHORT).show();
                }
            }
        } else {
            if (getContext() != null) {
                android.widget.Toast.makeText(getContext(), 
                    "연락처 정보가 없습니다", 
                    android.widget.Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    private String extractPhoneNumber(String phoneText) {
        // Extract phone number from text like "전화: 02-1234-5678"
        if (phoneText != null && phoneText.contains(":")) {
            String[] parts = phoneText.split(":");
            if (parts.length > 1) {
                return parts[1].trim();
            }
        }
        return null;
    }
    
    private void navigateToConsultation() {
        ConsultationFragment fragment = new ConsultationFragment();
        Bundle args = new Bundle();
        args.putInt("care_center_id", careCenterId);
        args.putString("care_center_name", tvCareCenterName.getText().toString());
        fragment.setArguments(args);
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
    private void shareCareCenterInfo() {
        // TODO: Create share intent with care center information
        String shareText = tvCareCenterName.getText().toString() + "\n" +
                          tvAddress.getText().toString() + "\n" +
                          tvPhone.getText().toString();
        
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "요양원 정보 공유");
        
        try {
            startActivity(Intent.createChooser(shareIntent, "요양원 정보 공유"));
        } catch (Exception e) {
            if (getContext() != null) {
                android.widget.Toast.makeText(getContext(), 
                    "공유 기능을 사용할 수 없습니다", 
                    android.widget.Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    private void addToFavorites() {
        // TODO: Add care center to user's favorites
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "즐겨찾기에 추가되었습니다", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
    
    private void showOnMap() {
        // TODO: Show care center location on map
        String address = extractAddress(tvAddress.getText().toString());
        if (address != null && !address.isEmpty()) {
            Uri geoUri = Uri.parse("geo:0,0?q=" + Uri.encode(address));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            
            try {
                startActivity(mapIntent);
            } catch (Exception e) {
                // If Google Maps is not installed, use generic intent
                Intent genericMapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
                try {
                    startActivity(genericMapIntent);
                } catch (Exception ex) {
                    if (getContext() != null) {
                        android.widget.Toast.makeText(getContext(), 
                            "지도 앱을 실행할 수 없습니다", 
                            android.widget.Toast.LENGTH_SHORT).show();
                    }
                }
            }
        } else {
            if (getContext() != null) {
                android.widget.Toast.makeText(getContext(), 
                    "주소 정보가 없습니다", 
                    android.widget.Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    private String extractAddress(String addressText) {
        // Extract address from text like "주소: 서울시 강남구 테헤란로 123"
        if (addressText != null && addressText.contains(":")) {
            String[] parts = addressText.split(":");
            if (parts.length > 1) {
                return parts[1].trim();
            }
        }
        return null;
    }
    
    @Override
    public void onResume() {
        super.onResume();
        // Refresh data when returning to this fragment
        loadCareCenterData();
    }
}