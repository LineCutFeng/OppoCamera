package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ucc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10751a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ ucc(MaterialDynamicColors materialDynamicColors, int i) {
        this.f10751a = i;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f10751a;
        MaterialDynamicColors materialDynamicColors = this.b;
        switch (i) {
            case 0:
                return materialDynamicColors.highestSurface((DynamicScheme) obj);
            case 1:
                return materialDynamicColors.lambda$onSecondary$72((DynamicScheme) obj);
            default:
                return materialDynamicColors.lambda$errorContainer$99((DynamicScheme) obj);
        }
    }
}
