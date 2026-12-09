package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.demo.dto.LmsCreditRequestDTO;
import com.example.demo.model.Debtor;
import com.example.demo.model.Loan;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class LmsClientService {
    private final RestClient restClient;
    private final String lmsApiUrl;

    public LmsClientService(
            RestClient.Builder restClientBuilder,
            @Value("${lms.api.url}") String lmsApiUrl) {
        this.restClient = restClientBuilder.build();
        this.lmsApiUrl = lmsApiUrl;
    }

    public void sendApprovedCredit(Loan loan, String userAo) {
        LmsCreditRequestDTO payload = new LmsCreditRequestDTO();
        Debtor debtor = loan.getDebtor();

        String productTypeName = (loan.getProductType() != null) ? loan.getProductType().name() : null;
        String collateralTypeName = (loan.getCollateralType() != null) ? loan.getCollateralType().name() : null;
        payload.setNoReferensi(loan.getApplicationNumber());
        payload.setTipeProduk(collateralTypeName);
        payload.setIdCustomer(debtor != null ? debtor.getId() : null);
        payload.setNamaDebitur(debtor != null ? debtor.getFullName() : null);
        payload.setUserAo(userAo);
        payload.setKodeTipePinjaman(productTypeName);
        payload.setNamaTipePinjaman(productTypeName);
        payload.setPlafond(loan.getRequestedAmount());

        try {
            log.info("Mengirim data kredit {} ke LMS {}",
                    payload.getNoReferensi(), lmsApiUrl);
            ResponseEntity<String> response = restClient.post()
                    .uri(lmsApiUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(payload)
                    .retrieve()
                    .toEntity(String.class);

            log.info("Respon LMS [{}]: {}",
                    response.getStatusCode(), response.getBody());
        } catch (Exception e) {
            log.error("Gagal kirim ke LMS untuk {}: {}",
                    payload.getNoReferensi(), e.getMessage());
        }

    }

}
