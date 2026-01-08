package com.oplus.aiunit.vision.result.gesture;

/* loaded from: classes7.dex */
public enum GestureType {
    UNKNOWN(-1),
    GTYPE_ONE(1),
    GTYPE_TWO(2),
    GTYPE_THREE(3),
    GTYPE_FOUR(4),
    GTYPE_FIVE(5),
    GTYPE_SIX(6),
    GTYPE_SEVEN(7),
    GTYPE_EIGHT(8),
    GTYPE_ROCK(11),
    GTYPE_SPIDER_MAN(12),
    GTYPE_FIST(13),
    GTYPE_OK(14),
    GTYPE_CLOSED(15);
    
    private int value;

    GestureType(int i) {
        this.value = i;
    }

    public static GestureType find(int i) {
        GestureType gestureType;
        int i2 = 0;
        while (true) {
            if (i2 >= values().length) {
                gestureType = null;
                break;
            } else if (values()[i2].equals(i)) {
                gestureType = values()[i2];
                break;
            } else {
                i2++;
            }
        }
        if (gestureType == null) {
            return UNKNOWN;
        }
        return gestureType;
    }

    public boolean equals(int i) {
        if (this.value == i) {
            return true;
        }
        return false;
    }

    public int value() {
        return this.value;
    }
}
