package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import java.util.ArrayList;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class adc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1876a;

    public /* synthetic */ adc(int i) {
        this.f1876a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1876a) {
            case 0:
                return ((DynamicScheme) obj).errorPalette;
            case 1:
                return MaterialDynamicColors.lambda$onTertiary$83((DynamicScheme) obj);
            case 2:
                return ((DictConfig) obj).getDictName();
            default:
                String str = (String) obj;
                return new ArrayList();
        }
    }
}
