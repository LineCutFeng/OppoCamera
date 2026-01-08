package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.Map;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11201a;

    public /* synthetic */ vdc(int i) {
        this.f11201a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f11201a) {
            case 0:
                return MaterialDynamicColors.lambda$surfaceTint$51((DynamicScheme) obj);
            default:
                return (String) ((Map.Entry) obj).getKey();
        }
    }
}
