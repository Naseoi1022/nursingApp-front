package com.example.coderelief.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.coderelief.R;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class CalendarAdapter extends BaseAdapter {
    private Context context;
    private Calendar currentCalendar;
    private List<CalendarDay> calendarDays;
    private int selectedPosition = -1;
    
    public CalendarAdapter(Context context, Calendar calendar) {
        this.context = context;
        this.currentCalendar = (Calendar) calendar.clone();
        generateCalendarDays();
    }
    
    @Override
    public int getCount() {
        return calendarDays.size();
    }
    
    @Override
    public Object getItem(int position) {
        return calendarDays.get(position);
    }
    
    @Override
    public long getItemId(int position) {
        return position;
    }
    
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_calendar_day, parent, false);
        }
        
        TextView tvDay = convertView.findViewById(R.id.tv_day);
        TextView tvIndicator = convertView.findViewById(R.id.tv_indicator);
        
        CalendarDay day = calendarDays.get(position);
        
        if (day.dayNumber > 0) {
            tvDay.setText(String.valueOf(day.dayNumber));
            tvDay.setTextColor(day.isCurrentMonth ? Color.BLACK : Color.GRAY);
            
            // Highlight today
            if (day.isToday) {
                convertView.setBackgroundColor(context.getResources().getColor(R.color.purple_200));
            } else if (position == selectedPosition) {
                convertView.setBackgroundColor(context.getResources().getColor(R.color.purple_500));
                tvDay.setTextColor(Color.WHITE);
            } else {
                convertView.setBackgroundColor(Color.TRANSPARENT);
            }
            
            // Show schedule indicator
            if (day.hasSchedule) {
                tvIndicator.setVisibility(View.VISIBLE);
                tvIndicator.setText("●");
                tvIndicator.setTextColor(context.getResources().getColor(R.color.teal_700));
            } else {
                tvIndicator.setVisibility(View.GONE);
            }
        } else {
            tvDay.setText("");
            tvIndicator.setVisibility(View.GONE);
            convertView.setBackgroundColor(Color.TRANSPARENT);
        }
        
        return convertView;
    }
    
    public void updateMonth(Calendar newCalendar) {
        this.currentCalendar = (Calendar) newCalendar.clone();
        generateCalendarDays();
        selectedPosition = -1;
        notifyDataSetChanged();
    }
    
    public void setSelectedPosition(int position) {
        this.selectedPosition = position;
        notifyDataSetChanged();
    }
    
    public CalendarDay getSelectedDay() {
        if (selectedPosition >= 0 && selectedPosition < calendarDays.size()) {
            return calendarDays.get(selectedPosition);
        }
        return null;
    }
    
    private void generateCalendarDays() {
        calendarDays = new ArrayList<>();
        
        Calendar calendar = (Calendar) currentCalendar.clone();
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        
        int firstDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK) - 1; // Sunday = 0
        int daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        
        Calendar today = Calendar.getInstance();
        
        // Add empty days for previous month
        for (int i = 0; i < firstDayOfWeek; i++) {
            calendarDays.add(new CalendarDay(0, false, false, false));
        }
        
        // Add days of current month
        for (int day = 1; day <= daysInMonth; day++) {
            calendar.set(Calendar.DAY_OF_MONTH, day);
            boolean isToday = calendar.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
                             calendar.get(Calendar.MONTH) == today.get(Calendar.MONTH) &&
                             calendar.get(Calendar.DAY_OF_MONTH) == today.get(Calendar.DAY_OF_MONTH);
            
            // TODO: Check if this day has scheduled events
            boolean hasSchedule = (day % 7 == 0 || day % 5 == 0); // Sample schedule pattern
            
            calendarDays.add(new CalendarDay(day, true, isToday, hasSchedule));
        }
        
        // Fill remaining slots to complete 6 weeks (42 days)
        while (calendarDays.size() < 42) {
            calendarDays.add(new CalendarDay(0, false, false, false));
        }
    }
    
    public static class CalendarDay {
        public int dayNumber;
        public boolean isCurrentMonth;
        public boolean isToday;
        public boolean hasSchedule;
        
        public CalendarDay(int dayNumber, boolean isCurrentMonth, boolean isToday, boolean hasSchedule) {
            this.dayNumber = dayNumber;
            this.isCurrentMonth = isCurrentMonth;
            this.isToday = isToday;
            this.hasSchedule = hasSchedule;
        }
    }
}