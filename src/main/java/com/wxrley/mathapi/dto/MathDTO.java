package com.wxrley.mathapi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * DTO de transferência entre Controller e Cliente.
 * Padroniza estrutura de respostas da API.
 * @JsonInclude(JsonInclude.Include.NON_NULL) na classe garante que qualquer campo null será omitido na serialização.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MathDTO {

    private Double result;
    private String resultText;
    private String operation;

    public MathDTO(Double result, String operation) {
        this.result = result;
        this.resultText = null;
        this.operation = operation;
    }

    public MathDTO(String resultText, String operation) {
        this.result = null;
        this.resultText = resultText;
        this.operation = operation;
    }

    public Double getResult() {
        return result;
    }

    public String getResultText() {
        return resultText;
    }

    public String getOperation() {
        return operation;
    }
}
