package com.oplus.aiunit.vision.result.classify;

import com.oplus.aiunit.vision.tue;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SubjectResult.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\b\u0010!\u001a\u00020\"H\u0016R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/result/classify/SubjectResult;", "", "type", "", "confidence", "", "x1", "y1", "x2", "y2", "width", "height", "cls", "area", "center", "major", "", "(IFFFFFIIIFFZ)V", "getArea", "()F", "getCenter", "getCls", "()I", "getConfidence", "getHeight", "getMajor", "()Z", "getType", "getWidth", "getX1", "getX2", "getY1", "getY2", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SubjectResult {

    /* renamed from: a  reason: collision with root package name */
    public final int f9404a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;

    public SubjectResult() {
        this(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL, null);
    }

    public final float getArea() {
        return this.j;
    }

    public final float getCenter() {
        return this.k;
    }

    public final int getCls() {
        return this.i;
    }

    public final float getConfidence() {
        return this.b;
    }

    public final int getHeight() {
        return this.h;
    }

    public final boolean getMajor() {
        return this.l;
    }

    public final int getType() {
        return this.f9404a;
    }

    public final int getWidth() {
        return this.g;
    }

    public final float getX1() {
        return this.c;
    }

    public final float getX2() {
        return this.e;
    }

    public final float getY1() {
        return this.d;
    }

    public final float getY2() {
        return this.f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SubjectResult[type:");
        sb.append(this.f9404a);
        sb.append(", confidence:");
        return tue.b(sb, this.b, ']');
    }

    public SubjectResult(int i, float f, float f2, float f3, float f4, float f5, int i2, int i3, int i4, float f6, float f7, boolean z) {
        this.f9404a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = f6;
        this.k = f7;
        this.l = z;
    }

    public /* synthetic */ SubjectResult(int i, float f, float f2, float f3, float f4, float f5, int i2, int i3, int i4, float f6, float f7, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? -1 : i, (i5 & 2) != 0 ? 0.0f : f, (i5 & 4) != 0 ? 0.0f : f2, (i5 & 8) != 0 ? 0.0f : f3, (i5 & 16) != 0 ? 0.0f : f4, (i5 & 32) != 0 ? 0.0f : f5, (i5 & 64) != 0 ? 0 : i2, (i5 & 128) != 0 ? 0 : i3, (i5 & 256) != 0 ? 0 : i4, (i5 & 512) != 0 ? 0.0f : f6, (i5 & 1024) == 0 ? f7 : 0.0f, (i5 & 2048) == 0 ? z : false);
    }
}
