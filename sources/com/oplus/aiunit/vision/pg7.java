package com.oplus.aiunit.vision;

import androidx.webkit.ProxyConfig;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExplorerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.explorepage.ExplorerViewModel$loadMapCountData$1", f = "ExplorerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class pg7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ExplorerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pg7(ExplorerViewModel explorerViewModel, Continuation<? super pg7> continuation) {
        super(2, continuation);
        this.this$0 = explorerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pg7(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            fue e = t1l.g1.e(ProxyConfig.MATCH_ALL_SCHEMES);
            Intrinsics.checkNotNull(e);
            MediaObject g = j45.g(e);
            Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.location.set.MapLocationAlbum");
            List<qlc> M = ((g7c) g).M(0, 1);
            Intrinsics.checkNotNull(M, "null cannot be cast to non-null type kotlin.collections.List<com.oplus.gallery.business_lib.model.data.base.item.MediaItem>");
            StringBuilder sb = new StringBuilder("loadMapCountData, mediaItemList size:");
            ArrayList arrayList = (ArrayList) M;
            sb.append(arrayList.size());
            kg8.b("ExplorerViewModel", 3, sb.toString());
            this.this$0.p.postValue(Boxing.boxInt(arrayList.size()));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pg7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
