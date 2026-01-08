package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PetInfo.kt */
/* loaded from: classes9.dex */
public final class g4f {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f4414a;
    public final Rect b;
    public final PointF[] c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final String h;
    public final int i;

    public g4f() {
        this(null, null, 0, 0.0f, 0.0f, 0.0f, 0, 511);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g4f)) {
            return false;
        }
        g4f g4f = (g4f) obj;
        if (Intrinsics.areEqual(this.f4414a, g4f.f4414a) && Intrinsics.areEqual(this.b, g4f.b) && Intrinsics.areEqual(this.c, g4f.c) && this.d == g4f.d && Float.compare(this.e, g4f.e) == 0 && Float.compare(this.f, g4f.f) == 0 && Float.compare(this.g, g4f.g) == 0 && Intrinsics.areEqual(this.h, g4f.h) && this.i == g4f.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        byte[] bArr = this.f4414a;
        if (bArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(bArr);
        }
        int i4 = i * 31;
        Rect rect = this.b;
        if (rect == null) {
            i2 = 0;
        } else {
            i2 = rect.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        PointF[] pointFArr = this.c;
        if (pointFArr != null) {
            i3 = Arrays.hashCode(pointFArr);
        }
        return Integer.hashCode(this.i) + nl.b(this.h, ym4.a(this.g, ym4.a(this.f, ym4.a(this.e, l65.a(this.d, (i5 + i3) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PetInfo(petsFeature=");
        tb.b(this.f4414a, sb, ", petsRect=");
        sb.append(this.b);
        sb.append(", petsPoints=");
        sb.append(Arrays.toString(this.c));
        sb.append(", appearMul=");
        sb.append(this.d);
        sb.append(", petCoverScore=");
        sb.append(this.e);
        sb.append(", petCoverWeight=");
        sb.append(this.f);
        sb.append(", score=");
        sb.append(this.g);
        sb.append(", tag=");
        sb.append(this.h);
        sb.append(", groupId=");
        return kj1.a(sb, this.i, ')');
    }

    public /* synthetic */ g4f(byte[] bArr, Rect rect, int i, float f, float f2, float f3, int i2, int i3) {
        this((i3 & 1) != 0 ? null : bArr, (i3 & 2) != 0 ? null : rect, null, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0.0f : f, (i3 & 32) != 0 ? 0.0f : f2, (i3 & 64) != 0 ? 0.0f : f3, (i3 & 128) != 0 ? "" : null, (i3 & 256) != 0 ? 0 : i2);
    }

    public g4f(byte[] bArr, Rect rect, PointF[] pointFArr, int i, float f, float f2, float f3, String str, int i2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.f4414a = bArr;
        this.b = rect;
        this.c = pointFArr;
        this.d = i;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = str;
        this.i = i2;
    }
}
