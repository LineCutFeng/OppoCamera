package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8470a;

    public /* synthetic */ pec(int i) {
        this.f8470a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8470a) {
            case 0:
                return MaterialDynamicColors.lambda$onPrimary$56((DynamicScheme) obj);
            default:
                return ((DynamicScheme) obj).neutralPalette;
        }
    }
}
