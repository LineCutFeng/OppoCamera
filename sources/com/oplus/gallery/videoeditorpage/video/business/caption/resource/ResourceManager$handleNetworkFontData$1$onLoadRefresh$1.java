package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ResourceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onLoadRefresh$1", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ResourceManager$handleNetworkFontData$1$onLoadRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<FontViewData> $totalFontItems;
    int label;
    final /* synthetic */ ResourceManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$handleNetworkFontData$1$onLoadRefresh$1(ResourceManager resourceManager, List<FontViewData> list, Continuation<? super ResourceManager$handleNetworkFontData$1$onLoadRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = resourceManager;
        this.$totalFontItems = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResourceManager$handleNetworkFontData$1$onLoadRefresh$1(this.this$0, this.$totalFontItems, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Function1 function1 = this.this$0.fontItemsLoadedCallback;
            if (function1 != null) {
                function1.invoke(this.$totalFontItems);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResourceManager$handleNetworkFontData$1$onLoadRefresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
