package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableRangeMap;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.ArrayList;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class gj4 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4603a;

    public /* synthetic */ gj4(int i) {
        this.f4603a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f4603a) {
            case 0:
                return ImmutableRangeMap.builder();
            case 1:
                return new ArrayList();
            default:
                return MasterWatermarkElementProcessor.lambda$processElement$0();
        }
    }
}
