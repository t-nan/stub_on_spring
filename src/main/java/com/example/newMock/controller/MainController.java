package com.example.newMock.controller;

import com.example.newMock.model.RequestDTO;
import com.example.newMock.model.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

@RestController
public class MainController {

    private Logger log = LoggerFactory.getLogger(MainController.class);

    ObjectMapper mapper = new ObjectMapper();

    @PostMapping(
            value = "/info/postBalances",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )

    public Object postBalances(@RequestBody RequestDTO requestDTO){
        try {
            Random rand = new Random();
            int delay = 1000 + rand.nextInt(1001);
            Thread.sleep(delay);

            String clientId = requestDTO.getClientId();
            char firstDigit = clientId.charAt(0);
            BigDecimal maxLimit;
            String rqUID = requestDTO.getRqUID();
            String currency;
            BigDecimal balance;

            Random random = new Random();

            if (firstDigit == '8') {
                maxLimit = new BigDecimal(2000)
                        .setScale(2, RoundingMode.HALF_UP);
                currency = "US";
                balance = new BigDecimal(random.nextDouble())
                        .multiply(new BigDecimal(2000))
                        .setScale(2, RoundingMode.HALF_UP);
            } else if (firstDigit == '9') {
                maxLimit = new BigDecimal(1000)
                        .setScale(2, RoundingMode.HALF_UP);
                currency = "EU";
                balance = new BigDecimal(random.nextDouble())
                        .multiply(new BigDecimal(1000))
                        .setScale(2, RoundingMode.HALF_UP);
            } else {
                maxLimit = new BigDecimal(10000)
                        .setScale(2, RoundingMode.HALF_UP);
                currency = "RUB";
                balance = new BigDecimal(random.nextDouble())
                        .multiply(new BigDecimal(10000))
                        .setScale(2, RoundingMode.HALF_UP);
            }

            ResponseDTO responseDTO = new ResponseDTO();

            responseDTO.setRqUID(rqUID);
            responseDTO.setClientId(clientId);
            responseDTO.setAccount(requestDTO.getAccount());
            responseDTO.setCurrency(currency);
            responseDTO.setBalance(balance);
            responseDTO.setMaxLimit(maxLimit);

            log.warn("**** RequetsDTO ****" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestDTO));
            log.warn("**** ResponseDTO ****" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));

            return responseDTO;
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

}
