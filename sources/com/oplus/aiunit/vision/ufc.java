package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ufc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10789a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ ufc(MaterialDynamicColors materialDynamicColors, int i) {
        this.f10789a = i;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f10789a;
        MaterialDynamicColors materialDynamicColors = this.b;
        switch (i) {
            case 0:
                return materialDynamicColors.highestSurface((DynamicScheme) obj);
            default:
                return materialDynamicColors.lambda$onSecondaryContainer$78((DynamicScheme) obj);
        }
    }
}
