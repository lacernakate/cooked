package cooked.objects;

public class Ingredient
{
	private String name; 
	private UnitType unitOfMeasurement; 

	public Ingredient(String name, UnitType unitOfMeasurement)
	{
		this.name = name; 
		this.unitOfMeasurement = unitOfMeasurement; 
	}

	public String getName()
	{
		return name; 
	}

	public String getUnifOfMeasurement()
	{
		return unitOfMeasurement.name(); 
	}  
}

