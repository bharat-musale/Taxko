package com.Tasko.Registration.dto;


import com.Tasko.Registration.Entity.Client_Payment_Details;
import com.Tasko.Registration.Entity.Client_Registation_Form;

import java.util.List;

public class PendingOrDiscountClientListDTO
{
    private List<Client_Registation_Form> client;

    private List<Client_Payment_Details> pendingAmount;

    private Long discountAmount =0L;

    public PendingOrDiscountClientListDTO() {

    }


    public List<Client_Registation_Form> getClient() {
        return client;
    }

    public void setClient(List<Client_Registation_Form> client) {
        this.client = client;
    }

    public List<Client_Payment_Details> getPendingAmount() {
        return pendingAmount;
    }

    public void setPendingAmount(List<Client_Payment_Details> pendingAmount) {
        this.pendingAmount = pendingAmount;
    }

    public Long getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Long discountAmount) {
        this.discountAmount = discountAmount;
    }

    public PendingOrDiscountClientListDTO(List<Client_Registation_Form> client, List<Client_Payment_Details> pendingAmount, Long discountAmount) {
        this.client = client;
        this.pendingAmount = pendingAmount;
        this.discountAmount = discountAmount;
    }
}
