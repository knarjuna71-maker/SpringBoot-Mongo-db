package com.he.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.he.entity.DefectDetails;
import com.he.service.DefectDetailService;

@RestController
@RequestMapping("/defectdetails")
@CrossOrigin(origins = "http://localhost:5173") // Allow React frontend
public class DefectDetailController {
	
	@Autowired
	private DefectDetailService defectDetailService;
	
	@PostMapping("/create")
	@ResponseStatus(HttpStatus.CREATED)
	public DefectDetails createProdut(@RequestBody DefectDetails defectDetails) {
		System.out.println("DefectDetailController.createProdut()");
		return	defectDetailService.createDefect(defectDetails);
	}
	
	@PutMapping("/updateDetails")
	public void putProduct(@RequestBody DefectDetails defectDetails) {
		defectDetailService.updateDefectDetails(defectDetails);
	}
	
	@PatchMapping("/updatePatchDetails")
	public void patchDefectDetails(@RequestBody DefectDetails defectDetails) {
		defectDetailService.patchDefectDetails(null);
	}
	
	@GetMapping("/getDefectDetails")
	public void getProductDetails() {
		defectDetailService.getDefectDetails();
	}
	
	@DeleteMapping("/deleteDefectDetails")
	public void deleteProduct(@PathVariable String defectId) {
		defectDetailService.getDefectDetailsByDefectId(defectId);
	}
	
	@GetMapping("/serviceStatus")
	public String checkStatus() {
		return "Defect Details service is running !! ";
	
	}

}
