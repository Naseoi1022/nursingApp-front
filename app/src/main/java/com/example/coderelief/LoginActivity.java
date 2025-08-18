package com.example.coderelief;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {
    
    private Button btnGuardian, btnStaff, btnLoginSubmit;
    private TextInputEditText etUsername, etPassword;
    private MaterialToolbar toolbar;
    
    private boolean isGuardianSelected = false;
    private boolean isStaffSelected = false;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        
        initViews();
        setupClickListeners();
    }
    
    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        btnGuardian = findViewById(R.id.btn_guardian);
        btnStaff = findViewById(R.id.btn_staff);
        btnLoginSubmit = findViewById(R.id.btn_login_submit);
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }
    
    private void setupClickListeners() {
        btnGuardian.setOnClickListener(v -> selectRole(true));
        btnStaff.setOnClickListener(v -> selectRole(false));
        
        btnLoginSubmit.setOnClickListener(v -> performLogin());
        
        findViewById(R.id.tv_register).setOnClickListener(v -> {
            // TODO: Navigate to registration screen
            Toast.makeText(this, "회원가입 화면으로 이동", Toast.LENGTH_SHORT).show();
        });
        
        toolbar.setNavigationOnClickListener(v -> finish());
    }
    
    private void selectRole(boolean isGuardian) {
        isGuardianSelected = isGuardian;
        isStaffSelected = !isGuardian;
        
        // Update button appearances
        if (isGuardian) {
            btnGuardian.setBackgroundColor(getColor(R.color.purple_500));
            btnGuardian.setTextColor(getColor(android.R.color.white));
            btnStaff.setBackgroundColor(getColor(android.R.color.transparent));
            btnStaff.setTextColor(getColor(R.color.purple_500));
        } else {
            btnStaff.setBackgroundColor(getColor(R.color.purple_500));
            btnStaff.setTextColor(getColor(android.R.color.white));
            btnGuardian.setBackgroundColor(getColor(android.R.color.transparent));
            btnGuardian.setTextColor(getColor(R.color.purple_500));
        }
    }
    
    private void performLogin() {
        // 깡통 UI: 역할 선택 확인만 하고 바로 로그인 성공으로 처리
        if (!isGuardianSelected && !isStaffSelected) {
            Toast.makeText(this, "사용자 구분을 선택해주세요", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 선택된 역할에 따라 해당 화면으로 이동
        Intent intent = new Intent(this, DashboardActivity.class);
        intent.putExtra("user_role", isGuardianSelected ? "guardian" : "caregiver");
        intent.putExtra("username", "테스트사용자");
        startActivity(intent);
        finish();
    }
}