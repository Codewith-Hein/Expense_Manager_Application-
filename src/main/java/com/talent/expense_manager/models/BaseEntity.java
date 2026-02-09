package main.java.com.talent.expense_manager.models;

import java.time.LocalDateTime;

public abstract class BaseEntity {

    protected LocalDateTime createdDateTime;
    protected LocalDateTime updatedDateTime;
    protected LocalDateTime deletedDateTime;

    public BaseEntity() {
        this.createdDateTime = LocalDateTime.now();
    }

}
