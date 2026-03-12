package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Delivery
{
 @Id
 int id;
 String name;
 String date;
 String status;

 public Delivery(){}

 public Delivery(int id,String name,String date,String status)
 {
  this.id=id;
  this.name=name;
  this.date=date;
  this.status=status;
 }
}