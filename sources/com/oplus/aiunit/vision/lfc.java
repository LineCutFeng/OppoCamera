package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class lfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6747a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ lfc(MaterialDynamicColors materialDynamicColors, int i) {
        this.f6747a = i;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f6747a;
        MaterialDynamicColors materialDynamicColors = this.b;
        switch (i) {
            case 0:
                return materialDynamicColors.lambda$onTertiaryFixed$139((DynamicScheme) obj);
            default:
                return materialDynamicColors.lambda$onTertiaryFixedVariant$143((DynamicScheme) obj);
        }
    }
}
