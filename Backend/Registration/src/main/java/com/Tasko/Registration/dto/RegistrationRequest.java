package com.Tasko.Registration.dto;

import com.Tasko.Registration.Entity.MCA_Client_Registration;
import com.Tasko.Registration.Entity.MCA_Director;

import java.util.List;

public class RegistrationRequest {
    private MCA_Client_Registration registration;
    private List<MCA_Director> directors;

    public MCA_Client_Registration getRegistration() {
        return registration;
    }

    public void setRegistration(MCA_Client_Registration registration) {
        this.registration = registration;
    }

    public List<MCA_Director> getDirectors() {
        return directors;
    }

    public void setDirectors(List<MCA_Director> directors) {
        this.directors = directors;
    }
}