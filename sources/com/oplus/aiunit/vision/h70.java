package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingResult.kt */
/* loaded from: classes10.dex */
public final class h70 {

    /* renamed from: a  reason: collision with root package name */
    public final int f4940a;
    public final int b;
    public final String c;
    public final Bitmap d;
    public Bitmap e;
    public final LightType f;

    public h70() {
        this(0, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        h70 h70;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h70) && this.f4940a == (h70 = (h70) obj).f4940a && this.b == h70.b && Intrinsics.areEqual(this.c, h70.c) && Intrinsics.areEqual(this.d, h70.d) && Intrinsics.areEqual(this.e, h70.e) && this.f == h70.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int a2 = l65.a(this.b, Integer.hashCode(this.f4940a) * 31, 31);
        int i4 = 0;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i5 = (a2 + i) * 31;
        Bitmap bitmap = this.d;
        if (bitmap == null) {
            i2 = 0;
        } else {
            i2 = bitmap.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Bitmap bitmap2 = this.e;
        if (bitmap2 == null) {
            i3 = 0;
        } else {
            i3 = bitmap2.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        LightType lightType = this.f;
        if (lightType != null) {
            i4 = lightType.hashCode();
        }
        return i7 + i4;
    }

    public final String toString() {
        return "AiLightingResult(errorCode=" + this.f4940a + ", specificCode=" + this.b + ", msg=" + this.c + ", lightingBitmap=" + this.d + ", blendBitmap=" + this.e + ", type=" + this.f + ')';
    }

    public h70(int i, String str, Bitmap bitmap, LightType lightType, int i2) {
        i = (i2 & 1) != 0 ? ErrorCode.UNKNOWN.value() : i;
        int i3 = (i2 & 2) != 0 ? -1 : 0;
        str = (i2 & 4) != 0 ? null : str;
        bitmap = (i2 & 8) != 0 ? null : bitmap;
        lightType = (i2 & 32) != 0 ? null : lightType;
        this.f4940a = i;
        this.b = i3;
        this.c = str;
        this.d = bitmap;
        this.e = null;
        this.f = lightType;
    }
}
