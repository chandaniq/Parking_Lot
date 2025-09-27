public class FeeCalculator {
    public static double calculateFee(int hoursParked) {
        if (hoursParked <= 0) return 0;
        double fee = 0;
        if (hoursParked >= 1) fee += 4.0;
        if (hoursParked >= 2) fee += 3.5;
        if (hoursParked >= 3) fee += 3.5;
        if (hoursParked > 3) fee += (hoursParked - 3) * 2.5;
        return fee;
    }
}

