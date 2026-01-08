package com.oplus.aiunit.vision;

import android.content.Context;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GeoSceneLimitProcessor.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.location.service.GeoSceneLimitProcessor$restoreGeoServiceEnabled$1", f = "GeoSceneLimitProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class zw8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ sw8 this$0;

    /* compiled from: GeoSceneLimitProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreGeoServiceEnabled: scheduleJob";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zw8(sw8 sw8, Continuation<? super zw8> continuation) {
        super(2, continuation);
        this.this$0 = sw8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zw8(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            sw8 sw8 = this.this$0;
            sw8.b = true;
            if (sw8.e()) {
                kg8.i("GeoSceneLimitProcessor", a.INSTANCE, 2);
                this.this$0.f10116a = false;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                hw8.d(context);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zw8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
