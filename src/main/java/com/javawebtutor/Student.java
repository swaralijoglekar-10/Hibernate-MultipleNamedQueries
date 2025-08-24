package com.javawebtutor;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@NamedQueries({
        @NamedQuery(
                name = "findStudentByRollNumber",
                query = "from Student student where student.rollNumber = :rollNumber"
        )
})
@Entity
@Table(name="STUDENT")
public class Student implements Serializable
{
    /**
     * serialVersionUID
     */
    private static final long serialVersionUID = 8633415090390966715L;
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="ROLL_NUMBER")
    private int rollNumber;

    @Column(name="STUDENT_NAME")
    private String studentName;

    @Column(name="COURSE")
    private String course;

    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public int getRollNumber() {
        return rollNumber;
    }
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
    public String toString()
    {
        return "ROLL Number: "+rollNumber+"| Name: "+studentName+"| Course: "+course;
    }
}