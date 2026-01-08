package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.edo;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t3e;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader.GifContentType;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromOlive$2", f = "GifSynthesisViewModel.kt", i = {0, 0, 0}, l = {681}, m = "invokeSuspend", n = {"$this$launch", "destination$iv$iv", "time"}, s = {"L$0", "L$5", "J$0"})
@SourceDebugExtension({"SMAP\nGifSynthesisViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel$updateBitmapFromOlive$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1718:1\n1549#2:1719\n1620#2,3:1720\n*S KotlinDebug\n*F\n+ 1 GifSynthesisViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel$updateBitmapFromOlive$2\n*L\n656#1:1719\n656#1:1720,3\n*E\n"})
/* loaded from: classes10.dex */
public final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CompletableDeferred<Boolean> $completableDeferred;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ OperateMode $mode;
    final /* synthetic */ List<GifSynthesisDataManager.b> $oliveThumbnailDataList;
    final /* synthetic */ Integer $playStartIndex;
    final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
    final /* synthetic */ GifSynthesisViewModel.GifContentSizeType $sizeType;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromOlive$2$1$1", f = "GifSynthesisViewModel.kt", i = {}, l = {667, 670}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<Boolean> $completeDeferred;
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ GifSynthesisDataManager.b $oliveThumbnailData;
        final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
        final /* synthetic */ GifSynthesisViewModel.GifContentSizeType $sizeType;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GifSynthesisDataManager.b bVar, GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, GifSynthesisViewModel.GifContentSizeType gifContentSizeType, CompletableDeferred<Boolean> completableDeferred, Function1<? super Boolean, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$oliveThumbnailData = bVar;
            this.this$0 = gifSynthesisViewModel;
            this.$mediaItem = qlc;
            this.$sizeType = gifContentSizeType;
            this.$completeDeferred = completableDeferred;
            this.$resultCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$oliveThumbnailData, this.this$0, this.$mediaItem, this.$sizeType, this.$completeDeferred, this.$resultCallback, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                String fue = this.$oliveThumbnailData.f15274a.toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                if (fue.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    qlc i2 = fwb.i(this.$oliveThumbnailData.f15274a, true, false);
                    if (i2 == null) {
                        Function1<Boolean, Unit> function1 = this.$resultCallback;
                        kg8.o("GifSynthesisViewModel", "[updateBitmapFromOlive] selectMediaItem is null!", null);
                        if (function1 != null) {
                            function1.invoke(Boxing.boxBoolean(false));
                        }
                        return Unit.INSTANCE;
                    }
                    GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                    GifSynthesisViewModel.GifContentSizeType gifContentSizeType = GifSynthesisViewModel.GifContentSizeType.PreviewThumb;
                    GifContentType gifContentType = GifContentType.PreviewThumbnail;
                    this.label = 1;
                    if (GifSynthesisViewModel.H(gifSynthesisViewModel, i2, gifContentSizeType, gifContentType, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    long j = this.$oliveThumbnailData.b;
                    if (j >= 0) {
                        GifSynthesisViewModel gifSynthesisViewModel2 = this.this$0;
                        qlc qlc = this.$mediaItem;
                        GifSynthesisViewModel.GifContentSizeType gifContentSizeType2 = this.$sizeType;
                        GifContentType gifContentType2 = GifContentType.PreviewThumbnail;
                        t3e t3e = gifSynthesisViewModel2.r;
                        CompletableDeferred<Boolean> completableDeferred = this.$completeDeferred;
                        this.label = 2;
                        if (gifSynthesisViewModel2.W(qlc, j, gifContentSizeType2, gifContentType2, t3e, completableDeferred, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else if (i == 1 || i == 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<GifSynthesisDataManager.b> $oliveThumbnailDataList;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, List<GifSynthesisDataManager.b> list) {
            super(0);
            this.$time = j;
            this.$oliveThumbnailDataList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[updateBitmapFromOlive] cost time = ");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", oliveThumbnailDataList = ");
            return dic.a(this.$oliveThumbnailDataList, sb);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(List<GifSynthesisDataManager.b> list, CompletableDeferred<Boolean> completableDeferred, GifSynthesisViewModel gifSynthesisViewModel, OperateMode operateMode, Integer num, Function1<? super Boolean, Unit> function1, qlc qlc, GifSynthesisViewModel.GifContentSizeType gifContentSizeType, Continuation<? super m> continuation) {
        super(2, continuation);
        this.$oliveThumbnailDataList = list;
        this.$completableDeferred = completableDeferred;
        this.this$0 = gifSynthesisViewModel;
        this.$mode = operateMode;
        this.$playStartIndex = num;
        this.$resultCallback = function1;
        this.$mediaItem = qlc;
        this.$sizeType = gifContentSizeType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        m mVar = new m(this.$oliveThumbnailDataList, this.$completableDeferred, this.this$0, this.$mode, this.$playStartIndex, this.$resultCallback, this.$mediaItem, this.$sizeType, continuation);
        mVar.L$0 = obj;
        return mVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0101  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
        // Method dump skipped, instructions count: 354
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
