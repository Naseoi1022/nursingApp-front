package com.example.coderelief.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.LoginActivity;
import com.example.coderelief.R;
import com.example.coderelief.RegisterActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class GuardianRegisterFragment extends Fragment {
    
    private TextInputLayout tilUserId, tilPassword, tilPasswordConfirm, tilName, tilNickname, tilPhone;
    private TextInputEditText etUserId, etPassword, etPasswordConfirm, etName, etNickname, etPhone;
    private Button btnRegister, btnCancel;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_guardian_register, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        setupValidation();
        setupClickListeners();
    }
    
    private void initViews(View view) {
        tilUserId = view.findViewById(R.id.til_user_id);
        tilPassword = view.findViewById(R.id.til_password);
        tilPasswordConfirm = view.findViewById(R.id.til_password_confirm);
        tilName = view.findViewById(R.id.til_name);
        tilNickname = view.findViewById(R.id.til_nickname);
        tilPhone = view.findViewById(R.id.til_phone);
        
        etUserId = view.findViewById(R.id.et_user_id);
        etPassword = view.findViewById(R.id.et_password);
        etPasswordConfirm = view.findViewById(R.id.et_password_confirm);
        etName = view.findViewById(R.id.et_name);
        etNickname = view.findViewById(R.id.et_nickname);
        etPhone = view.findViewById(R.id.et_phone);
        
        btnRegister = view.findViewById(R.id.btn_register);
        btnCancel = view.findViewById(R.id.btn_cancel);
    }
    
    private void setupValidation() {
        // Password confirmation validation
        etPasswordConfirm.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String password = etPassword.getText() != null ? etPassword.getText().toString() : "";
                String passwordConfirm = s.toString();
                
                if (!TextUtils.isEmpty(passwordConfirm) && !password.equals(passwordConfirm)) {
                    tilPasswordConfirm.setError("비밀번호가 일치하지 않습니다");
                } else {
                    tilPasswordConfirm.setError(null);
                }
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
    
    private void setupClickListeners() {
        btnRegister.setOnClickListener(v -> performRegister());
        btnCancel.setOnClickListener(v -> {
            if (getActivity() instanceof RegisterActivity) {
                ((RegisterActivity) getActivity()).showRoleSelection();
            }
        });
    }
    
    private void performRegister() {
        // Clear previous errors
        clearErrors();
        
        // Get input values
        String userId = getTextValue(etUserId);
        String password = getTextValue(etPassword);
        String passwordConfirm = getTextValue(etPasswordConfirm);
        String name = getTextValue(etName);
        String nickname = getTextValue(etNickname);
        String phone = getTextValue(etPhone);
        
        // Validation
        boolean isValid = true;
        
        if (TextUtils.isEmpty(userId)) {
            tilUserId.setError("아이디를 입력해주세요");
            isValid = false;
        }
        
        if (TextUtils.isEmpty(password)) {
            tilPassword.setError("비밀번호를 입력해주세요");
            isValid = false;
        } else if (password.length() < 6) {
            tilPassword.setError("비밀번호는 6자 이상이어야 합니다");
            isValid = false;
        }
        
        if (TextUtils.isEmpty(passwordConfirm)) {
            tilPasswordConfirm.setError("비밀번호 확인을 입력해주세요");
            isValid = false;
        } else if (!password.equals(passwordConfirm)) {
            tilPasswordConfirm.setError("비밀번호가 일치하지 않습니다");
            isValid = false;
        }
        
        if (TextUtils.isEmpty(name)) {
            tilName.setError("이름을 입력해주세요");
            isValid = false;
        }
        
        if (TextUtils.isEmpty(nickname)) {
            tilNickname.setError("닉네임을 입력해주세요");
            isValid = false;
        }
        
        if (TextUtils.isEmpty(phone)) {
            tilPhone.setError("전화번호를 입력해주세요");
            isValid = false;
        }
        
        if (!isValid) {
            return;
        }
        
        // TODO: Replace with API call
        // ApiService.registerGuardian(new GuardianRegisterRequest(userId, password, name, nickname, phone),
        //     new RegisterCallback() {
        //         @Override
        //         public void onSuccess() {
        //             showSuccessAndNavigateToLogin();
        //         }
        //         @Override
        //         public void onError(String error) {
        //             showErrorMessage(error);
        //         }
        //     });
        
        // Temporary success simulation
        showSuccessAndNavigateToLogin();
    }
    
    private String getTextValue(TextInputEditText editText) {
        return editText.getText() != null ? editText.getText().toString().trim() : "";
    }
    
    private void clearErrors() {
        tilUserId.setError(null);
        tilPassword.setError(null);
        tilPasswordConfirm.setError(null);
        tilName.setError(null);
        tilNickname.setError(null);
        tilPhone.setError(null);
    }
    
    private void showSuccessAndNavigateToLogin() {
        if (getContext() != null) {
            Toast.makeText(getContext(), "보호자 회원가입이 완료되었습니다!", Toast.LENGTH_LONG).show();
        }
        
        // Navigate to login
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        startActivity(intent);
        
        if (getActivity() != null) {
            getActivity().finish();
        }
    }
    
    private void showErrorMessage(String error) {
        if (getContext() != null) {
            Toast.makeText(getContext(), "회원가입 실패: " + error, Toast.LENGTH_LONG).show();
        }
    }
}