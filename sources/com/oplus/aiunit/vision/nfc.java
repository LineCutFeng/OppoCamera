package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class nfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7579a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ nfc(MaterialDynamicColors materialDynamicColors, int i) {
        this.f7579a = i;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f7579a;
        MaterialDynamicColors materialDynamicColors = this.b;
        switch (i) {
            case 0:
                return materialDynamicColors.lambda$onTertiary$84((DynamicScheme) obj);
            default:
                return materialDynamicColors.lambda$onPrimaryContainer$63((DynamicScheme) obj);
        }
    }
}
