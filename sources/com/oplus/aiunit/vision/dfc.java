package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.common.collect.ImmutableBiMap;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class dfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3247a;

    public /* synthetic */ dfc(int i) {
        this.f3247a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f3247a) {
            case 0:
                return MaterialDynamicColors.G1((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.s((DynamicScheme) obj);
            case 2:
                return ((ImmutableBiMap.Builder) obj).build();
            default:
                return String.valueOf((Integer) obj);
        }
    }
}
