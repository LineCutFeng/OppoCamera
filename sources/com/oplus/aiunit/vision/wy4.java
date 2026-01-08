package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.zxi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: CropRectSet.kt */
@SourceDebugExtension({"SMAP\nCropRectSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CropRectSet.kt\ncom/oplus/gallery/foundation/ui/autocrop/CropRect\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,234:1\n337#2:235\n*S KotlinDebug\n*F\n+ 1 CropRectSet.kt\ncom/oplus/gallery/foundation/ui/autocrop/CropRect\n*L\n209#1:235\n*E\n"})
/* loaded from: classes9.dex */
public final class wy4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f11904a;
    public final Rect b;
    public final int c;
    public final int d;

    public wy4(int i, Rect rect, String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f11904a = str;
        this.b = rect;
        this.c = i;
        this.d = i2;
    }

    public final RectF a(int i) {
        boolean z;
        zxi.a aVar;
        int i2 = i % 360;
        if (i2 < 0) {
            i2 += 360;
        }
        int i3 = this.c;
        int i4 = this.d;
        if (i2 != 0) {
            if (i2 != 90) {
                if (i2 != 180) {
                    if (i2 != 270) {
                        if (i2 != 360) {
                            kg8.o("CropRect", "getPercentRectF. unSupport degrees.", null);
                            return null;
                        }
                    }
                }
            }
            i4 = i3;
            i3 = i4;
        }
        RectF rectF = new RectF(this.b);
        float f = (float) i;
        float f2 = ((float) this.c) / 2.0f;
        float f3 = ((float) this.d) / 2.0f;
        zxi zxi = rgc.f9469a;
        Intrinsics.checkNotNullParameter(rectF, MapBundleKey.MapObjKey.OBJ_SRC);
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            z = true;
        } else {
            z = false;
        }
        zxi zxi2 = rgc.f9469a;
        synchronized (zxi2.f13179a) {
            if (zxi2.f13179a.empty()) {
                aVar = new zxi.a();
                aVar.f13180a = zxi2;
                aVar.b.reset();
            } else {
                aVar = zxi2.f13179a.pop();
                Intrinsics.checkNotNullExpressionValue(aVar, "pop(...)");
                aVar.b.reset();
            }
            Unit unit = Unit.INSTANCE;
        }
        zxi.a aVar2 = aVar;
        if (z) {
            aVar2.b.setRotate(f);
        } else {
            aVar2.b.setRotate(f, f2, f3);
        }
        aVar2.b.mapRect(rectF);
        zxi zxi3 = aVar2.f13180a;
        if (zxi3 != null) {
            synchronized (zxi3.f13179a) {
                zxi3.f13179a.push(aVar2);
            }
        }
        rectF.offset(((float) (i3 - this.c)) / 2.0f, ((float) (i4 - this.d)) / 2.0f);
        float f4 = (float) i3;
        float f5 = (float) i4;
        return new RectF(rectF.left / f4, rectF.top / f5, rectF.right / f4, rectF.bottom / f5);
    }

    public final Rect b(int i, int i2, int i3) {
        RectF a2 = a(i3);
        if (a2 == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(a2, "percentCropRect");
        float f = (float) i;
        float f2 = (float) i2;
        return new Rect(RangesKt.coerceAtLeast(MathKt.roundToInt(a2.left * f), 0), RangesKt.coerceAtLeast(MathKt.roundToInt(a2.top * f2), 0), RangesKt.coerceAtMost(MathKt.roundToInt(a2.right * f), i), RangesKt.coerceAtMost(MathKt.roundToInt(a2.bottom * f2), i2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy4)) {
            return false;
        }
        wy4 wy4 = (wy4) obj;
        if (Intrinsics.areEqual(this.f11904a, wy4.f11904a) && Intrinsics.areEqual(this.b, wy4.b) && this.c == wy4.c && this.d == wy4.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, vm2.a(this.b, this.f11904a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11904a);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        Rect rect = this.b;
        sb.append(rect.left);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb.append(rect.top);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb.append(rect.right);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb.append(rect.bottom);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb.append(this.c);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb.append(this.d);
        return sb.toString();
    }
}
