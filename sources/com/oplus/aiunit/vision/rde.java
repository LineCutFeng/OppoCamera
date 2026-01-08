package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import com.oplus.gallery.photoeditor.editingvvm.operating.AnimatorUpdateType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingStatus.kt */
/* loaded from: classes10.dex */
public final class rde {

    /* renamed from: a  reason: collision with root package name */
    public final AnimatorUpdateType f9384a;
    public final int b;
    public final Interpolator c;
    public final int d;

    public rde(AnimatorUpdateType animatorUpdateType, int i, Interpolator interpolator, int i2) {
        Intrinsics.checkNotNullParameter(animatorUpdateType, "type");
        this.f9384a = animatorUpdateType;
        this.b = i;
        this.c = interpolator;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        rde rde;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rde) && this.f9384a == (rde = (rde) obj).f9384a && this.b == rde.b && Intrinsics.areEqual(this.c, rde.c) && this.d == rde.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, this.f9384a.hashCode() * 31, 31);
        Interpolator interpolator = this.c;
        if (interpolator == null) {
            i = 0;
        } else {
            i = interpolator.hashCode();
        }
        return Integer.hashCode(this.d) + ((a2 + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperatingAnimatorUpdater(type=");
        sb.append(this.f9384a);
        sb.append(", duration=");
        sb.append(this.b);
        sb.append(", interpolator=");
        sb.append(this.c);
        sb.append(", delay=");
        return kj1.a(sb, this.d, ')');
    }
}
