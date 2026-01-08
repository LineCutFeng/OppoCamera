package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oua.util.MemoryMonitor;
import java.util.Map;
import java.util.function.Function;
import org.apache.commons.io.serialization.ValidatingObjectInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class edc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3644a;

    public /* synthetic */ edc(int i) {
        this.f3644a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f3644a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                return Double.valueOf(0.0d);
            case 2:
                return MaterialDynamicColors.lambda$onBackground$13((DynamicScheme) obj);
            case 3:
                return Integer.valueOf(((xt0) obj).f12256a);
            case 4:
                return MemoryMonitor.lambda$parseMemoryData$4((Map.Entry) obj);
            default:
                return ValidatingObjectInputStream.a((Class) obj);
        }
    }
}
