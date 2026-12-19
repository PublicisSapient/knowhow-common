package com.publicissapient.kpidashboard.common.model.slingshot;

import java.time.Instant;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import com.publicissapient.kpidashboard.common.model.generic.BasicModel;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Document("slingshot_task")
@CompoundIndex(def = "{'basicProjectConfigId': 1, 'taskId': 1}", name = "basicProjectConfigId_1_taskId_1", unique = true)
public class SlingshotTask extends BasicModel {

	private ObjectId processorId;
	private ObjectId basicProjectConfigId;
	private ObjectId projectToolConfigId;

	/** Slingshot task id. */
	private String taskId;

	/** Slingshot id of the project this task belongs to. */
	private String projectId;

	/** Workflow the task runs by default (task additionalData.defaultWorkflow). */
	private String defaultWorkflowId;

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
