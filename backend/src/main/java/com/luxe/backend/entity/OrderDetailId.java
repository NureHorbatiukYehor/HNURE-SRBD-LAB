package com.luxe.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

    @Embeddable
    public class OrderDetailId implements Serializable {

        @Column(name = "order_id")
        private Integer orderId;

        @Column(name = "variant_id")
        private Integer variantId;

        public OrderDetailId() {
        }

        public OrderDetailId(Integer orderId, Integer variantId) {
            this.orderId = orderId;
            this.variantId = variantId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            OrderDetailId that = (OrderDetailId) o;
            return Objects.equals(orderId, that.orderId) &&
                    Objects.equals(variantId, that.variantId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(orderId, variantId);
        }

    }

