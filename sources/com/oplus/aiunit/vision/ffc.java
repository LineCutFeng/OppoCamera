package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.common.collect.ImmutableSortedMap;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ffc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4112a;

    public /* synthetic */ ffc(int i) {
        this.f4112a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4112a) {
            case 0:
                return ((DynamicScheme) obj).secondaryPalette;
            case 1:
                return MaterialDynamicColors.lambda$onSecondaryFixedVariant$128((DynamicScheme) obj);
            case 2:
                return ((ImmutableSortedMap.Builder) obj).buildOrThrow();
            default:
                return ((DictConfig) obj).getDictName();
        }
    }
}
