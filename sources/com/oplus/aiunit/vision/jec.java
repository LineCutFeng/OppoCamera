package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oua.classifier.postprocess.b;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5865a;

    public /* synthetic */ jec(int i) {
        this.f5865a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5865a) {
            case 0:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 1:
                return ((DynamicScheme) obj).errorPalette;
            case 2:
                return MaterialDynamicColors.lambda$textPrimaryInverseDisableOnly$157((DynamicScheme) obj);
            default:
                return b.a((String) obj);
        }
    }
}
