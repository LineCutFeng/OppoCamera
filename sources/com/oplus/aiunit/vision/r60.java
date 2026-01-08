package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a70;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.ailighting.Constant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: AiLightingPipelineImpl.kt */
/* loaded from: classes10.dex */
public final class r60 extends Lambda implements Function1<d4a, Unit> {
    final /* synthetic */ o60 this$0;

    /* compiled from: AiLightingPipelineImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.pipeline.AiLightingPipelineImpl$executeAiLightingAlgo$1$1", f = "AiLightingPipelineImpl.kt", i = {0, 1}, l = {EventType.SCENE_MODE_NAVIGATION, 231}, m = "invokeSuspend", n = {"$this$launch", "aiLightingResult"}, s = {"L$0", "L$0"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ d4a $aiLightingEffectUsage;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ o60 this$0;

        /* compiled from: AiLightingPipelineImpl.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.pipeline.AiLightingPipelineImpl$executeAiLightingAlgo$1$1$2", f = "AiLightingPipelineImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.r60$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0422a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ o60 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0422a(o60 o60, Continuation<? super C0422a> continuation) {
                super(2, continuation);
                this.this$0 = o60;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0422a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    o60 o60 = this.this$0;
                    xpa xpa = o60.c;
                    if (xpa != null) {
                        han.l(xpa, "OperatingVM/EffectUsage", o60.m);
                        han.l(xpa, "Pipeline/EditorResultState", o60.o);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0422a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: AiLightingPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ h70 $aiLightingResult;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(h70 h70) {
                super(0);
                this.$aiLightingResult = h70;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "aiLightingResult is not success, errorCode=" + this.$aiLightingResult.f4940a;
            }
        }

        /* compiled from: AiLightingPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "aiLightingResult is null";
            }
        }

        /* compiled from: AiLightingPipelineImpl.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.pipeline.AiLightingPipelineImpl$executeAiLightingAlgo$1$1$aiLightingResultDeferred$1$1", f = "AiLightingPipelineImpl.kt", i = {}, l = {EventType.SCENE_MODE_BT_DEVICE}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super h70>, Object> {
            final /* synthetic */ d4a $it;
            int label;
            final /* synthetic */ o60 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(o60 o60, d4a d4a, Continuation<? super d> continuation) {
                super(2, continuation);
                this.this$0 = o60;
                this.$it = d4a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.this$0, this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AvEffect avEffect;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    o60 o60 = this.this$0;
                    d4a d4a = this.$it;
                    this.label = 1;
                    o60.getClass();
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                    cancellableContinuationImpl.initCancellability();
                    s60 s60 = new s60(o60, System.currentTimeMillis(), cancellableContinuationImpl);
                    a70 a70 = o60.j;
                    a70.getClass();
                    Intrinsics.checkNotNullParameter(s60, Constants.METHOD_CALLBACK);
                    a70.b = s60;
                    if (d4a != null) {
                        avEffect = d4a.c();
                    } else {
                        avEffect = null;
                    }
                    if (!Intrinsics.areEqual(avEffect, AvEffect.i.f14108a)) {
                        kg8.c("AiLightingRequestObserver", 3, new e70(d4a));
                    } else if (Intrinsics.areEqual(a70.f1808a, d4a)) {
                        kg8.c("AiLightingRequestObserver", 3, new f70(d4a));
                    } else {
                        kg8.c("AiLightingRequestObserver", 3, new g70(d4a));
                        d4a d4a2 = a70.f1808a;
                        a70.b bVar = a70.c;
                        if (d4a2 != null) {
                            d4a2.h(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT, bVar);
                        }
                        a70.f1808a = d4a;
                        if (d4a != null) {
                            d4a.e(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT, bVar);
                        }
                    }
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super h70> continuation) {
                return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d4a d4a, o60 o60, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$aiLightingEffectUsage = d4a;
            this.this$0 = o60;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$aiLightingEffectUsage, this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:43:0x00d6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
            // Method dump skipped, instructions count: 222
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r60.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r60(o60 o60) {
        super(1);
        this.this$0 = o60;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
        invoke(d4a);
        return Unit.INSTANCE;
    }

    public final void invoke(d4a d4a) {
        o60 o60 = this.this$0;
        Job unused = BuildersKt__Builders_commonKt.launch$default(o60.f7898a, null, null, new a(d4a, o60, null), 3, null);
    }
}
