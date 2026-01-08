package com.oplus.aiunit.vision;

import android.net.Uri;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cgc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2787a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cgc(Object obj, int i) {
        this.f2787a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f2787a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).highestSurface((DynamicScheme) obj);
            default:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (Uri) function1.invoke(obj);
        }
    }
}
