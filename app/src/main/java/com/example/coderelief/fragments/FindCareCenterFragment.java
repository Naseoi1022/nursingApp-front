package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;
import com.example.coderelief.adapters.CareCenterAdapter;
import com.example.coderelief.models.CareCenter;

import java.util.ArrayList;
import java.util.List;

public class FindCareCenterFragment extends Fragment implements CareCenterAdapter.OnCareCenterActionListener {
    
    private RecyclerView recyclerViewCareCenters;
    private CareCenterAdapter careCenterAdapter;
    private List<CareCenter> careCenters;
    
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
        setupRecyclerView();
        loadSampleCareCenters();
    }
    
    private void initViews(View view) {
        recyclerViewCareCenters = view.findViewById(R.id.recycler_view_care_centers);
    }
    
    private void setupRecyclerView() {
        careCenterAdapter = new CareCenterAdapter(this);
        recyclerViewCareCenters.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewCareCenters.setAdapter(careCenterAdapter);
    }
    
    private void loadSampleCareCenters() {
        // TODO: 실제 구현에서는 위치 기반 API에서 데이터 로드
        careCenters = new ArrayList<>();
        careCenters.add(new CareCenter(1L, "서울 요양원", "서울시 강남구 역삼동 123-45", "02-1234-5678", 0.8));
        careCenters.add(new CareCenter(2L, "행복한 요양원", "서울시 서초구 서초동 456-78", "02-2345-6789", 1.2));
        careCenters.add(new CareCenter(3L, "사랑의 요양원", "서울시 송파구 잠실동 789-12", "02-3456-7890", 2.1));
        
        careCenterAdapter.updateCareCenters(careCenters);
    }
    
    // CareCenterAdapter.OnCareCenterActionListener 구현
    @Override
    public void onCareCenterDetailClick(CareCenter careCenter) {
        CareCenterInfoFragment fragment = new CareCenterInfoFragment();
        Bundle args = new Bundle();
        args.putLong("institution_id", careCenter.getInstitutionId());
        args.putString("care_center_name", careCenter.getName());
        fragment.setArguments(args);
        
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
}