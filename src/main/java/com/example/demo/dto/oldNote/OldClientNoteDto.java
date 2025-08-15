package com.example.demo.dto.oldNote;

import java.time.LocalDateTime;

public class OldClientNoteDto {

    private String comments;
    private String guid;
    private LocalDateTime modifiedDateTime;
    private String clientGuid;
    private LocalDateTime dateTime;
    private String loggedUser;
    private LocalDateTime createdDateTime;

    public OldClientNoteDto() {
    }

    public OldClientNoteDto(String comments,
                            String guid,
                            LocalDateTime modifiedDateTime,
                            String clientGuid,
                            LocalDateTime dateTime,
                            String loggedUser,
                            LocalDateTime createdDateTime
    ) {
        this.comments = comments;
        this.guid = guid;
        this.modifiedDateTime = modifiedDateTime;
        this.clientGuid = clientGuid;
        this.dateTime = dateTime;
        this.loggedUser = loggedUser;
        this.createdDateTime = createdDateTime;
    }

    public String getComment() {
        return comments;
    }

    public String getGuid() {
        return guid;
    }

    public LocalDateTime getModifiedDateTime() {
        return modifiedDateTime;
    }

    public String getClientGuid() {
        return clientGuid;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getLoggedUser() {
        return loggedUser;
    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public void setComment(String comments) {
        this.comments = comments;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public void setModifiedDateTime(LocalDateTime modifiedDateTime) {
        this.modifiedDateTime = modifiedDateTime;
    }

    public void setClientGuid(String clientGuid) {
        this.clientGuid = clientGuid;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public void setLoggedUser(String loggedUser) {
        this.loggedUser = loggedUser;
    }

    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }
}
