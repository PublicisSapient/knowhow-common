package com.publicissapient.kpidashboard.common.model.slingshot;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document("slingshot_task")
public class SlingshotTask {

    @Id
    private ObjectId id;
    @Indexed(unique = true)
    private String taskId;
    private String taskName;
    private String description;
    private String priority;
    private String dueDate;
    private String issueId;
    private SlingshotTaskSyncSchedule schedule;
    private String createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
