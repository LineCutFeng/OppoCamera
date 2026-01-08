package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AIUnitURLWaitingInterceptor.kt */
/* loaded from: classes10.dex */
public final class ji extends um1<Bundle> {
    public final Context e;
    public final RectF f;
    public final Lazy g = LazyKt.lazy(new b(this));

    /* compiled from: AIUnitURLWaitingInterceptor.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.entrance.AIUnitURLWaitingInterceptor$createAlert$1", f = "AIUnitURLWaitingInterceptor.kt", i = {0, 0}, l = {83, 85, 93}, m = "invokeSuspend", n = {"startTime", "i"}, s = {"J$0", "I$0"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        long J$0;
        int label;
        final /* synthetic */ ji this$0;

        /* compiled from: AIUnitURLWaitingInterceptor.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.entrance.AIUnitURLWaitingInterceptor$createAlert$1$1", f = "AIUnitURLWaitingInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.ji$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0272a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $i;
            final /* synthetic */ long $startTime;
            int label;
            final /* synthetic */ ji this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0272a(int i, long j, ji jiVar, Continuation<? super C0272a> continuation) {
                super(2, continuation);
                this.$i = i;
                this.$startTime = j;
                this.this$0 = jiVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0272a(this.$i, this.$startTime, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    StringBuilder b = kj1.b(obj, "[createAlert] url is available, index:");
                    b.append(this.$i);
                    b.append(", cost time:");
                    long j = this.$startTime;
                    kg8 kg8 = kg8.f6299a;
                    b.append(System.currentTimeMillis() - j);
                    b.append("ms, do next action");
                    kg8.K("AIUnitURLWaitingInterceptor", b.toString(), null);
                    ji jiVar = this.this$0;
                    a3a.a<D> aVar = jiVar.f10877a;
                    if (aVar != 0) {
                        aVar.a(jiVar.b, jiVar.d);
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
                return ((C0272a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: AIUnitURLWaitingInterceptor.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.entrance.AIUnitURLWaitingInterceptor$createAlert$1$2", f = "AIUnitURLWaitingInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ji this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ji jiVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = jiVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kg8.K("AIUnitURLWaitingInterceptor", "[createAlert] timeout, toast error message", null);
                    y2a y2a = this.this$0.c;
                    if (y2a != null) {
                        y2a.dismiss();
                    }
                    ji jiVar = this.this$0;
                    z2a z2a = jiVar.b;
                    if (z2a != null) {
                        ((b.a) jiVar.g.getValue()).getClass();
                        z2a.a(-1);
                    }
                    kim.c(R$string.verify_captcha_text_load_fail);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ji jiVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = jiVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0038  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x005c  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x005f  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x007a  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x007e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L_0x002d
                if (r1 == r5) goto L_0x0023
                if (r1 == r4) goto L_0x001f
                if (r1 != r3) goto L_0x0017
                kotlin.ResultKt.throwOnFailure(r13)
                goto L_0x0094
            L_0x0017:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L_0x001f:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L_0x0077
            L_0x0023:
                int r1 = r12.I$0
                long r6 = r12.J$0
                kotlin.ResultKt.throwOnFailure(r13)
            L_0x002a:
                r8 = r6
                r7 = r1
                goto L_0x0047
            L_0x002d:
                kotlin.ResultKt.throwOnFailure(r13)
                long r6 = java.lang.System.currentTimeMillis()
                r1 = r5
            L_0x0035:
                r13 = 7
                if (r1 >= r13) goto L_0x007e
                r12.J$0 = r6
                r12.I$0 = r1
                r12.label = r5
                r8 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r8, r12)
                if (r13 != r0) goto L_0x002a
                return r0
            L_0x0047:
                com.oplus.aiunit.vision.ji r13 = r12.this$0
                android.content.Context r13 = r13.e
                java.lang.String r1 = "aigc_sdinpainting"
                r6 = 4
                com.oplus.aiunit.core.data.DetectData r13 = com.oplus.aiunit.toolkits.AISettings.getDetectData$default(r13, r1, r2, r6, r2)
                int r13 = r13.getState()
                r1 = 907(0x38b, float:1.271E-42)
                if (r13 == r1) goto L_0x005c
                r13 = r5
                goto L_0x005d
            L_0x005c:
                r13 = 0
            L_0x005d:
                if (r13 == 0) goto L_0x007a
                kotlinx.coroutines.Dispatchers r13 = kotlinx.coroutines.Dispatchers.INSTANCE
                kotlinx.coroutines.MainCoroutineDispatcher r13 = com.oplus.aiunit.vision.tfj.i(r13)
                com.oplus.aiunit.vision.ji$a$a r1 = new com.oplus.aiunit.vision.ji$a$a
                com.oplus.aiunit.vision.ji r10 = r12.this$0
                r11 = 0
                r6 = r1
                r6.<init>(r7, r8, r10, r11)
                r12.label = r4
                java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r13, r1, r12)
                if (r12 != r0) goto L_0x0077
                return r0
            L_0x0077:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            L_0x007a:
                int r1 = r7 + 1
                r6 = r8
                goto L_0x0035
            L_0x007e:
                kotlinx.coroutines.Dispatchers r13 = kotlinx.coroutines.Dispatchers.INSTANCE
                kotlinx.coroutines.MainCoroutineDispatcher r13 = com.oplus.aiunit.vision.tfj.i(r13)
                com.oplus.aiunit.vision.ji$a$b r1 = new com.oplus.aiunit.vision.ji$a$b
                com.oplus.aiunit.vision.ji r4 = r12.this$0
                r1.<init>(r4, r2)
                r12.label = r3
                java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r13, r1, r12)
                if (r12 != r0) goto L_0x0094
                return r0
            L_0x0094:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ji.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIUnitURLWaitingInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ ji this$0;

        /* compiled from: AIUnitURLWaitingInterceptor.kt */
        /* loaded from: classes10.dex */
        public static final class a implements y2a {

            /* renamed from: a  reason: collision with root package name */
            public final jkd f5904a;

            public a(ji jiVar) {
                this.f5904a = new jkd(jiVar.e, jiVar.f, 0, 4);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void dismiss() {
                kg8.e("AIUnitURLWaitingInterceptor", "[dismiss] hide loading dialog", null);
                this.f5904a.a(0);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void show() {
                kg8.e("AIUnitURLWaitingInterceptor", "[show] show loading dialog", null);
                this.f5904a.e(0);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final int type() {
                return -1;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ji jiVar) {
            super(0);
            this.this$0 = jiVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: AIUnitURLWaitingInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isIntercept;
        final /* synthetic */ int $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, int i) {
            super(0);
            this.$isIntercept = z;
            this.$state = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldIntercept] isIntercept:" + this.$isIntercept + ", state:" + this.$state;
        }
    }

    public ji(Context context, RectF rectF) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rectF, "displayRectF");
        this.e = context;
        this.f = rectF;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean z = false;
        int f = bq4.f("ai_eliminate_detect_state", 0);
        if (f == 907) {
            z = true;
        }
        kg8.i("AIUnitURLWaitingInterceptor", new c(z, f), 2);
        return z;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        if (!NetworkMonitor.d) {
            Context context = this.e;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            return new fim(-1, this.e.getString(com.oplus.gallery.basebiz.R$string.common_network_disconnected), null);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, null), 2, null);
        return (b.a) this.g.getValue();
    }
}
