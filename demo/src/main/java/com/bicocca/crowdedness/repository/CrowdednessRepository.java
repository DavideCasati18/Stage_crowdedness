package com.bicocca.crowdedness.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.bicocca.crowdedness.model.CrowdednessData;

public interface CrowdednessRepository extends MongoRepository<CrowdednessData, String> {
    
    List<CrowdednessData> findByLuogo(String luogo);
    
    List<CrowdednessData> findByCrowdedness(String crowdedness);
    
}
