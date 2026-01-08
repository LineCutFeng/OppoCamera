package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class hfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5044a;

    public /* synthetic */ hfc(int i) {
        this.f5044a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5044a) {
            case 0:
                return MaterialDynamicColors.lambda$surfaceContainer$26((DynamicScheme) obj);
            default:
                return ((DynamicScheme) obj).neutralPalette;
        }
    }
}
