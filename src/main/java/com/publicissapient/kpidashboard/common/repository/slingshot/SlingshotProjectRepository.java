package com.publicissapient.kpidashboard.common.repository.slingshot;

import java.util.Collection;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.publicissapient.kpidashboard.common.model.slingshot.SlingshotProject;

@Repository
public interface SlingshotProjectRepository extends MongoRepository<SlingshotProject, ObjectId> {

	List<SlingshotProject> findByBasicProjectConfigIdAndProjectIdIn(ObjectId basicProjectConfigId,
			Collection<String> projectIds);

	void deleteByProjectToolConfigId(ObjectId projectToolConfigId);
}
