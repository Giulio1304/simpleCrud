package progettiSpring.simpleCrud.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="account")
public class Account {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private int id;
	@Column(length=50, nullable=false, unique= true)
	private String email;
	@Column(length=30, nullable=false, unique= true)
	private String username;
	@Column(length=12, nullable=false)
	private String password;
	
	// se da questa parte c'è una variabile mappata come JoinColumn dall'altra sicuramente ci sare un mapped by
	@ManyToOne
	@JoinColumn(name="idRuolo", referencedColumnName="id")
	private Ruolo ruolo;
	
	@OneToOne(mappedBy="account", cascade= CascadeType.ALL) // cascade = qualsiasi operazione subisce utente lo subirà anche account
	private Utente utente;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	

}
