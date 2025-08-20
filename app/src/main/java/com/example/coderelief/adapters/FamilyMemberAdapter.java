package com.example.coderelief.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.R;
import com.example.coderelief.models.Patient;

import java.util.ArrayList;
import java.util.List;

/**
 * 보호자용 가족 목록 어댑터
 * Guardian 역할 사용자가 자신의 가족들을 확인하는 화면에서 사용
 */
public class FamilyMemberAdapter extends RecyclerView.Adapter<FamilyMemberAdapter.FamilyMemberViewHolder> {

    public interface OnFamilyActionListener {
        void onFamilyDetailClick(Patient familyMember);
        void onChatWithCenterClick(Patient familyMember);
    }

    private List<Patient> familyMembers = new ArrayList<>();
    private OnFamilyActionListener listener;

    public FamilyMemberAdapter(OnFamilyActionListener listener) {
        this.listener = listener;
    }

    public void updateFamilyMembers(List<Patient> familyMembers) {
        this.familyMembers = familyMembers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FamilyMemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_family_member, parent, false);
        return new FamilyMemberViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FamilyMemberViewHolder holder, int position) {
        Patient familyMember = familyMembers.get(position);
        holder.bind(familyMember, listener);
    }

    @Override
    public int getItemCount() {
        return familyMembers.size();
    }

    static class FamilyMemberViewHolder extends RecyclerView.ViewHolder {
        private TextView tvFamilyName, tvFamilyAge, tvRoomNumber, tvCareCenterName;
        private Button btnFamilyDetail, btnChatWithCenter;

        public FamilyMemberViewHolder(@NonNull View itemView) {
            super(itemView);
            
            tvFamilyName = itemView.findViewById(R.id.tv_family_name);
            tvFamilyAge = itemView.findViewById(R.id.tv_family_age);
            tvRoomNumber = itemView.findViewById(R.id.tv_room_number);
            tvCareCenterName = itemView.findViewById(R.id.tv_care_center_name);
            btnFamilyDetail = itemView.findViewById(R.id.btn_family_detail);
            btnChatWithCenter = itemView.findViewById(R.id.btn_chat_with_center);
        }

        public void bind(Patient familyMember, OnFamilyActionListener listener) {
            tvFamilyName.setText(familyMember.getName());
            tvFamilyAge.setText(familyMember.getAge() + "세");
            tvRoomNumber.setText(familyMember.getRoomNumber() + "호");
            
            // 가족별 요양원 정보 설정 (실제로는 DB에서 조회)
            String careCenterName = getCareCenterName(familyMember.getName());
            tvCareCenterName.setText("📍 입소 요양원: " + careCenterName);

            btnFamilyDetail.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onFamilyDetailClick(familyMember);
                }
            });

            btnChatWithCenter.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onChatWithCenterClick(familyMember);
                }
            });
        }
        
        private String getCareCenterName(String familyName) {
            // TODO: 실제로는 Patient 모델에 careCenterName 필드 추가하거나 DB 조인으로 조회
            switch (familyName) {
                case "김영희":
                    return "행복한 노인요양원";
                case "박철수":
                    return "사랑채 요양원";
                case "이미영":
                    return "평안 실버케어";
                default:
                    return "요양원";
            }
        }
    }
}