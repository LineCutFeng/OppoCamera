package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import com.oplus.aiunit.vision.a3a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: AIEliminateConfigInterceptor.kt */
/* loaded from: classes10.dex */
public final class y9 extends um1<Bundle> {
    public final Context e;
    public final RectF f;
    public final Lazy g = LazyKt.lazy(b.INSTANCE);
    public final Lazy h = LazyKt.lazy(e.INSTANCE);
    public final Lazy i = LazyKt.lazy(c.INSTANCE);
    public final Lazy j = LazyKt.lazy(d.INSTANCE);
    public final Lazy k = LazyKt.lazy(new f(this));

    /* compiled from: AIEliminateConfigInterceptor.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.entrance.AIEliminateConfigInterceptor$createAlert$1", f = "AIEliminateConfigInterceptor.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ y9 this$0;

        /* compiled from: AIEliminateConfigInterceptor.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.entrance.AIEliminateConfigInterceptor$createAlert$1$1", f = "AIEliminateConfigInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.y9$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0584a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ long $startTime;
            int label;
            final /* synthetic */ y9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0584a(long j, y9 y9Var, Continuation<? super C0584a> continuation) {
                super(2, continuation);
                this.$startTime = j;
                this.this$0 = y9Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0584a(this.$startTime, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    StringBuilder b = kj1.b(obj, "[createAlert] config is available, cost time:");
                    long j = this.$startTime;
                    kg8 kg8 = kg8.f6299a;
                    b.append(System.currentTimeMillis() - j);
                    b.append("ms, do next action");
                    kg8.K("AIEliminateConfigInterceptor", b.toString(), null);
                    y9 y9Var = this.this$0;
                    a3a.a<D> aVar = y9Var.f10877a;
                    if (aVar != 0) {
                        aVar.a(y9Var.b, y9Var.d);
                    }
                    y2a y2a = this.this$0.c;
                    if (y2a == null) {
                        return null;
                    }
                    y2a.dismiss();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0584a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(y9 y9Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = y9Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long currentTimeMillis = System.currentTimeMillis();
                if (!((Boolean) this.this$0.g.getValue()).booleanValue()) {
                    mh.a(this.this$0.e);
                }
                if (!((Boolean) this.this$0.h.getValue()).booleanValue()) {
                    mh.d(this.this$0.e);
                }
                if (!((Boolean) this.this$0.i.getValue()).booleanValue() || !((Boolean) this.this$0.j.getValue()).booleanValue()) {
                    mh.b(this.this$0.e);
                }
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                C0584a aVar = new C0584a(currentTimeMillis, this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIEliminateConfigInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.a("ai_eliminate_detect_state"));
        }
    }

    /* compiled from: AIEliminateConfigInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.a("is_need_download_ai_eliminate"));
        }
    }

    /* compiled from: AIEliminateConfigInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.a("is_need_update_passers_eliminate"));
        }
    }

    /* compiled from: AIEliminateConfigInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.a("is_support_passers_eliminate"));
        }
    }

    /* compiled from: AIEliminateConfigInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<a> {
        final /* synthetic */ y9 this$0;

        /* compiled from: AIEliminateConfigInterceptor.kt */
        /* loaded from: classes10.dex */
        public static final class a implements y2a {

            /* renamed from: a  reason: collision with root package name */
            public final jkd f12457a;

            public a(y9 y9Var) {
                this.f12457a = new jkd(y9Var.e, y9Var.f, 0, 4);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void dismiss() {
                kg8.e("AIEliminateConfigInterceptor", "[dismiss] hide loading dialog", null);
                this.f12457a.a(0);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void show() {
                kg8.e("AIEliminateConfigInterceptor", "[show] show loading dialog", null);
                this.f12457a.e(0);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final int type() {
                return -1;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(y9 y9Var) {
            super(0);
            this.this$0 = y9Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: AIEliminateConfigInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isIntercept;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z) {
            super(0);
            this.$isIntercept = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldIntercept] isIntercept:" + this.$isIntercept;
        }
    }

    public y9(Context context, RectF rectF) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rectF, "displayRectF");
        this.e = context;
        this.f = rectF;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean z;
        if (!((Boolean) this.g.getValue()).booleanValue() || !((Boolean) this.h.getValue()).booleanValue() || !((Boolean) this.i.getValue()).booleanValue() || !((Boolean) this.j.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        kg8.i("AIEliminateConfigInterceptor", new g(z2), 2);
        return z2;
    }

    @Override // com.oplus.aiunit.vision.a3a
    @SuppressLint({"SuspiciousIndentation"})
    public final y2a c() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, null), 2, null);
        return (f.a) this.k.getValue();
    }
}
