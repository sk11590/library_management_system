package entity;

import java.util.List;

public class Library {
	private int library_id;
	private String library_location;
	private String library_name;
	private String email;
	private long phone;
	private String librarian_name;
	public int getLibrary_id() {
		return library_id;
	}
	public void setLibrary_id(int library_id) {
		this.library_id = library_id;
	}
	public String getLibrary_location() {
		return library_location;
	}
	public void setLibrary_location(String library_location) {
		this.library_location = library_location;
	}
	public String getLibrary_name() {
		return library_name;
	}
	public void setLibrary_name(String library_name) {
		this.library_name = library_name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getLibrarian_name() {
		return librarian_name;
	}
	@Override
	public String toString() {
		return "Library [library_id=" + library_id + ", library_location=" + library_location + ", library_name="
				+ library_name + ", email=" + email + ", phone=" + phone + ", librarian_name=" + librarian_name
				+ ", getLibrary_id()=" + getLibrary_id() + ", getLibrary_location()=" + getLibrary_location()
				+ ", getLibrary_name()=" + getLibrary_name() + ", getEmail()=" + getEmail() + ", getPhone()="
				+ getPhone() + ", getLibrarian_name()=" + getLibrarian_name() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public Library(int library_id, String library_location, String library_name, String email, long phone,
			String librarian_name) {
		super();
		this.library_id = library_id;
		this.library_location = library_location;
		this.library_name = library_name;
		this.email = email;
		this.phone = phone;
		this.librarian_name = librarian_name;
	}
	public Library() {
		// TODO Auto-generated constructor stub
	}
	public void setLibrarian_name(String librarian_name) {
		this.librarian_name = librarian_name;
	}
	


	
	
	
}
