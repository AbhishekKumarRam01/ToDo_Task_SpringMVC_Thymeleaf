package com.abhi.it.entity;

import java.time.LocalDate;
import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
@Entity
@Data
public class Task {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer Task_id;
	private String Task_name;
	private  String date;
	private String time;
	@ManyToOne
	@JoinColumn(name="user_id")
	private UserRegistration userRegis;
	@CreationTimestamp
	@Column(updatable=false)
	private LocalDate CreateDate;
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDate updateDate;

}
