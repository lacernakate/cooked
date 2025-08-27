package cooked.objects;

import cooked.exceptions.InvalidUnitException;

public enum UnitType {
    g,
    kg,
    l,
    ml,
    cup,
    tbsp,
    tsp,
    piece,
    large,
    stick,
    can,
    ounce,
    clove;

    public static UnitType fromString(String unit)
    {
        try
        {
            // Deal with '(large)' bracketing issue and other edge cases
            if (unit.equals("(large)"))
                unit = "large";
            if (unit.equals("sticks"))
                unit = "stick";
            if (unit.equals("ounces"))
                unit = "ounce";
            return UnitType.valueOf(unit.toLowerCase());
        } 
        catch (IllegalArgumentException ex)
        {
            throw new InvalidUnitException("Invalid unit type: " + unit);
        }
    }
}
