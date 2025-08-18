package com.example.coderelief.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

public class ChatFragment extends Fragment {
    
    private ImageView ivChatUserAvatar, ivChatMenu;
    private TextView tvChatUserName, tvChatStatus;
    private RecyclerView rvChatMessages;
    private LinearLayout layoutTypingIndicator;
    private ImageButton btnAttachment;
    private TextInputEditText etMessageInput;
    private FloatingActionButton fabSendMessage;
    private HorizontalScrollView hsvQuickReplies;
    private Button btnQuickReply1, btnQuickReply2, btnQuickReply3;
    
    private String chatType; // "guardian", "caregiver", "care_center"
    private int patientId;
    private int chatId;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_chat, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        setupChatInfo();
        setupClickListeners();
        setupMessageInput();
        setupRecyclerView();
        
        // TODO: Load chat messages from database/API
        loadChatMessages();
        
        // TODO: Setup real-time messaging
        setupRealtimeMessaging();
    }
    
    private void initViews(View view) {
        ivChatUserAvatar = view.findViewById(R.id.iv_chat_user_avatar);
        ivChatMenu = view.findViewById(R.id.iv_chat_menu);
        tvChatUserName = view.findViewById(R.id.tv_chat_user_name);
        tvChatStatus = view.findViewById(R.id.tv_chat_status);
        rvChatMessages = view.findViewById(R.id.rv_chat_messages);
        layoutTypingIndicator = view.findViewById(R.id.layout_typing_indicator);
        btnAttachment = view.findViewById(R.id.btn_attachment);
        etMessageInput = view.findViewById(R.id.et_message_input);
        fabSendMessage = view.findViewById(R.id.fab_send_message);
        hsvQuickReplies = view.findViewById(R.id.hsv_quick_replies);
        btnQuickReply1 = view.findViewById(R.id.btn_quick_reply_1);
        btnQuickReply2 = view.findViewById(R.id.btn_quick_reply_2);
        btnQuickReply3 = view.findViewById(R.id.btn_quick_reply_3);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            chatType = args.getString("chat_type", "guardian");
            patientId = args.getInt("patient_id", -1);
            chatId = args.getInt("chat_id", -1);
        } else {
            chatType = "guardian";
            patientId = -1;
            chatId = -1;
        }
    }
    
    private void setupChatInfo() {
        // Setup chat header based on chat type
        switch (chatType) {
            case "guardian":
                tvChatUserName.setText("보호자");
                tvChatStatus.setText("온라인");
                setupGuardianQuickReplies();
                break;
            case "caregiver":
                tvChatUserName.setText("요양보호사");
                tvChatStatus.setText("온라인");
                setupCaregiverQuickReplies();
                break;
            case "care_center":
                tvChatUserName.setText("요양원");
                tvChatStatus.setText("온라인");
                setupCareCenterQuickReplies();
                break;
            default:
                tvChatUserName.setText("채팅");
                tvChatStatus.setText("온라인");
                hsvQuickReplies.setVisibility(View.GONE);
                break;
        }
        
        // TODO: Load actual user avatar
        // Glide.with(this).load(avatarUrl).into(ivChatUserAvatar);
    }
    
    private void setupClickListeners() {
        fabSendMessage.setOnClickListener(v -> sendMessage());
        
        btnAttachment.setOnClickListener(v -> {
            // TODO: Show attachment options (photo, file, etc.)
            showAttachmentOptions();
        });
        
        ivChatMenu.setOnClickListener(v -> {
            // TODO: Show chat menu options
            showChatMenu();
        });
        
        // Quick reply buttons
        btnQuickReply1.setOnClickListener(v -> sendQuickReply(btnQuickReply1.getText().toString()));
        btnQuickReply2.setOnClickListener(v -> sendQuickReply(btnQuickReply2.getText().toString()));
        btnQuickReply3.setOnClickListener(v -> sendQuickReply(btnQuickReply3.getText().toString()));
    }
    
    private void setupMessageInput() {
        etMessageInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Show/hide send button based on text input
                boolean hasText = s.toString().trim().length() > 0;
                fabSendMessage.setVisibility(hasText ? View.VISIBLE : View.GONE);
                
                // TODO: Send typing indicator to other party
                if (hasText) {
                    sendTypingIndicator();
                }
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
        
        etMessageInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND || 
                (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)) {
                sendMessage();
                return true;
            }
            return false;
        });
    }
    
    private void setupRecyclerView() {
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        layoutManager.setStackFromEnd(true); // Start from bottom
        rvChatMessages.setLayoutManager(layoutManager);
        
        // TODO: Set adapter with chat messages
        // ChatMessagesAdapter adapter = new ChatMessagesAdapter(messagesList);
        // rvChatMessages.setAdapter(adapter);
    }
    
    private void setupGuardianQuickReplies() {
        hsvQuickReplies.setVisibility(View.VISIBLE);
        btnQuickReply1.setText("안녕하세요");
        btnQuickReply2.setText("상태 확인 부탁드립니다");
        btnQuickReply3.setText("감사합니다");
    }
    
    private void setupCaregiverQuickReplies() {
        hsvQuickReplies.setVisibility(View.VISIBLE);
        btnQuickReply1.setText("안녕하세요");
        btnQuickReply2.setText("건강상태 양호합니다");
        btnQuickReply3.setText("확인했습니다");
    }
    
    private void setupCareCenterQuickReplies() {
        hsvQuickReplies.setVisibility(View.VISIBLE);
        btnQuickReply1.setText("문의사항이 있으시면 언제든 연락주세요");
        btnQuickReply2.setText("상담 가능합니다");
        btnQuickReply3.setText("감사합니다");
    }
    
    private void loadChatMessages() {
        // TODO: Load chat messages from database/API
        // This should populate the RecyclerView with existing messages
        
        // For now, show empty chat
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "채팅 메시지를 불러오는 중...", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
    
    private void sendMessage() {
        String message = etMessageInput.getText() != null ? etMessageInput.getText().toString().trim() : "";
        if (message.isEmpty()) {
            return;
        }
        
        // TODO: Send message to server/database
        // TODO: Add message to RecyclerView
        // TODO: Clear input field
        etMessageInput.setText("");
        
        // Hide send button
        fabSendMessage.setVisibility(View.GONE);
        
        // Scroll to bottom
        rvChatMessages.scrollToPosition(rvChatMessages.getAdapter() != null ? 
            rvChatMessages.getAdapter().getItemCount() - 1 : 0);
        
        // Placeholder implementation
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "메시지 전송: " + message, 
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
    
    private void sendQuickReply(String message) {
        etMessageInput.setText(message);
        sendMessage();
    }
    
    private void sendTypingIndicator() {
        // TODO: Send typing indicator to other party via real-time messaging
        // This should notify the other user that current user is typing
    }
    
    private void showTypingIndicator(boolean show) {
        layoutTypingIndicator.setVisibility(show ? View.VISIBLE : View.GONE);
        if (show) {
            // Scroll to show typing indicator
            rvChatMessages.scrollToPosition(rvChatMessages.getAdapter() != null ? 
                rvChatMessages.getAdapter().getItemCount() - 1 : 0);
        }
    }
    
    private void showAttachmentOptions() {
        // TODO: Show bottom sheet or dialog with attachment options
        // Options: Camera, Gallery, Files, etc.
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "첨부파일 기능은 준비 중입니다", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
    
    private void showChatMenu() {
        // TODO: Show popup menu with chat options
        // Options: Clear chat, Block user, Report, etc.
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                "채팅 메뉴 기능은 준비 중입니다", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
    
    private void setupRealtimeMessaging() {
        // TODO: Setup WebSocket or Firebase for real-time messaging
        // This should handle:
        // - Receiving new messages
        // - Typing indicators
        // - Message delivery status
        // - Online/offline status
    }
    
    @Override
    public void onResume() {
        super.onResume();
        // Mark messages as read
        // TODO: Update message read status
    }
    
    @Override
    public void onPause() {
        super.onPause();
        // Stop typing indicator
        // TODO: Clear typing status
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Cleanup real-time messaging connections
        // TODO: Disconnect WebSocket/Firebase listeners
    }
}