package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader.GifContentType;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromMediaSet$1", f = "GifSynthesisViewModel.kt", i = {0, 1, 2, 2}, l = {Const.CODE_INVALID_INPUT_MAP_INDEX, 727, 731}, m = "invokeSuspend", n = {"$this$launch", "deferredTasks", "index$iv", "index"}, s = {"L$0", "L$7", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nGifSynthesisViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel$updateBitmapFromMediaSet$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1718:1\n1549#2:1719\n1620#2,3:1720\n1549#2:1723\n1620#2,3:1724\n1726#2,3:1727\n1864#2,3:1730\n*S KotlinDebug\n*F\n+ 1 GifSynthesisViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel$updateBitmapFromMediaSet$1\n*L\n718#1:1719\n718#1:1720,3\n721#1:1723\n721#1:1724,3\n726#1:1727,3\n729#1:1730,3\n*E\n"})
/* loaded from: classes10.dex */
public final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<fue> $filterCShotPath;
    final /* synthetic */ OperateMode $mode;
    final /* synthetic */ String $originSetPath;
    final /* synthetic */ Integer $playStartIndex;
    final /* synthetic */ ArrayList<sxi> $resourceList;
    final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
    final /* synthetic */ GifSynthesisViewModel.GifContentSizeType $sizeType;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromMediaSet$1$1$3$1", f = "GifSynthesisViewModel.kt", i = {}, l = {732}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super sxi>, Object> {
        final /* synthetic */ Deferred<sxi> $deferred;
        final /* synthetic */ ArrayList<sxi> $resourceList;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.Deferred<? extends com.oplus.aiunit.vision.sxi> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Deferred<? extends sxi> deferred, ArrayList<sxi> arrayList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$deferred = deferred;
            this.$resourceList = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$deferred, this.$resourceList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred<sxi> deferred = this.$deferred;
                this.label = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sxi sxi = (sxi) obj;
            if (sxi == null) {
                return null;
            }
            this.$resourceList.add(sxi);
            return sxi;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super sxi> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromMediaSet$1$1$deferredTasks$1$1", f = "GifSynthesisViewModel.kt", i = {}, l = {723}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super sxi>, Object> {
        final /* synthetic */ qlc $it;
        final /* synthetic */ GifSynthesisViewModel.GifContentSizeType $sizeType;
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, GifSynthesisViewModel.GifContentSizeType gifContentSizeType, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = gifSynthesisViewModel;
            this.$it = qlc;
            this.$sizeType = gifContentSizeType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$it, this.$sizeType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                qlc qlc = this.$it;
                GifSynthesisViewModel.GifContentSizeType gifContentSizeType = this.$sizeType;
                GifContentType gifContentType = GifContentType.PreviewThumbnail;
                this.label = 1;
                obj = GifSynthesisViewModel.H(gifSynthesisViewModel, qlc, gifContentSizeType, gifContentType, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super sxi> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromMediaSet$1$mediaItemList$1", f = "GifSynthesisViewModel.kt", i = {}, l = {Const.CODE_INVALID_INPUT_MAP_COUNT}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends qlc>>, Object> {
        final /* synthetic */ String $originSetPath;
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(GifSynthesisViewModel gifSynthesisViewModel, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = gifSynthesisViewModel;
            this.$originSetPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$originSetPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                String str = this.$originSetPath;
                this.label = 1;
                gifSynthesisViewModel.getClass();
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
                fue b = fue.b(str);
                Intrinsics.checkNotNull(b);
                wmc h = j45.h(b);
                ArrayList arrayList = new ArrayList();
                if (h != null) {
                    List<qlc> M = h.M(0, RangesKt.coerceAtMost(h.q(), 50));
                    Intrinsics.checkNotNullExpressionValue(M, "getSubMediaItem(...)");
                    for (qlc qlc : M) {
                        arrayList.add(qlc);
                    }
                    safeContinuation.resumeWith(Result.m99constructorimpl(arrayList));
                } else {
                    kg8.o("GifSynthesisViewModel", "[loadMediaItemList] load mediaSet failed!", null);
                    safeContinuation.resumeWith(Result.m99constructorimpl(null));
                    Unit unit = Unit.INSTANCE;
                }
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends qlc>> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(GifSynthesisViewModel gifSynthesisViewModel, String str, List<fue> list, OperateMode operateMode, Integer num, Function1<? super Boolean, Unit> function1, GifSynthesisViewModel.GifContentSizeType gifContentSizeType, ArrayList<sxi> arrayList, Continuation<? super l> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisViewModel;
        this.$originSetPath = str;
        this.$filterCShotPath = list;
        this.$mode = operateMode;
        this.$playStartIndex = num;
        this.$resultCallback = function1;
        this.$sizeType = gifContentSizeType;
        this.$resourceList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        l lVar = new l(this.this$0, this.$originSetPath, this.$filterCShotPath, this.$mode, this.$playStartIndex, this.$resultCallback, this.$sizeType, this.$resourceList, continuation);
        lVar.L$0 = obj;
        return lVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0163 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:64:0x01c8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlin.coroutines.Continuation, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0163, code lost:
        if (r12 != false) goto L_0x0136;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0162  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x018b  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
        // Method dump skipped, instructions count: 471
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
