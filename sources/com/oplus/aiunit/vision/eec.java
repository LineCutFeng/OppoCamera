package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class eec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3648a;

    public /* synthetic */ eec(int i) {
        this.f3648a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f3648a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            default:
                return MaterialDynamicColors.lambda$tertiary$80((DynamicScheme) obj);
        }
    }
}
