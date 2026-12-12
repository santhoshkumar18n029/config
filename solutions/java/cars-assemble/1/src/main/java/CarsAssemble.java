public class CarsAssemble {

    public double productionRatePerHour(int speed) {

        double successRate;
       // throw new UnsupportedOperationException("Please implement the CarsAssemble.productionRatePerHour() method");
          if (speed >= 1 && speed <= 4) {
        successRate = 1.0;
    } else if (speed >= 5 && speed <= 8) {
        successRate = 0.90;
    } else if (speed == 9) {
        successRate = 0.80;
    } else if (speed == 10) {
        successRate = 0.77;
    } else {
        successRate = 0.0;
    }

    return speed * 221 * successRate;


        
    }

    public int workingItemsPerMinute(int speed) {
       // throw new UnsupportedOperationException("Please implement the CarsAssemble.workingItemsPerMinute() method");

          return (int) (productionRatePerHour(speed) / 60);
    }
}
