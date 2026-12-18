package com.publicissapient.kpidashboard.common.model.slingshot;

import java.time.Instant;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

/**
 * One execution of a Slingshot task. Runs are kept in their own collection
 * rather than embedded in {@link SlingshotTask}, because scheduled tasks
 * accumulate runs without limit. A run points back to its task and project
 * through their Slingshot ids.
 */
@Getter
@Setter
@Document("slingshot_task_run")
public class SlingshotTaskRun {

	@Id
	private ObjectId id;

	/**
	 * Slingshot run id; the key used to update an existing run instead of inserting
	 * a duplicate.
	 */
	@Indexed(unique = true)
	private String runId;

	/**
	 * Slingshot id of the run's task, matching {@link SlingshotTask#getTaskId()}.
	 */
	private String taskId;

	/**
	 * Slingshot id of the run's project, matching
	 * {@link SlingshotProject#getProjectId()}.
	 */
	private String projectId;

	private String runName;
	private String status;
	private String startedBy;
	private Instant startedAt;
	private Instant finishedAt;
	private String commit;
	private String branchName;
	private Instant createdAt;
	private Instant updatedAt;
}
