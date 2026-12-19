package com.publicissapient.kpidashboard.common.repository.slingshot;

import java.util.Collection;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.publicissapient.kpidashboard.common.model.slingshot.SlingshotWorkflow;

@Repository
public interface SlingshotWorkflowRepository extends MongoRepository<SlingshotWorkflow, ObjectId> {

	List<SlingshotWorkflow> findByBasicProjectConfigIdAndWorkflowIdIn(ObjectId basicProjectConfigId,
			Collection<String> workflowIds);

	List<SlingshotWorkflow> findByBasicProjectConfigId(ObjectId basicProjectConfigId);

	void deleteByProjectToolConfigId(ObjectId projectToolConfigId);
}
