package com.publicissapient.kpidashboard.common.model.slingshot;

import java.time.Instant;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Document("slingshot_project")
public class SlingshotProject {

	@Id
	private ObjectId id;

	@Indexed(unique = true)
	private String projectId;

	private String name;
	private String description;
	private String gitUrl;

	@DocumentReference(lazy = true)
	private List<SlingshotTask> slingshotTaskList;

	private String createdBy;
	private Instant createdAt;
	private Instant updatedAt;
}
