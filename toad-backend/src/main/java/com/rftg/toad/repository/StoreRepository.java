package com.rftg.toad.repository;

import com.rftg.toad.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StoreRepository extends JpaRepository<Store, Integer> {
    @Query("SELECT DISTINCT s FROM Store s LEFT JOIN FETCH s.staffMembers")
    List<Store> findAllWithStaff();

    @Query("SELECT DISTINCT s FROM Store s LEFT JOIN FETCH s.staffMembers WHERE s.storeId = :id")
    Optional<Store> findByIdWithStaff(Integer id);
}
