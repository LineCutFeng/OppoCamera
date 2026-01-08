package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class hec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5033a;

    public /* synthetic */ hec(int i) {
        this.f5033a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5033a) {
            case 0:
                return MaterialDynamicColors.lambda$primaryFixedDim$107((DynamicScheme) obj);
            case 1:
                return ((DynamicScheme) obj).neutralVariantPalette;
            default:
                return ((List) obj).stream();
        }
    }
}
