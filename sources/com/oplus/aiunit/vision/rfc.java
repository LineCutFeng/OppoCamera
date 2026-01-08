package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class rfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9449a;

    public /* synthetic */ rfc(int i) {
        this.f9449a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f9449a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return MaterialDynamicColors.lambda$tertiaryPaletteKeyColor$5((DynamicScheme) obj);
            case 2:
                return ((List) obj).stream();
            default:
                return ((List) obj).stream();
        }
    }
}
