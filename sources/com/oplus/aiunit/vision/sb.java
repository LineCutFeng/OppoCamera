package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIFaceGroupInfoMirror.kt */
/* loaded from: classes8.dex */
public final class sb {
    @SerializedName("faceId")

    /* renamed from: a  reason: collision with root package name */
    private final int f9830a;
    @SerializedName("id")
    private final int b;
    @SerializedName("dstImage")
    private Bitmap c;
    @SerializedName("dstRect")
    private final Rect d;
    @SerializedName("dstPoints")
    private final PointF[] e;
    @SerializedName("srcImage")
    private Bitmap f;
    @SerializedName("srcPoints")
    private final PointF[] g;
    @SerializedName("dstBitmapTag")
    private String h = "";
    @SerializedName("srcBitmapTag")
    private String i = "";
    @SerializedName("isAutoEdit")
    private boolean j = false;
    @SerializedName("dstHappyScore")
    private final Float k;
    @SerializedName("srcHappyScore")
    private final Float l;
    @SerializedName("fileWidth")
    private final int m;
    @SerializedName("fileHeight")
    private final int n;

    public sb(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, Float f, Float f2, int i3, int i4) {
        Intrinsics.checkNotNullParameter("", "dstBitmapTag");
        Intrinsics.checkNotNullParameter("", "srcBitmapTag");
        this.f9830a = i;
        this.b = i2;
        this.c = bitmap;
        this.d = rect;
        this.e = pointFArr;
        this.f = bitmap2;
        this.g = pointFArr2;
        this.k = f;
        this.l = f2;
        this.m = i3;
        this.n = i4;
    }

    public final Bitmap a() {
        return this.c;
    }

    public final Bitmap b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb)) {
            return false;
        }
        sb sbVar = (sb) obj;
        if (this.f9830a == sbVar.f9830a && this.b == sbVar.b && Intrinsics.areEqual(this.c, sbVar.c) && Intrinsics.areEqual(this.d, sbVar.d) && Intrinsics.areEqual(this.e, sbVar.e) && Intrinsics.areEqual(this.f, sbVar.f) && Intrinsics.areEqual(this.g, sbVar.g) && Intrinsics.areEqual(this.h, sbVar.h) && Intrinsics.areEqual(this.i, sbVar.i) && this.j == sbVar.j && Intrinsics.areEqual((Object) this.k, (Object) sbVar.k) && Intrinsics.areEqual((Object) this.l, (Object) sbVar.l) && this.m == sbVar.m && this.n == sbVar.n) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int a2 = l65.a(this.b, Integer.hashCode(this.f9830a) * 31, 31);
        Bitmap bitmap = this.c;
        int i7 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i8 = (a2 + i) * 31;
        Rect rect = this.d;
        if (rect == null) {
            i2 = 0;
        } else {
            i2 = rect.hashCode();
        }
        int i9 = (i8 + i2) * 31;
        PointF[] pointFArr = this.e;
        if (pointFArr == null) {
            i3 = 0;
        } else {
            i3 = Arrays.hashCode(pointFArr);
        }
        int i10 = (i9 + i3) * 31;
        Bitmap bitmap2 = this.f;
        if (bitmap2 == null) {
            i4 = 0;
        } else {
            i4 = bitmap2.hashCode();
        }
        int i11 = (i10 + i4) * 31;
        PointF[] pointFArr2 = this.g;
        if (pointFArr2 == null) {
            i5 = 0;
        } else {
            i5 = Arrays.hashCode(pointFArr2);
        }
        int a3 = rd5.a(this.j, nl.b(this.i, nl.b(this.h, (i11 + i5) * 31, 31), 31), 31);
        Float f = this.k;
        if (f == null) {
            i6 = 0;
        } else {
            i6 = f.hashCode();
        }
        int i12 = (a3 + i6) * 31;
        Float f2 = this.l;
        if (f2 != null) {
            i7 = f2.hashCode();
        }
        return Integer.hashCode(this.n) + l65.a(this.m, (i12 + i7) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIFaceGroupInfoMirror(faceId=");
        sb.append(this.f9830a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", dstImage=");
        sb.append(this.c);
        sb.append(", dstRect=");
        sb.append(this.d);
        sb.append(", dstPoints=");
        sb.append(Arrays.toString(this.e));
        sb.append(", srcImage=");
        sb.append(this.f);
        sb.append(", srcPoints=");
        sb.append(Arrays.toString(this.g));
        sb.append(", dstBitmapTag=");
        sb.append(this.h);
        sb.append(", srcBitmapTag=");
        sb.append(this.i);
        sb.append(", isAutoEdit=");
        sb.append(this.j);
        sb.append(", dstHappyScore=");
        sb.append(this.k);
        sb.append(", srcHappyScore=");
        sb.append(this.l);
        sb.append(", fileWidth=");
        sb.append(this.m);
        sb.append(", fileHeight=");
        return kj1.a(sb, this.n, ')');
    }
}
