package com.oplus.aiunit.vision;

import com.oplus.interconnect.share.sdk.data.TaskResult;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ze0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12962a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ze0(Object obj, int i) {
        this.f12962a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f12962a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
            case 1:
                Function1 function12 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return (TaskResult) function12.invoke(obj);
            default:
                return IOStream.lambda$flatMap$6((IOFunction) obj2, obj);
        }
    }
}
