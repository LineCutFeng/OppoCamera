package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBgTask.kt */
/* loaded from: classes9.dex */
public abstract class s6f<Result> implements aja {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super Result, Unit> f9777a;
    public boolean b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: PhotoBgTask.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ecb<Result>> {
        final /* synthetic */ s6f<Result> this$0;

        /* compiled from: PhotoBgTask.kt */
        /* renamed from: com.oplus.aiunit.vision.s6f$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0449a extends Lambda implements Function0<String> {
            final /* synthetic */ s6f<Result> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0449a(s6f<Result> s6f) {
                super(0);
                this.this$0 = s6f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "call isCancelled:" + this.this$0.b;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(s6f<Result> s6f) {
            super(0);
            this.this$0 = s6f;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.s6f */
        /* JADX WARN: Multi-variable type inference failed */
        /* access modifiers changed from: private */
        public static final Object invoke$lambda$0(s6f s6f, fcb fcb) {
            Object obj;
            Intrinsics.checkNotNullParameter(s6f, "this$0");
            Intrinsics.checkNotNullParameter(fcb, "it");
            kg8.i(s6f.a(), new C0449a(s6f), 2);
            if (s6f.b) {
                obj = null;
            } else {
                obj = s6f.d();
            }
            s6f.c(obj);
            Function1<? super Result, Unit> function1 = s6f.f9777a;
            if (function1 != null) {
                function1.invoke(obj);
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ecb<Result> invoke() {
            return new r6f(this.this$0);
        }
    }

    public abstract String a();

    public abstract Result d();

    public void c(Result result) {
    }
}
