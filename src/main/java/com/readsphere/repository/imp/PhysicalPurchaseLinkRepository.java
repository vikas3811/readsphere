// PhysicalPurchaseLinkRepository.java
package com.readsphere.repository.imp;

import com.readsphere.entity.PhysicalPurchaseLinkEntity;
import com.readsphere.exception.PurchaseLinkNotFoundException;
import com.readsphere.repository.jpa.PhysicalPurchaseLinkJPARepository;
import org.springframework.stereotype.Repository;

@Repository
public class PhysicalPurchaseLinkRepository {

    private final PhysicalPurchaseLinkJPARepository physicalPurchaseLinkJPARepository;

    public PhysicalPurchaseLinkRepository(PhysicalPurchaseLinkJPARepository physicalPurchaseLinkJPARepository) {
        this.physicalPurchaseLinkJPARepository = physicalPurchaseLinkJPARepository;
    }

    public PhysicalPurchaseLinkEntity findByBookId(Long bookId) {
        return physicalPurchaseLinkJPARepository.findByBookId(bookId)
                .orElseThrow(() -> new PurchaseLinkNotFoundException(
                        "No purchase link found for book ID: " + bookId));
    }

    public PhysicalPurchaseLinkEntity save(PhysicalPurchaseLinkEntity link) {
        return physicalPurchaseLinkJPARepository.save(link);
    }
}