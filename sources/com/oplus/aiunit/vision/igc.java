package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.common.collect.ImmutableTable;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class igc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5483a;

    public /* synthetic */ igc(int i) {
        this.f5483a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5483a) {
            case 0:
                return MaterialDynamicColors.lambda$surfaceBright$20((DynamicScheme) obj);
            default:
                return ((ImmutableTable.Builder) obj).build();
        }
    }
}
