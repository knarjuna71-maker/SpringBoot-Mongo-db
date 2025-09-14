package com.he.service;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.he.entity.DefectDetails;
import com.he.repository.DefectDetailRepository;

@Service
public class DefectDetailService {
	
	@Autowired
	private DefectDetailRepository defectDetailRepository;
    private static final AtomicInteger counter = new AtomicInteger(200);

	
	//create
	public DefectDetails createDefect(DefectDetails defectDetails) {
		System.out.println("inside create defect");
		String id = UUID.randomUUID().toString().split("-")[0];
		String defectId = defectDetails.getComponent() +counter.get();
		System.out.println(" defectId ::: "+defectId);
		defectDetails.setId(defectId);
		return defectDetailRepository.save(defectDetails);
	}
	
	// put
	public DefectDetails updateDefectDetails(DefectDetails defectDetails) {
		
		System.out.println("DefectDetailService put details");
		
		String defectId = defectDetails.getId() ;
		DefectDetails exDefectDtls = defectDetailRepository.findById(defectId).get();
		
		exDefectDtls.setComponent(defectDetails.getComponent());
		exDefectDtls.setDefectTitle(defectDetails.getDefectTitle());
		exDefectDtls.setPriority(defectDetails.getPriority());
		exDefectDtls.setDescription(defectDetails.getDescription());
		
		return defectDetailRepository.save(exDefectDtls);
		 
	}
	
	// put
		public DefectDetails patchDefectDetails(HashMap<String,String> defectDetails) {
			
			System.out.println("DefectDetailService patch details");
			String defectId = defectDetails.get("defectId") ;
			
			DefectDetails exDefectDtls = defectDetailRepository.findById(defectId).get();
			
			if(StringUtils.hasText(defectDetails.get("component"))) {
				exDefectDtls.setComponent(defectDetails.get("component"));
			}
			if(StringUtils.hasText(defectDetails.get("defectTitle"))) {
				exDefectDtls.setComponent(defectDetails.get("defectTitle"));
			}
			if(StringUtils.hasText(defectDetails.get("priority"))) {
				exDefectDtls.setComponent(defectDetails.get("priority"));
			}
			if(StringUtils.hasText(defectDetails.get("description"))) {
				exDefectDtls.setComponent(defectDetails.get("description"));
			}
			return defectDetailRepository.save(exDefectDtls);
		}

		public List<DefectDetails> getDefectDetails() {
			System.out.println("DefectDetailService get :::");
			return defectDetailRepository.findAll();	
		}
		
		public DefectDetails getDefectDetailsByDefectId(String defectId) {
			System.out.println("DefectDetailService get :::");
			return defectDetailRepository.findById(defectId).get();	
		}
}



