package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.HashMap;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class wec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11665a;

    public /* synthetic */ wec(int i) {
        this.f11665a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f11665a) {
            case 0:
                return MaterialDynamicColors.lambda$neutralVariantPaletteKeyColor$9((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.lambda$surfaceContainerHighest$30((DynamicScheme) obj);
            default:
                String str = (String) obj;
                return new HashMap();
        }
    }
}
