package com.publicissapient.kpidashboard.common.model.slingshot;

import java.time.Instant;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import com.publicissapient.kpidashboard.common.model.generic.BasicModel;

import lombok.Getter;
import lombok.Setter;

/**
 * A Slingshot project (called a workspace in the Slingshot UI), stored once per
 * KnowHOW project it is configured for.
 */
@Getter
@Setter
@Document("slingshot_project")
@CompoundIndex(def = "{'basicProjectConfigId': 1, 'projectId': 1}", name = "basicProjectConfigId_1_projectId_1", unique = true)
public class SlingshotProject extends BasicModel {

	private ObjectId processorId;
	private ObjectId basicProjectConfigId;
	private ObjectId projectToolConfigId;

	/** Slingshot project id. */
	private String projectId;

	private String name;
	private String description;
	private String gitUrl;
	private String createdBy;
	private Instant createdAt;
	private Instant updatedAt;
}
