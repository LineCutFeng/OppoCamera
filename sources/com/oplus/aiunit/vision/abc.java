package com.oplus.aiunit.vision;

import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.function.Supplier;
import org.apache.commons.io.file.PathUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class abc implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1851a;

    public /* synthetic */ abc(int i) {
        this.f1851a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f1851a) {
            case 0:
                return MasterWatermarkElementProcessor.lambda$setTextPaint$17();
            default:
                return PathUtils.getTempDirectory();
        }
    }
}
