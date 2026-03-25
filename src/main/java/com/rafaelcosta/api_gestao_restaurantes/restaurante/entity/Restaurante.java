package com.rafaelcosta.api_gestao_restaurantes.restaurante.entity;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class Restaurante {

    private Long id;
    private String nome;
    private Endereco endereco;
    private String tipoCozinha;
    private String horarioFuncionamento;
    private UUID donoId;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;

    private Restaurante() {
    }

    public static Restaurante createNovo(
            String nome,
            Endereco endereco,
            String tipoCozinha,
            String horarioFuncionamento,
            UUID donoId
    ) {
        Restaurante restaurante = new Restaurante();
        restaurante.setNome(nome);
        restaurante.setEndereco(endereco);
        restaurante.setTipoCozinha(tipoCozinha);
        restaurante.setHorarioFuncionamento(horarioFuncionamento);
        restaurante.setDonoId(donoId);
        restaurante.criadoEm = LocalDateTime.now();
        restaurante.atualizadoEm = LocalDateTime.now();
        return restaurante;
    }

    public static Restaurante createExistente(
            Long id,
            String nome,
            Endereco endereco,
            String tipoCozinha,
            String horarioFuncionamento,
            UUID donoId,
            LocalDateTime criadoEm,
            LocalDateTime atualizadoEm
    ) {
        if (id == null) {
            throw new IllegalArgumentException("Id do restaurante é obrigatório");
        }

        Restaurante restaurante = new Restaurante();
        restaurante.id = id;
        restaurante.setNome(nome);
        restaurante.setEndereco(endereco);
        restaurante.setTipoCozinha(tipoCozinha);
        restaurante.setHorarioFuncionamento(horarioFuncionamento);
        restaurante.setDonoId(donoId);
        restaurante.criadoEm = criadoEm;
        restaurante.atualizadoEm = atualizadoEm;
        return restaurante;
    }

    public void alterarDados(
            String nome,
            Endereco endereco,
            String tipoCozinha,
            String horarioFuncionamento,
            UUID donoId
    ) {
        setNome(nome);
        setEndereco(endereco);
        setTipoCozinha(tipoCozinha);
        setHorarioFuncionamento(horarioFuncionamento);
        setDonoId(donoId);
        this.atualizadoEm = LocalDateTime.now();
    }

    private void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do restaurante é obrigatório");
        }
        this.nome = nome.trim();
    }

    private void setEndereco(Endereco endereco) {
        if (endereco == null) {
            throw new IllegalArgumentException("Endereço do restaurante é obrigatório");
        }
        this.endereco = endereco;
    }

    private void setTipoCozinha(String tipoCozinha) {
        if (tipoCozinha == null || tipoCozinha.isBlank()) {
            throw new IllegalArgumentException("Tipo de cozinha é obrigatório");
        }
        this.tipoCozinha = tipoCozinha.trim();
    }

    private void setHorarioFuncionamento(String horarioFuncionamento) {
        if (horarioFuncionamento == null || horarioFuncionamento.isBlank()) {
            throw new IllegalArgumentException("Horário de funcionamento é obrigatório");
        }
        this.horarioFuncionamento = horarioFuncionamento.trim();
    }

    private void setDonoId(UUID donoId) {
        if (donoId == null) {
            throw new IllegalArgumentException("Dono do restaurante é obrigatório");
        }
        this.donoId = donoId;
    }
}
