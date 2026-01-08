package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoSharedMediaProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaProxy$startDownloadSharedOriginFiles$1", f = "PhotoSharedMediaProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ztg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $ignoreMobile;
    final /* synthetic */ Set<fue> $selected;
    int label;
    final /* synthetic */ vtg this$0;

    /* compiled from: PhotoSharedMediaProxy.kt */
    @SourceDebugExtension({"SMAP\nPhotoSharedMediaProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$startDownloadSharedOriginFiles$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,466:1\n1603#2,9:467\n1855#2:476\n1856#2:478\n1612#2:479\n1#3:477\n*S KotlinDebug\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$startDownloadSharedOriginFiles$1$1\n*L\n168#1:467,9\n168#1:476\n168#1:478\n168#1:479\n168#1:477\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $ignoreMobile;
        final /* synthetic */ Set<fue> $selected;
        final /* synthetic */ vtg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set<fue> set, boolean z, vtg vtg) {
            super(0);
            this.$selected = set;
            this.$ignoreMobile = z;
            this.this$0 = vtg;
        }

        /* JADX WARNING: Removed duplicated region for block: B:35:0x018b  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x0191  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 491
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ztg.a.invoke():void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ztg(Set<fue> set, boolean z, vtg vtg, Continuation<? super ztg> continuation) {
        super(2, continuation);
        this.$selected = set;
        this.$ignoreMobile = z;
        this.this$0 = vtg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ztg(this.$selected, this.$ignoreMobile, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoShareAlbumProxy.startDownloadSharedOriginFiles", new a(this.$selected, this.$ignoreMobile, this.this$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ztg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
