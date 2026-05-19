public class Transport {

    public double calculeazaPret(double distance, boolean express, boolean premium, double[] weights) {

        double total = 0;
        boolean overweight = false;

        // procesare colete
        for (int i = 0; i < weights.length; i++) {

            // verificare greutate
            if (weights[i] > 5) {
               overweight = true;
            }
        }

        // taxa pentru distanta mare
        if (distance > 100) {
            total += 30;
        }

        // taxa pentru livrare express
        if (express && distance > 50 && !premium) {
            total += 25;
        }

        // taxa pentru greutate depasita
        if (!premium && overweight) {
            total += 40;
        }

        return total;
    }
}