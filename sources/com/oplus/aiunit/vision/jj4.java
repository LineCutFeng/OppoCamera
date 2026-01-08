package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableMap;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jj4 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5919a;

    public /* synthetic */ jj4(int i) {
        this.f5919a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f5919a) {
            case 0:
                return new ImmutableMap.Builder();
            default:
                return MasterWatermarkJsonReader.b();
        }
    }
}
