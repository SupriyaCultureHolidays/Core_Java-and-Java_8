// ===== Task 3: final class =====
// final class-ke keu extend korte pare na.
// Try korle:  class SuperPremium extends PremiumCircleTile {}
//   -> error: cannot inherit from final PremiumCircleTile
public final class PremiumCircleTile extends CircleTile {

    PremiumCircleTile(String code, double radius) {
        super(code, radius);
    }

    // Premium tile-er dam 1.5 gun.
    // super.price() = area() * 12.5, tar sathe 1.5 gun.
    // area() ar circumference() CircleTile theke inherit hoy, abar likhte hoy na.
    @Override
    double price() {
        return super.price() * 1.5;
    }
}
