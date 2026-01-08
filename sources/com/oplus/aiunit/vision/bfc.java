package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2341a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bfc(Object obj, int i) {
        this.f2341a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f2341a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).lambda$onPrimaryFixed$111((DynamicScheme) obj);
            case 1:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
            default:
                return ((IOFunction) obj2).lambda$asFunction$4(obj);
        }
    }
}
