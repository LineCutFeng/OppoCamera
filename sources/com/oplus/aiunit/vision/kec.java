package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class kec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6279a;

    public /* synthetic */ kec(int i) {
        this.f6279a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f6279a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                return MaterialDynamicColors.lambda$textHintInverse$161((DynamicScheme) obj);
            case 2:
                return ((List) obj).stream();
            default:
                return (qlc) obj;
        }
    }
}
