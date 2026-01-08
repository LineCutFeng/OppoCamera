package com.oplus.aiunit.vision;

import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.function.Supplier;
import org.apache.commons.io.output.BrokenOutputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class qbc implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8902a;

    public /* synthetic */ qbc(int i) {
        this.f8902a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f8902a) {
            case 0:
                return MasterWatermarkElementProcessor.lambda$processImage$4();
            default:
                return BrokenOutputStream.c();
        }
    }
}
