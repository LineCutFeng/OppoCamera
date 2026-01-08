package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableMap;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class e4d implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3538a;

    public /* synthetic */ e4d(int i) {
        this.f3538a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f3538a) {
            case 0:
                return ImmutableMap.builder();
            default:
                return MasterWatermarkElementProcessor.lambda$setLocationText$16();
        }
    }
}
