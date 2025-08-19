package com.skylink.cuschooseplan.dto;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanDTO {
    private Long id;
    private String planName;
    private double price;
    private String description;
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	@Override
	public String toString() {
		return "PlanDTO [id=" + id + ", planName=" + planName + ", price=" + price + ", description=" + description
				+ "]";
	}
	public PlanDTO() {
		
	}
	public PlanDTO(Long id, String planName, double price, String description) {
		super();
		this.id = id;
		this.planName = planName;
		this.price = price;
		this.description = description;
	}
}