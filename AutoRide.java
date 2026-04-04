// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
class AutoRide extends Ride {
    AutoRide(double var1) {
        super(var1);
    }

    double calculateFare() {
        return this.distance * (double) 8.0F;
    }
}