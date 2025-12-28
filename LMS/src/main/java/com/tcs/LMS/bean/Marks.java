package com.tcs.LMS.bean;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class,property = "stdno")
@Entity
public class Marks {
	
	@Id
	private String stdno;
	
	@Size(min=4, max=10, message="Exam Title should have min 4 and max 10 letters")
	private String examTitle;
	
	@Min(value=0, message="Math marks should be 0")
	@Max(value=100, message="Math marks should be 100")
	private int mathMarks;
	
	@Min(value=0, message="Math marks should be 0")
	@Max(value=100, message="Math marks should be 100")
	private int scienceMarks;
	
	@Min(value=0, message="Math marks should be 0")
	@Max(value=100, message="Math marks should be 100")
	private int socialMarks;
	
	@OneToOne(fetch = FetchType.EAGER)
	@MapsId
	@JoinColumn(name = "stdno")
	private Student student;
	
	public Marks() {
		
	}

	public Marks(String stdno,
			@Size(min = 4, max = 10, message = "Exam Title should have min 4 and max 10 letters") String examTitle,
			@Min(value = 0, message = "Math marks should be 0") @Max(value = 100, message = "Math marks should be 100") int mathMarks,
			@Min(value = 0, message = "Math marks should be 0") @Max(value = 100, message = "Math marks should be 100") int scienceMarks,
			@Min(value = 0, message = "Math marks should be 0") @Max(value = 100, message = "Math marks should be 100") int socialMarks,
			Student student) {
		super();
		this.stdno = stdno;
		this.examTitle = examTitle;
		this.mathMarks = mathMarks;
		this.scienceMarks = scienceMarks;
		this.socialMarks = socialMarks;
		this.student = student;
	}

	public String getStdno() {
		return stdno;
	}

	public void setStdno(String stdno) {
		this.stdno = stdno;
	}

	public String getExamTitle() {
		return examTitle;
	}

	public void setExamTitle(String examTitle) {
		this.examTitle = examTitle;
	}

	public int getMathMarks() {
		return mathMarks;
	}

	public void setMathMarks(int mathMarks) {
		this.mathMarks = mathMarks;
	}

	public int getScienceMarks() {
		return scienceMarks;
	}

	public void setScienceMarks(int scienceMarks) {
		this.scienceMarks = scienceMarks;
	}

	public int getSocialMarks() {
		return socialMarks;
	}

	public void setSocialMarks(int socialMarks) {
		this.socialMarks = socialMarks;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}
	
}
