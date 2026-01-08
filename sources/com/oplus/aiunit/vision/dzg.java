package com.oplus.aiunit.vision;

import androidx.annotation.DrawableRes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoThemedDrawableRes.kt */
/* loaded from: classes9.dex */
public final class dzg {

    /* renamed from: a  reason: collision with root package name */
    public final int f3486a;
    public final int b;

    public dzg(@DrawableRes int i, @DrawableRes int i2) {
        this.f3486a = i;
        this.b = i2;
    }

    @DrawableRes
    public final int a(klg klg) {
        Intrinsics.checkNotNullParameter(klg, "theme");
        return b(Intrinsics.areEqual(klg, klg.i));
    }

    @DrawableRes
    public final int b(boolean z) {
        if (z) {
            return this.b;
        }
        return this.f3486a;
    }

    public final boolean equals(Object obj) {
        dzg dzg;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof dzg) && this.f3486a == (dzg = (dzg) obj).f3486a && this.b == dzg.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f3486a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoThemedDrawableRes(darkRes=");
        sb.append(this.f3486a);
        sb.append(", lightRes=");
        return kj1.a(sb, this.b, ')');
    }
}
