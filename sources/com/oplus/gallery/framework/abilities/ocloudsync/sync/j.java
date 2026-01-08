package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.content.Context;
import com.oplus.aiunit.vision.hs3;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.zt4;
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

/* compiled from: GallerySyncManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.GallerySyncManager$executeClearAndFullSync$1", f = "GallerySyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ h this$0;

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeClearAndFullSync all meta sync data has been reset";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(h hVar, Continuation<? super j> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.this$0;
            synchronized (hVar.r) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (tr3.a(context, "need_clear_and_full_sync", false)) {
                    tr3.d(context, "need_fetch", true);
                    if (hVar.h()) {
                        hVar.j();
                    }
                    hs3.b().a(false, true);
                    kg8.H("GallerySyncManager", 3, a.INSTANCE);
                    hVar.g.a(1);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
