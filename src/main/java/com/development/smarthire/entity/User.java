package com.development.smarthire.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users",
       indexes = @Index(name = "idx_email", columnList = "email"))
public class User {

}
