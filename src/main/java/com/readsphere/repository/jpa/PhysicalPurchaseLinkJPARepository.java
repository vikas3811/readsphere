// PhysicalPurchaseLinkJPARepository.java
package com.readsphere.repository.jpa;

import com.readsphere.entity.PhysicalPurchaseLinkEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PhysicalPurchaseLinkJPARepository extends JpaRepository<PhysicalPurchaseLinkEntity, Long> {
    Optional<PhysicalPurchaseLinkEntity> findByBookId(Long bookId);
}