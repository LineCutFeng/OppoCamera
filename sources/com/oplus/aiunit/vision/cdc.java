package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2738a;

    public /* synthetic */ cdc(int i) {
        this.f2738a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f2738a) {
            case 0:
                return MaterialDynamicColors.lambda$primaryContainer$59((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.lambda$surfaceContainerLow$24((DynamicScheme) obj);
            default:
                return MaterialDynamicColors.lambda$inverseOnSurface$40((DynamicScheme) obj);
        }
    }
}
