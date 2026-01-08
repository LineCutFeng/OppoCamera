package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AIUnitInterceptors.kt */
/* loaded from: classes10.dex */
public abstract class ki extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6324a;
    public final Function1<NotificationAction, Unit> b;

    /* compiled from: AIUnitInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isIntercept;
        final /* synthetic */ int $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, int i) {
            super(0);
            this.$isIntercept = z;
            this.$state = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckCondition] isIntercept:" + this.$isIntercept + ", state:" + this.$state;
        }
    }

    /* compiled from: AIUnitInterceptors.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.aiunit.AIUnitURLWaitingInterceptor$onConditionFailed$1", f = "AIUnitInterceptors.kt", i = {0, 0}, l = {125, 127, TsExtractor.TS_STREAM_TYPE_DTS}, m = "invokeSuspend", n = {"startTime", "i"}, s = {"J$0", "I$0"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ hca.a<Bundle, Unit> $chain;
        int I$0;
        long J$0;
        int label;
        final /* synthetic */ ki this$0;

        /* compiled from: AIUnitInterceptors.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.aiunit.AIUnitURLWaitingInterceptor$onConditionFailed$1$1", f = "AIUnitInterceptors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ hca.a<Bundle, Unit> $chain;
            final /* synthetic */ int $i;
            final /* synthetic */ long $startTime;
            int label;
            final /* synthetic */ ki this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, long j, hca.a<Bundle, Unit> aVar, ki kiVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$i = i;
                this.$startTime = j;
                this.$chain = aVar;
                this.this$0 = kiVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$i, this.$startTime, this.$chain, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    StringBuilder b = kj1.b(obj, "[onConditionFailed] url is available, index:");
                    b.append(this.$i);
                    b.append(", cost time:");
                    long j = this.$startTime;
                    kg8 kg8 = kg8.f6299a;
                    b.append(System.currentTimeMillis() - j);
                    b.append("ms, do next action");
                    kg8.K("AIUnitURLWaitingInterceptor", b.toString(), null);
                    hca.a<Bundle, Unit> aVar = this.$chain;
                    aVar.proceed(aVar.getParam());
                    this.this$0.b.invoke(new NotificationAction.f(null, false, false, 0, 0, null, null, null, false, 4079));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: AIUnitInterceptors.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.aiunit.AIUnitURLWaitingInterceptor$onConditionFailed$1$2", f = "AIUnitInterceptors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.ki$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0292b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ hca.a<Bundle, Unit> $chain;
            int label;
            final /* synthetic */ ki this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0292b(ki kiVar, hca.a<Bundle, Unit> aVar, Continuation<? super C0292b> continuation) {
                super(2, continuation);
                this.this$0 = kiVar;
                this.$chain = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0292b(this.this$0, this.$chain, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kg8.K("AIUnitURLWaitingInterceptor", "[onConditionFailed] timeout, toast error message", null);
                    this.this$0.b.invoke(new NotificationAction.f(null, false, false, 0, 0, null, null, null, false, 4079));
                    this.this$0.b.invoke(new NotificationAction.ToastAction(Boxing.boxInt(R$string.verify_captcha_text_load_fail), NotificationAction.ToastAction.Duration.LONG, null, 4));
                    hca.a<Bundle, Unit> aVar = this.$chain;
                    aVar.b(aVar.getParam());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0292b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ki kiVar, hca.a<Bundle, Unit> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = kiVar;
            this.$chain = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$chain, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0038  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x005d  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x005f  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x007f  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x0083  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L_0x002d
                if (r1 == r5) goto L_0x0023
                if (r1 == r4) goto L_0x001f
                if (r1 != r3) goto L_0x0017
                kotlin.ResultKt.throwOnFailure(r14)
                goto L_0x009b
            L_0x0017:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L_0x001f:
                kotlin.ResultKt.throwOnFailure(r14)
                goto L_0x007c
            L_0x0023:
                int r1 = r13.I$0
                long r6 = r13.J$0
                kotlin.ResultKt.throwOnFailure(r14)
            L_0x002a:
                r8 = r6
                r7 = r1
                goto L_0x0047
            L_0x002d:
                kotlin.ResultKt.throwOnFailure(r14)
                long r6 = java.lang.System.currentTimeMillis()
                r1 = r5
            L_0x0035:
                r14 = 7
                if (r1 >= r14) goto L_0x0083
                r13.J$0 = r6
                r13.I$0 = r1
                r13.label = r5
                r8 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r14 = kotlinx.coroutines.DelayKt.delay(r8, r13)
                if (r14 != r0) goto L_0x002a
                return r0
            L_0x0047:
                com.oplus.aiunit.vision.ki r14 = r13.this$0
                r1 = r14
                com.oplus.aiunit.vision.pb r1 = (com.oplus.aiunit.vision.pb) r1
                android.content.Context r14 = r14.f6324a
                java.lang.String r1 = r1.c
                r6 = 4
                com.oplus.aiunit.core.data.DetectData r14 = com.oplus.aiunit.toolkits.AISettings.getDetectData$default(r14, r1, r2, r6, r2)
                int r14 = r14.getState()
                r1 = 907(0x38b, float:1.271E-42)
                if (r14 == r1) goto L_0x005f
                r14 = r5
                goto L_0x0060
            L_0x005f:
                r14 = 0
            L_0x0060:
                if (r14 == 0) goto L_0x007f
                kotlinx.coroutines.Dispatchers r14 = kotlinx.coroutines.Dispatchers.INSTANCE
                kotlinx.coroutines.MainCoroutineDispatcher r14 = com.oplus.aiunit.vision.tfj.i(r14)
                com.oplus.aiunit.vision.ki$b$a r1 = new com.oplus.aiunit.vision.ki$b$a
                com.oplus.aiunit.vision.hca$a<android.os.Bundle, kotlin.Unit> r10 = r13.$chain
                com.oplus.aiunit.vision.ki r11 = r13.this$0
                r12 = 0
                r6 = r1
                r6.<init>(r7, r8, r10, r11, r12)
                r13.label = r4
                java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r14, r1, r13)
                if (r13 != r0) goto L_0x007c
                return r0
            L_0x007c:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            L_0x007f:
                int r1 = r7 + 1
                r6 = r8
                goto L_0x0035
            L_0x0083:
                kotlinx.coroutines.Dispatchers r14 = kotlinx.coroutines.Dispatchers.INSTANCE
                kotlinx.coroutines.MainCoroutineDispatcher r14 = com.oplus.aiunit.vision.tfj.i(r14)
                com.oplus.aiunit.vision.ki$b$b r1 = new com.oplus.aiunit.vision.ki$b$b
                com.oplus.aiunit.vision.ki r4 = r13.this$0
                com.oplus.aiunit.vision.hca$a<android.os.Bundle, kotlin.Unit> r5 = r13.$chain
                r1.<init>(r4, r5, r2)
                r13.label = r3
                java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r14, r1, r13)
                if (r13 != r0) goto L_0x009b
                return r0
            L_0x009b:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ki.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ki(Application application, Function1 function1) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.f6324a = application;
        this.b = function1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        boolean z = false;
        int f = bq4.f("ai_eliminate_detect_state", 0);
        if (f == 907) {
            z = true;
        }
        kg8.i("AIUnitURLWaitingInterceptor", new a(z, f), 2);
        return !z;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        if (!NetworkMonitor.d) {
            this.b.invoke(new dkd());
            return;
        }
        this.b.invoke(new NotificationAction.f(null, false, true, 0, 0, null, null, null, false, 4079));
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this, aVar, null), 2, null);
    }
}
