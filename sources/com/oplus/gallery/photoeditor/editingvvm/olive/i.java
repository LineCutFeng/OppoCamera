package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.net.Uri;
import com.oplus.aiunit.vision.pqd;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.w3e;
import com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyLoadThumbnailList$1", f = "OliveVM.kt", i = {1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {1190, 1200, 1205, Const.CODE_INVALID_INPUT_MAP_INDEX}, m = "invokeSuspend", n = {"mediaItem", "oliveThumbnailList", "operatingRecords", "mediaItem", "oliveThumbnailList", "operatingRecords", "oliveThumbnailItem", "index$iv", "index", "mediaItem", "oliveThumbnailList", "operatingRecords", "index$iv", "index"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$7", "I$1", "I$2", "L$0", "L$1", "L$2", "I$1", "I$2"})
@SourceDebugExtension({"SMAP\nOliveVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$notifyLoadThumbnailList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2607:1\n766#2:2608\n857#2,2:2609\n1864#2,2:2611\n1866#2:2614\n1#3:2613\n*S KotlinDebug\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$notifyLoadThumbnailList$1\n*L\n1195#1:2608\n1195#1:2609,2\n1204#1:2611,2\n1204#1:2614\n*E\n"})
/* loaded from: classes10.dex */
public final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ w3e $bean;
    final /* synthetic */ long $count;
    final /* synthetic */ long $duration;
    final /* synthetic */ boolean $isFromUIConfigChange;
    final /* synthetic */ b $loader;
    final /* synthetic */ int $thumbnailMaxLength;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyLoadThumbnailList$1$1$1", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends pqd>>, Object> {
        final /* synthetic */ List<pqd> $oliveThumbnailList;
        final /* synthetic */ int $thumbnailMaxLength;
        int label;
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, List<pqd> list, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$oliveThumbnailList = list;
            this.$thumbnailMaxLength = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$oliveThumbnailList, this.$thumbnailMaxLength, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends pqd>> continuation) {
            return invoke(coroutineScope, (Continuation<? super List<pqd>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return h.o(this.this$0, this.$oliveThumbnailList, this.$thumbnailMaxLength);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<pqd>> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OliveVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyLoadThumbnailList$1$2$2$1$1", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends pqd>>, Object> {
        final /* synthetic */ List<pqd> $oliveThumbnailList;
        final /* synthetic */ int $thumbnailMaxLength;
        int label;
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(h hVar, List<pqd> list, int i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$oliveThumbnailList = list;
            this.$thumbnailMaxLength = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$oliveThumbnailList, this.$thumbnailMaxLength, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends pqd>> continuation) {
            return invoke(coroutineScope, (Continuation<? super List<pqd>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return h.o(this.this$0, this.$oliveThumbnailList, this.$thumbnailMaxLength);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<pqd>> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OliveVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyLoadThumbnailList$1$mediaItem$1", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super qlc>, Object> {
        final /* synthetic */ b $loader;
        int label;
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar, b bVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$loader = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$loader, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                h hVar = this.this$0;
                Uri uri = this.$loader.f14857a.f14858a;
                List<String> list = h.Q;
                return hVar.A(uri);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super qlc> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j, long j2, h hVar, boolean z, w3e w3e, b bVar, int i, Continuation<? super i> continuation) {
        super(2, continuation);
        this.$duration = j;
        this.$count = j2;
        this.this$0 = hVar;
        this.$isFromUIConfigChange = z;
        this.$bean = w3e;
        this.$loader = bVar;
        this.$thumbnailMaxLength = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i(this.$duration, this.$count, this.this$0, this.$isFromUIConfigChange, this.$bean, this.$loader, this.$thumbnailMaxLength, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0227  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0236  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x02c4 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x02da A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02ed  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
        // Method dump skipped, instructions count: 780
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
