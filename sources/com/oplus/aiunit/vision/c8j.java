package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RuntimeShaderAnimator.kt */
/* loaded from: classes4.dex */
public final class c8j implements h5a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a8j f2683a;

    public c8j(a8j a8j) {
        this.f2683a = a8j;
    }

    @Override // com.oplus.aiunit.vision.h5a
    public final void a(Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "value");
        Object obj = objArr[2];
        boolean z = obj instanceof Float;
        a8j a8j = this.f2683a;
        if (z || (obj instanceof Integer)) {
            Object obj2 = objArr[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            a8j.j((String) obj2, objArr[2]);
        } else if (obj instanceof float[]) {
            Object obj3 = objArr[1];
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            Object obj4 = objArr[2];
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.FloatArray");
            Float[] typedArray = ArraysKt.toTypedArray((float[]) obj4);
            a8j.j((String) obj3, Arrays.copyOf(typedArray, typedArray.length));
        }
    }
}
