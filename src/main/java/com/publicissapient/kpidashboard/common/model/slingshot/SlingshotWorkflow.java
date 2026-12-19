package com.publicissapient.kpidashboard.common.model.slingshot;

import java.time.Instant;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import com.publicissapient.kpidashboard.common.model.generic.BasicModel;

import lombok.Getter;
import lombok.Setter;

/**
 * A Slingshot workflow, reduced to what the KPIs need: its name, version and
 * node types.
 */
@Getter
@Setter
@Document("slingshot_workflow")
@CompoundIndex(def = "{'basicProjectConfigId': 1, 'workflowId': 1}", name = "basicProjectConfigId_1_workflowId_1", unique = true)
public class SlingshotWorkflow extends BasicModel {

	private ObjectId processorId;
	private ObjectId basicProjectConfigId;
	private ObjectId projectToolConfigId;

	/** Slingshot workflow id. */
	private String workflowId;

	private String name;
	private String description;
	private Integer version;

	/**
	 * Distinct node types of the workflow, for example control-start, llm,
	 * control-end.
	 */
	private List<String> nodeTypes;

	private String createdBy;
	private Instant createdAt;
	private Instant updatedAt;
}
