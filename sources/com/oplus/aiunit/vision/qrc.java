package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoFrameRetriever;
import com.meicam.sdk.NvsVideoStreamInfo;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.oplus.gallery.standard_lib.codec.ImageCode;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderType;
import com.oplus.gallery.standard_lib.codec.videoframe.OptionFlag;
import java.io.FileDescriptor;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MeicamVideoThumbnailDecoder.kt */
/* loaded from: classes10.dex */
public final class qrc extends uin {
    public static int e;
    public static LinkedBlockingQueue<qrc> f;

    /* renamed from: a  reason: collision with root package name */
    public final DecoderType f9134a;
    public NvsVideoFrameRetriever b;
    public int c;
    public String d;

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9135a;

        static {
            int[] iArr = new int[DecoderType.values().length];
            try {
                iArr[DecoderType.SOFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DecoderType.HARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DecoderType.HARD_WITH_DOLBY_GPU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DecoderType.HARD_WITH_DOLBY_GPU_P010.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f9135a = iArr;
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateThumbnailHeight], can't calculate thumbnail height because input size is less than 0";
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateThumbnailHeight], can't calculate thumbnail height because image width or height less than 0";
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $thumbnailHeight;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$thumbnailHeight = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[calculateThumbnailHeight], thumbnail height="), this.$thumbnailHeight, ", will be cropped to 0");
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateThumbnailHeight], can't calculate thumbnail height because nvVideoStreamInfo is null";
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close], can't close nvsRetriever on main thread";
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[close], block poll, curBlockSize: ");
            LinkedBlockingQueue<qrc> linkedBlockingQueue = qrc.f;
            sb.append(linkedBlockingQueue != null ? Integer.valueOf(linkedBlockingQueue.size()) : null);
            sb.append(", thread:");
            sb.append(Thread.currentThread().getId());
            sb.append(" end");
            return sb.toString();
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    @DebugMetadata(c = "com.oplus.gallery.standard_lib.codec.videoframe.MeicamVideoThumbnailDecoder$close$3$1", f = "MeicamVideoThumbnailDecoder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NvsVideoFrameRetriever $this_apply;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(NvsVideoFrameRetriever nvsVideoFrameRetriever, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$this_apply = nvsVideoFrameRetriever;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.$this_apply, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$this_apply.release();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[createNvsRetriever], prepare curBlockSize: ");
            LinkedBlockingQueue<qrc> linkedBlockingQueue = qrc.f;
            sb.append(linkedBlockingQueue != null ? Integer.valueOf(linkedBlockingQueue.size()) : null);
            sb.append(", thread:");
            sb.append(Thread.currentThread().getId());
            return sb.toString();
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createNvsRetriever path is null or empty,and return";
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[createNvsRetriever], curBlockSize: ");
            LinkedBlockingQueue<qrc> linkedBlockingQueue = qrc.f;
            sb.append(linkedBlockingQueue != null ? Integer.valueOf(linkedBlockingQueue.size()) : null);
            sb.append(", thread:");
            sb.append(Thread.currentThread().getId());
            sb.append(" start");
            return sb.toString();
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $path;
        final /* synthetic */ NvsStreamingContext $this_run;
        final /* synthetic */ qrc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(qrc qrc, NvsStreamingContext nvsStreamingContext, String str) {
            super(0);
            this.this$0 = qrc;
            this.$this_run = nvsStreamingContext;
            this.$path = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            int i;
            qrc qrc = this.this$0;
            NvsStreamingContext nvsStreamingContext = this.$this_run;
            String str = this.$path;
            DecoderType decoderType = qrc.f9134a;
            qrc.getClass();
            int i2 = a.f9135a[decoderType.ordinal()];
            if (i2 == 1) {
                i = AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL;
            } else if (i2 == 2 || i2 == 3) {
                i = AIProtocol.PROTOCOL_VERSION_AIGC_EXP;
            } else if (i2 == 4) {
                i = 197;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            qrc.b = nvsStreamingContext.createVideoFrameRetriever(str, i);
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $path;

        /* compiled from: MeicamVideoThumbnailDecoder.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $path;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$path = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return q62.a(que.b, this.$path, new StringBuilder("createNvsRetriever: requestContext failed, crash file = "));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str) {
            super(0);
            this.$path = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.H("MeicamVideoThumbnailDecoder", 3, new a(this.$path));
        }
    }

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDataSource(fd: FileDescriptor) error, meicam engine done not support FileDescriptor, replace with uri";
        }
    }

    static {
        int i2;
        PerformanceLevelUtils.PerformanceLevel b2 = PerformanceLevelUtils.b();
        PerformanceLevelUtils.PerformanceLevel performanceLevel = PerformanceLevelUtils.PerformanceLevel.HIGH;
        if (b2 == performanceLevel || PerformanceLevelUtils.a() == performanceLevel) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        e = i2;
    }

    public qrc() {
        this(DecoderType.SOFT);
    }

    public final void Q(String str) {
        LinkedBlockingQueue<qrc> linkedBlockingQueue;
        if (bi8.s()) {
            kg8.c("MeicamVideoThumbnailDecoder", 3, i.INSTANCE);
        }
        if (TextUtils.isEmpty(str)) {
            kg8.H("MeicamVideoThumbnailDecoder", 3, j.INSTANCE);
            return;
        }
        if (!s6o.j() && (linkedBlockingQueue = f) != null) {
            linkedBlockingQueue.put(this);
        }
        if (bi8.s()) {
            kg8.c("MeicamVideoThumbnailDecoder", 3, k.INSTANCE);
        }
        NvsVideoFrameRetriever nvsVideoFrameRetriever = this.b;
        if (nvsVideoFrameRetriever != null) {
            nvsVideoFrameRetriever.release();
        }
        rpc rpc = rpc.f9565a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        NvsStreamingContext a2 = rpc.a(context, "MeicamVideoThumbnailDecoder");
        if (a2 != null) {
            os7.b(new l(this, a2, str), "createNvsRetriever", bd2.c(str, 0L)).c(new m(str));
        }
    }

    @Override // com.oplus.aiunit.vision.uin
    public final dsa c(int i2, long j2) {
        ImageCode imageCode;
        NvsVideoStreamInfo nvVideoStreamInfo;
        int i3;
        int i4 = -1;
        if (i2 == -1 && this.c == -1) {
            NvsVideoFrameRetriever nvsVideoFrameRetriever = this.b;
            if (!(nvsVideoFrameRetriever == null || (nvVideoStreamInfo = nvsVideoFrameRetriever.getNvVideoStreamInfo()) == null)) {
                int i5 = nvVideoStreamInfo.displayRotation;
                if (i5 == 1 || i5 == 3) {
                    i3 = nvVideoStreamInfo.imageWidth;
                } else {
                    i3 = nvVideoStreamInfo.imageHeight;
                }
                i4 = 2147483646 & i3;
            }
        } else {
            i4 = i2 > 0 ? s(i2) : this.c;
        }
        if (TextUtils.isEmpty(this.d)) {
            kg8.H("MeicamVideoThumbnailDecoder", 3, rrc.INSTANCE);
            return null;
        } else if (i4 <= 0) {
            kg8.s("MeicamVideoThumbnailDecoder", 3, null, new src(i4), 4);
            return null;
        } else {
            sgd b2 = os7.b(new trc(this, j2, i4), "decodeFrameBitmapAtTime", bd2.c(this.d, 0L));
            b2.c(new urc(this));
            Bitmap bitmap = (Bitmap) b2.a();
            if (bitmap == null) {
                imageCode = ImageCode.FAILED;
            } else {
                imageCode = ImageCode.SUCCESS;
            }
            return new dsa(bitmap, imageCode);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (s6o.j()) {
            kg8.H("MeicamVideoThumbnailDecoder", 3, f.INSTANCE);
            return;
        }
        LinkedBlockingQueue<qrc> linkedBlockingQueue = f;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.poll();
        }
        if (bi8.s()) {
            kg8.c("MeicamVideoThumbnailDecoder", 3, g.INSTANCE);
        }
        NvsVideoFrameRetriever nvsVideoFrameRetriever = this.b;
        if (nvsVideoFrameRetriever != null) {
            this.b = null;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.e(Dispatchers.INSTANCE), null, new h(nvsVideoFrameRetriever, null), 2, null);
            rpc.f9565a.b("MeicamVideoThumbnailDecoder");
        }
    }

    @Override // com.oplus.aiunit.vision.uin
    public final dsa k(long j2, int i2, OptionFlag optionFlag) {
        Intrinsics.checkNotNullParameter(optionFlag, "optionFlag");
        return c(i2, j2);
    }

    @Override // com.oplus.aiunit.vision.uin
    public final boolean m() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void n(int i2) {
        this.c = s(i2);
    }

    @VisibleForTesting
    public final int s(int i2) {
        NvsVideoStreamInfo nvsVideoStreamInfo;
        int i3;
        int i4;
        if (i2 <= 0) {
            kg8.s("MeicamVideoThumbnailDecoder", 3, null, b.INSTANCE, 4);
            return -1;
        }
        NvsVideoFrameRetriever nvsVideoFrameRetriever = this.b;
        if (nvsVideoFrameRetriever != null) {
            nvsVideoStreamInfo = nvsVideoFrameRetriever.getNvVideoStreamInfo();
        } else {
            nvsVideoStreamInfo = null;
        }
        if (nvsVideoStreamInfo == null) {
            kg8.s("MeicamVideoThumbnailDecoder", 3, null, e.INSTANCE, 4);
            return -1;
        }
        int i5 = nvsVideoStreamInfo.imageWidth;
        if (i5 <= 0 || (i3 = nvsVideoStreamInfo.imageHeight) <= 0) {
            kg8.s("MeicamVideoThumbnailDecoder", 3, null, c.INSTANCE, 4);
            return -1;
        }
        float f2 = (float) i2;
        float min = Math.min(((float) i5) / f2, ((float) i3) / f2);
        int i6 = nvsVideoStreamInfo.displayRotation;
        if (i6 == 1 || i6 == 3) {
            i4 = nvsVideoStreamInfo.imageWidth;
        } else {
            i4 = nvsVideoStreamInfo.imageHeight;
        }
        int round = Math.round(((float) i4) / min);
        if (round < 2) {
            kg8.H("MeicamVideoThumbnailDecoder", 3, new d(round));
        }
        return round & 2147483646;
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void setDataSource(FileDescriptor fileDescriptor, long j2, long j3) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void setDataSource(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.d = str;
        Q(str);
    }

    public qrc(DecoderType decoderType) {
        Intrinsics.checkNotNullParameter(decoderType, "decoderType");
        this.f9134a = decoderType;
        this.c = -1;
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void setDataSource(FileDescriptor fileDescriptor) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        kg8.s("MeicamVideoThumbnailDecoder", 3, null, n.INSTANCE, 4);
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void setDataSource(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.d = uri.toString();
        String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        Q(uri2);
    }
}
