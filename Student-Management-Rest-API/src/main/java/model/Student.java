package model;

public class Student {
	 private int id;
	    private String name;
	    private String dept;
	    private String course;
	    private String clg;
	    private String city;
	    private int fees;

	    // No-argument constructor
	    public Student() {
	    }

	    // Parameterized constructor
	    public Student(int id, String name, String dept, String course, String city, int fees) {
	        this.id = id;
	        this.name = name;
	        this.dept = dept;
	        this.course = course;
	        this.clg = clg;
	        this.city = city;
	        this.fees = fees;
	    }

	    // Getters and Setters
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

	    public String getDept() {
	        return dept;
	    }

	    public void setDept(String dept) {
	        this.dept = dept;
	    }

	    public String getCourse() {
	        return course;
	    }

	    public void setCourse(String course) {
	        this.course = course;
	    }
	    public String getClg() {
	        return clg;
	    }

	    public void setClg(String clg) {
	        this.clg = clg;
	    }

	    public String getCity() {
	        return city;
	    }

	    public void setCity(String city) {
	        this.city = city;
	    }

	    public int getFees() {
	        return fees;
	    }

	    public void setFees(int fees) {
	        this.fees = fees;
	    }

		
	    

	}






