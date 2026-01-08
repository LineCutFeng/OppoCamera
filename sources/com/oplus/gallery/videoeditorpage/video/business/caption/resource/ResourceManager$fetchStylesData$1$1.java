package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import com.oplus.aiunit.vision.vid;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ResourceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$fetchStylesData$1$1", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ResourceManager$fetchStylesData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ResourceManager $this_runCatching;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$fetchStylesData$1$1(ResourceManager resourceManager, Continuation<? super ResourceManager$fetchStylesData$1$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = resourceManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResourceManager$fetchStylesData$1$1(this.$this_runCatching, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (vid.d()) {
                this.$this_runCatching.handleNetworkStyleData(true);
            } else {
                final ResourceManager resourceManager = this.$this_runCatching;
                AnonymousClass1 r0 = new Function0<Unit>() { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$fetchStylesData$1$1.1
                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        resourceManager.handleNetworkStyleData(true);
                    }
                };
                final ResourceManager resourceManager2 = this.$this_runCatching;
                AnonymousClass2 r1 = new Function0<Unit>() { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$fetchStylesData$1$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        resourceManager2.handleNetworkStyleData(false);
                    }
                };
                final ResourceManager resourceManager3 = this.$this_runCatching;
                resourceManager.showNetPermissionDialog(r0, r1, new Function0<Unit>() { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$fetchStylesData$1$1.3
                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        resourceManager3.handleNetworkStyleData(false);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResourceManager$fetchStylesData$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
