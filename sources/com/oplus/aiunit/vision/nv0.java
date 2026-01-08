package com.oplus.aiunit.vision;

import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimState.kt */
/* loaded from: classes8.dex */
public final class nv0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7786a;
    public ViewOutlineProvider b;
    public final kv0<Float> c;
    public final kv0<Float> d;

    public nv0(boolean z, ViewOutlineProvider viewOutlineProvider, kv0<Float> kv0, kv0<Float> kv02) {
        Intrinsics.checkNotNullParameter(kv0, "translationXParam");
        Intrinsics.checkNotNullParameter(kv02, "translationYParam");
        this.f7786a = z;
        this.b = viewOutlineProvider;
        this.c = kv0;
        this.d = kv02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv0)) {
            return false;
        }
        nv0 nv0 = (nv0) obj;
        if (this.f7786a == nv0.f7786a && Intrinsics.areEqual(this.b, nv0.b) && Intrinsics.areEqual(this.c, nv0.c) && Intrinsics.areEqual(this.d, nv0.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Boolean.hashCode(this.f7786a) * 31;
        ViewOutlineProvider viewOutlineProvider = this.b;
        if (viewOutlineProvider == null) {
            i = 0;
        } else {
            i = viewOutlineProvider.hashCode();
        }
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + i) * 31)) * 31);
    }

    public final String toString() {
        return "AnimState(clipToOutline=" + this.f7786a + ", outlineProvider=" + this.b + ", translationXParam=" + this.c + ", translationYParam=" + this.d + ')';
    }
}
