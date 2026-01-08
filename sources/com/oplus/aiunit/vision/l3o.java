package com.oplus.aiunit.vision;

import java.lang.ref.WeakReference;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class l3o implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6606a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l3o(Object obj, int i) {
        this.f6606a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f6606a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (WeakReference) function1.invoke(obj);
            default:
                return IOStream.lambda$flatMapToInt$8((IOFunction) obj2, obj);
        }
    }
}
