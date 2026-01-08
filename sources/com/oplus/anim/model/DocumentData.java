package com.oplus.anim.model;

import android.graphics.PointF;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.oplus.aiunit.vision.nl;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public final class DocumentData {

    /* renamed from: a  reason: collision with root package name */
    public String f13213a;
    public String b;
    public float c;
    public Justification d;
    public int e;
    public float f;
    public float g;
    @ColorInt
    public int h;
    @ColorInt
    public int i;
    public float j;
    public boolean k;
    @Nullable
    public PointF l;
    @Nullable
    public PointF m;

    /* loaded from: classes7.dex */
    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f, Justification justification, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        this.f13213a = str;
        this.b = str2;
        this.c = f;
        this.d = justification;
        this.e = i;
        this.f = f2;
        this.g = f3;
        this.h = i2;
        this.i = i3;
        this.j = f4;
        this.k = z;
        this.l = pointF;
        this.m = pointF2;
    }

    public final int hashCode() {
        String str = this.b;
        int ordinal = ((this.d.ordinal() + (((int) (((float) nl.b(str, this.f13213a.hashCode() * 31, 31)) + this.c)) * 31)) * 31) + this.e;
        long floatToRawIntBits = (long) Float.floatToRawIntBits(this.f);
        return (((ordinal * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.h;
    }

    public DocumentData() {
    }
}
