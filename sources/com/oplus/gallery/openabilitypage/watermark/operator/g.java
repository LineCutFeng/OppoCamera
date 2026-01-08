package com.oplus.gallery.openabilitypage.watermark.operator;

import android.graphics.Rect;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.opm;
import com.oplus.aiunit.vision.uoa;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.openabilitypage.watermark.operator.VideoWatermarkOperator;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.io.File;
import java.io.FileDescriptor;
import java.util.AbstractMap;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VideoWatermarkOperator.kt */
@DebugMetadata(c = "com.oplus.gallery.openabilitypage.watermark.operator.VideoWatermarkOperator$removeWatermarkByRect$1", f = "VideoWatermarkOperator.kt", i = {0, 1}, l = {Constant.CODE_PROCESS_ERROR, Constant.CODE_PASSERBY_DETECT_NOT_SUPPORT_IMAGE_SIZE}, m = "invokeSuspend", n = {"dstFile", "dstFile"}, s = {"L$4", "L$3"})
@SourceDebugExtension({"SMAP\nVideoWatermarkOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/VideoWatermarkOperator$removeWatermarkByRect$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,448:1\n1#2:449\n29#3:450\n81#4:451\n*S KotlinDebug\n*F\n+ 1 VideoWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/VideoWatermarkOperator$removeWatermarkByRect$1\n*L\n253#1:450\n253#1:451\n*E\n"})
/* loaded from: classes9.dex */
public final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ Rect $displayRect;
    final /* synthetic */ ParcelFileDescriptor $dstFd;
    final /* synthetic */ Uri $dstUri;
    final /* synthetic */ ParcelFileDescriptor $srcFd;
    final /* synthetic */ Uri $srcUri;
    final /* synthetic */ VideoWatermarkOperator.VideoInfo $videoInfo;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ VideoWatermarkOperator this$0;

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermarkByRect] invalid displayRect";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermarkByRect] Failed to get getVideoInfo";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermarkByRect] Failed,CodecSupport is not";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermarkByRect] saveResult = false";
        }
    }

    /* compiled from: VideoWatermarkOperator.kt */
    @DebugMetadata(c = "com.oplus.gallery.openabilitypage.watermark.operator.VideoWatermarkOperator$removeWatermarkByRect$1$4$exportToDstResult$1", f = "VideoWatermarkOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ ParcelFileDescriptor $dstFd;
        final /* synthetic */ File $dstFile;
        int label;
        final /* synthetic */ VideoWatermarkOperator this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(File file, VideoWatermarkOperator videoWatermarkOperator, ParcelFileDescriptor parcelFileDescriptor, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$dstFile = file;
            this.this$0 = videoWatermarkOperator;
            this.$dstFd = parcelFileDescriptor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$dstFile, this.this$0, this.$dstFd, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(this.$dstFile, 268435456);
                VideoWatermarkOperator videoWatermarkOperator = this.this$0;
                ParcelFileDescriptor parcelFileDescriptor = this.$dstFd;
                try {
                    FileDescriptor fileDescriptor = open.getFileDescriptor();
                    Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
                    FileDescriptor fileDescriptor2 = parcelFileDescriptor.getFileDescriptor();
                    Intrinsics.checkNotNullExpressionValue(fileDescriptor2, "getFileDescriptor(...)");
                    videoWatermarkOperator.getClass();
                    th = null;
                    return Boxing.boxBoolean(VideoWatermarkOperator.e(fileDescriptor, fileDescriptor2, 0, 0));
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(Rect rect, VideoWatermarkOperator.VideoInfo videoInfo, ParcelFileDescriptor parcelFileDescriptor, VideoWatermarkOperator videoWatermarkOperator, Uri uri, Uri uri2, ParcelFileDescriptor parcelFileDescriptor2, Continuation<? super g> continuation) {
        super(2, continuation);
        this.$displayRect = rect;
        this.$videoInfo = videoInfo;
        this.$srcFd = parcelFileDescriptor;
        this.this$0 = videoWatermarkOperator;
        this.$srcUri = uri;
        this.$dstUri = uri2;
        this.$dstFd = parcelFileDescriptor2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        g gVar = new g(this.$displayRect, this.$videoInfo, this.$srcFd, this.this$0, this.$srcUri, this.$dstUri, this.$dstFd, continuation);
        gVar.L$0 = obj;
        return gVar;
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for r12v2, resolved type: com.oplus.aiunit.vision.kb5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, com.oplus.aiunit.vision.fin] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x02c8 A[Catch: all -> 0x03c8, TryCatch #1 {all -> 0x03c8, blocks: (B:99:0x0213, B:102:0x0220, B:103:0x0228, B:106:0x023e, B:107:0x0243, B:109:0x0259, B:111:0x0261, B:113:0x0267, B:117:0x0272, B:120:0x02b6, B:122:0x02bc, B:128:0x02c8, B:129:0x02cd, B:132:0x02db), top: B:168:0x0213 }] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x02d9  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x02db A[Catch: all -> 0x03c8, TRY_LEAVE, TryCatch #1 {all -> 0x03c8, blocks: (B:99:0x0213, B:102:0x0220, B:103:0x0228, B:106:0x023e, B:107:0x0243, B:109:0x0259, B:111:0x0261, B:113:0x0267, B:117:0x0272, B:120:0x02b6, B:122:0x02bc, B:128:0x02c8, B:129:0x02cd, B:132:0x02db), top: B:168:0x0213 }] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x03b9  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x03d3  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01f1  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0203  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
        // Method dump skipped, instructions count: 986
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.watermark.operator.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: VideoWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class d implements opm {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ uoa f14307a;
        public final /* synthetic */ CompletableDeferred<Boolean> b;

        /* compiled from: VideoWatermarkOperator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $code;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$code = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[removeWatermarkByRect] onError, code = " + this.$code;
            }
        }

        /* compiled from: VideoWatermarkOperator.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isCanceled;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z) {
                super(0);
                this.$isCanceled = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[removeWatermarkByRect] onFinish, isCanceled = " + this.$isCanceled;
            }
        }

        /* compiled from: VideoWatermarkOperator.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ OplusEnvironment.StorageType $type;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(OplusEnvironment.StorageType storageType) {
                super(0);
                this.$type = storageType;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[removeWatermarkByRect] onNoStorage = " + this.$type;
            }
        }

        public d(uoa uoa, CompletableDeferred<Boolean> completableDeferred) {
            this.f14307a = uoa;
            this.b = completableDeferred;
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void a(HashMap hashMap, AbstractMap abstractMap) {
            Intrinsics.checkNotNullParameter(abstractMap, "filePathToUriMap");
            Intrinsics.checkNotNullParameter(hashMap, "convertedStatusMaps");
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void b(boolean z) {
            kg8.c("VideoWatermarkOperator", 3, new b(z));
            this.f14307a.release();
            this.b.complete(Boolean.valueOf(!z));
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void c(OplusEnvironment.StorageType storageType) {
            Intrinsics.checkNotNullParameter(storageType, "type");
            kg8.c("VideoWatermarkOperator", 3, new c(storageType));
            this.f14307a.release();
            this.b.complete(Boolean.FALSE);
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onError(int i) {
            kg8.H("VideoWatermarkOperator", 3, new a(i));
            this.f14307a.release();
            this.b.complete(Boolean.FALSE);
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onStart() {
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onProgress(int i) {
        }
    }
}
