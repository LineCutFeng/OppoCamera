package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.m71;
import com.oplus.gallery.cobox.assets.b;
import com.oplus.gallery.cobox.systemdependencies.asset.AssetsCtrl;
import kotlin.Result;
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
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: CoBoxAssetManager.kt */
@DebugMetadata(c = "com.oplus.gallery.cobox.systemdependencies.asset.impl.CoBoxAssetManager$scheduleRefreshAsset$3", f = "CoBoxAssetManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class tx3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super b>, Object> {
    final /* synthetic */ b71 $asset;
    final /* synthetic */ AssetsCtrl $owner;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ fx3 this$0;

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ b71 $asset;
        final /* synthetic */ m71.a $outputMode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b71 b71, m71.a aVar) {
            super(0);
            this.$asset = b71;
            this.$outputMode = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            b71 b71 = this.$asset;
            m71.a aVar = this.$outputMode;
            return "[scheduleRefreshAsset] failed to refresh Asset, asset=" + b71 + ", outputMode=" + aVar;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tx3(fx3 fx3, AssetsCtrl assetsCtrl, b71 b71, Continuation<? super tx3> continuation) {
        super(2, continuation);
        this.this$0 = fx3;
        this.$owner = assetsCtrl;
        this.$asset = b71;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        tx3 tx3 = new tx3(this.this$0, this.$owner, this.$asset, continuation);
        tx3.L$0 = obj;
        return tx3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b.h hVar;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            fx3 fx3 = this.this$0;
            m71.a aVar = fx3.d;
            AssetsCtrl assetsCtrl = this.$owner;
            b71 b71 = this.$asset;
            try {
                Result.Companion companion = Result.Companion;
                hVar = Result.m99constructorimpl(fx3.W0(fx3, assetsCtrl, b71, aVar));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                hVar = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            b71 b712 = this.$asset;
            Throwable r3 = Result.m102exceptionOrNullimpl(hVar);
            if (r3 != null) {
                cj.c("CoBoxAssetManager", r3, new a(b712, aVar));
            }
            b.h hVar2 = new b.h();
            if (Result.m105isFailureimpl(hVar)) {
                hVar = hVar2;
            }
            b bVar = (b) hVar;
            if (!CoroutineScopeKt.isActive(coroutineScope) && !Intrinsics.areEqual(bVar, b.g.f13761a)) {
                this.this$0.a1(this.$owner, this.$asset);
            }
            return bVar;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super b> continuation) {
        return ((tx3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
