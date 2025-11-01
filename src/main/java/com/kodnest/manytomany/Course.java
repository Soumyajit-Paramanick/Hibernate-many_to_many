package com.kodnest.manytomany;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Course {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	
	@Column
	String name;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="stu_id", referencedColumnName="id")
	Kodstudent kodstudent;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Kodstudent getKodstudent() {
		return kodstudent;
	}

	public void setKodstudent(Kodstudent kodstudent) {
		this.kodstudent = kodstudent;
	}

	
	
	
	
	
}
