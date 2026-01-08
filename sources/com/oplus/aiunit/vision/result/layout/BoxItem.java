package com.oplus.aiunit.vision.result.layout;

import android.graphics.RectF;
import com.oplus.aiunit.vision.k3f;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.rd5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayoutAnalysisResult.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J_\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007HÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/result/layout/BoxItem;", "", "labelId", "", "rect", "Landroid/graphics/RectF;", "area", "", "filterIf", "", "subBoxIds", "", "score", "height", "width", "(ILandroid/graphics/RectF;DZLjava/util/List;DDD)V", "getArea", "()D", "getFilterIf", "()Z", "getHeight", "getLabelId", "()I", "getRect", "()Landroid/graphics/RectF;", "getScore", "getSubBoxIds", "()Ljava/util/List;", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class BoxItem {

    /* renamed from: a  reason: collision with root package name */
    public final int f9413a;
    public final RectF b;
    public final double c;
    public final boolean d;
    public final List<Integer> e;
    public final double f;
    public final double g;
    public final double h;

    public BoxItem(int i, RectF rectF, double d, boolean z, List<Integer> list, double d2, double d3, double d4) {
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Intrinsics.checkNotNullParameter(list, "subBoxIds");
        this.f9413a = i;
        this.b = rectF;
        this.c = d;
        this.d = z;
        this.e = list;
        this.f = d2;
        this.g = d3;
        this.h = d4;
    }

    public static /* synthetic */ BoxItem copy$default(BoxItem boxItem, int i, RectF rectF, double d, boolean z, List list, double d2, double d3, double d4, int i2, Object obj) {
        int i3;
        RectF rectF2;
        double d5;
        boolean z2;
        List list2;
        double d6;
        double d7;
        double d8;
        if ((i2 & 1) != 0) {
            i3 = boxItem.f9413a;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            rectF2 = boxItem.b;
        } else {
            rectF2 = rectF;
        }
        if ((i2 & 4) != 0) {
            d5 = boxItem.c;
        } else {
            d5 = d;
        }
        if ((i2 & 8) != 0) {
            z2 = boxItem.d;
        } else {
            z2 = z;
        }
        if ((i2 & 16) != 0) {
            list2 = boxItem.e;
        } else {
            list2 = list;
        }
        if ((i2 & 32) != 0) {
            d6 = boxItem.f;
        } else {
            d6 = d2;
        }
        if ((i2 & 64) != 0) {
            d7 = boxItem.g;
        } else {
            d7 = d3;
        }
        if ((i2 & 128) != 0) {
            d8 = boxItem.h;
        } else {
            d8 = d4;
        }
        return boxItem.copy(i3, rectF2, d5, z2, list2, d6, d7, d8);
    }

    public final int component1() {
        return this.f9413a;
    }

    public final RectF component2() {
        return this.b;
    }

    public final double component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final List<Integer> component5() {
        return this.e;
    }

    public final double component6() {
        return this.f;
    }

    public final double component7() {
        return this.g;
    }

    public final double component8() {
        return this.h;
    }

    public final BoxItem copy(int i, RectF rectF, double d, boolean z, List<Integer> list, double d2, double d3, double d4) {
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Intrinsics.checkNotNullParameter(list, "subBoxIds");
        return new BoxItem(i, rectF, d, z, list, d2, d3, d4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxItem)) {
            return false;
        }
        BoxItem boxItem = (BoxItem) obj;
        if (this.f9413a == boxItem.f9413a && Intrinsics.areEqual(this.b, boxItem.b) && Double.compare(this.c, boxItem.c) == 0 && this.d == boxItem.d && Intrinsics.areEqual(this.e, boxItem.e) && Double.compare(this.f, boxItem.f) == 0 && Double.compare(this.g, boxItem.g) == 0 && Double.compare(this.h, boxItem.h) == 0) {
            return true;
        }
        return false;
    }

    public final double getArea() {
        return this.c;
    }

    public final boolean getFilterIf() {
        return this.d;
    }

    public final double getHeight() {
        return this.g;
    }

    public final int getLabelId() {
        return this.f9413a;
    }

    public final RectF getRect() {
        return this.b;
    }

    public final double getScore() {
        return this.f;
    }

    public final List<Integer> getSubBoxIds() {
        return this.e;
    }

    public final double getWidth() {
        return this.h;
    }

    public int hashCode() {
        int hashCode = this.b.hashCode();
        return Double.hashCode(this.h) + k3f.a(this.g, k3f.a(this.f, ra3.a(this.e, rd5.a(this.d, k3f.a(this.c, (hashCode + (Integer.hashCode(this.f9413a) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        return "BoxItem(labelId=" + this.f9413a + ", rect=" + this.b + ", area=" + this.c + ", filterIf=" + this.d + ", subBoxIds=" + this.e + ", score=" + this.f + ", height=" + this.g + ", width=" + this.h + ')';
    }
}
