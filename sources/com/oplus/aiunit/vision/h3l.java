package com.oplus.aiunit.vision;

/* compiled from: RuleViewAttributes.kt */
/* loaded from: classes11.dex */
public final class h3l {

    /* renamed from: a  reason: collision with root package name */
    public final float f4905a;

    public h3l(float f) {
        this.f4905a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h3l) && Float.compare(this.f4905a, ((h3l) obj).f4905a) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4905a);
    }

    public final String toString() {
        return tue.b(new StringBuilder("SpecialGradationRule(value="), this.f4905a, ')');
    }
}
