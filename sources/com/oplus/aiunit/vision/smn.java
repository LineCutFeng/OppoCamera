package com.oplus.aiunit.vision;

import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimState.kt */
/* loaded from: classes8.dex */
public final class smn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9998a;
    public final ViewOutlineProvider b;
    public final float c;
    public final float d;

    public smn(boolean z, ViewOutlineProvider viewOutlineProvider, float f, float f2) {
        this.f9998a = z;
        this.b = viewOutlineProvider;
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        smn smn;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof smn) && this.f9998a == (smn = (smn) obj).f9998a && Intrinsics.areEqual(this.b, smn.b) && Float.compare(this.c, smn.c) == 0 && Float.compare(this.d, smn.d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Boolean.hashCode(this.f9998a) * 31;
        ViewOutlineProvider viewOutlineProvider = this.b;
        if (viewOutlineProvider == null) {
            i = 0;
        } else {
            i = viewOutlineProvider.hashCode();
        }
        return Float.hashCode(this.d) + ym4.a(this.c, (hashCode + i) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewState(clipToOutline=");
        sb.append(this.f9998a);
        sb.append(", outlineProvider=");
        sb.append(this.b);
        sb.append(", translationX=");
        sb.append(this.c);
        sb.append(", translationY=");
        return tue.b(sb, this.d, ')');
    }
}
