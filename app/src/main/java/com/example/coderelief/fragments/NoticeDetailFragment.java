package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;
import com.google.android.material.appbar.MaterialToolbar;

public class NoticeDetailFragment extends Fragment {
    
    private MaterialToolbar toolbar;
    private TextView tvTitle, tvDate, tvAuthor, tvContent;
    private Button btnEdit, btnDelete;
    
    private String userRole;
    private int noticeId;
    private boolean isImportant;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_notice_detail, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        setupToolbar();
        setupRoleBasedUI();
        setupClickListeners();
        loadNoticeData();
    }
    
    private void initViews(View view) {
        toolbar = view.findViewById(R.id.toolbar);
        tvTitle = view.findViewById(R.id.tv_title);
        tvDate = view.findViewById(R.id.tv_date);
        tvAuthor = view.findViewById(R.id.tv_author);
        tvContent = view.findViewById(R.id.tv_content);
        btnEdit = view.findViewById(R.id.btn_edit);
        btnDelete = view.findViewById(R.id.btn_delete);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            userRole = args.getString("user_role", "guardian");
            noticeId = args.getInt("notice_id", -1);
            isImportant = args.getBoolean("is_important", false);
        }
    }
    
    private void setupToolbar() {
        if (getActivity() instanceof DashboardActivity) {
            ((DashboardActivity) getActivity()).setSupportActionBar(toolbar);
            if (((DashboardActivity) getActivity()).getSupportActionBar() != null) {
                ((DashboardActivity) getActivity()).getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                ((DashboardActivity) getActivity()).getSupportActionBar().setTitle("공지사항");
            }
        }
        
        toolbar.setNavigationOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }
    
    private void setupRoleBasedUI() {
        if ("caregiver".equals(userRole)) {
            // 요양보호사: 수정/삭제 버튼 표시
            btnEdit.setVisibility(View.VISIBLE);
            btnDelete.setVisibility(View.VISIBLE);
        } else {
            // 보호자: 읽기 전용
            btnEdit.setVisibility(View.GONE);
            btnDelete.setVisibility(View.GONE);
        }
    }
    
    private void setupClickListeners() {
        btnEdit.setOnClickListener(v -> editNotice());
        btnDelete.setOnClickListener(v -> deleteNotice());
    }
    
    private void loadNoticeData() {
        // TODO: Replace with API call
        // ApiService.getNoticeDetail(noticeId, new NoticeCallback() {
        //     @Override
        //     public void onSuccess(Notice notice) {
        //         displayNoticeData(notice);
        //     }
        //     @Override
        //     public void onError(String error) {
        //         showErrorMessage(error);
        //     }
        // });
        
        // Temporary placeholder - will be replaced with API response
        displayPlaceholderData();
    }
    
    private void displayPlaceholderData() {
        // TODO: Remove this method when API integration is complete
        tvTitle.setText("공지사항 로딩 중...");
        tvDate.setText("날짜 로딩 중...");
        tvAuthor.setText("작성자 로딩 중...");
        tvContent.setText("내용을 불러오는 중입니다...");
        
        if (isImportant) {
            tvTitle.setTextColor(getResources().getColor(R.color.purple_700, null));
        }
    }
    
    private void displayNoticeData(Object notice) {
        // TODO: Implement when Notice model is defined
        // tvTitle.setText(notice.getTitle());
        // tvDate.setText(notice.getFormattedDate());
        // tvAuthor.setText(notice.getAuthor());
        // tvContent.setText(notice.getContent());
        // 
        // if (notice.isImportant()) {
        //     tvTitle.setTextColor(getResources().getColor(R.color.purple_700, null));
        // }
    }
    
    private void editNotice() {
        WriteNoticeFragment fragment = new WriteNoticeFragment();
        Bundle args = new Bundle();
        args.putString("mode", "edit");
        args.putInt("notice_id", noticeId);
        fragment.setArguments(args);
        
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
    private void deleteNotice() {
        // TODO: Implement delete confirmation dialog
        // TODO: Replace with API call
        // ApiService.deleteNotice(noticeId, new DeleteCallback() {
        //     @Override
        //     public void onSuccess() {
        //         Toast.makeText(getContext(), "공지사항이 삭제되었습니다.", Toast.LENGTH_SHORT).show();
        //         getActivity().getSupportFragmentManager().popBackStack();
        //     }
        //     @Override
        //     public void onError(String error) {
        //         Toast.makeText(getContext(), "삭제 실패: " + error, Toast.LENGTH_SHORT).show();
        //     }
        // });
        
        // Temporary placeholder
        if (getContext() != null) {
            Toast.makeText(getContext(), 
                "삭제 기능은 서버 연동 후 구현 예정입니다.", 
                Toast.LENGTH_SHORT).show();
        }
    }
    
    private void markNoticeAsRead() {
        // TODO: Replace with API call to mark notice as read
        // ApiService.markAsRead(noticeId, new Callback() {
        //     @Override
        //     public void onSuccess() {
        //         // Update unread count in parent fragment if needed
        //     }
        //     @Override
        //     public void onError(String error) {
        //         // Handle error silently for read marking
        //     }
        // });
    }
    
    private void showErrorMessage(String error) {
        if (getContext() != null) {
            Toast.makeText(getContext(), "오류: " + error, Toast.LENGTH_SHORT).show();
        }
    }
    
    @Override
    public void onResume() {
        super.onResume();
        // Mark notice as read when user views it
        if (noticeId != -1) {
            markNoticeAsRead();
        }
    }
}