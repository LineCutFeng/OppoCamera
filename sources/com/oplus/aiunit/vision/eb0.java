package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AihdBean.kt */
/* loaded from: classes10.dex */
public final class eb0 {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f3609a;
    public final AihdStatus b;
    public final Integer c;
    public final Integer d;
    public final String e;
    public final int f;
    public final z90 g;

    public eb0(AihdStatus aihdStatus, Integer num, Integer num2, String str, int i, z90 z90, int i2) {
        num = (i2 & 4) != 0 ? 0 : num;
        num2 = (i2 & 8) != 0 ? 0 : num2;
        str = (i2 & 16) != 0 ? "" : str;
        i = (i2 & 32) != 0 ? 0 : i;
        z90 = (i2 & 64) != 0 ? null : z90;
        Intrinsics.checkNotNullParameter(aihdStatus, "status");
        this.f3609a = null;
        this.b = aihdStatus;
        this.c = num;
        this.d = num2;
        this.e = str;
        this.f = i;
        this.g = z90;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb0)) {
            return false;
        }
        eb0 eb0 = (eb0) obj;
        if (Intrinsics.areEqual(this.f3609a, eb0.f3609a) && this.b == eb0.b && Intrinsics.areEqual(this.c, eb0.c) && Intrinsics.areEqual(this.d, eb0.d) && Intrinsics.areEqual(this.e, eb0.e) && this.f == eb0.f && Intrinsics.areEqual(this.g, eb0.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        Bitmap bitmap = this.f3609a;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int hashCode = (this.b.hashCode() + (i * 31)) * 31;
        Integer num = this.c;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int i6 = (hashCode + i2) * 31;
        Integer num2 = this.d;
        if (num2 == null) {
            i3 = 0;
        } else {
            i3 = num2.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        String str = this.e;
        if (str == null) {
            i4 = 0;
        } else {
            i4 = str.hashCode();
        }
        int a2 = l65.a(this.f, (i7 + i4) * 31, 31);
        z90 z90 = this.g;
        if (z90 != null) {
            i5 = z90.hashCode();
        }
        return a2 + i5;
    }

    public final String toString() {
        return "AihdUiBean(optimizedBitmap=" + this.f3609a + ", status=" + this.b + ", errorCode=" + this.c + ", refuseType=" + this.d + ", message=" + this.e + ", progress=" + this.f + ", requestParams=" + this.g + ')';
    }
}
