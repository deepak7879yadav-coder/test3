package com.crud_demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name ="employee")
public class Employee {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        @Column(name="name",length =45,nullable =false)
        private String name;

        @Column(name="email_id", unique=true,nullable =false)
        private String emailid;

        @Column(name="mobile",length = 10, unique=true,nullable =false)
        private String mobile;

        public long getId() {

            return id;
        }
        public void setId(long id) {
            this.id = id;
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
        public String getEmailid() {
            return emailid;
        }
        public void setEmailid(String emailid) {
            this.emailid = emailid;
        }
        public String getMobile(String number) {
            return mobile;
        }
        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

    }
