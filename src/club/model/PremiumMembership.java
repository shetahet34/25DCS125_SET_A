package club.model;

public class PremiumMembership extends Membership implements Freezable {

    private int frozenDays = 0;

    
    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        super(name);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2000;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (days <= 0) {
            throw new FreezeLimitException("Freeze days must be positive");
        }
        if (frozenDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                "Freeze limit exceeded (max " + MAX_FREEZE_DAYS + " days)"
            );
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
