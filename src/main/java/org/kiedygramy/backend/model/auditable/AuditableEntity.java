package org.kiedygramy.backend.model.auditable;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.kiedygramy.backend.model.BaseEntity;
import org.kiedygramy.backend.utils.constraints.ConstraintConstants;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditableEntity extends BaseEntity {

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP")
    @Setter
    private Instant createdAt;

    @CreatedBy
    @Column(name = "created_by", length = ConstraintConstants.BaseEntity.USERNAME_MAX_LENGTH, updatable = false,
            columnDefinition = "VARCHAR(" + ConstraintConstants.BaseEntity.USERNAME_MAX_LENGTH + ") DEFAULT 'system'")
    @Setter
    private String createdBy;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false,
            columnDefinition = "TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP")
    @Setter
    private Instant updatedAt;

    @LastModifiedBy
    @Column(name = "updated_by", length = ConstraintConstants.BaseEntity.USERNAME_MAX_LENGTH,
            columnDefinition = "VARCHAR(" + ConstraintConstants.BaseEntity.USERNAME_MAX_LENGTH + ") DEFAULT 'system'")
    @Setter
    private String updatedBy;

    @Column(name = "deleted", nullable = false, columnDefinition = "BOOLEAN DEFAULT FALSE")
    @Setter
    private Boolean deleted = false;

    @Column(name = "deleted_at")
    @Setter
    private Instant deletedAt;

    @Column(name = "deleted_by", length = ConstraintConstants.BaseEntity.USERNAME_MAX_LENGTH)
    @Setter
    private String deletedBy;

    @PrePersist
    protected void prePersist() {
        if (deleted == null) {
            deleted = false;
        }
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof final AuditableEntity that)) {
            return false;
        }

        return new EqualsBuilder().append(createdAt, that.createdAt)
                                  .append(createdBy, that.createdBy)
                                  .append(updatedAt, that.updatedAt)
                                  .append(updatedBy, that.updatedBy)
                                  .append(deleted, that.deleted)
                                  .append(deletedAt, that.deletedAt)
                                  .append(deletedBy, that.deletedBy)
                                  .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(createdAt)
                                          .append(createdBy)
                                          .append(updatedAt)
                                          .append(updatedBy)
                                          .append(deleted)
                                          .append(deletedAt)
                                          .append(deletedBy)
                                          .toHashCode();
    }

    public void markDeleted(final String username) {
        this.deleted = true;
        this.deletedAt = Instant.now();
        this.deletedBy = username;
    }

    public boolean isDeleted() {
        return Boolean.TRUE.equals(deleted);
    }
}
