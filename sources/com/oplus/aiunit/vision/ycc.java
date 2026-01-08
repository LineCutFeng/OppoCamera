package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oua.util.MemoryMonitor;
import java.util.Map;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ycc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12494a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ycc(Object obj, int i) {
        this.f12494a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f12494a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).lambda$onSecondaryFixed$125((DynamicScheme) obj);
            case 1:
                return ((MaterialDynamicColors) obj2).lambda$onTertiaryFixed$140((DynamicScheme) obj);
            case 2:
                return ((MaterialDynamicColors) obj2).lambda$onTertiaryFixedVariant$144((DynamicScheme) obj);
            default:
                return MemoryMonitor.lambda$mergeMemoryData$2((Map) obj2, (Map.Entry) obj);
        }
    }
}
