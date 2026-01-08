package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rt3 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9612a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rt3(Object obj, int i) {
        this.f9612a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f9612a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (fu3) function1.invoke(obj);
            case 1:
                Function1 function12 = (Function1) obj2;
                ixb ixb = ixb.f5668a;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return (List) function12.invoke(obj);
            default:
                return ((MaterialDynamicColors) obj2).lambda$onPrimary$57((DynamicScheme) obj);
        }
    }
}
