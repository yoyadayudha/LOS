package com.example.demo.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class LmsCreditRequestDTO {
    @JsonProperty("no_referensi")
    private String noReferensi;

    @JsonProperty("tipe_produk")
    private String tipeProduk;

    @JsonProperty("id_customer")
    private Integer idCustomer;

    @JsonProperty("nama_debitur")
    private String namaDebitur;

    @JsonProperty("user_ao")
    private String userAo;

    @JsonProperty("kode_tipe_pinjaman")
    private String kodeTipePinjaman;

    @JsonProperty("nama_tipe_pinjaman")
    private String namaTipePinjaman;

    @JsonProperty("plafond")
    private BigDecimal plafond;
}
