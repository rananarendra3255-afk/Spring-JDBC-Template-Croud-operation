package maven.Spring_Jdbc;


public class Student {

    private int id;
    private String name;
    private String village;
    private int pincode;
    private String state;
    
    public Student() {
    }

    public Student(int id, String name,
                   String village,
                   int pincode,
                   String state) {

        this.id = id;
        this.name = name;
        this.village = village;
        this.pincode = pincode;
        this.state = state;
    }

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

	public String getVillage() {
		return village;
	}

	public void setVillage(String village) {
		this.village = village;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", village=" + village + ", pincode=" + pincode + ", state="
				+ state + "]";
	}
    
    
	
}
