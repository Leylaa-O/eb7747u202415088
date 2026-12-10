package com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class StorageCapacityEmbeddable {
    @Column(name = "amount", nullable = false)
    private Double amount;

    @Column(name = "unit", nullable = false)
    private String unit;

    public StorageCapacityEmbeddable(Double amount, String unit) {
        this.amount = amount;
        this.unit = unit;
    }
}
