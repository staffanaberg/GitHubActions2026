package car;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCar {

    @Test
    public void testCar() {

        //Skapa ett objekt av Car + autogenerera Car
        Car car = new Car();

        //Metod för att lägga till registeringsnummer (t.ex. OMX123)
        String regNumber = "OMX125";
        car.setRegNumber(regNumber);

        //Hämta registeringsnummer (spara som faktiskt resultat)
        String actual = car.getRegNumber();

        //Förväntat resultat (t.ex. OMX123)
        String expected = regNumber;

        //Jämför förväntat och faktiskt resultat
        assertEquals(expected, actual);

    }



}
