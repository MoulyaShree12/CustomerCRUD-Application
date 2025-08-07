package vtech.customer;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long CustId;
	
	private String CustName;
	private String CustAddress;
	private Double CustContact;
	private String CustImage;
	public Long getCustId() {
		return CustId;
	}
	public void setCustId(Long custId) {
		CustId = custId;
	}
	public String getCustName() {
		return CustName;
	}
	public void setCustName(String custName) {
		CustName = custName;
	}
	public String getCustAddress() {
		return CustAddress;
	}
	public void setCustAddress(String custAddress) {
		CustAddress = custAddress;
	}
	public Double getCustContact() {
		return CustContact;
	}
	public void setCustContact(Double custContact) {
		CustContact = custContact;
	}
	public String getCustImage() {
		return CustImage;
	}
	public void setCustImage(String custImage) {
		CustImage = custImage;
	}
	
	

}
