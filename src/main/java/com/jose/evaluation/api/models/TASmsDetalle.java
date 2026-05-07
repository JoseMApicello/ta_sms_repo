package com.jose.evaluation.api.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Getter
@Setter
@Table(name = "ta_sms_detalle")
public class TASmsDetalle {

    @Id
    private Long id;

    @OneToMany
    private TASmsMaestro taSmsMaestro_id;

    @Column
    private String description;

    @Column
    private LocalDate date;

    @Column
    private LocalDateTime created_at = LocalDateTime.now();

    @Column
    private LocalDateTime updated_at = LocalDateTime.now();

    public String toString(){
        return "id:" + this.id + "date" + this.date + "campaing"+ this.taSmsMaestro_id.getName() + "description" + this.getDescription();
    }


}
