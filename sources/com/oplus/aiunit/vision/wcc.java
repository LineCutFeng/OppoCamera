package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.common.collect.ImmutableSortedSet;
import java.nio.file.Path;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class wcc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11648a;

    public /* synthetic */ wcc(int i) {
        this.f11648a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f11648a) {
            case 0:
                return ((DynamicScheme) obj).secondaryPalette;
            case 1:
                return MaterialDynamicColors.lambda$onTertiaryFixed$138((DynamicScheme) obj);
            case 2:
                return MaterialDynamicColors.lambda$onTertiaryFixedVariant$142((DynamicScheme) obj);
            case 3:
                return ((ImmutableSortedSet.Builder) obj).build();
            default:
                return ((Path) obj).toString();
        }
    }
}
