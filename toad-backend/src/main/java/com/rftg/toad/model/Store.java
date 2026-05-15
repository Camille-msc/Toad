package com.rftg.toad.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "store")
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "store_id")
    private Integer storeId;

    @Column(name = "manager_staff_id")
    private Integer managerStaffId;

    @Column(name = "address_id")
    private Integer addressId;

    @Column(name = "last_update")
    private LocalDateTime lastUpdate;

    @OneToMany(mappedBy = "store")
    @JsonIgnoreProperties("store")
    private Set<Staff> staffMembers = new HashSet<>();

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        this.lastUpdate = LocalDateTime.now();
    }

    // Getters et setters
    public Integer getStoreId() {
        return storeId;
    }
    public void setStoreId(Integer storeId) {
        this.storeId = storeId;
    }
    public Integer getManagerStaffId() {
        return managerStaffId;
    }
    public void setManagerStaffId(Integer managerStaffId) {
        this.managerStaffId = managerStaffId;
    }
    public Integer getAddressId() {
        return addressId;
    }
    public void setAddressId(Integer addressId) {
        this.addressId = addressId;
    }
    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }
    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
    public Set<Staff> getStaffMembers() {
        return staffMembers;
    }
    public void setStaffMembers(Set<Staff> staffMembers) {
        this.staffMembers = staffMembers;
    }
}
