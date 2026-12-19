package com.publicissapient.kpidashboard.common.repository.slingshot;

import java.util.Collection;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.publicissapient.kpidashboard.common.model.slingshot.SlingshotTaskRun;

@Repository
public interface SlingshotTaskRunRepository extends MongoRepository<SlingshotTaskRun, ObjectId> {

	List<SlingshotTaskRun> findByBasicProjectConfigIdAndRunIdIn(ObjectId basicProjectConfigId, Collection<String> runIds);

	void deleteByProjectToolConfigId(ObjectId projectToolConfigId);
}
