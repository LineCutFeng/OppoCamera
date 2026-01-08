package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.aiunit.vision.q45;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class hgc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5056a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hgc(Object obj, int i) {
        this.f5056a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f5056a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return MaterialDynamicColors.w0((MaterialDynamicColors) obj2, (DynamicScheme) obj);
            default:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (q45.a) function1.invoke(obj);
        }
    }
}
