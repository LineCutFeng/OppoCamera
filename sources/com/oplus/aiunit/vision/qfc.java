package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class qfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8971a;

    public /* synthetic */ qfc(int i) {
        this.f8971a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8971a) {
            case 0:
                return MaterialDynamicColors.lambda$secondary$68((DynamicScheme) obj);
            case 1:
                return ((DynamicScheme) obj).neutralVariantPalette;
            default:
                return ((DictConfig) obj).getDictName();
        }
    }
}
