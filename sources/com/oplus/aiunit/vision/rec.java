package com.oplus.aiunit.vision;

import android.util.Size;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class rec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9399a;

    public /* synthetic */ rec(int i) {
        this.f9399a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f9399a) {
            case 0:
                return MaterialDynamicColors.lambda$surfaceContainerLowest$22((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.lambda$surfaceContainerHigh$28((DynamicScheme) obj);
            case 2:
                return ((List) obj).stream();
            default:
                return MasterWatermarkElementProcessor.lambda$processShape$12((Size) obj);
        }
    }
}
