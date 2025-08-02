package com.Tasko.Registration.Controller;

import com.Tasko.Registration.Entity.*;
import com.Tasko.Registration.Repository.*;
import com.Tasko.Registration.Service.TaskoService;
import com.Tasko.Registration.dto.MCA_filed_NotfiledDTO;
import com.Tasko.Registration.dto.filed_NotfiledDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@CrossOrigin("*")
public class MCA_Controller {
    @Autowired
    private MCA_Client_Registration_Repo mcaClientRegistrationRepo;

    @Autowired
    private MCA_Director_Repo mcaDirectorRepo;

    @Autowired
    private TaskoService taskoService;

    @Autowired
    private MCA_FiledNotFiled_Repo mcaFiledNotFiledRepo;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private Subscritpion_userdataRepository subscritpion_userdataRepository;

    @Autowired
    private ClientPassRepository clientPassRepository;

    @Autowired
    private KycclientRepository kycclientRepository;

    @Autowired
    private Client_Registation_Form_Temp_Repo tempRepo;

    @Autowired
    private DocinfoRepository docinfoRepository;

    Logger logger = LoggerFactory.getLogger(MCA_Controller.class);

    @Transactional(readOnly = true)
    public Long getNextId()
    {
        Long maxId = mcaClientRegistrationRepo.findMaxId();
        return maxId+1;
    }

    @PostMapping("/SaveMCA")
    public ResponseEntity<String> saveapi(@RequestBody MCA_Client_Registration registration)
    {
        LocalDate currentDate = LocalDate.now();

        LocalDate aprilCurrentYear = LocalDate.of(currentDate.getYear(), 4, 1);

        int currentYear = currentDate.isBefore(aprilCurrentYear) ? currentDate.getYear() - 1 : currentDate.getYear();


        Long count = clientRepository.countoftotalclientByUserid(registration.getUserid());
        count = (count != null) ? count : 0L;
        Optional<Subscription_Userdata> infodata = subscritpion_userdataRepository.findByUserid(registration.getUserid());
        if (!infodata.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User data not found");
        }
        Subscription_Userdata info = infodata.get();
        Long a = info.getAcessclient();

        Optional<Client_Registation_Form_Temp> temppan = tempRepo.findByPan(registration.getPan());
        if (temppan.isPresent()) {
            tempRepo.deleteByPan(registration.getPan());
        }

        if (count >= a) {
            return ResponseEntity.ok("Your subscription pack is not valid for creating extra clients");
        } else {
            // Check if the client already exists in the database based on PAN
            if (!clientPassRepository.findByPan(registration.getPan()).isPresent()) {
                taskoService.savedetail(registration.getPan(), registration.getEmail());
            }

            kycclientRepository.findByPan(registration.getPan()).ifPresentOrElse(client -> {
            }, () -> {
                Kyc_client_detail client3 = new Kyc_client_detail();
                client3.setPan(registration.getPan());
                kycclientRepository.save(client3);
            });

            docinfoRepository.findByPan(registration.getPan()).ifPresentOrElse(client -> {
            }, () -> {
                docinfo client5 = new docinfo();
                client5.setPan(registration.getPan());
                docinfoRepository.save(client5);
            });

            String company_category = registration.getCompanyCategory();
            String[] forms = {};
            switch (company_category)
            {
                case "Public Limited":
                    forms = new String[]{"ADT-1", "AOC-4", "MGT-7"};
                    break;

                case "Private Limited":
                    forms = new String[]{"Appointment of Auditor", "Filing financial statements of the company", "Annual Returns of the Company"};
                    break;

                case "LLP":
                    forms = new String[]{"FORM -8", "FORM-11"};
                    break;

                case "OPC":
                    forms = new String[]{"AOC-4", "MGT-7", "MSME-I", "DPT-3"};
                    break;

                case "Section 8":
                    forms = new String[]{"ADT-1", "AOC-4", "MGT-7"};
                    break;
            }

            Long maxId = mcaClientRegistrationRepo.findMaxId();
            Long id=maxId+1;

            for (String formType : forms)
            {
                for (int year = currentYear; year > currentYear - 5; year--)
                {
                    MCA_FiledNotFiled filedNotFiled = new MCA_FiledNotFiled();
                    filedNotFiled.setUserid(registration.getUserid());
                    filedNotFiled.setMcaid(id);
                    filedNotFiled.setSubid(registration.getSubid());
                    filedNotFiled.setFinancialYear(String.valueOf(year) + "-" + String.valueOf(year + 1).substring(String.valueOf(year).length() - 2));
                    filedNotFiled.setFilednotfiled("no");
                    filedNotFiled.setCategory(company_category);
                    filedNotFiled.setFormType(formType);
                    mcaFiledNotFiledRepo.save(filedNotFiled);
                }
            }

            MCA_Client_Registration savedRegistration = mcaClientRegistrationRepo.save(registration);
            return ResponseEntity.ok("MCA is registred!"+savedRegistration);
        }
    }

    @GetMapping("/Get_List_Mca/{userid}")
    public List<MCA_Client_Registration> getListMca(@PathVariable Long userid)
    {
        return mcaClientRegistrationRepo.findAllByUserid(userid);
    }

    @PostMapping("/SaveMCA_Director")
    public List<MCA_Director> saveapiDirectors(@RequestBody List<MCA_Director> mcaDirectors) {
        return mcaDirectorRepo.saveAll(mcaDirectors);
    }

    
    @PutMapping("/updateMCAfilednotfiled/{userid}/{mcaid}/{category}/{formType}/{financialYear}")
    public ResponseEntity<String> updateMCAfilednotfiled(@PathVariable Long userid, @PathVariable Long mcaid,@PathVariable String category,
                                                         @PathVariable String formType, @PathVariable String financialYear) {
        logger.info("Received a request to update filed/not filed status for user ID {}, client ID {}, and financial year {}",
                userid, mcaid, financialYear);

        try {
            List<MCA_FiledNotFiled> records = mcaFiledNotFiledRepo.findByUseridAndMcaidAndCategoryAndFormTypeAndFinancialYear(userid, mcaid,category,formType,financialYear);
            if (records.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No records found for the given parameters");
            }

            for (MCA_FiledNotFiled record : records) {
                record.setFilednotfiled("yes");
                // Set the lastUpdateDate to the current system date and time
                record.setLastUpdateDate(new Date());
                mcaFiledNotFiledRepo.save(record);
            }

            return ResponseEntity.ok("Filed/not filed status updated");

        } catch (Exception e) {
            logger.error("An error occurred while updating filed/not filed status: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while updating the status");
        }
    }



    @GetMapping("/MCA_filedNotfiledCounts/{userid}/{category}/{formType}")
    public ResponseEntity<List<MCA_filed_NotfiledDTO>> getFileCountsByUser(@PathVariable Long userid,@PathVariable String category,
                                                                           @PathVariable String formType) {
        logger.info("Received a request to get filed/not filed counts for user ID {}", userid);

        try {
            List<Object[]> results = mcaFiledNotFiledRepo.countFiledNotFiledByFinancialYear(userid,category,formType);
            List<MCA_filed_NotfiledDTO> fileCountDTOs = new ArrayList<>();

            for (Object[] result : results)
            {
                String accountYear = (String) result[0];
                Long filedCount = ((Number) result[1]).longValue();
                Long notFiledCount = ((Number) result[2]).longValue();

                MCA_filed_NotfiledDTO fileCountDTO = new MCA_filed_NotfiledDTO();
                fileCountDTO.setAccountyear(accountYear);
                fileCountDTO.setFiled(filedCount);
                fileCountDTO.setNotfiled(notFiledCount);

                fileCountDTOs.add(fileCountDTO);
            }

            return ResponseEntity.ok(fileCountDTOs);
        } catch (Exception e) {
            logger.error("An error occurred while fetching filed/not filed counts: {}", e.getMessage());
            return ResponseEntity.status(500).build();
        }
    }
}





