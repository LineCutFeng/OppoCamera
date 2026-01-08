package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bgc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2356a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ bgc(MaterialDynamicColors materialDynamicColors, int i) {
        this.f2356a = i;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f2356a;
        MaterialDynamicColors materialDynamicColors = this.b;
        switch (i) {
            case 0:
                return materialDynamicColors.highestSurface((DynamicScheme) obj);
            default:
                return materialDynamicColors.lambda$onSecondaryFixedVariant$130((DynamicScheme) obj);
        }
    }
}
