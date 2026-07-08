package linearRegression;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LinearRegressionCalculatorTest {

    private LinearRegressionCalculator calculator ;
    @BeforeEach
    public void setUp(){
        calculator = new LinearRegressionCalculator(5);
    }

    @Test
   public void testThatItGives_the_correctSize_of_The_independent_variables_array(){
        assertEquals(5,calculator.getSize());
    }
    @Test
    public void testThatItGives_the_correctSize_of_The_dependent_variables_array(){

        assertEquals(5,calculator.getSize());

    }

    @Test
   public void testThatItCanCollect_indepdendent_variables_In_array(){
        assertEquals(3,calculator.inputIndependentVariables(2,3,4));
    }

    @Test
    public void testThatItCanCollect_depdendent_variables_In_array(){

        assertEquals(3,calculator.inputDependentVariables(2,3,4));
    }

    @Test
    public void testThatItCanGetThe__TotalVariables_In_array(){
       calculator.inputDependentVariables(1,3,3);
       calculator.inputIndependentVariables(2,1,1);

       int [] dependentArray=calculator.getDependentVariablesArray();
       int [] independentArray=calculator.getIndependentVariablesArray();

        assertEquals(4,calculator.addVariables(independentArray));
        assertEquals(7,calculator.addVariables(dependentArray));
    }

    @Test
    public void testThatItCanGetTheArray_Containing_ProductOfTwoDistinctVaribles(){
        calculator.inputIndependentVariables(2,1,1);
        calculator.inputDependentVariables(1,3,3);



        int [] dependentArray=calculator.getDependentVariablesArray();
        int [] independentArray=calculator.getIndependentVariablesArray();

      int [] actual=  calculator.getProductArray(dependentArray,independentArray);
      int [] expected= {2,3,3};

      assertArrayEquals(expected,actual);


    }
    @Test

    public void testThatItCanGetTheArrayOfSquared_Independent_Variables(){

        calculator.inputIndependentVariables(2,1,1);
        int [] independentArray=calculator.getIndependentVariablesArray();

        int [] actual= calculator.getSquareOfIndependentVariablesArray(independentArray);
        int [] expected= {4,1,1};
        assertArrayEquals(expected,actual);


    }

    @Test
    public void testToGetTheSlopeOfTheDataPoints(){
        calculator.inputIndependentVariables(2,1,1);
        calculator.inputDependentVariables(1,3,3);

        assertEquals(-2,calculator.getSlope());
    }


     @Test
    public void testToGetTheY_Intercept(){


         calculator.inputIndependentVariables(2,1,1);
         calculator.inputDependentVariables(1,3,3);

        assertEquals(5,calculator.getIntercept());

     }

}
