package com.oplus.aiunit.vision;

import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.chm;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class e5o implements chm.a, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    public static final e5o f3554a = new e5o();

    @Override // com.oplus.aiunit.vision.chm.a
    public final void a(Object obj) {
        q4o q4o = (q4o) obj;
        Intrinsics.checkNotNullParameter(q4o, "p0");
        q4o.d = true;
        q4o.b("reply.failure.timeout");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof chm.a) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, q4o.class, RequestParamConstant.PARAM_KEY_TIME_OUT, "timeout$photopager_release()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
