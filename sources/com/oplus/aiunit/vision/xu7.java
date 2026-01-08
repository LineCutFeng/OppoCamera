package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FileGroupPhotoInfoStruct.kt */
/* loaded from: classes9.dex */
public final class xu7 extends pel {
    public final pel.g[] e;
    public final pel.g[] f;
    public final pel.g[] g;
    public final fj[] i;
    public final ej[] j;
    public final pel.c[] k;
    public final pel.c[] l;
    public final pel.c[] m;
    public final pel.b[] n;
    public final pel.b[] o;

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f12273a = new pel.c();
    public final pel.g b = new pel.g();
    public final pel.c c = new pel.c();
    public final pel.g d = new pel.g();
    public final pel.g h = new pel.g();
    public final pel.g p = new pel.g();
    public final pel.g q = new pel.g();
    public final pel.g r = new pel.g();
    public final pel.g s = new pel.g();
    public final pel.g t = new pel.g();
    public final pel.g u = new pel.g();
    public final pel.g v = new pel.g();
    public final pel.c w = new pel.c();

    public xu7() {
        pel.e[] array = array(new pel.g[30]);
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        this.e = (pel.g[]) array;
        pel.e[] array2 = array(new pel.g[30]);
        Intrinsics.checkNotNullExpressionValue(array2, "array(...)");
        this.f = (pel.g[]) array2;
        pel.e[] array3 = array(new pel.g[30]);
        Intrinsics.checkNotNullExpressionValue(array3, "array(...)");
        this.g = (pel.g[]) array3;
        pel[] array4 = array(new fj[30]);
        Intrinsics.checkNotNullExpressionValue(array4, "array(...)");
        this.i = (fj[]) array4;
        pel[] array5 = array(new ej[30]);
        Intrinsics.checkNotNullExpressionValue(array5, "array(...)");
        this.j = (ej[]) array5;
        pel.e[] array6 = array(new pel.c[30]);
        Intrinsics.checkNotNullExpressionValue(array6, "array(...)");
        this.k = (pel.c[]) array6;
        pel.e[] array7 = array(new pel.c[30]);
        Intrinsics.checkNotNullExpressionValue(array7, "array(...)");
        this.l = (pel.c[]) array7;
        pel.e[] array8 = array(new pel.c[30]);
        Intrinsics.checkNotNullExpressionValue(array8, "array(...)");
        this.m = (pel.c[]) array8;
        pel.e[] array9 = array(new pel.b[30]);
        Intrinsics.checkNotNullExpressionValue(array9, "array(...)");
        this.n = (pel.b[]) array9;
        pel.e[] array10 = array(new pel.b[30]);
        Intrinsics.checkNotNullExpressionValue(array10, "array(...)");
        this.o = (pel.b[]) array10;
    }

    @Override // com.oplus.aiunit.vision.pel
    public final ByteOrder byteOrder() {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
        return byteOrder;
    }
}
