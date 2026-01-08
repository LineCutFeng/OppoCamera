package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class efc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3662a;

    public /* synthetic */ efc(int i) {
        this.f3662a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f3662a) {
            case 0:
                return MaterialDynamicColors.lambda$outlineVariant$45((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.lambda$outline$43((DynamicScheme) obj);
            case 2:
                return ImmutableList.copyOf((Collection) ((List) obj));
            default:
                return ((ImmutableMap.Builder) obj).buildOrThrow();
        }
    }
}
