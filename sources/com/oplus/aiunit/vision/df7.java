package com.oplus.aiunit.vision;

/* compiled from: DynamicViewData.kt */
/* loaded from: classes10.dex */
public final class df7 extends n06 {
    public boolean b;

    public df7(boolean z) {
        super(Boolean.valueOf(z));
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof df7) && this.b == ((df7) obj).b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return lg2.c(new StringBuilder("ExpandViewData(data="), this.b, ')');
    }
}
