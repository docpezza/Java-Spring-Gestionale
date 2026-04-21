package com.eros.gestionale;

import jakarta.persistence.*;

@Entity
@Table(name = "prodotto")
public class Prodotto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String nome;
    private double prezzo;
    private boolean disponibile;

    public int getId() { return id;}
    public String getNome() { return nome;}
    public double getPrezzo() {return prezzo;}
    public boolean isDisponibile() { return disponibile;}

    public void setId(int id) {this.id = id;}
    public void setNome(String nome) {this.nome = nome;}
    public void setPrezzo(double prezzo) {this.prezzo = prezzo;}
    public void setDisponibile(boolean disponibile) {this.disponibile = disponibile;}
}
