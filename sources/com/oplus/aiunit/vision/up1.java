package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.seniorpicked.layout.data.Grid;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: BaseGridFactory.kt */
/* loaded from: classes8.dex */
public abstract class up1 {

    /* renamed from: a  reason: collision with root package name */
    public final List<Integer> f10919a;

    public up1(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "girdTypeList");
        this.f10919a = list;
    }

    public Grid a(float f, float f2, int i) {
        Grid grid;
        if (i == 0) {
            grid = new Grid(0, 1.0f, 1.0f);
        } else if (i != 2) {
            if (i != 3) {
                return new Grid(0, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
            }
            return new Grid(3, 2.0f, 1.0f);
        } else if (Float.compare(f, 0.0f) != 0) {
            float f3 = f2 / f;
            float coerceIn = RangesKt.coerceIn((float) Math.floor((double) f3), 0.5f * f2, f2);
            if (coerceIn / f3 > 0.8f) {
                coerceIn *= 0.8f;
            }
            StringBuilder a2 = d0f.a("makeLargeGrid aspectRatio=", f, ", columnF=", f2, ", screenHeightF=");
            a2.append(f3);
            a2.append(", targetHeightF=");
            a2.append(coerceIn);
            kg8.e("BaseGridFactory", a2.toString(), null);
            return new Grid(2, f2, coerceIn);
        } else {
            kg8.o("BaseGridFactory", "makeLargeGrid aspectRatio=" + f + ",columnF=" + f2, null);
            grid = new Grid(2, 0.0f, 0.0f);
        }
        return grid;
    }
}
