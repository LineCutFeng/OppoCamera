package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.Rational;
import android.util.Size;
import com.cdv.utils.NvAndroidUtils;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoFrameRetriever;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoStreamInfo;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.Hashtable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: InfoImpl.kt */
@SourceDebugExtension({"SMAP\nInfoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfoImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/InfoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,315:1\n1#2:316\n45#3,4:317\n45#3,4:321\n45#3,4:335\n120#4,10:325\n*S KotlinDebug\n*F\n+ 1 InfoImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/InfoImpl\n*L\n114#1:317,4\n144#1:321,4\n213#1:335,4\n160#1:325,10\n*E\n"})
/* loaded from: classes10.dex */
public final class e1b implements fca {
    public static final long i = DurationKt.toDuration(10L, DurationUnit.SECONDS);
    public static final Lazy<Boolean> j = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<Boolean> k = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<Boolean> l = LazyKt.lazy(b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final NvsStreamingContext f3507a;
    public final wam b;
    public final gh1 c;
    public final String d;
    public final tjn e;
    public final Lazy f = LazyKt.lazy(new f1b(this));
    public final Mutex g = MutexKt.Mutex$default(false, 1, null);
    public final Size h = c();

    /* compiled from: InfoImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ultra_hdr", false, 6));
        }
    }

    /* compiled from: InfoImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean valueOf = Boolean.valueOf(NvAndroidUtils.isColorFormatSupportByMediaCodec("video/hevc", false, 54));
            u4c.a("[isPlatformSupportP010Decode] support:", valueOf.booleanValue(), "InfoImpl", 3);
            return valueOf;
        }
    }

    /* compiled from: InfoImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_uhdr_transform", false, 6));
        }
    }

    /* compiled from: InfoImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d implements NvsStreamingContext.ImageGrabberCallbackExt {

        /* renamed from: a  reason: collision with root package name */
        public Function2<? super Long, ? super Bitmap, Unit> f3508a;
        public Function2<? super Long, ? super Bitmap, Unit> b;

        @Override // com.meicam.sdk.NvsStreamingContext.ImageGrabberCallback
        public final void onImageGrabbedArrived(Bitmap bitmap, long j) {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.ImageGrabberCallbackExt
        public final void onImageGrabbedArrived(NvsTimeline nvsTimeline, Bitmap bitmap, Hashtable<String, Object> hashtable) {
            Long l = null;
            Object obj = hashtable != null ? hashtable.get(NvsStreamingContext.IMAGE_GRABBER_META_DATA_KEY_IMAGE_FROM_SEEK) : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            Object obj2 = hashtable != null ? hashtable.get(NvsStreamingContext.IMAGE_GRABBER_META_DATA_KEY_TIMESTAMP) : null;
            if (obj2 instanceof Long) {
                l = (Long) obj2;
            }
            long longValue = l != null ? l.longValue() : 0;
            if (booleanValue) {
                Function2<? super Long, ? super Bitmap, Unit> function2 = this.b;
                if (function2 != null) {
                    function2.invoke(Long.valueOf(longValue), bitmap);
                    return;
                }
                return;
            }
            Function2<? super Long, ? super Bitmap, Unit> function22 = this.f3508a;
            if (function22 != null) {
                function22.invoke(Long.valueOf(longValue), bitmap);
            }
        }
    }

    /* compiled from: InfoImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.InfoImpl", f = "InfoImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, l = {Constant.CODE_LOW_MEMORY_ERROR, 180}, m = "grabTimelineImage", n = {"this", "config", "colorSpace", "safeTimeline", "scale", "$this$withLock_u24default$iv", "startTime", "time", "$this$withLock_u24default$iv", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "J$0"})
    /* loaded from: classes10.dex */
    public static final class e extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ e1b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(e1b e1b, Continuation<? super e> continuation) {
            super(continuation);
            this.this$0 = e1b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.Y3(0, 0, null, null, this);
        }
    }

    /* compiled from: InfoImpl.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ long $timeUs;
        final /* synthetic */ e1b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j, e1b e1b) {
            super(0);
            this.$timeUs = j;
            this.this$0 = e1b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "grabTimelineImage, start, timeUs=" + this.$timeUs + ", duration=" + this.this$0.b.f11623a.getDuration();
        }
    }

    /* compiled from: InfoImpl.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("grabTimelineImage, costTime="));
        }
    }

    /* compiled from: InfoImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.InfoImpl$grabTimelineImage$resultBitmap$1$1", f = "InfoImpl.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class h extends SuspendLambda implements Function2<ProducerScope<? super Bitmap>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ColorSpace $colorSpace;
        final /* synthetic */ Bitmap.Config $config;
        final /* synthetic */ NvsTimeline $safeTimeline;
        final /* synthetic */ NvsRational $scale;
        final /* synthetic */ long $time;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e1b this$0;

        /* compiled from: InfoImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function2<Long, Bitmap, Unit> {
            final /* synthetic */ ProducerScope<Bitmap> $$this$callbackFlow;

            /* compiled from: InfoImpl.kt */
            /* renamed from: com.oplus.aiunit.vision.e1b$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0157a extends Lambda implements Function0<String> {
                final /* synthetic */ Bitmap $bitmap;
                final /* synthetic */ long $timestamp;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0157a(long j, Bitmap bitmap) {
                    super(0);
                    this.$timestamp = j;
                    this.$bitmap = bitmap;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("grabTimelineImage, success ");
                    sb.append(this.$timestamp);
                    sb.append(", colorSpace:");
                    Bitmap bitmap = this.$bitmap;
                    Integer num = null;
                    sb.append(bitmap != null ? bitmap.getColorSpace() : null);
                    sb.append(FileHighlighter.PARAMS_DIVIDER);
                    Bitmap bitmap2 = this.$bitmap;
                    sb.append(bitmap2 != null ? Integer.valueOf(bitmap2.getWidth()) : null);
                    sb.append('x');
                    Bitmap bitmap3 = this.$bitmap;
                    if (bitmap3 != null) {
                        num = Integer.valueOf(bitmap3.getHeight());
                    }
                    sb.append(num);
                    return sb.toString();
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super android.graphics.Bitmap> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProducerScope<? super Bitmap> producerScope) {
                super(2);
                this.$$this$callbackFlow = producerScope;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Bitmap bitmap) {
                invoke(l.longValue(), bitmap);
                return Unit.INSTANCE;
            }

            public final void invoke(long j, Bitmap bitmap) {
                kg8.c("InfoImpl", 3, new C0157a(j, bitmap));
                this.$$this$callbackFlow.mo1583trySendJP2dKIU(bitmap);
                SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
            }
        }

        /* compiled from: InfoImpl.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "grabTimelineImage, failed.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(e1b e1b, NvsTimeline nvsTimeline, long j, NvsRational nvsRational, Bitmap.Config config, ColorSpace colorSpace, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = e1b;
            this.$safeTimeline = nvsTimeline;
            this.$time = j;
            this.$scale = nvsRational;
            this.$config = config;
            this.$colorSpace = colorSpace;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.this$0, this.$safeTimeline, this.$time, this.$scale, this.$config, this.$colorSpace, continuation);
            hVar.L$0 = obj;
            return hVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x0099  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00b0 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L_0x0018
                if (r1 != r2) goto L_0x0010
                kotlin.ResultKt.throwOnFailure(r13)
                goto L_0x00b1
            L_0x0010:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L_0x0018:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                kotlinx.coroutines.channels.ProducerScope r13 = (kotlinx.coroutines.channels.ProducerScope) r13
                com.oplus.aiunit.vision.e1b r1 = r12.this$0
                kotlin.Lazy<java.lang.Boolean> r3 = com.oplus.aiunit.vision.e1b.j
                kotlin.Lazy r1 = r1.f
                java.lang.Object r1 = r1.getValue()
                com.oplus.aiunit.vision.e1b$d r1 = (com.oplus.aiunit.vision.e1b.d) r1
                com.oplus.aiunit.vision.e1b$h$a r3 = new com.oplus.aiunit.vision.e1b$h$a
                r3.<init>(r13)
                r1.f3508a = r3
                com.oplus.aiunit.vision.e1b r1 = r12.this$0
                com.meicam.sdk.NvsStreamingContext r3 = r1.f3507a
                com.meicam.sdk.NvsTimeline r4 = r12.$safeTimeline
                long r5 = r12.$time
                com.meicam.sdk.NvsRational r7 = r12.$scale
                android.graphics.Bitmap$Config r8 = r12.$config
                android.graphics.ColorSpace r1 = r12.$colorSpace
                boolean r9 = com.oplus.aiunit.vision.h01.c()
                r11 = 0
                if (r9 != 0) goto L_0x0048
                goto L_0x0091
            L_0x0048:
                android.graphics.ColorSpace r9 = com.oplus.aiunit.vision.yk4.j()
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9)
                if (r9 == 0) goto L_0x0059
                android.graphics.ColorSpace$Named r1 = android.graphics.ColorSpace.Named.SRGB
                java.lang.String r1 = r1.toString()
                goto L_0x008f
            L_0x0059:
                android.graphics.ColorSpace r9 = com.oplus.aiunit.vision.yk4.c()
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9)
                if (r9 == 0) goto L_0x006a
                android.graphics.ColorSpace$Named r1 = android.graphics.ColorSpace.Named.DISPLAY_P3
                java.lang.String r1 = r1.toString()
                goto L_0x008f
            L_0x006a:
                android.graphics.ColorSpace r9 = com.oplus.aiunit.vision.yk4.a()
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9)
                if (r9 == 0) goto L_0x007d
                android.graphics.ColorSpace$Named r1 = com.oplus.aiunit.vision.gl4.a()
                java.lang.String r1 = r1.toString()
                goto L_0x008f
            L_0x007d:
                android.graphics.ColorSpace r9 = com.oplus.aiunit.vision.yk4.b()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9)
                if (r1 == 0) goto L_0x0091
                android.graphics.ColorSpace$Named r1 = com.oplus.aiunit.vision.hl4.a()
                java.lang.String r1 = r1.toString()
            L_0x008f:
                r9 = r1
                goto L_0x0092
            L_0x0091:
                r9 = r11
            L_0x0092:
                r10 = 0
                boolean r1 = r3.grabImageFromTimelineAsync(r4, r5, r7, r8, r9, r10)
                if (r1 != 0) goto L_0x00a8
                r13.mo1583trySendJP2dKIU(r11)
                kotlinx.coroutines.channels.SendChannel.DefaultImpls.close$default(r13, r11, r2, r11)
                com.oplus.aiunit.vision.e1b$h$b r1 = com.oplus.aiunit.vision.e1b.h.b.INSTANCE
                r3 = 4
                java.lang.String r4 = "InfoImpl"
                r5 = 3
                com.oplus.aiunit.vision.kg8.s(r4, r5, r11, r1, r3)
            L_0x00a8:
                r12.label = r2
                java.lang.Object r12 = kotlinx.coroutines.channels.ProduceKt.awaitClose$default(r13, r11, r12, r2, r11)
                if (r12 != r0) goto L_0x00b1
                return r0
            L_0x00b1:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e1b.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ProducerScope<? super Bitmap> producerScope, Continuation<? super Unit> continuation) {
            return ((h) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: InfoImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.InfoImpl$grabTimelineImage$resultBitmap$1$2", f = "InfoImpl.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class i extends SuspendLambda implements Function3<FlowCollector<? super Bitmap>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public i(Continuation<? super i> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v83.f("grabTimelineImage, catch exception = ", (Throwable) this.L$1, "InfoImpl", 3, null);
                this.L$0 = null;
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(FlowCollector<? super Bitmap> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            i iVar = new i(continuation);
            iVar.L$0 = flowCollector;
            iVar.L$1 = th;
            return iVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: InfoImpl.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Ref.IntRef $flag;
        final /* synthetic */ long $time;
        final /* synthetic */ long $timeUs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j, Ref.IntRef intRef, Bitmap bitmap, long j2) {
            super(0);
            this.$timeUs = j;
            this.$flag = intRef;
            this.$bitmap = bitmap;
            this.$time = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getRetrieverImage, timeUs=");
            sb.append(this.$timeUs);
            sb.append(" flag=");
            sb.append(this.$flag.element);
            sb.append(", bmpConfig=");
            Bitmap bitmap = this.$bitmap;
            ColorSpace colorSpace = null;
            sb.append(bitmap != null ? bitmap.getConfig() : null);
            sb.append(", bmpCS=");
            Bitmap bitmap2 = this.$bitmap;
            if (bitmap2 != null) {
                colorSpace = bitmap2.getColorSpace();
            }
            sb.append(colorSpace);
            sb.append(", costTime=");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, " ms");
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
    }

    public e1b(NvsStreamingContext nvsStreamingContext, ven ven, wam wam, gh1 gh1, String str, tjn tjn) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        Intrinsics.checkNotNullParameter(ven, "engine");
        Intrinsics.checkNotNullParameter(wam, "timeline");
        Intrinsics.checkNotNullParameter(gh1, "avInfo");
        Intrinsics.checkNotNullParameter(str, "videoPath");
        Intrinsics.checkNotNullParameter(tjn, "transformConfig");
        this.f3507a = nvsStreamingContext;
        this.b = wam;
        this.c = gh1;
        this.d = str;
        this.e = tjn;
    }

    @Override // com.oplus.aiunit.vision.fca
    public final Size H2() {
        return this.h;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0149 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x014a  */
    @Override // com.oplus.aiunit.vision.fca
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Y3(long r27, int r29, android.graphics.Bitmap.Config r30, android.graphics.ColorSpace r31, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r32) {
        /*
        // Method dump skipped, instructions count: 356
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e1b.Y3(long, int, android.graphics.Bitmap$Config, android.graphics.ColorSpace, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Rational a() {
        NvsRational videoFps = this.b.f11623a.getVideoFps();
        return new Rational(videoFps.num, videoFps.den);
    }

    public final Size c() {
        NvsVideoResolution videoRes = this.b.f11623a.getVideoRes();
        if (videoRes != null) {
            return new Size(videoRes.imageWidth, videoRes.imageHeight);
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3507a.setImageGrabberCallback(null);
    }

    public final gh1 k(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        NvsAVFileInfo aVFileInfo = this.f3507a.getAVFileInfo(str, 1);
        if (aVFileInfo == null) {
            kg8.K("getVideoAndNvsInfo, avFileInfo", "getOrLog:  is null.", null);
            aVFileInfo = null;
        }
        if (aVFileInfo == null) {
            return null;
        }
        long videoStreamDuration = aVFileInfo.getVideoStreamDuration(0);
        NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
        Size size = new Size(videoStreamDimension.width, videoStreamDimension.height);
        int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
        int videoStreamComponentBitCount = aVFileInfo.getVideoStreamComponentBitCount(0);
        int videoStreamCodecType = aVFileInfo.getVideoStreamCodecType(0);
        int videoStreamHDRType = aVFileInfo.getVideoStreamHDRType(0);
        int videoStreamColorPrimaries = aVFileInfo.getVideoStreamColorPrimaries(0);
        int videoStreamColorTranfer = aVFileInfo.getVideoStreamColorTranfer(0);
        NvsRational videoStreamFrameRate = aVFileInfo.getVideoStreamFrameRate(0);
        Intrinsics.checkNotNullExpressionValue(videoStreamFrameRate, "getVideoStreamFrameRate(...)");
        Rational i2 = tr4.i(videoStreamFrameRate);
        NvsRational videoStreamPixelAspectRatio = aVFileInfo.getVideoStreamPixelAspectRatio(0);
        Intrinsics.checkNotNullExpressionValue(videoStreamPixelAspectRatio, "getVideoStreamPixelAspectRatio(...)");
        Rational i3 = tr4.i(videoStreamPixelAspectRatio);
        int audioStreamCount = aVFileInfo.getAudioStreamCount();
        int audioStreamSampleRate = aVFileInfo.getAudioStreamSampleRate(0);
        int audioStreamChannelCount = aVFileInfo.getAudioStreamChannelCount(0);
        ColorSpace e2 = tr4.e(videoStreamColorPrimaries, videoStreamColorTranfer);
        return new gh1(new fgn(videoStreamDuration, size, videoStreamRotation, i2, videoStreamComponentBitCount, videoStreamCodecType, videoStreamHDRType, e2, e2, i3), new yb1(audioStreamCount, audioStreamSampleRate, audioStreamChannelCount));
    }

    public final Bitmap m(long j2, boolean z) {
        int i2;
        Integer num;
        NvsVideoStreamInfo nvVideoStreamInfo;
        int i3;
        long currentTimeMillis = System.currentTimeMillis();
        NvsStreamingContext nvsStreamingContext = this.f3507a;
        boolean z2 = false;
        nvsStreamingContext.clearCachedResources(false);
        Ref.IntRef intRef = new Ref.IntRef();
        if (l.getValue().booleanValue() || !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        intRef.element = i2;
        if (Intrinsics.areEqual(this.c.f4582a.i, yk4.c())) {
            intRef.element |= 8;
        }
        if (j.getValue().booleanValue() && k.getValue().booleanValue() && z) {
            intRef.element |= 16;
        }
        NvsVideoFrameRetriever createVideoFrameRetriever = nvsStreamingContext.createVideoFrameRetriever(this.d, intRef.element);
        if (createVideoFrameRetriever != null) {
            createVideoFrameRetriever.setFrameTimeTolerance(0);
        }
        Bitmap bitmap = null;
        if (createVideoFrameRetriever == null || (nvVideoStreamInfo = createVideoFrameRetriever.getNvVideoStreamInfo()) == null) {
            num = null;
        } else {
            int i4 = nvVideoStreamInfo.displayRotation;
            if (i4 == 1 || i4 == 3) {
                z2 = true;
            }
            if (z2) {
                i3 = nvVideoStreamInfo.imageWidth;
            } else {
                i3 = nvVideoStreamInfo.imageHeight;
            }
            num = Integer.valueOf(i3);
        }
        if (num == null) {
            kg8.K("getNoEffectFrame, frameHeight", "getOrLog:  is null.", null);
            num = null;
        }
        if (num != null) {
            int intValue = num.intValue();
            if (createVideoFrameRetriever != null) {
                bitmap = createVideoFrameRetriever.getFrameAtTimeWithCustomVideoFrameHeight(j2, intValue);
            }
            if (createVideoFrameRetriever != null) {
                createVideoFrameRetriever.release();
            }
            kg8.c("InfoImpl", 3, new j(j2, intRef, bitmap, currentTimeMillis));
        }
        return bitmap;
    }

    public final void n(OliveSection.g gVar) {
        ((d) this.f.getValue()).b = gVar;
    }

    @Override // com.oplus.aiunit.vision.fca
    public final fgn y6() {
        return this.c.f4582a;
    }
}
