package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import com.oplus.aiunit.vision.edo;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.z53;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader.GifContentType;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromPaths$1", f = "GifSynthesisViewModel.kt", i = {0, 1, 1}, l = {775, 779}, m = "invokeSuspend", n = {"deferredTasks", "index$iv", "index"}, s = {"L$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nGifSynthesisViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel$updateBitmapFromPaths$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1718:1\n1603#2,9:1719\n1855#2:1728\n1856#2:1730\n1612#2:1731\n1726#2,3:1732\n1864#2,3:1735\n1#3:1729\n*S KotlinDebug\n*F\n+ 1 GifSynthesisViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel$updateBitmapFromPaths$1\n*L\n763#1:1719,9\n763#1:1728\n763#1:1730\n763#1:1731\n774#1:1732,3\n777#1:1735,3\n763#1:1729\n*E\n"})
/* loaded from: classes10.dex */
public final class n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OperateMode $mode;
    final /* synthetic */ List<fue> $paths;
    final /* synthetic */ Integer $playStartIndex;
    final /* synthetic */ ArrayList<sxi> $resourceList;
    final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
    final /* synthetic */ long $time;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromPaths$1$2$1", f = "GifSynthesisViewModel.kt", i = {}, l = {780}, m = "invokeSuspend", n = {}, s = {})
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
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<sxi> $resourceList;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, ArrayList<sxi> arrayList) {
            super(0);
            this.$time = j;
            this.$resourceList = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[updateBitmapFromPaths] cost time = ");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", resourceListSize = ");
            return z53.b(this.$resourceList, sb);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updateBitmapFromPaths$1$deferredTasks$1$2", f = "GifSynthesisViewModel.kt", i = {}, l = {771}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super sxi>, Object> {
        final /* synthetic */ qlc $mediaItem;
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = gifSynthesisViewModel;
            this.$mediaItem = qlc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$mediaItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                qlc qlc = this.$mediaItem;
                GifSynthesisViewModel.GifContentSizeType gifContentSizeType = GifSynthesisViewModel.GifContentSizeType.PreviewThumb;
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
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n(List<fue> list, GifSynthesisViewModel gifSynthesisViewModel, OperateMode operateMode, Integer num, Function1<? super Boolean, Unit> function1, ArrayList<sxi> arrayList, long j, Continuation<? super n> continuation) {
        super(2, continuation);
        this.$paths = list;
        this.this$0 = gifSynthesisViewModel;
        this.$mode = operateMode;
        this.$playStartIndex = num;
        this.$resultCallback = function1;
        this.$resourceList = arrayList;
        this.$time = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        n nVar = new n(this.$paths, this.this$0, this.$mode, this.$playStartIndex, this.$resultCallback, this.$resourceList, this.$time, continuation);
        nVar.L$0 = obj;
        return nVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00bc, code lost:
        if (r8 != false) goto L_0x009e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 287
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
