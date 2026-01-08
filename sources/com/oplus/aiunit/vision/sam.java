package com.oplus.aiunit.vision;

import android.icu.text.SimpleDateFormat;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.Locale;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class sam implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9828a;

    public /* synthetic */ sam(int i) {
        this.f9828a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f9828a) {
            case 0:
                return new SimpleDateFormat("HH", Locale.getDefault());
            default:
                return MasterWatermarkElementProcessor.lambda$processImage$6();
        }
    }
}
