package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.photoeditor.editingvvm.EffectRequestType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EffectRequestData.kt */
/* loaded from: classes10.dex */
public final class dy6 {

    /* renamed from: a  reason: collision with root package name */
    public final d4a f3473a;
    public final yde b;
    public final int c;
    public final EffectRequestType d;

    public dy6(d4a d4a, yde yde, int i, EffectRequestType effectRequestType) {
        Intrinsics.checkNotNullParameter(d4a, "usage");
        Intrinsics.checkNotNullParameter(yde, "record");
        Intrinsics.checkNotNullParameter(effectRequestType, BusinessConstants.REQUEST_TYPE);
        this.f3473a = d4a;
        this.b = yde;
        this.c = i;
        this.d = effectRequestType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy6)) {
            return false;
        }
        dy6 dy6 = (dy6) obj;
        if (Intrinsics.areEqual(this.f3473a, dy6.f3473a) && Intrinsics.areEqual(this.b, dy6.b) && this.c == dy6.c && this.d == dy6.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.d.hashCode() + l65.a(this.c, (hashCode + (this.f3473a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "EffectRequestData(usage=" + this.f3473a + ", record=" + this.b + ", requestCode=" + this.c + ", requestType=" + this.d + ')';
    }
}
