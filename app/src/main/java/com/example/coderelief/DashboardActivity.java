package com.example.coderelief;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.coderelief.fragments.CaregiverMainFragment;
import com.example.coderelief.fragments.GuardianMainFragment;
import com.example.coderelief.fragments.FindCareCenterFragment;

public class DashboardActivity extends AppCompatActivity {
    
    private String userRole;
    private String username;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        
        // Get user role from intent
        userRole = getIntent().getStringExtra("user_role");
        username = getIntent().getStringExtra("username");
        
        if (savedInstanceState == null) {
            loadInitialFragment();
        }
    }
    
    private void loadInitialFragment() {
        Fragment initialFragment;
        
        // Check if specific initial fragment requested
        String initialFragmentType = getIntent().getStringExtra("initial_fragment");
        
        if ("consultation".equals(initialFragmentType)) {
            initialFragment = new com.example.coderelief.fragments.ConsultationFragment();
        } else if ("find_care_center".equals(initialFragmentType)) {
            initialFragment = new FindCareCenterFragment();
        } else if ("guardian".equals(userRole)) {
            initialFragment = new GuardianMainFragment();
        } else {
            initialFragment = new CaregiverMainFragment();
        }
        
        Bundle args = new Bundle();
        args.putString("username", username);
        if (userRole != null) {
            args.putString("user_role", userRole);
        }
        initialFragment.setArguments(args);
        
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, initialFragment);
        transaction.commit();
    }
    
    public void navigateToFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
    
    public String getUserRole() {
        return userRole;
    }
    
    public String getUsername() {
        return username;
    }
}