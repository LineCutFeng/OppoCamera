package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import com.oplus.aiunit.vision.dxf;
import com.oplus.aiunit.vision.fue;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$decodeAllSelectionPhoto$1", f = "GifSynthesisAddPhotoViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {441, 442, 447}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u245", "loadDataList", "start$iv", "$this$invokeSuspend_u24lambda_u245", "loadDataList", "start$iv", "$this$invokeSuspend_u24lambda_u245", "data", "start$iv"}, s = {"L$1", "L$3", "J$0", "L$1", "L$3", "J$0", "L$1", "L$4", "J$0"})
@SourceDebugExtension({"SMAP\nGifSynthesisAddPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$decodeAllSelectionPhoto$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,583:1\n29#2:584\n81#3:585\n17#4,5:586\n22#4:595\n13309#5,2:591\n1855#6,2:593\n*S KotlinDebug\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$decodeAllSelectionPhoto$1\n*L\n421#1:584\n421#1:585\n422#1:586,5\n422#1:595\n426#1:591,2\n445#1:593,2\n*E\n"})
/* loaded from: classes10.dex */
public final class c extends SuspendLambda implements Function1<Continuation<? super List<dxf>>, Object> {
    final /* synthetic */ String[] $arrayList;
    final /* synthetic */ int $jumpType;
    final /* synthetic */ Function1<List<GifSynthesisDataManager.b>, Job> $updateBitmapFromOlive;
    final /* synthetic */ Function1<List<fue>, Job> $updateBitmapFromPaths;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager$b>, ? extends kotlinx.coroutines.Job> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.aiunit.vision.fue>, ? extends kotlinx.coroutines.Job> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, String[] strArr, int i, Function1<? super List<GifSynthesisDataManager.b>, ? extends Job> function1, Function1<? super List<fue>, ? extends Job> function12, Continuation<? super c> continuation) {
        super(1, continuation);
        this.this$0 = gifSynthesisAddPhotoViewModel;
        this.$arrayList = strArr;
        this.$jumpType = i;
        this.$updateBitmapFromOlive = function1;
        this.$updateBitmapFromPaths = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new c(this.this$0, this.$arrayList, this.$jumpType, this.$updateBitmapFromOlive, this.$updateBitmapFromPaths, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.AutoCloseable] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x013b A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:8:0x0029, B:13:0x004b, B:43:0x012c, B:44:0x0135, B:46:0x013b, B:49:0x0159, B:51:0x015e, B:52:0x0179), top: B:62:0x000b }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x015e A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:8:0x0029, B:13:0x004b, B:43:0x012c, B:44:0x0135, B:46:0x013b, B:49:0x0159, B:51:0x015e, B:52:0x0179), top: B:62:0x000b }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0179 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:8:0x0029, B:13:0x004b, B:43:0x012c, B:44:0x0135, B:46:0x013b, B:49:0x0159, B:51:0x015e, B:52:0x0179), top: B:62:0x000b }] */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
        // Method dump skipped, instructions count: 425
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Continuation<? super List<dxf>> continuation) {
        return ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
