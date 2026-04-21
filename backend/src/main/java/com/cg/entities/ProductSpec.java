package com.cg.entities;

import jakarta.persistence.*;

@Entity
public class ProductSpec {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long specId;

    private String specName;
    private String specValue;

    @ManyToOne
    @JoinColumn(name = "prod_id")
    private Product product;

	public Long getSpecId() {
		return specId;
	}

	public void setSpecId(Long specId) {
		this.specId = specId;
	}

	public String getSpecName() {
		return specName;
	}

	public void setSpecName(String specName) {
		this.specName = specName;
	}

	public String getSpecValue() {
		return specValue;
	}

	public void setSpecValue(String specValue) {
		this.specValue = specValue;
	}

    // getters & setters
}
