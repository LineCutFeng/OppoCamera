package com.oplus.aiunit.vision;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BaseLayouter.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes8.dex */
public final class vj5 extends Enum<vj5> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ vj5[] $VALUES;
    private final int x;
    private final int y;
    public static final vj5 WEST = new vj5("WEST", 0, -1, 0);
    public static final vj5 NORTHWEST = new vj5("NORTHWEST", 1, -1, -1);
    public static final vj5 NORTH = new vj5("NORTH", 2, 0, -1);
    public static final vj5 NORTHEAST = new vj5("NORTHEAST", 3, 1, -1);
    public static final vj5 EAST = new vj5("EAST", 4, 1, 0);
    public static final vj5 SOUTHEAST = new vj5("SOUTHEAST", 5, 1, 1);
    public static final vj5 SOUTH = new vj5("SOUTH", 6, 0, 1);
    public static final vj5 SOUTHWEST = new vj5("SOUTHWEST", 7, -1, 1);

    private static final /* synthetic */ vj5[] $values() {
        return new vj5[]{WEST, NORTHWEST, NORTH, NORTHEAST, EAST, SOUTHEAST, SOUTH, SOUTHWEST};
    }

    static {
        vj5[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private vj5(String str, int i, int i2, int i3) {
        this.x = i2;
        this.y = i3;
    }

    public static EnumEntries<vj5> getEntries() {
        return $ENTRIES;
    }

    public static vj5 valueOf(String str) {
        return (vj5) Enum.valueOf(vj5.class, str);
    }

    public static vj5[] values() {
        return (vj5[]) $VALUES.clone();
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }
}
