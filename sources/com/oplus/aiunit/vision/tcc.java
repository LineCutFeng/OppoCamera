package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tcc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10288a;

    public /* synthetic */ tcc(int i) {
        this.f10288a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10288a) {
            case 0:
                return MaterialDynamicColors.lambda$secondaryFixed$118((DynamicScheme) obj);
            default:
                return MaterialDynamicColors.lambda$onSecondary$71((DynamicScheme) obj);
        }
    }
}
