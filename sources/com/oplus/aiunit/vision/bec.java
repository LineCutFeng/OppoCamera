package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2331a;

    public /* synthetic */ bec(int i) {
        this.f2331a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f2331a) {
            case 0:
                return MaterialDynamicColors.lambda$primaryPaletteKeyColor$1((DynamicScheme) obj);
            default:
                return ((DynamicScheme) obj).tertiaryPalette;
        }
    }
}
