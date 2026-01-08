package com.oplus.aiunit.vision;

import com.oplus.interconnect.share.sdk.data.ResultCode;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class af0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1904a;
    public final /* synthetic */ Object b;

    public /* synthetic */ af0(Object obj, int i) {
        this.f1904a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f1904a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
            default:
                wgl wgl = (wgl) obj2;
                Throwable th = (Throwable) obj;
                Intrinsics.checkNotNullParameter(wgl, "this$0");
                kg8.l("SuperSharingAbility", 3, "[on] register share error=" + th.getMessage(), th);
                wgl.e.set(null);
                return new TaskResult(ResultCode.INTERNAL_ERROR.getValue());
        }
    }
}
