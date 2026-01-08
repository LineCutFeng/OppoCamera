package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoSharedMediaProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaProxy$stopDownloadSharedOriginFiles$1", f = "PhotoSharedMediaProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoSharedMediaProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$stopDownloadSharedOriginFiles$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,466:1\n526#2:467\n511#2,6:468\n*S KotlinDebug\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$stopDownloadSharedOriginFiles$1\n*L\n201#1:467\n201#1:468,6\n*E\n"})
/* loaded from: classes8.dex */
public final class aug extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vtg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aug(vtg vtg, Continuation<? super aug> continuation) {
        super(2, continuation);
        this.this$0 = vtg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new aug(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoShareAlbumProxy.stopDownloadSharedOriginFiles");
            vtg vtg = this.this$0;
            Map<String, tck> map = vtg.g.f13117a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Map.Entry<String, tck>> it = map.entrySet().iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, tck> next = it.next();
                if (vtg.g.b.contains(next.getKey()) || vtg.g.c.containsKey(next.getKey())) {
                    z = false;
                }
                if (z) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            Collection values = linkedHashMap.values();
            if (!values.isEmpty()) {
                this.this$0.h = true;
                e01.l().k(new ArrayList(values));
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((aug) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
