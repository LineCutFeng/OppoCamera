package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.Map;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class yfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12540a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yfc(Object obj, int i) {
        this.f12540a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f12540a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return MaterialDynamicColors.y((MaterialDynamicColors) obj2, (DynamicScheme) obj);
            default:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (Map) function1.invoke(obj);
        }
    }
}
