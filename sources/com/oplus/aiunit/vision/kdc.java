package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class kdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6269a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kdc(Object obj, int i) {
        this.f6269a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f6269a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).lambda$secondaryFixedDim$122((DynamicScheme) obj);
            case 1:
                return ((MaterialDynamicColors) obj2).lambda$onSecondaryContainer$77((DynamicScheme) obj);
            default:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (String) function1.invoke(obj);
        }
    }
}
