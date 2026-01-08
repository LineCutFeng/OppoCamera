package com.oplus.aiunit.vision;

import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.function.Supplier;
import org.apache.commons.io.file.PathUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class bbc implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2289a;

    public /* synthetic */ bbc(int i) {
        this.f2289a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f2289a) {
            case 0:
                return MasterWatermarkElementProcessor.lambda$setTextPaint$18();
            default:
                return PathUtils.getTempDirectory();
        }
    }
}
