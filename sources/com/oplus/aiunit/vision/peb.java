package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: KeyFrameInterpolator.kt */
/* loaded from: classes9.dex */
public final class peb implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8469a;

    /* compiled from: KeyFrameInterpolator.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static peb a(PointF... pointFArr) {
            Intrinsics.checkNotNullParameter(pointFArr, "keyFrames");
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.add(new PointF(0.0f, 0.0f));
            spreadBuilder.addSpread(pointFArr);
            spreadBuilder.add(new PointF(1.0f, 1.0f));
            return new peb((PointF[]) spreadBuilder.toArray(new PointF[spreadBuilder.size()]));
        }
    }

    public peb(PointF... pointFArr) {
        Intrinsics.checkNotNullParameter(pointFArr, "keyFrames");
        ArrayList arrayList = new ArrayList();
        this.f8469a = arrayList;
        if (pointFArr.length >= 2) {
            CollectionsKt.addAll(arrayList, pointFArr);
            int size = arrayList.size();
            for (int i = 1; i < size; i++) {
                if (((PointF) this.f8469a.get(i)).x <= ((PointF) this.f8469a.get(i - 1)).x) {
                    throw new IllegalArgumentException("Point.x must increase in (0f, 1f).");
                }
            }
            return;
        }
        throw new IllegalArgumentException(cic.a(new StringBuilder("keyFrames.size("), pointFArr.length, ") must >= 2."));
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        boolean z;
        float f2 = 0.0f;
        float floatValue = ((Number) tgc.f(Float.valueOf(f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        if (!Float.isNaN(floatValue)) {
            f2 = floatValue;
        }
        ArrayList arrayList = this.f8469a;
        int size = arrayList.size();
        for (int i = 1; i < size; i++) {
            PointF pointF = (PointF) arrayList.get(i - 1);
            PointF pointF2 = (PointF) arrayList.get(i);
            float f3 = pointF.x;
            float f4 = pointF2.x;
            if (f2 > f4 || f3 > f2) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                float f5 = pointF.y;
                return (((f2 - f3) * (pointF2.y - f5)) / (f4 - f3)) + f5;
            }
        }
        throw new IllegalArgumentException("Invalidate pointList. pointStart=" + ((PointF) CollectionsKt.first((List<? extends Object>) arrayList)).x + ", pointEnd=" + ((PointF) CollectionsKt.last((List<? extends Object>) arrayList)).x);
    }
}
