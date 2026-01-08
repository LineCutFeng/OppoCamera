package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Future;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoBgTaskDispatcher.kt */
/* loaded from: classes9.dex */
public final class t6f extends itl<s6f<?>> {
    public final t5o i;

    /* compiled from: PhotoBgTaskDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class a implements wd8, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f10229a;

        public a(u6f u6f) {
            Intrinsics.checkNotNullParameter(u6f, "function");
            this.f10229a = u6f;
        }

        @Override // com.oplus.aiunit.vision.wd8
        public final /* synthetic */ void a(Future future) {
            this.f10229a.invoke(future);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof wd8) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f10229a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10229a;
        }

        public final int hashCode() {
            return this.f10229a.hashCode();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t6f(jwh jwh, iwh iwh) {
        super("PhotoBgTaskDispatcher", jwh, new Handler(Looper.getMainLooper()));
        Intrinsics.checkNotNullParameter(jwh, "taskManager");
        Intrinsics.checkNotNullParameter(iwh, "session");
        this.i = iwh;
    }

    @Override // com.oplus.aiunit.vision.itl
    public final boolean b() {
        if (this.f) {
            return false;
        }
        if (this.i.e.b.get() < 1) {
            return true;
        }
        e(100);
        return false;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.coa] */
    @Override // com.oplus.aiunit.vision.itl
    public final void g(s6f<?> s6f) {
        s6f<?> s6f2 = s6f;
        Intrinsics.checkNotNullParameter(s6f2, "task");
        a aVar = new a(new u6f(this));
        this.i.i((ecb) s6f2.c.getValue(), aVar);
    }
}
