package model;

public class RoomType {
    private RoomKind kind;
    private Money cost;

    public RoomType(RoomKind kind, Money cost) {
        if (kind == null || cost == null) {
            throw new IllegalArgumentException("RoomType values cannot be null");
        }
        this.kind = kind;
        this.cost = cost;
    }

    public RoomKind getKind() {
        return kind;
    }

    public Money getCost() {
        return cost;
    }
}