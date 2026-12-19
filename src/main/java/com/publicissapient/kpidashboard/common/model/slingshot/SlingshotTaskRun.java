package com.publicissapient.kpidashboard.common.model.slingshot;

import java.time.Instant;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import com.publicissapient.kpidashboard.common.model.generic.BasicModel;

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
@CompoundIndexes({
		@CompoundIndex(def = "{'basicProjectConfigId': 1, 'runId': 1}", name = "basicProjectConfigId_1_runId_1", unique = true),
		@CompoundIndex(def = "{'basicProjectConfigId': 1, 'startedAt': 1}", name = "basicProjectConfigId_1_startedAt_1"),
		@CompoundIndex(def = "{'basicProjectConfigId': 1, 'workflowId': 1, 'startedAt': 1}", name = "basicProjectConfigId_1_workflowId_1_startedAt_1"),
		@CompoundIndex(def = "{'basicProjectConfigId': 1, 'startedBy': 1, 'startedAt': 1}", name = "basicProjectConfigId_1_startedBy_1_startedAt_1")})
public class SlingshotTaskRun extends BasicModel {

	private ObjectId processorId;
	private ObjectId basicProjectConfigId;
	private ObjectId projectToolConfigId;

	/** Slingshot run id. */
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

	/** Workflow the run followed (run overrides.workflow). */
	private String workflowId;

	private String runName;
	private String status;
	private String startedBy;
	private Instant startedAt;
	private Instant finishedAt;
	private Object summary;
	private String commit;
	private String branchName;
	private Instant createdAt;
	private Instant updatedAt;

	// Usage taken from the run detail, summed over the LLM nodes of a completed
	// run.
	private Long promptTokens;
	private Long completionTokens;
	private Long reasoningTokens;
	private Long totalTokens;
	private Double totalCost;
	private String model;
}
