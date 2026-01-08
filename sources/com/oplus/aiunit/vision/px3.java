package com.oplus.aiunit.vision;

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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: CoBoxAssetManager.kt */
@DebugMetadata(c = "com.oplus.gallery.cobox.systemdependencies.asset.impl.CoBoxAssetManager$scheduleBuildAsset$3", f = "CoBoxAssetManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCoBoxAssetManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxAssetManager.kt\ncom/oplus/gallery/cobox/systemdependencies/asset/impl/CoBoxAssetManager$scheduleBuildAsset$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,621:1\n1#2:622\n*E\n"})
/* loaded from: classes8.dex */
public final class px3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super b71>, Object> {
    final /* synthetic */ String $key;
    final /* synthetic */ com.oplus.gallery.cobox.systemdependencies.asset.a $options;
    final /* synthetic */ c81 $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ fx3 this$0;

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ com.oplus.gallery.cobox.systemdependencies.asset.a $options;
        final /* synthetic */ c81 $source;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, c81 c81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar) {
            super(0);
            this.$key = str;
            this.$source = c81;
            this.$options = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = this.$key;
            c81 c81 = this.$source;
            com.oplus.gallery.cobox.systemdependencies.asset.a aVar = this.$options;
            return "[scheduleBuildAsset] canceled, destroying built asset, key=" + str + ", source=" + c81 + ", option=" + aVar;
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ com.oplus.gallery.cobox.systemdependencies.asset.a $options;
        final /* synthetic */ c81 $source;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, c81 c81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar) {
            super(0);
            this.$key = str;
            this.$source = c81;
            this.$options = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = this.$key;
            c81 c81 = this.$source;
            com.oplus.gallery.cobox.systemdependencies.asset.a aVar = this.$options;
            return "[scheduleBuildAsset] failed to build Asset, key=" + str + ", source=" + c81 + ", option=" + aVar;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public px3(fx3 fx3, c81 c81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, String str, Continuation<? super px3> continuation) {
        super(2, continuation);
        this.this$0 = fx3;
        this.$source = c81;
        this.$options = aVar;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        px3 px3 = new px3(this.this$0, this.$source, this.$options, this.$key, continuation);
        px3.L$0 = obj;
        return px3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            fx3 fx3 = this.this$0;
            c81 c81 = this.$source;
            com.oplus.gallery.cobox.systemdependencies.asset.a aVar = this.$options;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.m99constructorimpl(fx3.V0(fx3, c81, aVar));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            String str = this.$key;
            c81 c812 = this.$source;
            com.oplus.gallery.cobox.systemdependencies.asset.a aVar2 = this.$options;
            Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
            if (r4 != null) {
                cj.c("CoBoxAssetManager", r4, new b(str, c812, aVar2));
            }
            if (Result.m105isFailureimpl(obj2)) {
                obj2 = null;
            }
            b71 b71 = (b71) obj2;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                return b71;
            }
            cj.a("CoBoxAssetManager", new a(this.$key, this.$source, this.$options));
            if (b71 == null) {
                return null;
            }
            d71 d71 = this.this$0.n;
            d71.getClass();
            Intrinsics.checkNotNullParameter(b71, "asset");
            b71.destroy();
            d71.f3138a.P6(b71.getMetadata());
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super b71> continuation) {
        return ((px3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
