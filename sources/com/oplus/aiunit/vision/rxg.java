package com.oplus.aiunit.vision;

/* compiled from: PhotoStatusTheme.kt */
/* loaded from: classes9.dex */
public final class rxg {
    public static final rxg b = new rxg(true);
    public static final rxg c = new rxg(false);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9685a;

    public rxg(boolean z) {
        this.f9685a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rxg) && this.f9685a == ((rxg) obj).f9685a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f9685a);
    }

    public final String toString() {
        return lg2.c(new StringBuilder("PhotoStatusTheme(isLight="), this.f9685a, ')');
    }
}
