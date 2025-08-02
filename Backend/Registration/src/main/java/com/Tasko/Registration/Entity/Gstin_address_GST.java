package com.Tasko.Registration.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Gstin_address_GST {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	 
    private String bill_Name;
	
	private String bill_GSTIN;
	
	private String bill_State;
	
	private String ship_Address;
	
	private String ship_Place;
	
	private String  ship_Pincode;

	public Long getId() {
		return id;
	}

	public String getBill_Name() {
		return bill_Name;
	}

	public String getBill_GSTIN() {
		return bill_GSTIN;
	}

	public String getBill_State() {
		return bill_State;
	}

	public String getShip_Address() {
		return ship_Address;
	}

	public String getShip_Place() {
		return ship_Place;
	}

	public String getShip_Pincode() {
		return ship_Pincode;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setBill_Name(String bill_Name) {
		this.bill_Name = bill_Name;
	}

	public void setBill_GSTIN(String bill_GSTIN) {
		this.bill_GSTIN = bill_GSTIN;
	}

	public void setBill_State(String bill_State) {
		this.bill_State = bill_State;
	}

	public void setShip_Address(String ship_Address) {
		this.ship_Address = ship_Address;
	}

	public void setShip_Place(String ship_Place) {
		this.ship_Place = ship_Place;
	}

	public void setShip_Pincode(String ship_Pincode) {
		this.ship_Pincode = ship_Pincode;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Gstin_address_GST [id=");
		builder.append(id);
		builder.append(", bill_Name=");
		builder.append(bill_Name);
		builder.append(", bill_GSTIN=");
		builder.append(bill_GSTIN);
		builder.append(", bill_State=");
		builder.append(bill_State);
		builder.append(", ship_Address=");
		builder.append(ship_Address);
		builder.append(", ship_Place=");
		builder.append(ship_Place);
		builder.append(", ship_Pincode=");
		builder.append(ship_Pincode);
		builder.append(", getId()=");
		builder.append(getId());
		builder.append(", getBill_Name()=");
		builder.append(getBill_Name());
		builder.append(", getBill_GSTIN()=");
		builder.append(getBill_GSTIN());
		builder.append(", getBill_State()=");
		builder.append(getBill_State());
		builder.append(", getShip_Address()=");
		builder.append(getShip_Address());
		builder.append(", getShip_Place()=");
		builder.append(getShip_Place());
		builder.append(", getShip_Pincode()=");
		builder.append(getShip_Pincode());
		builder.append(", getClass()=");
		builder.append(getClass());
		builder.append(", hashCode()=");
		builder.append(hashCode());
		builder.append(", toString()=");
		builder.append(super.toString());
		builder.append("]");
		return builder.toString();
	}

	public Gstin_address_GST(Long id, String bill_Name, String bill_GSTIN, String bill_State, String ship_Address,
			String ship_Place, String ship_Pincode) {
		super();
		this.id = id;
		this.bill_Name = bill_Name;
		this.bill_GSTIN = bill_GSTIN;
		this.bill_State = bill_State;
		this.ship_Address = ship_Address;
		this.ship_Place = ship_Place;
		this.ship_Pincode = ship_Pincode;
	}

	public Gstin_address_GST() {
		super();
		// TODO Auto-generated constructor stub
	}
}
