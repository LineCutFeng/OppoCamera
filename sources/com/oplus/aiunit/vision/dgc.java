package com.oplus.aiunit.vision;

import android.net.Uri;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.auto.common.BasicAnnotationProcessor;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class dgc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3261a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dgc(Object obj, int i) {
        this.f3261a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f3261a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).lambda$tertiary$81((DynamicScheme) obj);
            case 1:
                return BasicAnnotationProcessor.c((BasicAnnotationProcessor) obj2, (BasicAnnotationProcessor.Step) obj);
            default:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (Uri) function1.invoke(obj);
        }
    }
}
