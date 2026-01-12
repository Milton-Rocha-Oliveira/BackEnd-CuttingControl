package com.company.cutting_control.dto;

public class CustomerResponseDTO {

    private  Long id;
    private  String name;
    private  Boolean active;

    public CustomerResponseDTO(Long id, String name, Boolean active) {
        this.id = id;
        this.name = name;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Boolean getActive() {
        return active;
    }
}
