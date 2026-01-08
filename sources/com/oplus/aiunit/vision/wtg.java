package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.qug;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.Collection;
import java.util.Iterator;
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
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaProxy$showDownloadMobileNetworkState$1", f = "PhotoSharedMediaProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoSharedMediaProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$showDownloadMobileNetworkState$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,466:1\n526#2:467\n511#2,6:468\n1#3:474\n*S KotlinDebug\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$showDownloadMobileNetworkState$1\n*L\n218#1:467\n218#1:468,6\n*E\n"})
/* loaded from: classes8.dex */
public final class wtg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vtg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wtg(vtg vtg, Continuation<? super wtg> continuation) {
        super(2, continuation);
        this.this$0 = vtg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wtg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoShareAlbumProxy.showDownloadMobileNetworkState");
            vtg vtg = this.this$0;
            Map<String, tck> map = vtg.g.f13117a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Map.Entry<String, tck>> it = map.entrySet().iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, tck> next = it.next();
                if (!vtg.g.b.contains(next.getKey()) && !vtg.g.c.containsKey(next.getKey())) {
                    i = 1;
                }
                if (i != 0) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            Collection<tck> values = linkedHashMap.values();
            int size = values.size();
            sum.a("showDownloadMobileNetworkState size = ", size, "PhotoShareAlbumProxy", null);
            if (size > 0) {
                Context context = this.this$0.f11412a;
                for (tck tck : values) {
                    i += tck.l;
                }
                String quantityString = this.this$0.f11412a.getResources().getQuantityString(R$plurals.base_shared_album_mobile_continue_project_download, size, Boxing.boxInt(size), a.A((long) i, context));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                qug.d dVar = new qug.d();
                vtg vtg2 = this.this$0;
                dVar.c(quantityString);
                String string = vtg2.f11412a.getString(R$string.base_shared_album_continue_download);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                dVar.b(string);
                String string2 = vtg2.f11412a.getString(R$string.common_cancel);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                dVar.a(string2);
                vtg vtg3 = this.this$0;
                vtg3.b(vtg3.d, dVar);
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wtg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
