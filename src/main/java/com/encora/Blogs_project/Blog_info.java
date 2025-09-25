package com.encora.Blogs_project;

import java.sql.Date;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Blog_info")

public class Blog_info {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private long id;
	
	public Blog_info() {
		// TODO Auto-generated constructor stub
	}
	
	
	public Blog_info(long id, String name, String date, String topic, String content) {
		super();
		this.id = id;
		this.name = name;
		this.date = date;
		this.topic = topic;
		this.content = content;
	}


	public Long getId() {
		return id;
	}
	
	
	public void setId(long id) {
		this.id = id;
	}


	@Column(nullable=false)
	private String name;
	
	@Column(nullable=false)
	private String date;
	
	
	@Column(nullable=false)
	private String topic;
	
	@Column(nullable=false)
	private String content;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTopic() {
		return topic;
	}

	public void setTopic(String topic) {
		this.topic = topic;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	
	
	
	
}
