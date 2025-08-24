package com.example.coderelief;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.coderelief.fragments.CaregiverRegisterFragment;
import com.example.coderelief.fragments.GuardianRegisterFragment;
import com.google.android.material.appbar.MaterialToolbar;

public class RegisterActivity extends AppCompatActivity {
    
    private MaterialToolbar toolbar;
    private Button btnGuardianRegister, btnCaregiverRegister;
    private View roleSelectionLayout, fragmentContainer;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        
        initViews();
        setupToolbar();
        setupClickListeners();
    }
    
    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        btnGuardianRegister = findViewById(R.id.btn_guardian_register);
        btnCaregiverRegister = findViewById(R.id.btn_caregiver_register);
        roleSelectionLayout = findViewById(R.id.role_selection_layout);
        fragmentContainer = findViewById(R.id.fragment_container);
    }
    
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("회원가입");
        }
        
        toolbar.setNavigationOnClickListener(v -> {
            if (fragmentContainer.getVisibility() == View.VISIBLE) {
                // Fragment가 보이는 상태면 역할 선택으로 돌아가기
                showRoleSelection();
            } else {
                // 역할 선택 화면이면 Activity 종료
                finish();
            }
        });
    }
    
    private void setupClickListeners() {
        btnGuardianRegister.setOnClickListener(v -> {
            showRegisterFragment(new GuardianRegisterFragment());
        });
        
        btnCaregiverRegister.setOnClickListener(v -> {
            showRegisterFragment(new CaregiverRegisterFragment());
        });
    }
    
    private void showRegisterFragment(Fragment fragment) {
        roleSelectionLayout.setVisibility(View.GONE);
        fragmentContainer.setVisibility(View.VISIBLE);
        
        getSupportFragmentManager()
            .beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit();
    }
    
    public void showRoleSelection() {
        fragmentContainer.setVisibility(View.GONE);
        roleSelectionLayout.setVisibility(View.VISIBLE);
        
        // Fragment 제거
        Fragment currentFragment = getSupportFragmentManager()
            .findFragmentById(R.id.fragment_container);
        if (currentFragment != null) {
            getSupportFragmentManager()
                .beginTransaction()
                .remove(currentFragment)
                .commit();
        }
    }
    
    @Override
    public void onBackPressed() {
        if (fragmentContainer.getVisibility() == View.VISIBLE) {
            showRoleSelection();
        } else {
            super.onBackPressed();
        }
    }
}