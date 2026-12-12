package com.example.CollectionsExample;

import java.util.Objects;

public class SmartPhone {
		
		private String brandName;
		private String modelName;
		private int price;
		
		public SmartPhone(String brandName, String modelName, int price) {
			
			this.brandName = brandName;
			this.modelName = modelName;
			this.price = price;
		}
		
		
	@Override
		public String toString() {
			return "SmartPhone [brandName=" + brandName + ", modelName=" + modelName + ", price=" + price + "]";
		}


	@Override
	public int hashCode() {
		return Objects.hash(brandName, modelName, Integer.valueOf(price));
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SmartPhone other = (SmartPhone) obj;
		return Objects.equals(brandName, other.brandName) && Objects.equals(modelName, other.modelName)
				&& price == other.price;
	}


	public static void main(String[] args) {
		
		

	}

}
