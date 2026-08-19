package com.exemplo.todolist;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private LocalDate dataPrevista;
    private String status;

    public Task () {}

    public Task (String titulo, String descricao, LocalDate dataPrevista, String status) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataPrevista = dataPrevista;
        this.status = status;
    }
    public Long getId() { return id; }
    public void setId(Long id) {this.id = id; }

    public String getTitulo() { return titulo; }
    public void  setTitulo(String titulo) {this.titulo = titulo;}

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) {this.descricao = descricao; }

    public LocalDate getDataPrevista() {return dataPrevista;}
    public void setDataPrevista (LocalDate dataPrevista) {this.dataPrevista = dataPrevista;}

    public String getStatus() { return status;}
    public void setStatus(String status) {this.status = status;}

}
