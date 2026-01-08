package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qug;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoSharedMediaProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaProxy$showDownloadNoNetworkState$1", f = "PhotoSharedMediaProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoSharedMediaProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$showDownloadNoNetworkState$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,466:1\n526#2:467\n511#2,6:468\n*S KotlinDebug\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$showDownloadNoNetworkState$1\n*L\n244#1:467\n244#1:468,6\n*E\n"})
/* loaded from: classes8.dex */
public final class xtg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vtg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xtg(vtg vtg, Continuation<? super xtg> continuation) {
        super(2, continuation);
        this.this$0 = vtg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xtg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoShareAlbumProxy.showDownloadNoNetworkState");
            vtg vtg = this.this$0;
            Map<String, tck> map = vtg.g.f13117a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, tck> entry : map.entrySet()) {
                if (vtg.g.b.contains(entry.getKey()) || vtg.g.c.containsKey(entry.getKey())) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            int size = linkedHashMap.values().size();
            sum.a("showDownloadNoNetworkState size = ", size, "PhotoShareAlbumProxy", null);
            if (size > 0) {
                String quantityString = this.this$0.f11412a.getResources().getQuantityString(R$plurals.base_shared_album_no_network_project_download, size, Boxing.boxInt(size));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                qug.e eVar = new qug.e();
                vtg vtg2 = this.this$0;
                eVar.c(quantityString);
                String string = vtg2.f11412a.getString(R$string.base_shared_album_connect_wlan);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                eVar.b(string);
                String string2 = vtg2.f11412a.getString(R$string.common_cancel);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                eVar.a(string2);
                vtg vtg3 = this.this$0;
                vtg3.b(vtg3.d, eVar);
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xtg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
