package com.publicissapient.kpidashboard.common.model.slingshot;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.time.LocalDateTime;
import java.util.List;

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
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}