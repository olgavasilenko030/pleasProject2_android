package com.example.pleasproject2.examples.task.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.time.LocalDate;

public class TaskModel {
    public LocalDate createBy;
    public LocalDate deadlineBy;
    public String description;
    public Boolean isSuccess;
    public TaskModel(@NonNull String description, //не может быть 0
                     @NonNull LocalDate createBy,
                     @Nullable LocalDate deadlineBy )// может быть 0
    {
        this.description = description;
        this.createBy = createBy;
        this.deadlineBy = deadlineBy;
    }
}
