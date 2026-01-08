package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ResourceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onLoadRefresh$2", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ResourceManager$handleNetworkFontData$1$onLoadRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<FontViewData> $totalFontItems;
    int label;
    final /* synthetic */ ResourceManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$handleNetworkFontData$1$onLoadRefresh$2(ResourceManager resourceManager, List<FontViewData> list, Continuation<? super ResourceManager$handleNetworkFontData$1$onLoadRefresh$2> continuation) {
        super(2, continuation);
        this.this$0 = resourceManager;
        this.$totalFontItems = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResourceManager$handleNetworkFontData$1$onLoadRefresh$2(this.this$0, this.$totalFontItems, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CaptionFontResourceManager captionFontResourceManager = this.this$0.fontResourceManager;
            List<FontViewData> list = this.$totalFontItems;
            final ResourceManager resourceManager = this.this$0;
            captionFontResourceManager.requestNameFilesForFonts(list, new Function1<Integer, Unit>() { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onLoadRefresh$2.1

                /* compiled from: ResourceManager.kt */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onLoadRefresh$2$1$1", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onLoadRefresh$2$1$1  reason: invalid class name */
                /* loaded from: classes11.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int label;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
                        return new AnonymousClass1(resourceManager2, i, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            resourceManager2.notifyDownloadProgressCallback.invoke(PageType.PAGE_TYPE_FONT, Boxing.boxInt(i));
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(final int i) {
                    LifecycleCoroutineScope lifecycleCoroutineScope = resourceManager.captionScope;
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    final ResourceManager resourceManager2 = resourceManager;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, main, null, new AnonymousClass1(null), 2, null);
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResourceManager$handleNetworkFontData$1$onLoadRefresh$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
