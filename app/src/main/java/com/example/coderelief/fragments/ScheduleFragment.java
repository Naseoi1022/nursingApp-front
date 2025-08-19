package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.R;
import com.example.coderelief.adapters.CalendarAdapter;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class ScheduleFragment extends Fragment {
    
    private TextView tvTitle, tvCurrentMonth, tvSelectedDate;
    private ImageButton btnPrevMonth, btnNextMonth;
    private GridView gvCalendar;
    private RecyclerView rvDailySchedule;
    private LinearLayout layoutEmptySchedule;
    private Button btnAddSchedule;
    private Button btnQuickMedical, btnQuickTherapy, btnQuickActivity, btnQuickFamilyVisit;
    
    private String userRole;
    private boolean managementMode;
    private Calendar currentCalendar;
    private Calendar selectedDate;
    private SimpleDateFormat monthFormat;
    private SimpleDateFormat dateFormat;
    private CalendarAdapter calendarAdapter;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_schedule, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        initCalendar();
        getArgumentsData();
        setupRoleBasedVisibility();
        setupClickListeners();
        setupRecyclerView();
        setupCalendar();
        
        // TODO: Load schedule data from database/API
        loadScheduleData();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvCurrentMonth = view.findViewById(R.id.tv_current_month);
        tvSelectedDate = view.findViewById(R.id.tv_selected_date);
        btnPrevMonth = view.findViewById(R.id.btn_prev_month);
        btnNextMonth = view.findViewById(R.id.btn_next_month);
        gvCalendar = view.findViewById(R.id.gv_calendar);
        rvDailySchedule = view.findViewById(R.id.rv_daily_schedule);
        layoutEmptySchedule = view.findViewById(R.id.layout_empty_schedule);
        btnAddSchedule = view.findViewById(R.id.btn_add_schedule);
        btnQuickMedical = view.findViewById(R.id.btn_quick_medical);
        btnQuickTherapy = view.findViewById(R.id.btn_quick_therapy);
        btnQuickActivity = view.findViewById(R.id.btn_quick_activity);
        btnQuickFamilyVisit = view.findViewById(R.id.btn_quick_family_visit);
    }
    
    private void initCalendar() {
        currentCalendar = Calendar.getInstance();
        selectedDate = Calendar.getInstance();
        monthFormat = new SimpleDateFormat("yyyy년 M월", Locale.KOREAN);
        dateFormat = new SimpleDateFormat("yyyy년 M월 d일", Locale.KOREAN);
        
        updateMonthDisplay();
        updateSelectedDateDisplay();
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            userRole = args.getString("user_role", "guardian");
            managementMode = args.getBoolean("management_mode", false);
        } else {
            userRole = "guardian";
            managementMode = false;
        }
    }
    
    private void setupRoleBasedVisibility() {
        if ("caregiver".equals(userRole)) {
            if (managementMode) {
                tvTitle.setText("일정 관리");
                btnAddSchedule.setVisibility(View.VISIBLE);
                // Show all quick schedule buttons
                btnQuickMedical.setVisibility(View.VISIBLE);
                btnQuickTherapy.setVisibility(View.VISIBLE);
                btnQuickActivity.setVisibility(View.VISIBLE);
                btnQuickFamilyVisit.setVisibility(View.VISIBLE);
            } else {
                tvTitle.setText("상담 일정");
                btnAddSchedule.setVisibility(View.VISIBLE);
                // Show limited quick schedule buttons
                btnQuickMedical.setVisibility(View.VISIBLE);
                btnQuickTherapy.setVisibility(View.GONE);
                btnQuickActivity.setVisibility(View.GONE);
                btnQuickFamilyVisit.setVisibility(View.VISIBLE);
            }
        } else {
            // Guardian view - read only
            tvTitle.setText("일정 확인");
            btnAddSchedule.setVisibility(View.GONE);
            // Show only relevant buttons for guardians
            btnQuickMedical.setVisibility(View.GONE);
            btnQuickTherapy.setVisibility(View.GONE);
            btnQuickActivity.setVisibility(View.GONE);
            btnQuickFamilyVisit.setText("면회 예약");
            btnQuickFamilyVisit.setVisibility(View.VISIBLE);
        }
    }
    
    private void setupClickListeners() {
        btnPrevMonth.setOnClickListener(v -> {
            currentCalendar.add(Calendar.MONTH, -1);
            updateMonthDisplay();
            updateCalendar();
            loadScheduleData();
        });
        
        btnNextMonth.setOnClickListener(v -> {
            currentCalendar.add(Calendar.MONTH, 1);
            updateMonthDisplay();
            updateCalendar();
            loadScheduleData();
        });
        
        btnAddSchedule.setOnClickListener(v -> {
            // TODO: Show add schedule dialog or navigate to add schedule fragment
            showAddScheduleDialog();
        });
        
        // Quick schedule buttons
        btnQuickMedical.setOnClickListener(v -> createQuickSchedule("진료"));
        btnQuickTherapy.setOnClickListener(v -> createQuickSchedule("물리치료"));
        btnQuickActivity.setOnClickListener(v -> createQuickSchedule("활동프로그램"));
        btnQuickFamilyVisit.setOnClickListener(v -> {
            if ("guardian".equals(userRole)) {
                createQuickSchedule("면회 예약");
            } else {
                createQuickSchedule("가족면회");
            }
        });
    }
    
    private void setupRecyclerView() {
        rvDailySchedule.setLayoutManager(new LinearLayoutManager(getContext()));
        // TODO: Set adapter with daily schedule data
        // DailyScheduleAdapter adapter = new DailyScheduleAdapter(scheduleList, this::onScheduleClick);
        // rvDailySchedule.setAdapter(adapter);
    }
    
    private void setupCalendar() {
        calendarAdapter = new CalendarAdapter(getContext(), currentCalendar);
        gvCalendar.setAdapter(calendarAdapter);
        
        gvCalendar.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                onDateSelected(position);
            }
        });
    }
    
    private void updateMonthDisplay() {
        tvCurrentMonth.setText(monthFormat.format(currentCalendar.getTime()));
    }
    
    private void updateSelectedDateDisplay() {
        tvSelectedDate.setText("선택된 날짜: " + dateFormat.format(selectedDate.getTime()));
    }
    
    private void updateCalendar() {
        if (calendarAdapter != null) {
            calendarAdapter.updateMonth(currentCalendar);
        }
    }
    
    private void onDateSelected(int position) {
        if (calendarAdapter != null) {
            calendarAdapter.setSelectedPosition(position);
            CalendarAdapter.CalendarDay selectedDay = calendarAdapter.getSelectedDay();
            
            if (selectedDay != null && selectedDay.dayNumber > 0 && selectedDay.isCurrentMonth) {
                selectedDate.set(Calendar.YEAR, currentCalendar.get(Calendar.YEAR));
                selectedDate.set(Calendar.MONTH, currentCalendar.get(Calendar.MONTH));
                selectedDate.set(Calendar.DAY_OF_MONTH, selectedDay.dayNumber);
                
                updateSelectedDateDisplay();
                loadDailySchedule();
            }
        }
    }
    
    private void loadScheduleData() {
        // TODO: Load schedule data for current month from database/API
        // This should show schedule indicators on calendar
        
        // Load daily schedule for selected date
        loadDailySchedule();
    }
    
    private void loadDailySchedule() {
        if ("caregiver".equals(userRole) && managementMode) {
            // Show pending requests for caregiver in management mode
            showEmptySchedule(false);
            loadPendingRequests();
        } else {
            // Show scheduled items for normal view
            showEmptySchedule(true);
        }
    }
    
    private void loadPendingRequests() {
        // TODO: Load actual pending requests from database
        // For now, show placeholder requests similar to reference
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "대기 중인 신청: 김철수 보호자 면회 신청, 박영희 보호자 면담 신청", 
                Toast.LENGTH_SHORT).show();
        }
    }
    
    private void showEmptySchedule(boolean show) {
        if (show) {
            rvDailySchedule.setVisibility(View.GONE);
            layoutEmptySchedule.setVisibility(View.VISIBLE);
        } else {
            rvDailySchedule.setVisibility(View.VISIBLE);
            layoutEmptySchedule.setVisibility(View.GONE);
        }
    }
    
    private void showAddScheduleDialog() {
        // TODO: Show dialog or navigate to add schedule fragment
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "일정 추가 기능은 준비 중입니다", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
    
    private void createQuickSchedule(String scheduleType) {
        // TODO: Create quick schedule with pre-filled type
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                scheduleType + " 일정 생성: " + dateFormat.format(selectedDate.getTime()), 
                android.widget.Toast.LENGTH_SHORT).show();
        }
        
        // TODO: Actually create the schedule in database
        // TODO: Refresh the daily schedule list
        // loadDailySchedule();
    }
    
    private void onScheduleClick(int scheduleId) {
        // TODO: Handle schedule item click
        // Options: View details, Edit (if allowed), Delete (if allowed)
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "일정 상세보기 기능은 준비 중입니다", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
    
    @Override
    public void onResume() {
        super.onResume();
        // Refresh schedule data when returning to this fragment
        loadScheduleData();
    }
}