package com.Tasko.Registration.Controller;

import com.Tasko.Registration.Entity.CA_SubUsers;
import com.Tasko.Registration.Entity.User_RegistrationsForm;
import com.Tasko.Registration.Entity.WorkingTimeRequest;
import com.Tasko.Registration.Repository.CA_SubUsersRepo;
import com.Tasko.Registration.Repository.TaskoRepository;
import com.Tasko.Registration.Repository.WorkingTimeRequestRepo;
import com.Tasko.Registration.Service.TaskoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;


@RestController
@CrossOrigin(origins = "*")
public class WorkingTimeRequestController {
    @Autowired
    private TaskoService taskoService;

    @Autowired
    private CA_SubUsersRepo caSubUsersRepo;

    @Autowired
    private WorkingTimeRequestRepo workingTimeRequestRepo;

    @Autowired
    private TaskoRepository taskoRepository;




    @PostMapping("/Attendence")
    public WorkingTimeRequest saveWorkingTimeRequest(@RequestBody WorkingTimeRequest workingTimeRequest)
    {
        WorkingTimeRequest time = new WorkingTimeRequest();

        time.setName(workingTimeRequest.getName());
        time.setStartTime(workingTimeRequest.getStartTime());
        time.setEndTime(workingTimeRequest.getEndTime());
        time.setUserid(workingTimeRequest.getUserid());
        time.setSubid(workingTimeRequest.getSubid());
        time.setCategory(workingTimeRequest.getCategory());

//        LocalDateTime startDate = LocalDateTime.parse(workingTimeRequest.getDaydate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        time.setDaydate(workingTimeRequest.getDaydate());

        return workingTimeRequestRepo.save(time);
    }




//    @GetMapping("/calculate-working-time-onlyCA/{daydate}/{category}/{userid}")
//    public ResponseEntity<Object> calculateWorkingTimeCA(@PathVariable String daydate, @PathVariable String category, @PathVariable Long userid)
//    {
//        try {
//            List<WorkingTimeRequest> getDataOfCASubuser = workingTimeRequestRepo.findAllByDaydateAndCategoryAndUserid(daydate, category, userid);
//
//            if (!getDataOfCASubuser.isEmpty()) {
//                Map<String, Duration> userWorkingTimes = new HashMap<>();
//
//                for (WorkingTimeRequest time : getDataOfCASubuser) {
//                    LocalTime startTime = LocalTime.parse(time.getStartTime());
//                    LocalTime endTime = LocalTime.parse(time.getEndTime());
//
//                    Duration workingTime = calculateWorkingTime(startTime, endTime);
//                    userWorkingTimes.merge(String.valueOf(userid), workingTime, Duration::plus);
//                }
//
//                List<WorkingTimeRequestDTO> resultList = new ArrayList<>();
//
//                for (Map.Entry<String, Duration> entry : userWorkingTimes.entrySet()) {
//                    String userId = entry.getKey();
//                    Duration totalWorkingTime = entry.getValue();
//
//                    long hours = totalWorkingTime.toHours();
//                    long minutes = totalWorkingTime.minusHours(hours).toMinutes();
//
//                    String name = null;
//                    String maxEndTime = null;
//                    String minStartTime = null;
//
//                    try {
//                        name = workingTimeRequestRepo.findNameByDaydateAndCategoryAndUserid(daydate, category, userId);
//                        maxEndTime = workingTimeRequestRepo.findMaxEndTimeByDaydateAndCategoryAndUserid(daydate, category, userId);
//                        minStartTime = workingTimeRequestRepo.findMinStartTimeByDaydateAndCategoryAndUserid(daydate, category, userId);
//                    } catch (Exception e) {
//                        // Log the exception for debugging purposes
//                        e.printStackTrace();
//                    }
//
//                    WorkingTimeRequestDTO dto = new WorkingTimeRequestDTO();
//                    dto.setName(name);
//                    dto.setEndTime(maxEndTime);
//                    dto.setStartTime(minStartTime);
//                    dto.setDate(daydate);
//                    dto.setTotalHours(hours + ":" + minutes + " Hrs");
//
//                    resultList.add(dto);
//                }
//
//                return ResponseEntity.ok(resultList);
//            } else {
//                throw new RuntimeException("No working time entries found for the specified date, category, and user!");
//            }
//        } catch (Exception e) {
//            // Log the exception for debugging purposes
//            e.printStackTrace();
//            throw new RuntimeException("An error occurred while calculating working time: " + e.getMessage());
//        }
//    }
//
//    //-------------------------------Master Admin API-------------------------------------------------------
//    @GetMapping("/calculate-working-time-CAList/{daydate}/{category}")
//    public ResponseEntity<Object> calculateWorkingTimeCAList(@PathVariable String daydate, @PathVariable String category) {
//        List<WorkingTimeRequest> workingTimeRequests = workingTimeRequestRepo.findAllByDaydateAndCategory(daydate, category);
//
//        if (!workingTimeRequests.isEmpty()) {
//            Map<String, Duration> userWorkingTimes = new HashMap<>();
//
//            for (WorkingTimeRequest time : workingTimeRequests) {
//                String userId = String.valueOf(time.getUserid());
//                LocalTime startTime = LocalTime.parse(time.getStartTime());
//                LocalTime endTime = LocalTime.parse(time.getEndTime());
//
//                Duration workingTime = calculateWorkingTime(startTime, endTime);
//                userWorkingTimes.merge(userId, workingTime, Duration::plus);
//            }
//
//            List<WorkingTimeRequestDTO> resultList = new ArrayList<>();
//
//            for (Map.Entry<String, Duration> entry : userWorkingTimes.entrySet()) {
//                String userId = entry.getKey();
//                Duration totalWorkingTime = entry.getValue();
//
//                long hours = totalWorkingTime.toHours();
//                long minutes = totalWorkingTime.minusHours(hours).toMinutes();
//
//                String name = workingTimeRequestRepo.findNameByDaydateAndCategoryAndUserid(daydate, category, userId);
//                String maxEndTimes = workingTimeRequestRepo.findMaxEndTimeByDaydateAndCategoryAndUserid(daydate, category, userId);
//                String minStartTimes = workingTimeRequestRepo.findMinStartTimeByDaydateAndCategoryAndUserid(daydate, category, userId);
//
//                // Assuming maxEndTimes and minStartTimes are lists of end times and start times respectively
//
//                WorkingTimeRequestDTO dto = new WorkingTimeRequestDTO();
//                dto.setName(name);
//                dto.setEndTime(maxEndTimes);
//                dto.setStartTime(minStartTimes);
//                dto.setDate(daydate);
//                dto.setTotalHours(hours + ":" + minutes + " Hrs");
//
//                resultList.add(dto);
//            }
//
//            return ResponseEntity.ok(resultList);
//        }
//        throw new RuntimeException("No working time entries found for the specified date and category!");
//    }
//
//    //-------------------------------------------------CA -------------------------------------------------
//    @GetMapping("/calculate-working-time-SubList/{daydate}/{category}/{userid}")
//    public ResponseEntity<Object> calculateWorkingTimeSubUserList(@PathVariable String daydate, @PathVariable String category,
//                                                                  @PathVariable Long userid) {
//        List<WorkingTimeRequest> getDataOfSubuser = workingTimeRequestRepo.findAllByDaydateAndCategoryAndUserid(daydate, category, userid);
//
//        if (!getDataOfSubuser.isEmpty()) {
//            Map<String, Duration> userWorkingTimes = new HashMap<>();
//
//            for (WorkingTimeRequest time : getDataOfSubuser) {
//                String userId = String.valueOf(time.getUserid());
//                String subid = String.valueOf(time.getSubid());
//                LocalTime startTime = LocalTime.parse(time.getStartTime());
//                LocalTime endTime = LocalTime.parse(time.getEndTime());
//
//                Duration workingTime = calculateWorkingTime(startTime, endTime);
//                userWorkingTimes.merge(userId + "_" + subid, workingTime, Duration::plus);
//            }
//
//            List<WorkingTimeRequestDTO> resultList = new ArrayList<>();
//
//            for (Map.Entry<String, Duration> entry : userWorkingTimes.entrySet()) {
//                String[] ids = entry.getKey().split("_");
//                String userId = ids[0];
//                String subid = ids[1];
//
//                Duration totalWorkingTime = entry.getValue();
//
//                long hours = totalWorkingTime.toHours();
//                long minutes = totalWorkingTime.minusHours(hours).toMinutes();
//
//                String name = workingTimeRequestRepo.findNameByDaydateAndCategoryAndUseridAndSubid(daydate, category, userId, subid);
//                String maxEndTimes = workingTimeRequestRepo.findMaxEndTimeByDaydateAndCategoryAndUseridAndSubid(daydate, category, userId, subid);
//                String minStartTimes = workingTimeRequestRepo.findMinStartTimeByDaydateAndCategoryAndUseridAndSubid(daydate, category, userId, subid);
//
//                // Assuming maxEndTimes and minStartTimes are lists of end times and start times respectively
//
//                WorkingTimeRequestDTO dto = new WorkingTimeRequestDTO();
//                dto.setName(name);
//                dto.setEndTime(maxEndTimes);
//                dto.setStartTime(minStartTimes);
//                dto.setDate(daydate);
//                dto.setTotalHours(hours + ":" + minutes + " Hrs");
//
//                resultList.add(dto);
//            }
//
//            return ResponseEntity.ok(resultList);
//        }
//        throw new RuntimeException("No working time entries found for the specified date, category, and user!");
//    }
//
//    private Duration calculateWorkingTime(LocalTime startTime, LocalTime endTime) {
//        // Calculate the duration between start and end times
//        return Duration.between(startTime, endTime);
//    }
//
//
//    @GetMapping("/working-time-CAList-DateBetween")
//    public ResponseEntity<?> getWorkingTimeInRangeCA(
//            @RequestParam("startDate") String startDate,
//            @RequestParam("endDate") String endDate, @RequestParam("category") String category) {
//
//
//        try {
//            List<WorkingTimeRequest> workingTimeRequests = workingTimeRequestRepo.findAllByDaydateBetweenAndCategory(startDate, endDate, category);
//
//                return ResponseEntity.ok(workingTimeRequests);
//         // Return 404 if no data found
//
//        } catch (Exception e){
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // Return 500 for any unexpected errors
//        }
//
//
//    }
//
//    @GetMapping("/working-time-SubUserList-DateBetween")
//    public ResponseEntity<List<WorkingTimeRequest>> getWorkingTimeInRangeSub
//            (
//            @RequestParam("startDate") String startDate,
//            @RequestParam("endDate") String endDate,
//            @RequestParam("category") String category,
//            @RequestParam("userid") Long userid)
//    {
//        try {
//            List<WorkingTimeRequest> getDataOfSubuser = workingTimeRequestRepo.findAllByDaydateBetweenAndCategoryAndUserid(startDate, endDate, category, userid);
//
//                return ResponseEntity.ok(getDataOfSubuser);
//
//        }
//        catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // Return 500 for any unexpected errors
//        }
//    }

    //--------------------------------Ca-SubUsers-----------------------------------------------------------
    @PutMapping("/SubUserCheckInOROut/{pan}")
    public CA_SubUsers checkInOROut(@PathVariable String pan,@RequestBody CA_SubUsers client)
    {
        CA_SubUsers c = caSubUsersRepo.findByPan1(pan);

        if (Objects.nonNull(client.getCheckIn()) && !client.getCheckIn().trim().isEmpty()) {
            c.setCheckIn(client.getCheckIn());
        }
        else {
            c.setCheckIn(null);
        }

        if (Objects.nonNull(client.getCheckOut()) && !client.getCheckOut().trim().isEmpty()) {
            c.setCheckOut(client.getCheckOut());
        }
        else {
            c.setCheckOut(null);
        }

        if (Objects.nonNull(client.getWorkingDate()) && !client.getWorkingDate().trim().isEmpty()) {
            c.setWorkingDate(client.getWorkingDate());
        }
        else {
            c.setWorkingDate(null);
        }

        return caSubUsersRepo.save(c);

    }


    @GetMapping("/GetCheckInListSubUsers/{userid}/{workingDate}")
    public ResponseEntity<List<CA_SubUsers>> GetCheckInListSubUsers(@PathVariable Long userid, @PathVariable String workingDate)
    {
        List<CA_SubUsers> getDataOfSubuser = caSubUsersRepo.findAllByUseridAndWorkingDate(userid, workingDate);

        List<CA_SubUsers> result = new ArrayList<>();

        for (CA_SubUsers time : getDataOfSubuser)
        {
            if (!time.getCheckIn().isEmpty())
            {
                result.add(time);
            }
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/GetCheckInListSubUsersWithoutUserid/{workingDate}")
    public ResponseEntity<List<CA_SubUsers>> GetCheckInListSubUsersWithoutUserid(@PathVariable String workingDate) {
        List<CA_SubUsers> getDataOfSubuser = caSubUsersRepo.findAllByWorkingDate(workingDate);

        List<CA_SubUsers> result = new ArrayList<>();

        for (CA_SubUsers time : getDataOfSubuser) {
            String checkIn = time.getCheckIn();
            if (checkIn != null && !checkIn.isEmpty()) {
                result.add(time);
            }
        }

        return ResponseEntity.ok(result);
    }






    @GetMapping("/GetCheckOutListSubUsers/{userid}/{workingDate}")
    public ResponseEntity<List<CA_SubUsers>> GetCheckOutListSubUsers(@PathVariable Long userid, @PathVariable String workingDate)
    {
        List<CA_SubUsers> getDataOfSubuser = caSubUsersRepo.findAllByUseridAndWorkingDate(userid, workingDate);

        List<CA_SubUsers> result = new ArrayList<>();

        for (CA_SubUsers time : getDataOfSubuser)
        {
            if (!time.getCheckOut().isEmpty())
            {
                result.add(time);
            }
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/GetCheckOutListSubUsersWithoutUserid/{workingDate}")
    public ResponseEntity<List<CA_SubUsers>> GetCheckOutListSubUsersWithoutUserId(@PathVariable String workingDate)
    {
        List<CA_SubUsers> getDataOfSubuser = caSubUsersRepo.findAllByWorkingDate(workingDate);

        List<CA_SubUsers> result = new ArrayList<>();

        for (CA_SubUsers time : getDataOfSubuser)
        {
            String checkOut = time.getCheckOut();
            if (checkOut != null && !checkOut.isEmpty()) {
                result.add(time);
            }
        }

//        for (CA_SubUsers time : getDataOfSubuser) {
//            if (!time.getCheckOut().isEmpty()) {
//                result.add(time);
//            }
//        }

        return ResponseEntity.ok(result);
    }


    @GetMapping("/GetAbsentListSubUsers/{userid}/{workingDate}")
    public ResponseEntity<List<CA_SubUsers>> GetAbsentListSubUsers(@PathVariable Long userid, @PathVariable String workingDate)
    {
        List<CA_SubUsers> getDataOfSubuser = caSubUsersRepo.findByUserid(userid);

        List<CA_SubUsers> result = new ArrayList<>();


        for (CA_SubUsers time : getDataOfSubuser)
        {
            if (time.getWorkingDate() == null || !time.getWorkingDate().equals(workingDate))
            {
                result.add(time);
            }
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/GetAbsentListSubUsersWithoutUserid/{workingDate}")
    public ResponseEntity<List<CA_SubUsers>> GetAbsentListSubUsersWithoutUserid(@PathVariable String workingDate)
    {
        List<CA_SubUsers> getDataOfSubuser = caSubUsersRepo.findAll();

        List<CA_SubUsers> result = new ArrayList<>();

        for (CA_SubUsers time : getDataOfSubuser) {
            if (time.getWorkingDate() == null || !time.getWorkingDate().equals(workingDate)) {
                result.add(time);
            }
        }

        return ResponseEntity.ok(result);
    }



    @GetMapping("/working-time-SubUser-CheckInList-DateBetween")
    public ResponseEntity<List<WorkingTimeRequest>> getWorkingTimeInRangeSub(
            @RequestParam("startDate") String startDate,
            @RequestParam("endDate") String endDate,
            @RequestParam("category") String category,
            @RequestParam(value = "userid",required = false) Long userid) {

        List<WorkingTimeRequest> getDataOfSubuser = workingTimeRequestRepo.findAllByDaydateBetweenAndCategoryAndUserid(startDate, endDate, category, userid);

        List<WorkingTimeRequest> getDataCA = workingTimeRequestRepo.findAllByDaydateBetweenAndCategory(startDate, endDate, category);

        // Filter getDataCA based on endTime
        List<WorkingTimeRequest> filteredDataCA = getDataCA.stream()
                .filter(t -> !t.getStartTime().isEmpty())
                .collect(Collectors.toList());

        // Filter getDataOfSubuser based on endTime
        List<WorkingTimeRequest> filteredDataSubuser = getDataOfSubuser.stream()
                .filter(t -> !t.getStartTime().isEmpty())
                .collect(Collectors.toList());

        // Return the filtered data
        if (!filteredDataSubuser.isEmpty()) {
            return ResponseEntity.ok(filteredDataSubuser);
        } else if (!filteredDataCA.isEmpty()) {
            return ResponseEntity.ok(filteredDataCA);
        } else {
            return ResponseEntity.ok(Collections.emptyList());
        }
    }

    @GetMapping("/working-time-SubUser-CheckOutList-DateBetween")
    public ResponseEntity<List<WorkingTimeRequest>> getCheckOutListSub(
            @RequestParam("startDate") String startDate,
            @RequestParam("endDate") String endDate,
            @RequestParam("category") String category,
            @RequestParam(value = "userid",required = false) Long userid)
    {

        List<WorkingTimeRequest> getDataOfSubuser = workingTimeRequestRepo.findAllByDaydateBetweenAndCategoryAndUserid(startDate, endDate, category, userid);

        List<WorkingTimeRequest> getDataCA = workingTimeRequestRepo.findAllByDaydateBetweenAndCategory(startDate, endDate, category);

        // Filter getDataCA based on endTime
        List<WorkingTimeRequest> filteredDataCA = getDataCA.stream()
                .filter(t -> !t.getEndTime().isEmpty())
                .collect(Collectors.toList());

        // Filter getDataOfSubuser based on endTime
        List<WorkingTimeRequest> filteredDataSubuser = getDataOfSubuser.stream()
                .filter(t -> !t.getEndTime().isEmpty())
                .collect(Collectors.toList());

        // Return the filtered data
        if (!filteredDataSubuser.isEmpty()) {
            return ResponseEntity.ok(filteredDataSubuser);
        } else if (!filteredDataCA.isEmpty()) {
            return ResponseEntity.ok(filteredDataCA);
        } else {
            return ResponseEntity.ok(Collections.emptyList());
        }
    }


    @GetMapping("working-time-getTotalListSub-DateBetween")
    public ResponseEntity<List<Map<String, Object>>> getTotalListSub(
            @RequestParam("startDate") String startDate,
            @RequestParam("endDate") String endDate,
            @RequestParam("category") String category,
            @RequestParam("userid") Long userid) {

        List<WorkingTimeRequest> getDataOfSubuser = workingTimeRequestRepo.findAllByDaydateBetweenAndCategoryAndUserid(startDate, endDate, category, userid);

        Map<String, Integer> checkInCounts = new HashMap<>();
        Map<String, Integer> checkOutCounts = new HashMap<>();
        Map<String, List<WorkingTimeRequest>> absentRecords = new HashMap<>();

        // Count the total check-ins and check-outs for each date
        for (WorkingTimeRequest request : getDataOfSubuser) {
            if (!request.getStartTime().isEmpty()) {
                checkInCounts.merge(request.getDaydate(), 1, Integer::sum);
            }
            if (!request.getEndTime().isEmpty()) {
                checkOutCounts.merge(request.getDaydate(), 1, Integer::sum);
            }
            if (!request.getStartTime().isEmpty()) {
                absentRecords
                        .computeIfAbsent(request.getDaydate(), k -> new ArrayList<>())
                        .add(request);
            }
        }

        List<Map<String, Object>> responseList = new ArrayList<>();

        // Prepare response
        for (Map.Entry<String, Integer> entry : checkInCounts.entrySet()) {
            Map<String, Object> response = new HashMap<>();
            String date = entry.getKey();
            response.put("Date", date);
            response.put("TotalCheckIn", entry.getValue());
            response.put("TotalCheckOut", checkOutCounts.getOrDefault(date, 0));
            response.put("AbsentRecords", absentRecords.getOrDefault(date, Collections.emptyList()));
            responseList.add(response);
        }

        return ResponseEntity.ok(responseList);
    }


    @GetMapping("/working-time-getTotalListCA-DateBetween")
    public ResponseEntity<List<Map<String, Object>>> getTotalListCA(
            @RequestParam("startDate") String startDateStr,
            @RequestParam("endDate") String endDateStr,
            @RequestParam("category") String category) {

        // Validate input parameters
        if (startDateStr == null || endDateStr == null || category == null ||
                startDateStr.isEmpty() || endDateStr.isEmpty() || category.isEmpty()) {
            return ResponseEntity.badRequest().body(Collections.emptyList());
        }

        String startDate = String.valueOf(LocalDate.parse(startDateStr));
        LocalDate endDate = LocalDate.parse(endDateStr);

        List<WorkingTimeRequest> workingTimeRequests = workingTimeRequestRepo.findAllByDaydateBetweenAndCategory(startDate, String.valueOf(endDate), category);

        Map<String, Integer> checkInCounts = new HashMap<>();
        Map<String, Integer> checkOutCounts = new HashMap<>();
        Map<String, List<WorkingTimeRequest>> absentRecords = new HashMap<>();

        // Count the total check-ins and check-outs for each date
        for (WorkingTimeRequest request : workingTimeRequests) {
            if (!request.getStartTime().isEmpty()) {
                checkInCounts.merge(request.getDaydate(), 1, Integer::sum);
            }
            if (!request.getEndTime().isEmpty()) {
                checkOutCounts.merge(request.getDaydate(), 1, Integer::sum);
            }
            if (!request.getStartTime().isEmpty()) {
                absentRecords
                        .computeIfAbsent(request.getDaydate(), k -> new ArrayList<>())
                        .add(request);
            }
        }

        List<Map<String, Object>> responseList = new ArrayList<>();

        // Prepare response
        for (Map.Entry<String, Integer> entry : checkInCounts.entrySet()) {
            Map<String, Object> response = new HashMap<>();
            String date = entry.getKey();
            response.put("Date", date);
            response.put("TotalCheckIn", entry.getValue());
            response.put("TotalCheckOut", checkOutCounts.getOrDefault(date, 0));
            response.put("AbsentRecords", absentRecords.getOrDefault(date, Collections.emptyList()));
            responseList.add(response);
        }

        return ResponseEntity.ok(responseList);
    }

    //-----------------------------------------Users-----------------------------------------------------------

    @PutMapping("/CACheckInOROut/{pan}")
    public User_RegistrationsForm checkInOROutCA(@PathVariable String pan, @RequestBody User_RegistrationsForm client)
    {
        User_RegistrationsForm c = taskoRepository.findByPan1(pan);

        if (Objects.nonNull(client.getCheckIn()) && !client.getCheckIn().trim().isEmpty()) {
            c.setCheckIn(client.getCheckIn());
        }
        else {
            c.setCheckIn(null);
        }

        if (Objects.nonNull(client.getCheckOut()) && !client.getCheckOut().trim().isEmpty()) {
            c.setCheckOut(client.getCheckOut());
        }
        else {
            c.setCheckOut(null);
        }

        if (Objects.nonNull(client.getWorkingDate()) && !client.getWorkingDate().trim().isEmpty()) {
            c.setWorkingDate(client.getWorkingDate());
        }
        else {
            c.setWorkingDate(null);
        }

        return taskoRepository.save(c);

    }

    @GetMapping("/GetCheckInListCA/{workingDate}")
    public ResponseEntity<List<User_RegistrationsForm>> GetCheckInListCA( @PathVariable String workingDate)
    {
        List<User_RegistrationsForm> getDataOfSubuser = taskoRepository.findAllByWorkingDate(workingDate);

        List<User_RegistrationsForm> result = new ArrayList<>();

        for (User_RegistrationsForm time : getDataOfSubuser)
        {
            if (!time.getCheckIn().isEmpty())
            {
                result.add(time);
            }
        }

        return ResponseEntity.ok(result);
    }




    @GetMapping("/GetCheckOutListCA/{workingDate}")
    public ResponseEntity<List<User_RegistrationsForm>> getCheckOutListCA(@PathVariable String workingDate) {
        List<User_RegistrationsForm> getDataOfSubuser = taskoRepository.findAllByWorkingDate(workingDate);

        List<User_RegistrationsForm> result = new ArrayList<>();

        for (User_RegistrationsForm user : getDataOfSubuser) {
            String checkOut = user.getCheckOut();
            if (checkOut != null && !checkOut.isEmpty()) {
                result.add(user);
            }
        }

        return ResponseEntity.ok(result);
    }



    @GetMapping("/GetAbsentListCA/{wdt}")
    public ResponseEntity<List<User_RegistrationsForm>> GetAbsentListCA(@PathVariable String wdt) {
        List<User_RegistrationsForm> getDataOfSubuser = taskoRepository.findAllByWorkingDateIsNullOrWorkingDateNot(wdt);
        return ResponseEntity.ok(getDataOfSubuser);

    }

}








