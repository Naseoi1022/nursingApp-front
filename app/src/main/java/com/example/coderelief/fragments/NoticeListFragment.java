package com.example.coderelief.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

public class NoticeListFragment extends Fragment {
    
    private TextView tvTitle, tvNoticeCount, tvUnreadCount;
    private TextInputEditText etSearch;
    private Button btnSearch, btnWriteNotice, btnLoadMore;
    private Spinner spinnerCategory, spinnerSort;
    private LinearLayout layoutImportantNotices, layoutEmptyState;
    private RecyclerView rvImportantNotices, rvNotices;
    private FloatingActionButton fabWriteNotice;
    
    private String userRole;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_notice_list, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getUserRole();
        setupRoleBasedVisibility();
        setupClickListeners();
        setupSearch();
        setupRecyclerViews();
        
        // TODO: Load notice data from database/API
        loadNoticeData();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvNoticeCount = view.findViewById(R.id.tv_notice_count);
        tvUnreadCount = view.findViewById(R.id.tv_unread_count);
        etSearch = view.findViewById(R.id.et_search);
        btnSearch = view.findViewById(R.id.btn_search);
        btnWriteNotice = view.findViewById(R.id.btn_write_notice);
        btnLoadMore = view.findViewById(R.id.btn_load_more);
        spinnerCategory = view.findViewById(R.id.spinner_category);
        spinnerSort = view.findViewById(R.id.spinner_sort);
        layoutImportantNotices = view.findViewById(R.id.layout_important_notices);
        layoutEmptyState = view.findViewById(R.id.layout_empty_state);
        rvImportantNotices = view.findViewById(R.id.rv_important_notices);
        rvNotices = view.findViewById(R.id.rv_notices);
        fabWriteNotice = view.findViewById(R.id.fab_write_notice);
    }
    
    private void getUserRole() {
        Bundle args = getArguments();
        if (args != null) {
            userRole = args.getString("user_role", "guardian");
        } else {
            // Try to get from activity or default
            userRole = "guardian";
        }
    }
    
    private void setupRoleBasedVisibility() {
        if ("caregiver".equals(userRole)) {
            // Caregivers can write notices
            btnWriteNotice.setVisibility(View.VISIBLE);
            fabWriteNotice.setVisibility(View.VISIBLE);
        } else {
            // Guardians can only read notices
            btnWriteNotice.setVisibility(View.GONE);
            fabWriteNotice.setVisibility(View.GONE);
        }
    }
    
    private void setupClickListeners() {
        btnSearch.setOnClickListener(v -> performSearch());
        
        btnWriteNotice.setOnClickListener(v -> {
            navigateToWriteNotice();
        });
        
        fabWriteNotice.setOnClickListener(v -> {
            navigateToWriteNotice();
        });
        
        btnLoadMore.setOnClickListener(v -> {
            // TODO: Load more notices
            loadMoreNotices();
        });
    }
    
    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO: Implement real-time search filtering
                filterNotices(s.toString());
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
    
    private void setupRecyclerViews() {
        // Important notices RecyclerView
        rvImportantNotices.setLayoutManager(new LinearLayoutManager(getContext()));
        rvImportantNotices.setNestedScrollingEnabled(false);
        
        // Regular notices RecyclerView
        rvNotices.setLayoutManager(new LinearLayoutManager(getContext()));
        
        // TODO: Set adapters with notice data
        // ImportantNoticesAdapter importantAdapter = new ImportantNoticesAdapter(importantNoticesList, this::onNoticeClick);
        // rvImportantNotices.setAdapter(importantAdapter);
        
        // NoticesAdapter adapter = new NoticesAdapter(noticesList, this::onNoticeClick);
        // rvNotices.setAdapter(adapter);
    }
    
    private void performSearch() {
        String searchQuery = etSearch.getText() != null ? etSearch.getText().toString().trim() : "";
        if (!searchQuery.isEmpty()) {
            // TODO: Implement search functionality
            filterNotices(searchQuery);
        }
    }
    
    private void filterNotices(String query) {
        // TODO: Implement filtering logic based on search query and spinner selections
        // This should filter both RecyclerView adapters
        
        // Update notice count after filtering
        updateNoticeCount(0, 0); // Placeholder counts
    }
    
    private void loadNoticeData() {
        // TODO: Load notice data from database or API
        // This should populate both RecyclerViews and update counts
        
        // For now, show empty state
        showEmptyState(true);
        updateNoticeCount(0, 0);
    }
    
    private void loadMoreNotices() {
        // TODO: Load additional notices (pagination)
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "더 많은 공지사항을 불러오는 중...", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
    
    private void updateNoticeCount(int totalCount, int unreadCount) {
        if (tvNoticeCount != null) {
            tvNoticeCount.setText("총 " + totalCount + "개의 공지사항");
        }
        if (tvUnreadCount != null) {
            tvUnreadCount.setText("미읽음 " + unreadCount + "개");
            tvUnreadCount.setVisibility(unreadCount > 0 ? View.VISIBLE : View.GONE);
        }
    }
    
    private void showEmptyState(boolean show) {
        if (show) {
            rvNotices.setVisibility(View.GONE);
            layoutImportantNotices.setVisibility(View.GONE);
            layoutEmptyState.setVisibility(View.VISIBLE);
            btnLoadMore.setVisibility(View.GONE);
        } else {
            rvNotices.setVisibility(View.VISIBLE);
            layoutEmptyState.setVisibility(View.GONE);
            // Show important notices section if there are important notices
            // layoutImportantNotices.setVisibility(hasImportantNotices ? View.VISIBLE : View.GONE);
        }
    }
    
    private void showImportantNotices(boolean show) {
        layoutImportantNotices.setVisibility(show ? View.VISIBLE : View.GONE);
    }
    
    private void onNoticeClick(int noticeId, boolean isImportant) {
        // TODO: Navigate to notice detail fragment
        // For now, show a placeholder message
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "공지사항 상세보기 기능은 준비 중입니다 (ID: " + noticeId + ")", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
        
        // TODO: Mark notice as read
        // markNoticeAsRead(noticeId);
    }
    
    private void navigateToWriteNotice() {
        WriteNoticeFragment fragment = new WriteNoticeFragment();
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
    private void markNoticeAsRead(int noticeId) {
        // TODO: Mark notice as read in database
        // TODO: Update unread count
    }
    
    @Override
    public void onResume() {
        super.onResume();
        // Refresh notice data when returning to this fragment
        loadNoticeData();
    }
}