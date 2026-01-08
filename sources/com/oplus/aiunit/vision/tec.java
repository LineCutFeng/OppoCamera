package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10315a;

    public /* synthetic */ tec(int i) {
        this.f10315a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10315a) {
            case 0:
                return MaterialDynamicColors.lambda$textPrimaryInverse$153((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.lambda$background$11((DynamicScheme) obj);
            default:
                return lda.b(".", (String) obj);
        }
    }
}
