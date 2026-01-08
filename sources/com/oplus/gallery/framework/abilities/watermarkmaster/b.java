package com.oplus.gallery.framework.abilities.watermarkmaster;

import android.util.LruCache;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.iqa;
import com.oplus.aiunit.vision.szn;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermarkmaster.a;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkStyleLoaderImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleLoaderImpl$loadStyleAsync$1", f = "WatermarkStyleLoaderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<WatermarkMasterStyle, iqa, Unit> $callback;
    final /* synthetic */ boolean $ignoreCache;
    final /* synthetic */ boolean $isFrameCameraEdit;
    final /* synthetic */ szn $styleSource;
    int label;
    final /* synthetic */ d this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle, ? super com.oplus.aiunit.vision.iqa, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, szn szn, boolean z, boolean z2, Function2<? super WatermarkMasterStyle, ? super iqa, Unit> function2, Continuation<? super b> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$styleSource = szn;
        this.$isFrameCameraEdit = z;
        this.$ignoreCache = z2;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.this$0, this.$styleSource, this.$isFrameCameraEdit, this.$ignoreCache, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WatermarkMasterStyle watermarkMasterStyle;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long currentTimeMillis = System.currentTimeMillis();
            szn f = this.this$0.f(this.$styleSource);
            d dVar = this.this$0;
            boolean z = this.$isFrameCameraEdit;
            dVar.getClass();
            if (!d.h(f, z) || this.$ignoreCache) {
                WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = new WatermarkStyleOperatorImpl(f, this.$isFrameCameraEdit);
                WatermarkMasterStyle A = watermarkStyleOperatorImpl.A();
                if (A != null) {
                    boolean z2 = this.$isFrameCameraEdit;
                    d dVar2 = this.this$0;
                    LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache = a.f14245a;
                    a.b(new a.C0825a(f, z2), new Pair(A, watermarkStyleOperatorImpl));
                    dVar2.getClass();
                    d.g(f, z2, A);
                }
                d61.b(currentTimeMillis, new StringBuilder("[loadStyleAsync] costTime:"), "WatermarkStyleLoader", 3);
                this.$callback.invoke(A, watermarkStyleOperatorImpl);
            } else {
                LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache2 = a.f14245a;
                Pair a2 = a.a(new a.C0825a(f, this.$isFrameCameraEdit));
                Function2<WatermarkMasterStyle, iqa, Unit> function2 = this.$callback;
                iqa iqa = null;
                if (a2 != null) {
                    watermarkMasterStyle = (WatermarkMasterStyle) a2.getFirst();
                } else {
                    watermarkMasterStyle = null;
                }
                if (a2 != null) {
                    iqa = (iqa) a2.getSecond();
                }
                function2.invoke(watermarkMasterStyle, iqa);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
