package com.jose.evaluation.api.service;

import com.jose.evaluation.api.DTO.Responses;
import com.jose.evaluation.api.models.TASmsDetalle;
import com.jose.evaluation.api.repository.TASDetalle;
import com.jose.evaluation.api.repository.TASMaestroRepo;
import org.apache.catalina.core.ApplicationHttpResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;

import static org.apache.coyote.http11.Constants.a;

@Service
public class commerceService {

    @Autowired
    TASMaestroRepo tasmRepo;

    @Autowired
    TASDetalle tasDetalleRepo;

    @Async
    public Responses generateReport(LocalDate date) throws IOException {
        try {
            FileWriter writer = new FileWriter("report.text", true);


            TASDetalle content= tasDetalleRepo.findAllByDate(date);
            writer.write();


            String diffr = Float.toString(sumres);
            writer.write(diffr);

            writer.close();
        } catch(IOException ex){
            ex.printStackTrace();
        }
    }

}
