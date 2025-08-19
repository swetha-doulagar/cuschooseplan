package com.skylink.cuschooseplan.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private double price;
    private int validityInDays; // e.g., 28 days, 84 days
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getPlanName() {
		return planName;
	}
	public void setPlanName(String planName) {
		this.planName = planName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getValidityInDays() {
		return validityInDays;
	}
	public void setValidityInDays(int validityInDays) {
		this.validityInDays = validityInDays;
	}
	@Override
	public String toString() {
		return "Plan [id=" + id + ", planName=" + planName + ", price=" + price + ", validityInDays=" + validityInDays
				+ "]";
	}
	public Plan(Long id, String planName, double price, int validityInDays) {
		super();
		this.id = id;
		this.planName = planName;
		this.price = price;
		this.validityInDays = validityInDays;
	}
	public Plan() {
		
	}
}