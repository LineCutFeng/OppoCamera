package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class zdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12953a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ zdc(MaterialDynamicColors materialDynamicColors, int i) {
        this.f12953a = i;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f12953a;
        MaterialDynamicColors materialDynamicColors = this.b;
        switch (i) {
            case 0:
                return materialDynamicColors.lambda$inversePrimary$66((DynamicScheme) obj);
            default:
                return materialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    }
}
