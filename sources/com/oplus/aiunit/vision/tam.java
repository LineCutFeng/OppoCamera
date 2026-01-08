package com.oplus.aiunit.vision;

import android.icu.text.SimpleDateFormat;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.Locale;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class tam implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10266a;

    public /* synthetic */ tam(int i) {
        this.f10266a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f10266a) {
            case 0:
                return new SimpleDateFormat("HH", Locale.ENGLISH);
            default:
                return MasterWatermarkElementProcessor.lambda$processInnerElements$13();
        }
    }
}
