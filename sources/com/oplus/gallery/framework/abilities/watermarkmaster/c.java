package com.oplus.gallery.framework.abilities.watermarkmaster;

import android.util.LruCache;
import com.oplus.aiunit.vision.iqa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.szn;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermarkmaster.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkStyleLoaderImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleLoaderImpl$loadStyleList$1", f = "WatermarkStyleLoaderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWatermarkStyleLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkStyleLoaderImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkStyleLoaderImpl$loadStyleList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n1855#2,2:364\n*S KotlinDebug\n*F\n+ 1 WatermarkStyleLoaderImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkStyleLoaderImpl$loadStyleList$1\n*L\n327#1:364,2\n*E\n"})
/* loaded from: classes9.dex */
public final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Map<WatermarkMasterStyle, iqa>, Unit> $callback;
    final /* synthetic */ boolean $isFrameCameraEdit;
    final /* synthetic */ List<szn> $styleSources;
    int label;
    final /* synthetic */ d this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.szn> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Map<com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle, com.oplus.aiunit.vision.iqa>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(List<? extends szn> list, Function1<? super Map<WatermarkMasterStyle, iqa>, Unit> function1, d dVar, boolean z, Continuation<? super c> continuation) {
        super(2, continuation);
        this.$styleSources = list;
        this.$callback = function1;
        this.this$0 = dVar;
        this.$isFrameCameraEdit = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.$styleSources, this.$callback, this.this$0, this.$isFrameCameraEdit, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WatermarkMasterStyle watermarkMasterStyle;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long currentTimeMillis = System.currentTimeMillis();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            d dVar = this.this$0;
            boolean z = this.$isFrameCameraEdit;
            for (szn szn : this.$styleSources) {
                dVar.getClass();
                if (!d.h(szn, z)) {
                    WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = new WatermarkStyleOperatorImpl(szn, z);
                    WatermarkMasterStyle A = watermarkStyleOperatorImpl.A();
                    if (A != null) {
                        linkedHashMap.put(A, watermarkStyleOperatorImpl);
                        LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache = a.f14245a;
                        a.b(new a.C0825a(szn, z), new Pair(A, watermarkStyleOperatorImpl));
                        boolean z2 = !z;
                        if (!d.h(szn, z2)) {
                            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl2 = new WatermarkStyleOperatorImpl(szn, z2);
                            WatermarkMasterStyle deepCopy = A.deepCopy();
                            watermarkStyleOperatorImpl2.u(A.deepCopy(), z2);
                            a.b(new a.C0825a(szn, z2), new Pair(deepCopy, watermarkStyleOperatorImpl2));
                        }
                    }
                } else {
                    kg8.b("WatermarkStyleLoader", 3, "[loadStyleList] this styleSource:" + szn + " already loaded.");
                    Intrinsics.checkNotNullParameter(szn, "styleSource");
                    LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache2 = a.f14245a;
                    Pair a2 = a.a(new a.C0825a(szn, z));
                    iqa iqa = null;
                    if (a2 != null) {
                        watermarkMasterStyle = (WatermarkMasterStyle) a2.getFirst();
                    } else {
                        watermarkMasterStyle = null;
                    }
                    Intrinsics.checkNotNullParameter(szn, "styleSource");
                    Pair a3 = a.a(new a.C0825a(szn, z));
                    if (a3 != null) {
                        iqa = (iqa) a3.getSecond();
                    }
                    if (!(watermarkMasterStyle == null || iqa == null)) {
                        linkedHashMap.put(watermarkMasterStyle, iqa);
                    }
                }
            }
            kg8.b("WatermarkStyleLoader", 3, "[loadStyleList] costTime:" + (System.currentTimeMillis() - currentTimeMillis) + ", size: " + linkedHashMap.size());
            this.$callback.invoke(linkedHashMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
