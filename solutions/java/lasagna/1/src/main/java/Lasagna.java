public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method

public int expectedMinutesInOven() {
    return 40;
}


    // Task 2: Remaining cooking time
    public int remainingMinutesInOven(int actualMinutesInOven) {
        return expectedMinutesInOven() - actualMinutesInOven;
    }

    // Task 3: Preparation time
    public int preparationTimeInMinutes(int layers) {
        return layers * 2;
    }

    // Task 4: Total working time
    public int totalTimeInMinutes(int layers, int actualMinutesInOven) {
        return preparationTimeInMinutes(layers) + actualMinutesInOven;
    }
}


