package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hotelcontroller {
	@PostMapping ("customer")
	         String customer(@RequestBody customer c) {
	        	 
	        	 if(c.getName().equals("abhi")) {
	        		 if(c.getAddress().equals("pune")) {
	        			 return "details are matched";
	        		 }
	        	 }
	        	 return "details not matched \n"+"adding new deatils "+c.getName()+"\n"
	        	 +c.getAddress()+"\n"+c.getMobno();
	         }
	

}

class customer {
	private String name ;
	private String address; 
	private int mobno;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getMobno() {
		return mobno;
	}
	public void setMobno(int mobno) {
		this.mobno = mobno;
	}
	

	
}
