package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.Hct;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.android.material.color.utilities.TemperatureCache;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11236a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vfc(Object obj, int i) {
        this.f11236a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f11236a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).lambda$tertiaryFixedDim$136((DynamicScheme) obj);
            case 1:
                return ((TemperatureCache) obj2).lambda$getHctsByTemp$0((Hct) obj);
            default:
                Function1 function1 = (Function1) obj2;
                int i2 = bf0.x;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
        }
    }
}
