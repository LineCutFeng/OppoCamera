package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10327a;

    public /* synthetic */ tfc(int i) {
        this.f10327a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10327a) {
            case 0:
                return MaterialDynamicColors.lambda$tertiaryFixedDim$135((DynamicScheme) obj);
            default:
                return Integer.valueOf(((xt0) obj).f12256a);
        }
    }
}
