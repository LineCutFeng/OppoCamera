package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.util.Size;
import android.view.Window;
import com.cdv.utils.NvAndroidUtils;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsAudioResolution;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.aiunit.vision.din;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import java.lang.ref.WeakReference;
import java.util.Hashtable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVideoEngine.kt */
@SourceDebugExtension({"SMAP\nOliveVideoEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVideoEngine.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/engine/OliveVideoEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,847:1\n1#2:848\n29#3:849\n81#4:850\n*S KotlinDebug\n*F\n+ 1 OliveVideoEngine.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/engine/OliveVideoEngine\n*L\n714#1:849\n714#1:850\n*E\n"})
/* loaded from: classes10.dex */
public final class r6e implements fga {

    /* renamed from: a  reason: collision with root package name */
    public final NvsStreamingContext f9302a;
    public NvsTimeline b;
    public NvsVideoTrack d;
    public NvsVideoClip e;
    public rcn f;
    public Function0<Unit> g;
    public Uri q;
    public din r;
    public String s;
    public volatile SafeContinuation t;
    public s6e c = new s6e(0);
    public final Lazy h = LazyKt.lazy(b.INSTANCE);
    public final Lazy i = LazyKt.lazy(k.INSTANCE);
    public final Lazy j = LazyKt.lazy(i.INSTANCE);
    public final Lazy k = LazyKt.lazy(j.INSTANCE);
    public final Lazy l = LazyKt.lazy(h.INSTANCE);
    public final q6e m = new q6e(this);
    public final l n = new l(this);
    public final uij o = new uij(this, 6);
    public final Lazy p = LazyKt.lazy(g.INSTANCE);

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class a implements NvsStreamingContext.ImageGrabberCallbackExt {

        /* renamed from: a  reason: collision with root package name */
        public Function2<? super Long, ? super Bitmap, Unit> f9303a;

        @Override // com.meicam.sdk.NvsStreamingContext.ImageGrabberCallback
        public final void onImageGrabbedArrived(Bitmap bitmap, long j) {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.ImageGrabberCallbackExt
        public final void onImageGrabbedArrived(NvsTimeline nvsTimeline, Bitmap bitmap, Hashtable<String, Object> hashtable) {
            Function2<? super Long, ? super Bitmap, Unit> function2;
            Long l = null;
            Object obj = hashtable != null ? hashtable.get(NvsStreamingContext.IMAGE_GRABBER_META_DATA_KEY_IMAGE_FROM_SEEK) : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            Object obj2 = hashtable != null ? hashtable.get(NvsStreamingContext.IMAGE_GRABBER_META_DATA_KEY_TIMESTAMP) : null;
            if (obj2 instanceof Long) {
                l = (Long) obj2;
            }
            long longValue = l != null ? l.longValue() : 0;
            if (!booleanValue && (function2 = this.f9303a) != null) {
                function2.invoke(Long.valueOf(longValue), bitmap);
            }
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ConcurrentHashMap<String, NvsAVFileInfo>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, NvsAVFileInfo> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.engine.OliveVideoEngine", f = "OliveVideoEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {548, 550}, m = "grabThumbnailAsync", n = {"this", "config", "colorSpace", "scale", "nvsContext", "timeUs", "time", "this", "config", "colorSpace", "scale", "nvsContext", "timeUs", "time"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1"})
    /* loaded from: classes10.dex */
    public static final class c extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ r6e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(r6e r6e, Continuation<? super c> continuation) {
            super(continuation);
            this.this$0 = r6e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(0, 0, null, null, this);
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "grabThumbnailAsync: delay time.";
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function2<Long, Bitmap, Unit> {
        final /* synthetic */ Continuation<Pair<Long, Bitmap>> $continuation;

        /* compiled from: OliveVideoEngine.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ Continuation<Pair<Long, Bitmap>> $continuation;
            final /* synthetic */ long $timestamp;

            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Long, android.graphics.Bitmap>> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, Bitmap bitmap, Continuation<? super Pair<Long, Bitmap>> continuation) {
                super(0);
                this.$timestamp = j;
                this.$bitmap = bitmap;
                this.$continuation = continuation;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("grabThumbnailAsync: ");
                sb.append(this.$timestamp);
                sb.append(", colorSpace:");
                Bitmap bitmap = this.$bitmap;
                sb.append(bitmap != null ? bitmap.getColorSpace() : null);
                sb.append(", ");
                sb.append(this.$continuation);
                return sb.toString();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Long, android.graphics.Bitmap>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation<? super Pair<Long, Bitmap>> continuation) {
            super(2);
            this.$continuation = continuation;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Bitmap bitmap) {
            invoke(l.longValue(), bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(long j, Bitmap bitmap) {
            kg8.c("OliveVideoEngine", 3, new a(j, bitmap, this.$continuation));
            Continuation<Pair<Long, Bitmap>> continuation = this.$continuation;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m99constructorimpl(new Pair(Long.valueOf(j), bitmap)));
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "grabThumbnailAsync: grab false.";
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<a> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ultra_hdr", false, 6));
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean valueOf = Boolean.valueOf(NvAndroidUtils.isColorFormatSupportByMediaCodec("video/hevc", false, 54));
            u4c.a("[isPlatformSupportP010Decode] support:", valueOf.booleanValue(), "OliveVideoEngine", 3);
            return valueOf;
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_hdr_vision_brighten", false, 6));
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Activity activity;
            Window window;
            nt ntVar = nt.f7752a;
            WeakReference weakReference = (WeakReference) CollectionsKt.lastOrNull((List<? extends Object>) nt.b());
            return Boolean.valueOf((weakReference == null || (activity = (Activity) weakReference.get()) == null || (window = activity.getWindow()) == null) ? false : window.isWideColorGamut());
        }
    }

    /* compiled from: OliveVideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class l implements NvsStreamingContext.StreamingEngineCallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ r6e f9304a;

        public l(r6e r6e) {
            this.f9304a = r6e;
        }

        @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
        public final void onFirstVideoFramePresented(NvsTimeline nvsTimeline) {
            kg8.b("OliveVideoEngine", 3, "[onFirstVideoFramePresented]");
            r6e r6e = this.f9304a;
            Function0<Unit> function0 = r6e.g;
            if (function0 != null) {
                function0.invoke();
            }
            r6e.g = null;
        }

        @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
        public final void onStreamingEngineStateChanged(int i) {
            mq.b("[onStreamingEngineStateChanged] ", i, "OliveVideoEngine", 3);
        }
    }

    public r6e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9302a = rpc.f9565a.a(context, "OliveVideoEngine");
        new Size(0, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c3, code lost:
        if (r10 == null) goto L_0x00c5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0149  */
    @Override // com.oplus.aiunit.vision.fga
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(long r23, int r25, android.graphics.Bitmap.Config r26, android.graphics.ColorSpace r27, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Long, android.graphics.Bitmap>> r28) {
        /*
        // Method dump skipped, instructions count: 516
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r6e.a(long, int, android.graphics.Bitmap$Config, android.graphics.ColorSpace, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final jpa b() {
        if (this.f == null) {
            NvsStreamingContext nvsStreamingContext = this.f9302a;
            if (nvsStreamingContext != null) {
                this.f = new rcn(nvsStreamingContext, this.b, this.e);
            } else {
                kg8.G(3, "OliveVideoEngine", "getEdgeEditor, nvsContext is null");
            }
        }
        return this.f;
    }

    public final String c(Uri uri, din.a aVar, v3e v3e) {
        boolean z;
        NvsAVFileInfo nvsAVFileInfo;
        boolean z2;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        NvsVideoTrack nvsVideoTrack;
        NvsVideoClip nvsVideoClip;
        NvsVideoClip nvsVideoClip2;
        Intrinsics.checkNotNullParameter(uri, "sourceUri");
        Intrinsics.checkNotNullParameter(aVar, "sourceDescriptor");
        Intrinsics.checkNotNullParameter(v3e, "oliveTransformConfig");
        if (this.b == null || this.d == null || this.e == null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.G(3, "OliveVideoEngine", "[initFromVideo] sourceUri=" + uri + " already init");
            return "already init";
        }
        this.q = uri;
        this.r = aVar;
        String b2 = xpc.b(uri, aVar.f3295a, aVar.b);
        this.s = b2;
        NvsStreamingContext nvsStreamingContext = this.f9302a;
        if (nvsStreamingContext != null) {
            if (b2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("meicamPrivatePath");
                b2 = null;
            }
            nvsAVFileInfo = nvsStreamingContext.getAVFileInfo(b2, 1);
        } else {
            nvsAVFileInfo = null;
        }
        if (nvsAVFileInfo == null) {
            return "getVideoInfo failed from: " + this.q;
        }
        long videoStreamDuration = nvsAVFileInfo.getVideoStreamDuration(0);
        NvsSize videoStreamDimension = nvsAVFileInfo.getVideoStreamDimension(0);
        Size size = new Size(videoStreamDimension.width, videoStreamDimension.height);
        int videoStreamRotation = nvsAVFileInfo.getVideoStreamRotation(0);
        int videoStreamComponentBitCount = nvsAVFileInfo.getVideoStreamComponentBitCount(0);
        int videoStreamCodecType = nvsAVFileInfo.getVideoStreamCodecType(0);
        int videoStreamHDRType = nvsAVFileInfo.getVideoStreamHDRType(0);
        if (!h01.c() || !bq4.e("feature_is_support_edit_video_hdr_brighten", false, 6)) {
            z2 = false;
        } else {
            z2 = true;
        }
        int videoStreamColorPrimaries = nvsAVFileInfo.getVideoStreamColorPrimaries(0);
        int videoStreamColorTranfer = nvsAVFileInfo.getVideoStreamColorTranfer(0);
        if (videoStreamColorPrimaries == 2 && videoStreamColorTranfer == 2) {
            colorSpace = yk4.a();
        } else if (videoStreamColorPrimaries == 2 && videoStreamColorTranfer == 1) {
            colorSpace = yk4.b();
        } else if (videoStreamColorPrimaries == 3 && videoStreamColorTranfer == 0) {
            colorSpace = yk4.c();
        } else {
            colorSpace = null;
        }
        if (colorSpace == null) {
            colorSpace = yk4.j();
        }
        if ((z2 || !yk4.l(colorSpace)) && (((Boolean) this.i.getValue()).booleanValue() || !Intrinsics.areEqual(colorSpace, yk4.c()))) {
            colorSpace2 = colorSpace;
        } else {
            colorSpace2 = yk4.j();
        }
        this.c = new s6e(videoStreamDuration, size, videoStreamRotation, videoStreamComponentBitCount, videoStreamCodecType, videoStreamHDRType, colorSpace, colorSpace2);
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        if (videoStreamRotation == 1 || videoStreamRotation == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i2 = size.getWidth();
        } else {
            i2 = size.getHeight();
        }
        if (z3) {
            i3 = size.getHeight();
        } else {
            i3 = size.getWidth();
        }
        nvsVideoResolution.imageHeight = tgc.e(Integer.valueOf(i2), 2);
        nvsVideoResolution.imageWidth = tgc.e(Integer.valueOf(i3), 4);
        new Size(nvsVideoResolution.imageWidth, nvsVideoResolution.imageHeight);
        nvsVideoResolution.imagePAR = nvsAVFileInfo.getVideoStreamPixelAspectRatio(0);
        if (!yk4.l(colorSpace2) || v3e.c) {
            i4 = 0;
        } else {
            i4 = 2;
        }
        nvsVideoResolution.bitDepth = i4;
        NvsRational videoStreamFrameRate = nvsAVFileInfo.getVideoStreamFrameRate(0);
        NvsAudioResolution nvsAudioResolution = new NvsAudioResolution();
        if (nvsAVFileInfo.getAudioStreamCount() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            i5 = nvsAVFileInfo.getAudioStreamSampleRate(0);
        } else {
            i5 = 44100;
        }
        nvsAudioResolution.sampleRate = i5;
        if (z4) {
            i6 = nvsAVFileInfo.getAudioStreamChannelCount(0);
        } else {
            i6 = 2;
        }
        nvsAudioResolution.channelCount = i6;
        if (nvsStreamingContext == null) {
            return "nvsContext is null";
        }
        NvsTimeline createTimeline = nvsStreamingContext.createTimeline(nvsVideoResolution, videoStreamFrameRate, nvsAudioResolution);
        this.b = createTimeline;
        if (createTimeline != null) {
            nvsVideoTrack = createTimeline.appendVideoTrack();
        } else {
            nvsVideoTrack = null;
        }
        this.d = nvsVideoTrack;
        if (nvsVideoTrack != null) {
            String str = this.s;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("meicamPrivatePath");
                str = null;
            }
            nvsVideoClip = nvsVideoTrack.appendClip(str);
        } else {
            nvsVideoClip = null;
        }
        this.e = nvsVideoClip;
        HdrTransformData hdrTransformData = v3e.f11087a;
        if (hdrTransformData != null && h01.c() && yk4.l(colorSpace2) && v3e.b && com.oplus.gallery.foundation.hdrtransform.a.b()) {
            upm upm = new upm(true, v3e.d, 4);
            NvsVideoClip nvsVideoClip3 = this.e;
            if (nvsVideoClip3 != null) {
                nvsVideoClip3.appendCustomFx(new f0e(hdrTransformData, upm));
            }
            NvsVideoClip nvsVideoClip4 = this.e;
            if (nvsVideoClip4 != null) {
                nvsVideoClip4.disableHDRTonemappingToSDR(true);
            }
        } else if (Intrinsics.areEqual(colorSpace, yk4.c()) && (nvsVideoClip2 = this.e) != null) {
            nvsVideoClip2.disableClipColorPrimariesConvert(true);
        }
        kg8.b("OliveVideoEngine", 3, "nvsTimeline: " + this.b + ", nvsVideoTrack: " + this.d + ", nvsVideoClip: " + this.e);
        nvsStreamingContext.setSeekingCallback(this.o);
        nvsStreamingContext.setCompileCallback2(this.m);
        nvsStreamingContext.setStreamingEngineCallback(this.n);
        nvsStreamingContext.setImageGrabberCallback((a) this.p.getValue());
        return null;
    }
}
