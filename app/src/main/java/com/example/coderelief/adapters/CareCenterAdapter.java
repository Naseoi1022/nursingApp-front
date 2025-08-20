package com.example.coderelief.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.R;
import com.example.coderelief.models.CareCenter;

import java.util.ArrayList;
import java.util.List;

/**
 * 요양원 검색 결과를 표시하는 RecyclerView 어댑터
 * 스키마 기반 CareCenter 모델 사용
 */
public class CareCenterAdapter extends RecyclerView.Adapter<CareCenterAdapter.CareCenterViewHolder> {

    private List<CareCenter> careCenters = new ArrayList<>();
    private OnCareCenterActionListener actionListener;

    // 클릭 이벤트 인터페이스
    public interface OnCareCenterActionListener {
        void onCareCenterDetailClick(CareCenter careCenter);
    }

    public CareCenterAdapter(OnCareCenterActionListener actionListener) {
        this.actionListener = actionListener;
    }

    @NonNull
    @Override
    public CareCenterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_care_center, parent, false);
        return new CareCenterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CareCenterViewHolder holder, int position) {
        CareCenter careCenter = careCenters.get(position);
        holder.bind(careCenter);
    }

    @Override
    public int getItemCount() {
        return careCenters.size();
    }

    /**
     * 요양원 목록 업데이트
     */
    public void updateCareCenters(List<CareCenter> newCareCenters) {
        this.careCenters.clear();
        if (newCareCenters != null) {
            this.careCenters.addAll(newCareCenters);
        }
        notifyDataSetChanged();
    }

    /**
     * 단일 요양원 추가
     */
    public void addCareCenter(CareCenter careCenter) {
        if (careCenter != null) {
            this.careCenters.add(careCenter);
            notifyItemInserted(careCenters.size() - 1);
        }
    }

    /**
     * ViewHolder 클래스
     */
    class CareCenterViewHolder extends RecyclerView.ViewHolder {
        private TextView tvCareCenterName;
        private TextView tvCareCenterAddress;
        private TextView tvCareCenterPhone;
        private TextView tvDistance;
        private Button btnCareCenterDetail;

        public CareCenterViewHolder(@NonNull View itemView) {
            super(itemView);
            
            tvCareCenterName = itemView.findViewById(R.id.tv_care_center_name);
            tvCareCenterAddress = itemView.findViewById(R.id.tv_care_center_address);
            tvCareCenterPhone = itemView.findViewById(R.id.tv_care_center_phone);
            tvDistance = itemView.findViewById(R.id.tv_distance);
            btnCareCenterDetail = itemView.findViewById(R.id.btn_care_center_detail);
        }

        public void bind(CareCenter careCenter) {
            // 요양원 정보 바인딩
            tvCareCenterName.setText(careCenter.getName());
            tvCareCenterAddress.setText(careCenter.getAddress());
            tvCareCenterPhone.setText(careCenter.getPhone());
            
            // 거리 정보 표시
            if (careCenter.getDistanceKm() != null) {
                tvDistance.setText(careCenter.getFormattedDistance());
                tvDistance.setVisibility(View.VISIBLE);
            } else {
                tvDistance.setVisibility(View.GONE);
            }

            // 상세정보 버튼 클릭 이벤트 설정
            btnCareCenterDetail.setOnClickListener(v -> {
                if (actionListener != null) {
                    actionListener.onCareCenterDetailClick(careCenter);
                }
            });
        }
    }
}