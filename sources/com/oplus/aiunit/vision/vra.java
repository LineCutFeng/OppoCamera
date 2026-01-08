package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes.dex */
public final class vra implements s9a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ura f11382a;

    @DebugMetadata(c = "com.ai.slp.engine.ImageClipEngine$errorCallback$1$onError$1", f = "ImageClipEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $code;
        final /* synthetic */ String $msg;
        int label;
        final /* synthetic */ ura this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ura ura, int i, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = ura;
            this.$code = i;
            this.$msg = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$code, this.$msg, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                s9a s9a = this.this$0.b;
                if (s9a != null) {
                    s9a.onError(this.$code, this.$msg);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public vra(ura ura) {
        this.f11382a = ura;
    }

    @Override // com.oplus.aiunit.vision.s9a
    public final void onError(int i, String str) {
        if (i == -1004) {
            this.f11382a.x = true;
        } else if (i == -1001) {
            this.f11382a.w = true;
        }
        mzb.c("ImageClipEngine", "error code:" + i + ", msg:" + str);
        ura ura = this.f11382a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(ura, null, null, new a(ura, i, str, null), 3, null);
    }
}
