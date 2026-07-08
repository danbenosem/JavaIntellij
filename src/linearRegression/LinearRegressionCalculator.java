package linearRegression;

public class LinearRegressionCalculator {


    private int [] independentVariables ;
    private int [] dependentVariables;
   private int elementCount=0;

    private int size= 0;

    public  LinearRegressionCalculator(int size){
        this.size=size;
         independentVariables= new int[size];
        dependentVariables= new int [size];
    }


    public int inputIndependentVariables(int...numbers){
      int count=0;
      if (numbers.length<=size){
        for(int index=0; index<numbers.length; index++) {
            independentVariables[index] = numbers[index];
            count++;
        }
        }
      elementCount=count;
      return count;
    }

    public int inputDependentVariables(int...numbers){
        int count=0;
        if (numbers.length<=size){
            for(int index=0; index<numbers.length; index++) {
                dependentVariables[index] = numbers[index];
                count++;
            }
        }
        elementCount=count;

        return count;
    }



    public int addVariables(int [] array){
        int sum=0;
        for(int index=0; index<elementCount; index++){
            sum+=array[index];
        }

        return sum;
    }

    public int getSize(){
        return size;
    }

    public int [] getProductArray(int [] firstArray, int [] secondArray){

         int[] newArray= new int[elementCount];
         for(int index=0; index<newArray.length; index++){
              newArray[index]= firstArray[index] * secondArray[index];
        }
       return newArray;
    }

    public  int [] getSquareOfIndependentVariablesArray(int [] array){
        int[] newArray= new int[elementCount];
        for(int index=0; index<newArray.length; index++){
            newArray[index]= array[index]*array[index];
        }
        return newArray;
    }



    public double getSlope(){
        int totalIndependentVariables = addVariables(independentVariables);
        int totalDependentVariables = addVariables(dependentVariables);

        int[] productArray = getProductArray(independentVariables, dependentVariables);
        int totalProductArray= addVariables(productArray);

        int[] squareOfIndependentVariablesArray = getSquareOfIndependentVariablesArray(independentVariables);
        int totalSquareOfIndependentVariables = addVariables(squareOfIndependentVariablesArray);

        int topOfSlope = (elementCount*totalProductArray-(totalIndependentVariables*totalDependentVariables));
        int bottomOfSlope= (elementCount*totalSquareOfIndependentVariables)-(totalIndependentVariables*totalIndependentVariables);

        double slope= (double) topOfSlope/bottomOfSlope;

        return slope;


    }

 public double getIntercept(){
     int totalDependentVariables = addVariables(dependentVariables);

     int totalIndependentVariables = addVariables(independentVariables);
     double slope= getSlope();

     double intercept= (totalDependentVariables-( slope*totalIndependentVariables))/elementCount;

     return intercept;

 }

    public int [] getIndependentVariablesArray(){
        return  independentVariables;
    }

    public int [] getDependentVariablesArray(){
        return  dependentVariables;
    }




}
