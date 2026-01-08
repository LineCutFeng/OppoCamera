package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.seniorpicked.layout.data.Grid;
import kotlin.collections.CollectionsKt;

/* compiled from: SixGridFactory.kt */
/* loaded from: classes8.dex */
public final class tsk extends up1 {
    public tsk() {
        super(CollectionsKt.mutableListOf(0, 2, 1, 3, 4, 5, 6));
    }

    @Override // com.oplus.aiunit.vision.up1
    public final Grid a(float f, float f2, int i) {
        if (i == 1) {
            return new Grid(1, (float) Math.floor((double) (0.75f * f2)), f2 / ((float) 2));
        }
        if (i == 4) {
            return new Grid(4, 2.0f, 1.5f);
        }
        if (i == 5) {
            return new Grid(5, 2.0f, 2.0f);
        }
        if (i != 6) {
            return super.a(f, f2, i);
        }
        return new Grid(6, 3.0f, 3.0f);
    }
}
