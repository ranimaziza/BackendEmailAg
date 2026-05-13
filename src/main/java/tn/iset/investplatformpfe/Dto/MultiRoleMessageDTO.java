package tn.iset.investplatformpfe.Dto;

import lombok.Data;
import tn.iset.investplatformpfe.Entity.Role;

import java.time.LocalDateTime;
import java.util.List;


public class MultiRoleMessageDTO {
    private Long id;
    private String content;
    private boolean isRead;
    private LocalDateTime sentAt;
    private Role senderType;
    private Long senderId;
    private String senderName;
    private Role receiverType;
    private Long receiverId;
    private String receiverName;
    private List<MultiRoleAttachmentDTO> attachments;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public Role getSenderType() {
        return senderType;
    }

    public void setSenderType(Role senderType) {
        this.senderType = senderType;
    }

    public Long getSenderId() {
        return senderId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public Role getReceiverType() {
        return receiverType;
    }

    public void setReceiverType(Role receiverType) {
        this.receiverType = receiverType;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public List<MultiRoleAttachmentDTO> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<MultiRoleAttachmentDTO> attachments) {
        this.attachments = attachments;
    }
}
