package com.he.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.he.entity.DefectDetails;

@Repository
public interface DefectDetailRepository extends MongoRepository<DefectDetails,String> {
	

}
