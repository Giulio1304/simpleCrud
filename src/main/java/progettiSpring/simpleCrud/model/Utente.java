package progettiSpring.simpleCrud.model;

import java.sql.Date;

import jakarta.persistence.*;

@Entity
@Table(name="utenti")
public class Utente {
	
	@Id
	//enum è un tipo referenziale che non accetta metodi ed è una collezione di costanti
	//generationType sono i valori che decidono una strategia di aggiornamento di una classe primaria
	//Al posto di enum potrei usare un'interfaccia a patto che abbia degli attributi costanti
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(length=30, nullable=false)
	private String nome;
	@Column(length=30, nullable=false)
	private String cognome;
	@Column
	private Date dataNascita;
	@Column(length=16, nullable=false, unique=true)
	private String cf;
	
	@OneToOne
	@JoinColumn(name="idAccount", referencedColumnName="id")
	private Account account;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	public Date getDataNascita() {
		return dataNascita;
	}
	public void setDataNascita(Date dataNascita) {
		this.dataNascita = dataNascita;
	}
	public String getCf() {
		return cf;
	}
	public void setCf(String cf) {
		this.cf = cf;
	}
	
	
}
