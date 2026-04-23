package com.zbank.creditcard.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "identity_docs",
        uniqueConstraints = {
                @UniqueConstraint(name = )
})
public class IdentityDocuments {
}
