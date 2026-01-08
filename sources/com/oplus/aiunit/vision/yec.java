package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.common.collect.ImmutableMap;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class yec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12525a;

    public /* synthetic */ yec(int i) {
        this.f12525a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12525a) {
            case 0:
                return MaterialDynamicColors.G((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.g((DynamicScheme) obj);
            case 2:
                return ((ImmutableMap.Builder) obj).build();
            case 3:
                return String.valueOf((Integer) obj);
            default:
                return MasterWatermarkElementProcessor.z((String) obj);
        }
    }
}
