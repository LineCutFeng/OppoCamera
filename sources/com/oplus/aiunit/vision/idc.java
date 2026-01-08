package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.common.collect.ImmutableMap;
import com.oplus.gallery.searchpage.SearchResultFragment;
import java.util.LinkedHashMap;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class idc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5454a;

    public /* synthetic */ idc(int i) {
        this.f5454a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5454a) {
            case 0:
                return MaterialDynamicColors.lambda$secondaryFixedDim$121((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.lambda$controlHighlight$151((DynamicScheme) obj);
            case 2:
                return MaterialDynamicColors.lambda$surfaceVariant$34((DynamicScheme) obj);
            case 3:
                return ImmutableMap.copyOf((LinkedHashMap) obj);
            default:
                int i = SearchResultFragment.E0;
                return String.valueOf(((rlj) obj).b);
        }
    }
}
