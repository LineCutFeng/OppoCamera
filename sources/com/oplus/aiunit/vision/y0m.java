package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.seniorpicked.layout.data.Grid;
import kotlin.collections.CollectionsKt;

/* compiled from: ThreeGridFactory.kt */
/* loaded from: classes8.dex */
public class y0m extends up1 {
    public y0m() {
        super(CollectionsKt.mutableListOf(0, 1, 2, 3));
    }

    @Override // com.oplus.aiunit.vision.up1
    public final Grid a(float f, float f2, int i) {
        if (i == 1) {
            return new Grid(1, (float) Math.floor((double) (0.75f * f2)), f2 - ((float) 1));
        }
        return super.a(f, f2, i);
    }
}
