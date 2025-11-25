package domain.entities;

public abstract class SubscriptionPlan {
    private int maxEnrollments;
    
    public int getMaxEnrollments() {
        return this.maxEnrollments;
    }
}
