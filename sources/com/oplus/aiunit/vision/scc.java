package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.common.collect.ImmutableListMultimap;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class scc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9846a;

    public /* synthetic */ scc(int i) {
        this.f9846a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f9846a) {
            case 0:
                return ((DynamicScheme) obj).secondaryPalette;
            case 1:
                return ((DynamicScheme) obj).secondaryPalette;
            case 2:
                return MaterialDynamicColors.lambda$errorContainer$98((DynamicScheme) obj);
            default:
                return ((ImmutableListMultimap.Builder) obj).build();
        }
    }
}
