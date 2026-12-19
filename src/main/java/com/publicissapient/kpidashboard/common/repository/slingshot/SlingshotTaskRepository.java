package com.publicissapient.kpidashboard.common.repository.slingshot;

import java.util.Collection;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.publicissapient.kpidashboard.common.model.slingshot.SlingshotTask;

@Repository
public interface SlingshotTaskRepository extends MongoRepository<SlingshotTask, ObjectId> {

	List<SlingshotTask> findByBasicProjectConfigIdAndTaskIdIn(ObjectId basicProjectConfigId, Collection<String> taskIds);

	void deleteByProjectToolConfigId(ObjectId projectToolConfigId);
}
