package com.sai.test;

import com.sai.comps.Bike;
import com.sai.factory.BikeFactory;

public class FactoryPatternTest 
{
	public static void main(String[] args) 
	{
		Bike bike = BikeFactory.orderBike("standard");
		bike.drive();
		System.out.println("------------------------------");
		
		Bike bike1 = BikeFactory.orderBike("bullet");
		bike1.drive();
		System.out.println("------------------------------");
		
		Bike bike2 = BikeFactory.orderBike("sports");
		bike2.drive();
		System.out.println("------------------------------");
		
		Bike bike3 = BikeFactory.orderBike("electric");
		bike3.drive();
	}

}
