package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class afc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1911a;

    public /* synthetic */ afc(int i) {
        this.f1911a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1911a) {
            case 0:
                return MaterialDynamicColors.lambda$onPrimaryFixed$110((DynamicScheme) obj);
            default:
                return MaterialDynamicColors.lambda$surfaceDim$18((DynamicScheme) obj);
        }
    }
}
