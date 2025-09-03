package com.sai.factory;

import com.sai.comps.Bike;
import com.sai.comps.BulletBike;
import com.sai.comps.ElectricBike;
import com.sai.comps.SportsBike;
import com.sai.comps.StandardBike;

public class BikeFactory 
{
	public static Bike orderBike(String type)
	{
		Bike bike = null;
		if(type.equalsIgnoreCase("standard"))
			bike = new StandardBike();
		else if (type.equalsIgnoreCase("sports"))
			bike = new SportsBike();
		else if (type.equalsIgnoreCase("electric"))
			bike = new ElectricBike();
		else if (type.equalsIgnoreCase("bullet"))
			bike = new BulletBike();
		else
			throw new IllegalArgumentException("Invalid bike type");
		return bike;
	}

}
