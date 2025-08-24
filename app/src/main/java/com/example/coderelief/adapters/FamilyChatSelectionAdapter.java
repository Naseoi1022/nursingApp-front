package com.example.coderelief.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.R;
import com.example.coderelief.models.Patient;

import java.util.ArrayList;
import java.util.List;

/**
 * 보호자 채팅 선택 전용 어댑터
 * 간소화된 UI로 채팅만 위한 가족 선택 화면에서 사용
 */
public class FamilyChatSelectionAdapter extends RecyclerView.Adapter<FamilyChatSelectionAdapter.ChatSelectionViewHolder> {

    public interface OnChatSelectionListener {
        void onFamilyChatSelected(Patient familyMember);
    }

    private List<Patient> familyMembers = new ArrayList<>();
    private OnChatSelectionListener listener;

    public FamilyChatSelectionAdapter(OnChatSelectionListener listener) {
        this.listener = listener;
    }

    public void updateFamilyMembers(List<Patient> familyMembers) {
        this.familyMembers = familyMembers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ChatSelectionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_family_chat_selection, parent, false);
        return new ChatSelectionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatSelectionViewHolder holder, int position) {
        Patient familyMember = familyMembers.get(position);
        holder.bind(familyMember, listener);
    }

    @Override
    public int getItemCount() {
        return familyMembers.size();
    }

    static class ChatSelectionViewHolder extends RecyclerView.ViewHolder {
        private TextView tvFamilyName, tvCareCenterName, tvChatIcon;

        public ChatSelectionViewHolder(@NonNull View itemView) {
            super(itemView);
            
            tvFamilyName = itemView.findViewById(R.id.tv_family_name);
            tvCareCenterName = itemView.findViewById(R.id.tv_care_center_name);
            tvChatIcon = itemView.findViewById(R.id.tv_chat_icon);
        }

        public void bind(Patient familyMember, OnChatSelectionListener listener) {
            tvFamilyName.setText(familyMember.getName());
            
            // 가족별 요양원 정보 설정
            String careCenterName = getCareCenterName(familyMember.getName());
            tvCareCenterName.setText(careCenterName);
            
            // 채팅 아이콘 표시
            tvChatIcon.setText("💬");

            // 전체 카드 클릭으로 채팅 시작
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onFamilyChatSelected(familyMember);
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