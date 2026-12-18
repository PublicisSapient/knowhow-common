package com.publicissapient.kpidashboard.common.model.slingshot;

import java.time.Instant;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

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
	private Instant createdAt;
	private Instant updatedAt;
}
