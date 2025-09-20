package com.amdocs.IdeaVault.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "Users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long user_id;

	@Column(nullable = false, length = 100)
	private String name;

	@Column(nullable = false, unique = true, length = 100)
	private String email;

	@Column(nullable = false, length = 255)
	private String password;

	@Column(name = "skills")
	private String skills;

	@Column(name = "interests")
	private String interests;

	@Column(name = "experience", columnDefinition = "TEXT")
	private String experience;

	@Column(name = "profile_picture")
	private String profile_picture;

	@Column(nullable = false, updatable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private Timestamp created_at;

	// ---- Constructors ----
	public User() {
	}

	public User(Long user_id, String name, String email, String password, String skills, String interests,
			String experience, String profile_picture, Timestamp created_at) {
		this.user_id = user_id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.skills = skills;
		this.interests = interests;
		this.experience = experience;
		this.profile_picture = profile_picture;
		this.created_at = created_at;
	}

	// ---- Getters & Setters ----
	public Long getUser_id() {
		return user_id;
	}

	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getSkills() {
		return skills;
	}

	public void setSkills(String skills) {
		this.skills = skills;
	}

	public String getInterests() {
		return interests;
	}

	public void setInterests(String interests) {
		this.interests = interests;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public String getProfile_picture() {
		return profile_picture;
	}

	public void setProfile_picture(String profile_picture) {
		this.profile_picture = profile_picture;
	}

	public Timestamp getCreated_at() {
		return created_at;
	}

	public void setCreated_at(Timestamp created_at) {
		this.created_at = created_at;
	}

	// ---- toString ----
	@Override
	public String toString() {
		return "User{" + "user_id=" + user_id + ", name='" + name + '\'' + ", email='" + email + '\'' + ", skills='"
				+ skills + '\'' + ", interests='" + interests + '\'' + ", experience='" + experience + '\''
				+ ", profile_picture='" + profile_picture + '\'' + ", created_at=" + created_at + '}';
	}
}

//@Entity
//@Table(name = "Users")
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "user_id")
//    private Integer userId;
//
//    @Column(name = "name", length = 100, nullable = false)
//    private String name;
//
//    @Column(name = "email", length = 100, nullable = false, unique = true)
//    private String email;
//
//    // Constructors, getters, setters
//    public User() {}
//
//    public Integer getUserId() {
//        return userId;
//    }
//
//    public void setUserId(Integer userId) {
//        this.userId = userId;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//	public Object getPassword() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//}
