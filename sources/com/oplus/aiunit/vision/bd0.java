package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class bd0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2314a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bd0(Object obj, int i) {
        this.f2314a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f2314a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (cge) function1.invoke(obj);
            case 1:
                Function1 function12 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return (cve) function12.invoke(obj);
            default:
                return ((MaterialDynamicColors) obj2).lambda$tertiaryFixed$133((DynamicScheme) obj);
        }
    }
}
