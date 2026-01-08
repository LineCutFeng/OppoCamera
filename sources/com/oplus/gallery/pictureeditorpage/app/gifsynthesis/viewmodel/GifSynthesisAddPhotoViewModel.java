package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import com.android.providers.downloads.Downloads;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.aiunit.vision.c39;
import com.oplus.aiunit.vision.cm7;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.dw4;
import com.oplus.aiunit.vision.dxf;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r6e;
import com.oplus.aiunit.vision.t3e;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel;", "Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/BaseLoadingViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", com.baidu.mapauto.auth.net.a.b, "b", "c", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGifSynthesisAddPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 Timing.kt\nkotlin/system/TimingKt\n+ 6 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,583:1\n1#2:584\n1#2:593\n1#2:600\n37#3,2:585\n25#3,6:587\n31#3,2:594\n42#3:599\n39#3,6:601\n46#4,3:596\n46#4,3:612\n17#5,5:607\n22#5:615\n26#6:616\n*S KotlinDebug\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel\n*L\n290#1:593\n289#1:600\n289#1:585,2\n290#1:587,6\n290#1:594,2\n289#1:599\n289#1:601,6\n298#1:596,3\n339#1:612,3\n336#1:607,5\n336#1:615\n409#1:616\n*E\n"})
/* loaded from: classes10.dex */
public final class GifSynthesisAddPhotoViewModel extends BaseLoadingViewModel {
    public final SingleLiveEvent<List<dxf>> b = new SingleLiveEvent<>();
    public final SingleLiveEvent<Integer> c = new SingleLiveEvent<>();
    public boolean d = true;
    public t3e e;
    public r6e f;
    public c g;

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final qlc f15281a;
        public final Deferred<Bitmap> b;

        public a(qlc qlc, Deferred<Bitmap> deferred) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Intrinsics.checkNotNullParameter(deferred, "deferred");
            this.f15281a = qlc;
            this.b = deferred;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f15281a, aVar.f15281a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f15281a.hashCode() * 31);
        }

        public final String toString() {
            return "LoadData(mediaItem=" + this.f15281a + ", deferred=" + this.b + ')';
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final GifSynthesisDataManager.b f15282a;
        public final Deferred<Bitmap> b;

        public b(GifSynthesisDataManager.b bVar, Deferred<Bitmap> deferred) {
            Intrinsics.checkNotNullParameter(bVar, "oliveThumbnailData");
            Intrinsics.checkNotNullParameter(deferred, "deferred");
            this.f15282a = bVar;
            this.b = deferred;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f15282a, bVar.f15282a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f15282a.hashCode() * 31);
        }

        public final String toString() {
            return "LoadOliveData(oliveThumbnailData=" + this.f15282a + ", deferred=" + this.b + ')';
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final long f15283a;
        public final long b;
        public final long c;
        public final long d;

        public c() {
            this(0, 0, 0, 0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f15283a == cVar.f15283a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.d) + u8b.a(this.c, u8b.a(this.b, Long.hashCode(this.f15283a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VideoInfo(offset=");
            sb.append(this.f15283a);
            sb.append(", length=");
            sb.append(this.b);
            sb.append(", videoStartUs=");
            sb.append(this.c);
            sb.append(", videoEndUs=");
            return mu7.a(sb, this.d, ')');
        }

        public c(long j, long j2, long j3, long j4) {
            this.f15283a = j;
            this.b = j2;
            this.c = j3;
            this.d = j4;
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$loadCShotData$1", f = "GifSynthesisAddPhotoViewModel.kt", i = {0, 0, 0}, l = {VibrateUtils.TYPE_STEPABLE_EDGE}, m = "invokeSuspend", n = {"returnList", "data", "start$iv"}, s = {"L$0", "L$4", "J$0"})
    @SourceDebugExtension({"SMAP\nGifSynthesisAddPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$loadCShotData$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,583:1\n29#2:584\n81#3:585\n766#4:586\n857#4,2:587\n1855#4,2:594\n1855#4,2:596\n17#5,5:589\n22#5:598\n*S KotlinDebug\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$loadCShotData$1\n*L\n131#1:584\n131#1:585\n141#1:586\n141#1:587,2\n147#1:594,2\n152#1:596,2\n145#1:589,5\n145#1:598\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends SuspendLambda implements Function1<Continuation<? super List<dxf>>, Object> {
        final /* synthetic */ List<fue> $filterCShotPath;
        final /* synthetic */ wmc $mediaSet;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(wmc wmc, GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, List<fue> list, Continuation<? super d> continuation) {
            super(1, continuation);
            this.$mediaSet = wmc;
            this.this$0 = gifSynthesisAddPhotoViewModel;
            this.$filterCShotPath = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new d(this.$mediaSet, this.this$0, this.$filterCShotPath, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r9v8. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX DEBUG: Type inference failed for r9v11. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Type inference failed for: r8v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r8v10 */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00d7 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:23:0x0061, B:25:0x0079, B:26:0x0084, B:28:0x008a, B:30:0x0099, B:32:0x009e, B:33:0x00ad, B:35:0x00b3, B:36:0x00c9, B:37:0x00d1, B:39:0x00d7, B:42:0x00f4, B:44:0x00f9, B:45:0x0114), top: B:54:0x000a }] */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x00f9 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:23:0x0061, B:25:0x0079, B:26:0x0084, B:28:0x008a, B:30:0x0099, B:32:0x009e, B:33:0x00ad, B:35:0x00b3, B:36:0x00c9, B:37:0x00d1, B:39:0x00d7, B:42:0x00f4, B:44:0x00f9, B:45:0x0114), top: B:54:0x000a }] */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x0114 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:23:0x0061, B:25:0x0079, B:26:0x0084, B:28:0x008a, B:30:0x0099, B:32:0x009e, B:33:0x00ad, B:35:0x00b3, B:36:0x00c9, B:37:0x00d1, B:39:0x00d7, B:42:0x00f4, B:44:0x00f9, B:45:0x0114), top: B:54:0x000a }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
            // Method dump skipped, instructions count: 318
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super List<dxf>> continuation) {
            return ((d) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<List<dxf>, Unit> {
        final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel) {
            super(1);
            this.this$0 = gifSynthesisAddPhotoViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<dxf> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<dxf> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            this.this$0.b.setValue(list);
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<Throwable, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke(th);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "it");
            kg8.o("GifSynthesisAddPhotoViewModel", "loadCShotData error it " + th, null);
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$loadMultipleSelectionData$1", f = "GifSynthesisAddPhotoViewModel.kt", i = {0, 0, 0}, l = {Downloads.Impl.STATUS_QUEUED_FOR_WIFI}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u245", "data", "start$iv"}, s = {"L$1", "L$4", "J$0"})
    @SourceDebugExtension({"SMAP\nGifSynthesisAddPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$loadMultipleSelectionData$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,583:1\n29#2:584\n81#3:585\n17#4,5:586\n22#4:595\n1855#5,2:591\n1855#5,2:593\n*S KotlinDebug\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$loadMultipleSelectionData$1\n*L\n184#1:584\n184#1:585\n185#1:586,5\n185#1:595\n187#1:591,2\n194#1:593,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g extends SuspendLambda implements Function1<Continuation<? super List<dxf>>, Object> {
        final /* synthetic */ List<fue> $loadMultiplePhotoList;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, List<fue> list, Continuation<? super g> continuation) {
            super(1, continuation);
            this.this$0 = gifSynthesisAddPhotoViewModel;
            this.$loadMultiplePhotoList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new g(this.this$0, this.$loadMultiplePhotoList, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r6v2. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Type inference failed for: r7v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r11v8, types: [com.oplus.aiunit.vision.qlc] */
        /* JADX WARN: Type inference failed for: r11v9 */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00a3 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:21:0x005e, B:22:0x006d, B:24:0x0073, B:26:0x0081, B:30:0x0088, B:31:0x0095, B:32:0x009d, B:34:0x00a3, B:37:0x00c0, B:39:0x00c5, B:40:0x00e0), top: B:49:0x000a }] */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00c5 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:21:0x005e, B:22:0x006d, B:24:0x0073, B:26:0x0081, B:30:0x0088, B:31:0x0095, B:32:0x009d, B:34:0x00a3, B:37:0x00c0, B:39:0x00c5, B:40:0x00e0), top: B:49:0x000a }] */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00e0 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #1 {all -> 0x002b, blocks: (B:6:0x0024, B:21:0x005e, B:22:0x006d, B:24:0x0073, B:26:0x0081, B:30:0x0088, B:31:0x0095, B:32:0x009d, B:34:0x00a3, B:37:0x00c0, B:39:0x00c5, B:40:0x00e0), top: B:49:0x000a }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
            // Method dump skipped, instructions count: 266
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super List<dxf>> continuation) {
            return ((g) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<List<dxf>, Unit> {
        final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel) {
            super(1);
            this.this$0 = gifSynthesisAddPhotoViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<dxf> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<dxf> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            this.this$0.b.setValue(list);
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<Throwable, Unit> {
        public static final i INSTANCE = new i();

        public i() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke(th);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "it");
            kg8.o("GifSynthesisAddPhotoViewModel", "loadMultipleSelectionData error it " + th, null);
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$loadOliveData$1", f = "GifSynthesisAddPhotoViewModel.kt", i = {0, 0, 0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4}, l = {230, 231, 247, 252, 256}, m = "invokeSuspend", n = {"returnList", "deferred", "mediaItem", "returnList", "mediaItem", "returnList", "ability", "mediaItem", "loadDataList", "destination$iv$iv", "oliveThumbnailData", "completeDeferred", "start$iv", "returnList", "ability", "mediaItem", "loadDataList", "destination$iv$iv", "start$iv", "returnList", "data", "start$iv"}, s = {"L$0", "L$4", "L$5", "L$0", "L$4", "L$0", "L$3", "L$4", "L$5", "L$6", "L$8", "L$10", "J$0", "L$0", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$3", "J$0"})
    @SourceDebugExtension({"SMAP\nGifSynthesisAddPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$loadOliveData$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,583:1\n29#2:584\n81#3:585\n17#4,5:586\n22#4:598\n1#5:591\n1549#6:592\n1620#6,3:593\n1855#6,2:596\n*S KotlinDebug\n*F\n+ 1 GifSynthesisAddPhotoViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisAddPhotoViewModel$loadOliveData$1\n*L\n233#1:584\n233#1:585\n234#1:586,5\n234#1:598\n236#1:592\n236#1:593,3\n254#1:596,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class j extends SuspendLambda implements Function1<Continuation<? super List<dxf>>, Object> {
        final /* synthetic */ String $itemPath;
        final /* synthetic */ List<GifSynthesisDataManager.b> $oliveThumbnailDataList;
        long J$0;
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
        int label;
        final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

        /* compiled from: GifSynthesisAddPhotoViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ long $elapsedTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(0);
                this.$elapsedTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "loadOLiveData cost total time: " + this.$elapsedTime;
            }
        }

        /* compiled from: GifSynthesisAddPhotoViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$loadOliveData$1$1$elapsedTime$1$2$deferred$1", f = "GifSynthesisAddPhotoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation, Object> {
            int label;

            public b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, List<GifSynthesisDataManager.b> list, Continuation<? super j> continuation) {
            super(1, continuation);
            this.$itemPath = str;
            this.this$0 = gifSynthesisAddPhotoViewModel;
            this.$oliveThumbnailDataList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new j(this.$itemPath, this.this$0, this.$oliveThumbnailDataList, continuation);
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:190:? */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:128:0x0350 */
        /* JADX DEBUG: Multi-variable search result rejected for r14v17, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r14v25, resolved type: java.lang.String */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v24 */
        /* JADX WARNING: Removed duplicated region for block: B:107:0x02bd A[Catch: all -> 0x02c4, TRY_LEAVE, TryCatch #16 {all -> 0x02c4, blocks: (B:107:0x02bd, B:102:0x0287, B:103:0x028a, B:98:0x0270), top: B:204:0x0226 }] */
        /* JADX WARNING: Removed duplicated region for block: B:121:0x02f4  */
        /* JADX WARNING: Removed duplicated region for block: B:125:0x031a A[Catch: all -> 0x0350, TryCatch #9 {all -> 0x0350, blocks: (B:122:0x02fb, B:123:0x0310, B:125:0x031a, B:126:0x0324, B:113:0x02cf), top: B:189:0x02cf }] */
        /* JADX WARNING: Removed duplicated region for block: B:141:0x037d  */
        /* JADX WARNING: Removed duplicated region for block: B:143:0x0385  */
        /* JADX WARNING: Removed duplicated region for block: B:147:0x03c0  */
        /* JADX WARNING: Removed duplicated region for block: B:171:0x04c4  */
        /* JADX WARNING: Removed duplicated region for block: B:176:0x04f7  */
        /* JADX WARNING: Removed duplicated region for block: B:178:0x050a  */
        /* JADX WARNING: Removed duplicated region for block: B:181:0x0528  */
        /* JADX WARNING: Removed duplicated region for block: B:186:0x0558  */
        /* JADX WARNING: Removed duplicated region for block: B:187:0x0573  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x015e  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x0161  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x0164  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x016b  */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x017f  */
        /* JADX WARNING: Removed duplicated region for block: B:70:0x01e8  */
        /* JADX WARNING: Removed duplicated region for block: B:78:0x0209 A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #13 {all -> 0x01d5, blocks: (B:59:0x01cd, B:71:0x01ea, B:73:0x01f2, B:75:0x01fc, B:77:0x0201, B:78:0x0209), top: B:195:0x01cd }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r32) {
            /*
            // Method dump skipped, instructions count: 1411
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super List<dxf>> continuation) {
            return ((j) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<List<dxf>, Unit> {
        final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel) {
            super(1);
            this.this$0 = gifSynthesisAddPhotoViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<dxf> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<dxf> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            this.this$0.b.setValue(list);
        }
    }

    /* compiled from: GifSynthesisAddPhotoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<Throwable, Unit> {
        public static final l INSTANCE = new l();

        public l() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke(th);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "it");
            kg8.o("GifSynthesisAddPhotoViewModel", "loadOliveData error it " + th, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GifSynthesisAddPhotoViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object D(com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel r19, com.oplus.aiunit.vision.qlc r20, kotlinx.coroutines.CompletableDeferred r21, kotlin.coroutines.Continuation r22) {
        /*
            r0 = r19
            r1 = r20
            r2 = r22
            r19.getClass()
            boolean r3 = r2 instanceof com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.e
            if (r3 == 0) goto L_0x001c
            r3 = r2
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.e r3 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.e) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001c
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x0021
        L_0x001c:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.e r3 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.e
            r3.<init>(r0, r2)
        L_0x0021:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            java.lang.String r6 = "getFilePath(...)"
            r7 = 1
            if (r5 == 0) goto L_0x0051
            if (r5 != r7) goto L_0x0049
            java.lang.Object r0 = r3.L$3
            com.oplus.aiunit.vision.npd r0 = (com.oplus.aiunit.vision.npd) r0
            java.lang.Object r1 = r3.L$2
            kotlinx.coroutines.CompletableDeferred r1 = (kotlinx.coroutines.CompletableDeferred) r1
            java.lang.Object r4 = r3.L$1
            com.oplus.aiunit.vision.qlc r4 = (com.oplus.aiunit.vision.qlc) r4
            java.lang.Object r3 = r3.L$0
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel r3 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel) r3
            kotlin.ResultKt.throwOnFailure(r2)
            r2 = r0
            r9 = r1
            r0 = r3
            r1 = r4
            goto L_0x00b8
        L_0x0049:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0051:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.String r2 = r20.w()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)
            java.lang.String r5 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            com.oplus.aiunit.vision.xod r5 = new com.oplus.aiunit.vision.xod
            com.oplus.aiunit.vision.tv7 r8 = new com.oplus.aiunit.vision.tv7
            r8.<init>(r2)
            r5.<init>(r8)
            com.oplus.aiunit.vision.npd r2 = r5.b()
            if (r2 == 0) goto L_0x00cb
            com.oplus.aiunit.vision.i0d r5 = r2.h
            if (r5 == 0) goto L_0x0099
            long r9 = r5.b
            long r11 = r5.c
            java.lang.Long r8 = r5.e
            r13 = 0
            if (r8 == 0) goto L_0x0083
            long r15 = r8.longValue()
            goto L_0x0084
        L_0x0083:
            r15 = r13
        L_0x0084:
            java.lang.Long r5 = r5.f
            if (r5 == 0) goto L_0x008c
            long r13 = r5.longValue()
        L_0x008c:
            r17 = r13
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$c r5 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$c
            r8 = r5
            r13 = r15
            r15 = r17
            r8.<init>(r9, r11, r13, r15)
            r0.g = r5
        L_0x0099:
            kotlinx.coroutines.Dispatchers r5 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.ExecutorCoroutineDispatcher r5 = com.oplus.aiunit.vision.tfj.e(r5)
            com.oplus.aiunit.vision.x29 r8 = new com.oplus.aiunit.vision.x29
            r9 = 0
            r8.<init>(r0, r1, r2, r9)
            r3.L$0 = r0
            r3.L$1 = r1
            r9 = r21
            r3.L$2 = r9
            r3.L$3 = r2
            r3.label = r7
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r5, r8, r3)
            if (r3 != r4) goto L_0x00b8
            goto L_0x00d6
        L_0x00b8:
            com.oplus.aiunit.vision.t3e r3 = new com.oplus.aiunit.vision.t3e
            java.lang.String r1 = r1.w()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            com.oplus.aiunit.vision.i0d r2 = r2.h
            com.oplus.aiunit.vision.r6e r2 = r0.f
            r3.<init>(r1, r2)
            r0.e = r3
            goto L_0x00cd
        L_0x00cb:
            r9 = r21
        L_0x00cd:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            r9.complete(r0)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L_0x00d6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel.D(com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel, com.oplus.aiunit.vision.qlc, kotlinx.coroutines.CompletableDeferred, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object E(com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel r4, com.oplus.aiunit.vision.t3e r5, com.oplus.aiunit.vision.qlc r6, long r7, kotlin.coroutines.Continuation r9) {
        /*
            r4.getClass()
            boolean r0 = r9 instanceof com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.f
            if (r0 == 0) goto L_0x0016
            r0 = r9
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.f r0 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.f) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.f r0 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.f
            r0.<init>(r4, r9)
        L_0x001b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r4 = r0.L$0
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel r4 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel) r4
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x004d
        L_0x0030:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0038:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r5 == 0) goto L_0x0052
            r9 = 0
            int r9 = com.oplus.aiunit.vision.m6m.g(r9)
            r0.L$0 = r4
            r0.label = r3
            android.graphics.Bitmap r9 = r5.a(r6, r7, r9)
            if (r9 != r1) goto L_0x004d
            goto L_0x005b
        L_0x004d:
            r1 = r9
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 != 0) goto L_0x005b
        L_0x0052:
            com.oplus.aiunit.vision.y29 r4 = com.oplus.aiunit.vision.y29.INSTANCE
            r5 = 2
            java.lang.String r6 = "GifSynthesisAddPhotoViewModel"
            r1 = 0
            com.oplus.aiunit.vision.kg8.u(r6, r1, r4, r5)
        L_0x005b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel.E(com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel, com.oplus.aiunit.vision.t3e, com.oplus.aiunit.vision.qlc, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Deferred F(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, dka dka, qlc qlc) {
        gifSynthesisAddPhotoViewModel.getClass();
        return BuildersKt__Builders_commonKt.async$default(gifSynthesisAddPhotoViewModel, null, null, new c39(gifSynthesisAddPhotoViewModel, dka, qlc, null), 3, null);
    }

    public final void H(String str, List<fue> list) {
        Intrinsics.checkNotNullParameter(str, "originSetPath");
        Intrinsics.checkNotNullParameter(list, "filterCShotPath");
        fue b2 = fue.b(str);
        Intrinsics.checkNotNull(b2);
        cm7.b(this, new dw4("loadCShotData", tfj.b(Dispatchers.INSTANCE)), new d(j45.h(b2), this, list, null), new e(this), f.INSTANCE);
    }

    public final void I(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "loadMultiplePhotoList");
        cm7.b(this, new dw4("loadMultipleSelectionData", tfj.b(Dispatchers.INSTANCE)), new g(this, list, null), new h(this), i.INSTANCE);
    }

    public final void J(String str, List<GifSynthesisDataManager.b> list) {
        Intrinsics.checkNotNullParameter(str, "itemPath");
        Intrinsics.checkNotNullParameter(list, "oliveThumbnailDataList");
        cm7.b(this, new dw4("loadOLiveData", tfj.b(Dispatchers.INSTANCE)), new j(str, this, list, null), new k(this), l.INSTANCE);
    }

    public final void K(GifSynthesisDataManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "gifSynthesisData");
        int i2 = aVar.f15273a;
        if (i2 == 0) {
            H(aVar.b, aVar.c);
        } else if (i2 == 1) {
            I(aVar.d);
        } else if (i2 != 2) {
            kg8.K("GifSynthesisAddPhotoViewModel", "[preloadThumbnailBitmapData] invalid jumpType, no need loading gif synthesis data!", null);
        } else {
            J(aVar.f, aVar.e);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "GifSynthesisAddPhotoViewModel";
    }
}
