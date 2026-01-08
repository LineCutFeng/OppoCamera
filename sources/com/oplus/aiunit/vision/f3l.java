package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: SpecialCallServerStub.kt */
/* loaded from: classes6.dex */
public final class f3l implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public String f3954a = "";
    public final Lazy b = LazyKt.lazy(new b(this));
    public final qx9 c;

    /* compiled from: SpecialCallServerStub.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function1<String, String> {
        final /* synthetic */ Request $request$inlined;
        final /* synthetic */ Response $this_apply$inlined;
        final /* synthetic */ f3l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Response response, f3l f3l, Request request) {
            super(1);
            this.$this_apply$inlined = response;
            this.this$0 = f3l;
            this.$request$inlined = request;
        }

        public final String invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "headerName");
            return Response.header$default(this.$this_apply$inlined, str, null, 2, null);
        }
    }

    /* compiled from: SpecialCallServerStub.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<j0c> {
        final /* synthetic */ f3l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f3l f3l) {
            super(0);
            this.this$0 = f3l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j0c invoke() {
            qx9 qx9 = this.this$0.c;
            if (qx9 != null) {
                return qx9.h;
            }
            return null;
        }
    }

    public f3l(qx9 qx9) {
        this.c = qx9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0103, code lost:
        if (r1 != null) goto L_0x0107;
     */
    @Override // okhttp3.Interceptor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r13) {
        /*
        // Method dump skipped, instructions count: 517
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f3l.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
