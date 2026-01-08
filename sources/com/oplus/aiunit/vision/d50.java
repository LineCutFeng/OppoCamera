package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.ErrorCode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiIDPhotoManager.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.AiIDPhotoManager$crop$1", f = "AiIDPhotoManager.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class d50 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ o2a $callback;
    final /* synthetic */ gy4 $cropCfg;
    int label;
    final /* synthetic */ c50 this$0;

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[callbackByResultIDInfo] failed! bitmap is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d50(c50 c50, gy4 gy4, o2a o2a, Continuation<? super d50> continuation) {
        super(2, continuation);
        this.this$0 = c50;
        this.$cropCfg = gy4;
        this.$callback = o2a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d50(this.this$0, this.$cropCfg, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c50 c50 = this.this$0;
            gy4 gy4 = this.$cropCfg;
            this.label = 1;
            obj = c50.b(gy4, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o2a o2a = this.$callback;
        bz4 bz4 = (bz4) obj;
        e60 e60 = bz4.f2594a;
        int i2 = e60.c;
        if (i2 != -1) {
            if (!e60.d) {
                o2a.a(i2);
            } else {
                vy4 vy4 = bz4.b;
                if (vy4 == null) {
                    kg8.s("AiIDPhotoManager", 3, null, a.INSTANCE, 4);
                    o2a.a(ErrorCode.REASON_DS_SCHEME);
                } else {
                    o2a.b(vy4, i2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d50) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
