package com.Tasko.Registration.Controller;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Tasko.Registration.Entity.Ca_change_request;
import com.Tasko.Registration.Repository.Ca_change_requestRepository;
import com.Tasko.Registration.Repository.ClientRepository;
import com.Tasko.Registration.Repository.Client_Registation_Form_Temp_Repo;
import com.Tasko.Registration.Repository.FileRepository;
import com.Tasko.Registration.Repository.Filed_NotFiledRepo;
import com.Tasko.Registration.Repository.Filed_NotFiled_GST_repo;
import com.Tasko.Registration.Repository.GST_FileUploadRepo;
import com.Tasko.Registration.Repository.User_CLient_tally_backupfileRepository;

@RestController
@CrossOrigin(origins = "*")
public class Ca_change_controller {

	
	@Autowired
	private Ca_change_requestRepository ca_change_requestRepository;

	@Autowired
    private ClientRepository clientRepository;
	
	@Autowired
	private Client_Registation_Form_Temp_Repo client_Registation_Form_Temp_Repo;
	
	@Autowired
	private FileRepository fileRepository;
	
	@Autowired
    private Filed_NotFiledRepo filed_notFiledRepo;
	
	@Autowired
    private GST_FileUploadRepo gst_FileUploadRepo;


    @Autowired
    private Filed_NotFiled_GST_repo filed_GST_repo;
    
    @Autowired
    private User_CLient_tally_backupfileRepository user_CLient_tally_backupfileRepository;
	
	 @PostMapping("/save/client/request/data")
	    public ResponseEntity<Ca_change_request> saveChangeRequest(@RequestBody Ca_change_request changeRequest) {
	        try {
	            Ca_change_request savedRequest = ca_change_requestRepository.save(changeRequest);
	            return new ResponseEntity<>(savedRequest, HttpStatus.CREATED);
	        } catch (Exception e) {
	            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
	        }
	    }
	    
	    @GetMapping("/get/ca/client/request/{userid}")
	    public ResponseEntity<?> getChangeRequestById(@PathVariable Long userid) {
	        List<Ca_change_request> changeRequestOptional = ca_change_requestRepository.findByUserid(userid);
	        if (changeRequestOptional.isEmpty()) {
	            return new ResponseEntity<>("Change request not found with id: " + userid, HttpStatus.NOT_FOUND);
	        }
	        return new ResponseEntity<>(changeRequestOptional, HttpStatus.OK);
	    }
	    
	    @GetMapping("/get/client/request/{clientid}")
	    public ResponseEntity<?> getChangeRequestByclient(@PathVariable Long clientid) {
	        List<Ca_change_request> changeRequestOptional = ca_change_requestRepository.findByClientId(clientid);
	        if (changeRequestOptional.isEmpty()) {
	            return new ResponseEntity<>(Collections.emptyList(), HttpStatus.OK);
	        }
	        return new ResponseEntity<>(changeRequestOptional, HttpStatus.OK);
	    }
	    
	    @DeleteMapping("/delete/client/request/{id}")
	    public ResponseEntity<?> deleteChangeRequestByClient(@PathVariable Long id) {
	        Optional<Ca_change_request> changeRequests = ca_change_requestRepository.findById(id);
	        if (changeRequests.isEmpty()) {
	            return new ResponseEntity<>("No change requests found with client ID: " + id, HttpStatus.NOT_FOUND);
	        }
	        
	        // Assuming you want to delete all change requests associated with the client ID
	        ca_change_requestRepository.deleteById(id);
	        
	        return new ResponseEntity<>("Change requests with client ID: " + id + " deleted successfully", HttpStatus.OK);
	    }
	    	   
	    @PutMapping("/change/client/updateUserId/{clientId}/{userid}")
	    public ResponseEntity<String> updateUserIdByClientId(@PathVariable Long clientId,@PathVariable Long userid) {
	    	
	        try {
	        	ca_change_requestRepository.updateStatusByClientId(clientId);
	            clientRepository.updateUserIdByClientId(userid, clientId);
	            fileRepository.updateUserIdByClientId(userid, clientId);
	            filed_notFiledRepo.updateUserIdByClientId(userid, clientId);
	            gst_FileUploadRepo.updateUserIdByClientId(userid, clientId);
	            filed_GST_repo.updateUserIdByClientId(userid, clientId);
	            user_CLient_tally_backupfileRepository.updateUserIdByClientId(userid, clientId);
	            return ResponseEntity.ok("Record updated successfully");
	        } catch (Exception e) {
	            // Log the exception or handle it as needed
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to update record: " + e.getMessage());
	        }
	    }

	@Scheduled(cron = "0 0 0 * * *")
	    @GetMapping("/get/ca/client/request")
	    public void getChangeRequestByAllId() {
	        List<Ca_change_request> changeRequestList = ca_change_requestRepository.findAll();

	        if (changeRequestList.isEmpty()) {
	            System.out.println("Change request not found");
	            return;
	        }

	        // Iterate through the list using a for loop
	        for (Ca_change_request changeRequest : changeRequestList) {
	            // Process each change request as needed
	            System.out.println("Change Request ID: " + changeRequest.getClientId());
	         // Get the request date
	         // Get the request date
	            Date requestDate = changeRequest.getRequestdate();
	            LocalDateTime localDateTime = LocalDateTime.ofInstant(requestDate.toInstant(), ZoneId.systemDefault());
	            LocalDateTime newDate = localDateTime.plusHours(48);

	            // Convert LocalDateTime back to Date
	            Date newDateAsDate = Date.from(newDate.atZone(ZoneId.systemDefault()).toInstant());

	            // Compare the current date with newDate
	            if (new Date().after(newDateAsDate)) {
	                ca_change_requestRepository.deleteById(changeRequest.getId());
	            }
	            
	            // Add more processing logic here if needed
	        }
	    }

	    
	    
}
