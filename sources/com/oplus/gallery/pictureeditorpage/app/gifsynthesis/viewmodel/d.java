package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import com.oplus.aiunit.vision.dxf;
import com.oplus.sharealbum.net.ConnectServerException;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$decodeSelectionCShotPhoto$1", f = "GifSynthesisAddPhotoViewModel.kt", i = {0, 0, 0}, l = {ConnectServerException.NO_CHECK_LICENSE}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u245", "data", "start$iv"}, s = {"L$1", "L$4", "J$0"})
@SourceDebugExtension({"SMAP\nGifSynthesisAddPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$decodeSelectionCShotPhoto$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,583:1\n29#2:584\n81#3:585\n17#4,5:586\n22#4:595\n1855#5,2:591\n1855#5,2:593\n*S KotlinDebug\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$decodeSelectionCShotPhoto$1\n*L\n487#1:584\n487#1:585\n488#1:586,5\n488#1:595\n490#1:591,2\n497#1:593,2\n*E\n"})
/* loaded from: classes10.dex */
public final class d extends SuspendLambda implements Function1<Continuation<? super List<dxf>>, Object> {
    final /* synthetic */ List<String> $selectionCShotPhotoList;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, List<String> list, Continuation<? super d> continuation) {
        super(1, continuation);
        this.this$0 = gifSynthesisAddPhotoViewModel;
        this.$selectionCShotPhotoList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new d(this.this$0, this.$selectionCShotPhotoList, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r6v2. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.oplus.aiunit.vision.qlc] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a7 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:21:0x005e, B:22:0x006d, B:24:0x0073, B:26:0x0085, B:30:0x008c, B:31:0x0099, B:32:0x00a1, B:34:0x00a7, B:37:0x00c4, B:39:0x00c9, B:40:0x00e4), top: B:49:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c9 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:21:0x005e, B:22:0x006d, B:24:0x0073, B:26:0x0085, B:30:0x008c, B:31:0x0099, B:32:0x00a1, B:34:0x00a7, B:37:0x00c4, B:39:0x00c9, B:40:0x00e4), top: B:49:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e4 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:21:0x005e, B:22:0x006d, B:24:0x0073, B:26:0x0085, B:30:0x008c, B:31:0x0099, B:32:0x00a1, B:34:0x00a7, B:37:0x00c4, B:39:0x00c9, B:40:0x00e4), top: B:49:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
        // Method dump skipped, instructions count: 270
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Continuation<? super List<dxf>> continuation) {
        return ((d) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
