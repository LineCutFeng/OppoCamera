package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class uec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10774a;

    public /* synthetic */ uec(int i) {
        this.f10774a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10774a) {
            case 0:
                return MaterialDynamicColors.lambda$textSecondaryAndTertiaryInverse$155((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.lambda$onError$95((DynamicScheme) obj);
            default:
                return ((DynamicScheme) obj).secondaryPalette;
        }
    }
}
