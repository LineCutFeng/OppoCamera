package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIFaceBestFaceInfoMirror.kt */
/* loaded from: classes8.dex */
public final class rb {
    @SerializedName("id")

    /* renamed from: a  reason: collision with root package name */
    private final int f9352a;
    @SerializedName("faceId")
    private final int b;
    @SerializedName("rect")
    private final Rect c;
    @SerializedName("dstImg")
    private Bitmap d;
    @SerializedName("error")
    private final int e;
    @SerializedName("dstImgTag")
    private final String f;
    @SerializedName(GalleryOpenProvider.COLUMN_TAGS)
    private final String[] g;
    @SerializedName("messages")
    private final String h;
    @SerializedName("unionRect")
    private final Rect i;

    public final Bitmap a() {
        return this.d;
    }

    public final int b() {
        return this.e;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.f9352a;
    }

    public final String e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb)) {
            return false;
        }
        rb rbVar = (rb) obj;
        if (this.f9352a == rbVar.f9352a && this.b == rbVar.b && Intrinsics.areEqual(this.c, rbVar.c) && Intrinsics.areEqual(this.d, rbVar.d) && this.e == rbVar.e && Intrinsics.areEqual(this.f, rbVar.f) && Intrinsics.areEqual(this.g, rbVar.g) && Intrinsics.areEqual(this.h, rbVar.h) && Intrinsics.areEqual(this.i, rbVar.i)) {
            return true;
        }
        return false;
    }

    public final Rect f() {
        return this.i;
    }

    public final void g(Bitmap bitmap) {
        this.d = bitmap;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int a2 = l65.a(this.b, Integer.hashCode(this.f9352a) * 31, 31);
        Rect rect = this.c;
        int i6 = 0;
        if (rect == null) {
            i = 0;
        } else {
            i = rect.hashCode();
        }
        int i7 = (a2 + i) * 31;
        Bitmap bitmap = this.d;
        if (bitmap == null) {
            i2 = 0;
        } else {
            i2 = bitmap.hashCode();
        }
        int a3 = l65.a(this.e, (i7 + i2) * 31, 31);
        String str = this.f;
        if (str == null) {
            i3 = 0;
        } else {
            i3 = str.hashCode();
        }
        int i8 = (a3 + i3) * 31;
        String[] strArr = this.g;
        if (strArr == null) {
            i4 = 0;
        } else {
            i4 = Arrays.hashCode(strArr);
        }
        int i9 = (i8 + i4) * 31;
        String str2 = this.h;
        if (str2 == null) {
            i5 = 0;
        } else {
            i5 = str2.hashCode();
        }
        int i10 = (i9 + i5) * 31;
        Rect rect2 = this.i;
        if (rect2 != null) {
            i6 = rect2.hashCode();
        }
        return i10 + i6;
    }

    public final String toString() {
        return "AIFaceBestFaceInfoMirror(id=" + this.f9352a + ", faceId=" + this.b + ", rect=" + this.c + ", dstImg=" + this.d + ", error=" + this.e + ", dstImgTag=" + this.f + ", tags=" + Arrays.toString(this.g) + ", messages=" + this.h + ", unionRect=" + this.i + ')';
    }
}
