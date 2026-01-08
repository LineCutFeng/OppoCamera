package com.oplus.gallery.cobox.codec.frameprovider.impl;

import android.content.Context;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.hardware.SyncFenceCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.flc;
import com.oplus.aiunit.vision.gfn;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.ghm;
import com.oplus.aiunit.vision.glc;
import com.oplus.aiunit.vision.hfn;
import com.oplus.aiunit.vision.hhm;
import com.oplus.aiunit.vision.hz5;
import com.oplus.aiunit.vision.ib8;
import com.oplus.aiunit.vision.ifn;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.jfn;
import com.oplus.aiunit.vision.jhm;
import com.oplus.aiunit.vision.kfn;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lfn;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.lzc;
import com.oplus.aiunit.vision.ogn;
import com.oplus.aiunit.vision.qu;
import com.oplus.aiunit.vision.qyc;
import com.oplus.aiunit.vision.syc;
import com.oplus.aiunit.vision.tfn;
import com.oplus.aiunit.vision.vfn;
import com.oplus.aiunit.vision.w58;
import com.oplus.aiunit.vision.wkc;
import com.oplus.aiunit.vision.y85;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.zfb;
import com.oplus.aiunit.vision.zxh;
import com.oplus.gallery.cobox.assets.b;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.frameprovider.abnormal.VideoFrameProviderException;
import com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl;
import com.oplus.gallery.cobox.codec.frameprovider.impl.g;
import com.oplus.gallery.cobox.codec.frameprovider.impl.i;
import com.oplus.gallery.cobox.codec.frameprovider.impl.k;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.config.PreCacheConfig;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: VideoFrameProviderImpl.kt */
@SourceDebugExtension({"SMAP\nVideoFrameProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/VideoFrameProviderImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1096:1\n12474#2,2:1097\n1#3:1099\n41#4,5:1100\n41#4,5:1105\n766#5:1110\n857#5,2:1111\n*S KotlinDebug\n*F\n+ 1 VideoFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/VideoFrameProviderImpl\n*L\n182#1:1097,2\n478#1:1100,5\n543#1:1105,5\n610#1:1110\n610#1:1111,2\n*E\n"})
/* loaded from: classes8.dex */
public final class i extends AbsFrameProviderCtrl {
    public static final /* synthetic */ KProperty<Object>[] K = {it1.a(i.class, "focusPts", "getFocusPts()Lcom/oplus/gallery/cobox/misc/Timestamp;", 0)};
    public boolean A;
    public long B;
    public Surface E;
    public ImageReader F;
    public Handler H;
    public final Context d;
    public final ib8 e;
    public wkc f;
    public MediaCodec g;
    public MediaFormat h;
    public MediaFormat i;
    public String[] j;
    public boolean q;
    public boolean r;
    public long s;
    public MediaCodec.CodecException v;
    public final ReentrantLock w;
    public final Condition x;
    public boolean z;
    public final String k = gg8.b(new Object[]{Integer.valueOf(hashCode())}, 1, "VideoFrameProviderImpl(@0x%08x)", "format(...)");
    public int l = -1;
    public int m = -1;
    public final ReentrantLock n = new ReentrantLock();
    public final LinkedList o = new LinkedList();
    public final LinkedList p = new LinkedList();
    public ghm t = new ghm(0);
    public AbsFrameProviderCtrl.State u = AbsFrameProviderCtrl.State.Idle;
    public final LinkedList y = new LinkedList();
    public final yfb C = zfb.b(new ghm(0), new Function2<ehm, ehm, Unit>(this) { // from class: com.oplus.gallery.cobox.codec.frameprovider.impl.i.j
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ehm ehm, ehm ehm2) {
            invoke(ehm, ehm2);
            return Unit.INSTANCE;
        }

        public final void invoke(ehm ehm, ehm ehm2) {
            Intrinsics.checkNotNullParameter(ehm, "p0");
            Intrinsics.checkNotNullParameter(ehm2, "p1");
            i iVar = (i) this.receiver;
            if (!iVar.u.isStarted()) {
                cj.e("VideoFrameProviderImpl", new tfn(iVar));
                return;
            }
            int q1 = ehm2.Q(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US).q1(ehm);
            Handler handler = null;
            if (q1 < 0) {
                Handler handler2 = iVar.H;
                if (handler2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                } else {
                    handler = handler2;
                }
                iVar.s(handler, 3, vfn.INSTANCE);
                return;
            }
            Handler handler3 = iVar.H;
            if (handler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                handler3 = null;
            }
            vfn vfn = vfn.INSTANCE;
            iVar.s(handler3, 2, vfn);
            Handler handler4 = iVar.H;
            if (handler4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
            } else {
                handler = handler4;
            }
            iVar.s(handler, 1, vfn);
        }
    });
    public final long D = 100000;
    public final HandlerThread G = new HandlerThread("VideoFrameProviderImpl");
    public final Lazy I = LazyKt.lazy(new e(this));
    public final Lazy J = LazyKt.lazy(new p0(this));

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Image f13771a;
        public final long b;

        public a(Image image, long j) {
            Intrinsics.checkNotNullParameter(image, "image");
            this.f13771a = image;
            this.b = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13771a, aVar.f13771a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (this.f13771a.hashCode() * 31);
        }

        public final String toString() {
            return "ImageInfo(image=" + this.f13771a + ", version=" + this.b + ")";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepare] failed to create MediaCodec";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    @SourceDebugExtension({"SMAP\nVideoFrameProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/VideoFrameProviderImpl$MediaCodecCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1096:1\n1#2:1097\n*E\n"})
    /* loaded from: classes8.dex */
    public final class b extends MediaCodec.Callback {

        /* compiled from: VideoFrameProviderImpl.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ MediaCodec.CodecException $exception;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MediaCodec.CodecException codecException) {
                super(0);
                this.$exception = codecException;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return lda.b("[MediaCodecCallback.onError] error=", this.$exception.getMessage());
            }
        }

        /* compiled from: VideoFrameProviderImpl.kt */
        /* renamed from: com.oplus.gallery.cobox.codec.frameprovider.impl.i$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0713b extends Lambda implements Function0<String> {
            public static final C0713b INSTANCE = new C0713b();

            public C0713b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onOutputBufferAvailable] EOS has reached. do nothing!!!";
            }
        }

        /* compiled from: VideoFrameProviderImpl.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ int $index;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i) {
                super(0);
                this.$index = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return bic.a("[MediaCodecCallback.onOutputBufferAvailable] getOutputFrame failed for index=", this.$index);
            }
        }

        /* compiled from: VideoFrameProviderImpl.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ MediaFormat $format;
            final /* synthetic */ i this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(i iVar, MediaFormat mediaFormat) {
                super(0);
                this.this$0 = iVar;
                this.$format = mediaFormat;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                i iVar = this.this$0;
                int i = iVar.l;
                int i2 = iVar.m;
                MediaFormat mediaFormat = this.$format;
                StringBuilder a2 = bl2.a("[onOutputFormatChanged] codecInputSlotQuota= ", i, ", outputSlotCount=", i2, ", outputFormat=");
                a2.append(mediaFormat);
                return a2.toString();
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // android.media.MediaCodec.Callback
        public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            Intrinsics.checkNotNullParameter(mediaCodec, "codec");
            Intrinsics.checkNotNullParameter(codecException, "exception");
            i iVar = i.this;
            ReentrantLock reentrantLock = iVar.n;
            reentrantLock.lock();
            try {
                cj.g("VideoFrameProviderImpl", codecException, new a(codecException));
                if (!iVar.u.isReleased()) {
                    iVar.v = codecException;
                    iVar.f13762a.c(new b.d(ContentType.VIDEO));
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            Intrinsics.checkNotNullParameter(mediaCodec, "codec");
            i iVar = i.this;
            ReentrantLock reentrantLock = iVar.n;
            reentrantLock.lock();
            try {
                iVar.o.add(new g.a(i));
                Handler handler = iVar.H;
                if (handler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                    handler = null;
                }
                iVar.s(handler, 1, vfn.INSTANCE);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            Intrinsics.checkNotNullParameter(mediaCodec, "codec");
            Intrinsics.checkNotNullParameter(bufferInfo, "info");
            i iVar = i.this;
            ReentrantLock reentrantLock = iVar.n;
            reentrantLock.lock();
            try {
                Result.Companion companion = Result.Companion;
                Object r4 = Result.m99constructorimpl(mediaCodec.getOutputFrame(i));
                Throwable r1 = Result.m102exceptionOrNullimpl(r4);
                String str = iVar.k;
                if (r1 == null) {
                    Intrinsics.checkNotNullExpressionValue(r4, "getOrElse(...)");
                    MediaCodec.OutputFrame outputFrame = (MediaCodec.OutputFrame) r4;
                    if ((outputFrame.getFlags() & 4) != 0) {
                        cj.e(str, C0713b.INSTANCE);
                        iVar.p(i);
                    } else {
                        iVar.p.add(new g.b(i, outputFrame, bufferInfo));
                        Handler handler = iVar.H;
                        if (handler == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                            handler = null;
                        }
                        iVar.s(handler, 2, vfn.INSTANCE);
                    }
                } else {
                    cj.c(str, r1, new c(i));
                    iVar.p(i);
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Intrinsics.checkNotNullParameter(mediaCodec, "codec");
            Intrinsics.checkNotNullParameter(mediaFormat, "format");
            i iVar = i.this;
            ReentrantLock reentrantLock = iVar.n;
            reentrantLock.lock();
            try {
                iVar.i = mediaFormat;
                qu o = iVar.o();
                MediaFormat mediaFormat2 = iVar.i;
                if (mediaFormat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("outputFormatInternal");
                    mediaFormat2 = null;
                }
                Intrinsics.checkNotNullParameter(mediaFormat2, "data");
                glc glc = new glc(mediaFormat2);
                o.getClass();
                Intrinsics.checkNotNullParameter(glc, MapBundleKey.MapObjKey.OBJ_SRC);
                o.c(lzc.c(glc));
                Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
                iVar.l = RangesKt.coerceAtLeast(mediaFormat.getInteger("num-input-slots", -1), 1);
                Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
                iVar.m = RangesKt.coerceAtLeast(mediaFormat.getInteger("num-output-slots", -1), 1);
                cj.g("VideoFrameProviderImpl", null, new d(iVar, mediaFormat));
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ i $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(i iVar) {
            super(0);
            this.$this_run = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return zxh.a("[prepare] no video track found in ", this.$this_run.e.f5416a);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            MediaCodec mediaCodec = this.this$0.g;
            if (mediaCodec == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                mediaCodec = null;
            }
            String name = mediaCodec.getName();
            Uri uri = this.this$0.e.f5416a;
            return "[release] release video decoder failed, codecName=" + name + ", uri=" + uri;
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13774a;

        static {
            int[] iArr = new int[AbsFrameProviderCtrl.State.values().length];
            try {
                iArr[AbsFrameProviderCtrl.State.Prepared.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbsFrameProviderCtrl.State.Started.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbsFrameProviderCtrl.State.Stopped.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbsFrameProviderCtrl.State.Released.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbsFrameProviderCtrl.State.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13774a = iArr;
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return zxh.a("[release] release mediaExtractor failed for uri=", this.this$0.e.f5416a);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    @SourceDebugExtension({"SMAP\nVideoFrameProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/VideoFrameProviderImpl$_assetMeta$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1096:1\n1#2:1097\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<qu> {
        final /* synthetic */ i this$0;

        /* compiled from: VideoFrameProviderImpl.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f13775a;

            static {
                int[] iArr = new int[MediaType.values().length];
                try {
                    iArr[MediaType.LIVE_PHOTO.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MediaType.VIDEO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f13775a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qu invoke() {
            qyc qyc;
            int i = a.f13775a[this.this$0.e.c.ordinal()];
            if (i == 1) {
                qyc qyc2 = this.this$0.e.b;
                Intrinsics.checkNotNullParameter(qyc2, TtmlNode.TAG_METADATA);
                Object a2 = qyc2.a("live-video");
                qyc = a2 instanceof qyc ? (qyc) a2 : null;
                if (qyc == null) {
                    qyc = qyc.a.f9213a;
                }
            } else if (i == 2) {
                qyc = this.this$0.e.b;
            } else {
                MediaType mediaType = this.this$0.e.c;
                throw new IllegalArgumentException("mediaType:" + mediaType + " is not supported");
            }
            return new qu(qyc);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return zxh.a("[release] close imageReader failed for uri=", this.this$0.e.f5416a);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ MediaCodec.LinearBlock $inputBufferBlock;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MediaCodec.LinearBlock linearBlock) {
            super(0);
            this.$inputBufferBlock = linearBlock;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.b(new Object[]{Integer.valueOf(this.$inputBufferBlock.hashCode())}, 1, "[enqueueInput] linearBlock=0x%08X, ", "format(...)");
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        public static final f0 INSTANCE = new f0();

        public f0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release] --";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enqueueInput] readSampleData failed - mediaExtractor has been released?";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        public static final g0 INSTANCE = new g0();

        public g0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[releaseOutputBufferSilently] Failed to release output buffer - the video decoder may have been released?";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $blockSize;
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Throwable th, int i) {
            super(0);
            this.$it = th;
            this.$blockSize = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            this.$it.printStackTrace();
            Unit unit = Unit.INSTANCE;
            return gg8.b(new Object[]{Integer.valueOf(this.$blockSize)}, 1, "[enqueueInput] obtain LinearBlock failed, size=0x%08X, except:" + unit, "format(...)");
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ g.b $frame;
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(g.b bVar, i iVar) {
            super(0);
            this.$frame = bVar;
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            long j = this.$frame.c.presentationTimeUs;
            i iVar = this.this$0;
            KProperty<Object>[] kPropertyArr = i.K;
            ehm j2 = iVar.j();
            return "[tryUpdateCacheWindow] Released frame with PTS: " + j + ", focusPts:" + j2;
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* renamed from: com.oplus.gallery.cobox.codec.frameprovider.impl.i$i  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0714i extends Lambda implements Function0<String> {
        final /* synthetic */ int $blockSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0714i(int i) {
            super(0);
            this.$blockSize = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.b(new Object[]{Integer.valueOf(this.$blockSize)}, 1, "[enqueueInput] obtain LinearBlock failed, size=0x%08X", "format(...)");
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class i0 extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ContentType contentType = this.this$0.e.d;
            return "[start] frame provider(contentType: " + contentType + ") has been started.";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class j0 extends Lambda implements Function0<String> {
        public static final j0 INSTANCE = new j0();

        public j0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[start] configure video decoder failed";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[freeBuffers]";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class k0 extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            MediaFormat mediaFormat = this.this$0.i;
            if (mediaFormat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("outputFormatInternal");
                mediaFormat = null;
            }
            return "[start] outputFormat=" + mediaFormat;
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            MediaCodec.CodecException codecException = this.this$0.v;
            return "[getFrameInternal] pendingImages is empty and mediaCodecError: " + codecException;
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class l0 extends Lambda implements Function0<String> {
        public static final l0 INSTANCE = new l0();

        public l0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[start] start video decoder failed ";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function1<Message, Unit> {
        public static final m INSTANCE = new m();

        public m() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Message message) {
            invoke(message);
            return Unit.INSTANCE;
        }

        public final void invoke(Message message) {
            Intrinsics.checkNotNullParameter(message, "$this$sendMediaMessage");
            message.obj = new b.d(ContentType.VIDEO);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class m0 extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ContentType contentType = this.this$0.e.d;
            return "[stop] frame provider(contentType: " + contentType + ") has been stopped.";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ long $waitTimeUs;
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j, i iVar) {
            super(0);
            this.$waitTimeUs = j;
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            long j = this.$waitTimeUs;
            i iVar = this.this$0;
            KProperty<Object>[] kPropertyArr = i.K;
            ehm j2 = iVar.j();
            ghm ghm = this.this$0.t;
            return "[getFrameInternal] timeout after waiting " + j + " Us for frame, return null. focusPts: " + j2 + ", actualPlaybackPosition:" + ghm;
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class n0 extends Lambda implements Function0<String> {
        public static final n0 INSTANCE = new n0();

        public n0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stop] stop video decoder failed - it may have been released already";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            i iVar = this.this$0;
            ghm ghm = iVar.t;
            ehm j = iVar.j();
            return "[getFrameInternal], actualPlaybackPosition: " + ghm + " focusPts: " + j;
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class o0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $mime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(String str) {
            super(0);
            this.$mime = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lda.b("[tryCreateMediaCodec] create decoder by type failure, mime=", this.$mime);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFrameInternal] no available image in video FrameProvider after waiting , return null";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class p0 extends Lambda implements Function0<jhm> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p0(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jhm invoke() {
            qyc qyc = this.this$0.e.b;
            Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
            return syc.a(qyc);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function1<Message, Unit> {
        public static final q INSTANCE = new q();

        public q() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Message message) {
            invoke(message);
            return Unit.INSTANCE;
        }

        public final void invoke(Message message) {
            Intrinsics.checkNotNullParameter(message, "$this$sendMediaMessage");
            message.obj = new b.d(ContentType.VIDEO);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function1<Message, Unit> {
        public static final r INSTANCE = new r();

        public r() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Message message) {
            invoke(message);
            return Unit.INSTANCE;
        }

        public final void invoke(Message message) {
            Intrinsics.checkNotNullParameter(message, "$this$sendMediaMessage");
            message.obj = new b.d(ContentType.VIDEO);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ long $waitTimeUs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(long j) {
            super(0);
            this.$waitTimeUs = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lp6.a("[getFrameInternal]  current thread is interrupted when waiting ", this.$waitTimeUs, " Us for frame, return null");
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function1<Message, Unit> {
        public static final t INSTANCE = new t();

        public t() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Message message) {
            invoke(message);
            return Unit.INSTANCE;
        }

        public final void invoke(Message message) {
            Intrinsics.checkNotNullParameter(message, "$this$sendMediaMessage");
            message.obj = new b.d(ContentType.VIDEO);
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFrameInternal] no available image in video FrameProvider after waiting , return null";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            MediaFormat mediaFormat = this.this$0.h;
            if (mediaFormat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputFormatInternal");
                mediaFormat = null;
            }
            return lda.b("[getImageReaderFormat] Failed to get capabilities for mimeType: ", flc.b(mediaFormat));
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ ehm $focusPts;
        final /* synthetic */ ehm $newFocusPts;
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(ehm ehm, ehm ehm2, i iVar) {
            super(0);
            this.$focusPts = ehm;
            this.$newFocusPts = ehm2;
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ehm ehm = this.$focusPts;
            ehm ehm2 = this.$newFocusPts;
            i iVar = this.this$0;
            KProperty<Object>[] kPropertyArr = i.K;
            return "[moveFocus] focusPts: " + ehm + " -> " + ehm2 + ", timestampRange: " + ((jhm) iVar.J.getValue());
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ContentType contentType = this.this$0.e.d;
            return "[prepare] frame provider(contentType: " + contentType + ") has been prepared";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<String> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepare] empty track";
        }
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function0<String> {
        final /* synthetic */ MediaFormat $inputFormat;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(MediaFormat mediaFormat) {
            super(0);
            this.$inputFormat = mediaFormat;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            MediaFormat mediaFormat = this.$inputFormat;
            return "[prepare] inputFormat=" + mediaFormat;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, ib8 ib8) {
        super(ib8);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ib8, "params");
        this.d = context;
        this.e = ib8;
        jhm jhm = hhm.f5082a;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.w = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(newCondition, "newCondition(...)");
        this.x = newCondition;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object c() {
        Object obj;
        Boolean bool;
        boolean z2;
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            int i = d.f13774a[this.u.ordinal()];
            MediaCodec mediaCodec = null;
            if (i != 2) {
                ib8 ib8 = this.e;
                if (i == 4) {
                    throw new IllegalStateException("frame provider(contentType: " + ib8.d + ") has been released.");
                } else if (i != 5) {
                    MediaCodec mediaCodec2 = this.g;
                    if (mediaCodec2 != null) {
                        b bVar = new b();
                        Handler handler = this.H;
                        if (handler == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                            handler = null;
                        }
                        mediaCodec2.setCallback(bVar, handler);
                        Object a2 = n().f8046a.a("has-dolby-vision-track");
                        if (a2 instanceof Boolean) {
                            bool = (Boolean) a2;
                        } else {
                            bool = null;
                        }
                        if (bool != null) {
                            z2 = bool.booleanValue();
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            MediaFormat mediaFormat = this.h;
                            if (mediaFormat == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("inputFormatInternal");
                                mediaFormat = null;
                            }
                            g(mediaFormat);
                        }
                        MediaCodec mediaCodec3 = this.g;
                        if (mediaCodec3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                            mediaCodec3 = null;
                        }
                        int m2 = m(mediaCodec3);
                        MediaFormat mediaFormat2 = this.h;
                        if (mediaFormat2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("inputFormatInternal");
                            mediaFormat2 = null;
                        }
                        Intrinsics.checkNotNullParameter(mediaFormat2, "<this>");
                        int integer = mediaFormat2.getInteger("width", -1);
                        MediaFormat mediaFormat3 = this.h;
                        if (mediaFormat3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("inputFormatInternal");
                            mediaFormat3 = null;
                        }
                        Intrinsics.checkNotNullParameter(mediaFormat3, "<this>");
                        ImageReader newInstance = ImageReader.newInstance(integer, mediaFormat3.getInteger("height", -1), m2, 3, 256);
                        gfn gfn = new ImageReader.OnImageAvailableListener() { // from class: com.oplus.aiunit.vision.gfn
                            @Override // android.media.ImageReader.OnImageAvailableListener
                            public final void onImageAvailable(ImageReader imageReader) {
                                Object obj2;
                                i iVar = i.this;
                                Intrinsics.checkNotNullParameter(iVar, "this$0");
                                Intrinsics.checkNotNull(imageReader);
                                ReentrantLock reentrantLock2 = iVar.w;
                                reentrantLock2.lock();
                                LinkedList linkedList = iVar.y;
                                try {
                                    int size = linkedList.size();
                                    ImageReader imageReader2 = iVar.F;
                                    if (imageReader2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("imageReader");
                                        imageReader2 = null;
                                    }
                                    int maxImages = imageReader2.getMaxImages();
                                    String str = iVar.k;
                                    if (size >= maxImages) {
                                        i.a aVar = (i.a) linkedList.poll();
                                        if (aVar != null) {
                                            Intrinsics.checkNotNull(aVar);
                                            cj.a(str, new k(iVar, aVar));
                                            aVar.f13771a.close();
                                        }
                                        gj.b(linkedList.size(), str);
                                    }
                                    Unit unit = Unit.INSTANCE;
                                    try {
                                        Result.Companion companion = Result.Companion;
                                        gj.a("acquireNextImage");
                                        Image acquireNextImage = imageReader.acquireNextImage();
                                        gj.c();
                                        obj2 = Result.m99constructorimpl(acquireNextImage);
                                    } catch (Throwable th) {
                                        Result.Companion companion2 = Result.Companion;
                                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                                    }
                                    Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
                                    AbsFrameProviderCtrl.a aVar2 = iVar.f13762a;
                                    if (r2 == null) {
                                        Image image = (Image) obj2;
                                        if (image == null) {
                                            cj.d(str, null, ofn.INSTANCE, 2);
                                            return;
                                        }
                                        image.getFence().awaitForever();
                                        image.getFence().close();
                                        reentrantLock2.lock();
                                        try {
                                            linkedList.add(new i.a(image, iVar.B));
                                            gj.b(linkedList.size(), str);
                                            if (!iVar.z) {
                                                cj.e(str, new mfn(image));
                                                iVar.z = true;
                                                aVar2.d();
                                            }
                                            iVar.x.signalAll();
                                            Unit unit2 = Unit.INSTANCE;
                                        } finally {
                                        }
                                    } else {
                                        cj.c(str, r2, nfn.INSTANCE);
                                        aVar2.c(new b.d(ContentType.VIDEO));
                                    }
                                } finally {
                                }
                            }
                        };
                        Handler handler2 = this.H;
                        if (handler2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                            handler2 = null;
                        }
                        newInstance.setOnImageAvailableListener(gfn, handler2);
                        Intrinsics.checkNotNullExpressionValue(newInstance, "apply(...)");
                        Result.Companion companion = Result.Companion;
                        Surface surface = newInstance.getSurface();
                        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                        this.E = surface;
                        MediaCodec mediaCodec4 = this.g;
                        if (mediaCodec4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                            mediaCodec4 = null;
                        }
                        MediaFormat mediaFormat4 = this.h;
                        if (mediaFormat4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("inputFormatInternal");
                            mediaFormat4 = null;
                        }
                        Surface surface2 = this.E;
                        if (surface2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("surface");
                            surface2 = null;
                        }
                        mediaCodec4.configure(mediaFormat4, surface2, (MediaCrypto) null, 2);
                        this.F = newInstance;
                        Throwable r2 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                        String str = this.k;
                        if (r2 != null) {
                            newInstance.close();
                            MediaCodec mediaCodec5 = this.g;
                            if (mediaCodec5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                                mediaCodec5 = null;
                            }
                            mediaCodec5.setCallback(null);
                            cj.c(str, r2, j0.INSTANCE);
                            obj = Result.m99constructorimpl(ResultKt.createFailure(new VideoFrameProviderException.VideoMediaCodecConfigFailureException("configure video decoder failed")));
                        } else {
                            MediaCodec mediaCodec6 = this.g;
                            if (mediaCodec6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                                mediaCodec6 = null;
                            }
                            MediaFormat outputFormat = mediaCodec6.getOutputFormat();
                            Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                            this.i = outputFormat;
                            cj.f(str, new k0(this));
                            ReentrantLock reentrantLock2 = this.w;
                            reentrantLock2.lock();
                            this.z = false;
                            this.A = false;
                            Unit unit = Unit.INSTANCE;
                            reentrantLock2.unlock();
                            jhm jhm = hhm.f5082a;
                            this.t = new ghm(0);
                            this.r = false;
                            MediaCodec mediaCodec7 = this.g;
                            if (mediaCodec7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                            } else {
                                mediaCodec = mediaCodec7;
                            }
                            mediaCodec.start();
                            Throwable r0 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                            if (r0 != null) {
                                cj.c(str, r0, l0.INSTANCE);
                                obj = Result.m99constructorimpl(ResultKt.createFailure(new VideoFrameProviderException.VideoMediaCodecStartFailureException("start video decoder failed")));
                            } else {
                                this.u = AbsFrameProviderCtrl.State.Started;
                                return Result.m99constructorimpl(Unit.INSTANCE);
                            }
                        }
                    } else {
                        throw new IllegalStateException("VideoFrameProvider has not been prepared.");
                    }
                } else {
                    throw new IllegalStateException("frame provider(contentType: " + ib8.d + ") has not been prepared.");
                }
            } else {
                cj.g("VideoFrameProviderImpl", null, new i0(this));
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object d() {
        Object obj;
        Integer num;
        Integer num2;
        int i;
        Integer num3;
        int i2;
        Integer num4;
        int i3;
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            int i4 = d.f13774a[this.u.ordinal()];
            String str = this.k;
            if (i4 == 1 || i4 == 2 || i4 == 3) {
                cj.g(str, null, new x(this));
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } else {
                ib8 ib8 = this.e;
                if (i4 != 4) {
                    MediaType mediaType = ib8.c;
                    Uri uri = ib8.f5416a;
                    if (!(mediaType == MediaType.VIDEO || mediaType == MediaType.LIVE_PHOTO)) {
                        throw new IllegalArgumentException("VideoFrameProvider only support image and live photo.");
                    }
                    wkc wkc = new wkc();
                    MediaExtractor mediaExtractor = wkc.f11729a;
                    wkc.c(this.d, uri, ib8.b);
                    int trackCount = mediaExtractor.getTrackCount();
                    if (trackCount <= 0) {
                        cj.g(str, null, y.INSTANCE);
                        wkc.b();
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(new VideoFrameProviderException.VideoIllegalTrackCountException("empty track")));
                    } else {
                        Iterator<Integer> it = RangesKt.until(0, trackCount).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                num = null;
                                break;
                            }
                            num = it.next();
                            MediaFormat trackFormat = mediaExtractor.getTrackFormat(num.intValue());
                            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                            if (StringsKt__StringsJVMKt.startsWith$default(flc.b(trackFormat), "video/", false, 2, null)) {
                                break;
                            }
                        }
                        Integer num5 = num;
                        if (num5 != null) {
                            int intValue = num5.intValue();
                            mediaExtractor.selectTrack(intValue);
                            MediaFormat trackFormat2 = mediaExtractor.getTrackFormat(intValue);
                            Intrinsics.checkNotNullExpressionValue(trackFormat2, "getTrackFormat(...)");
                            flc.a(trackFormat2);
                            Object a2 = n().f8046a.a(IMediaFormat.KEY_COLOR_STANDARD);
                            if (a2 instanceof Integer) {
                                num2 = (Integer) a2;
                            } else {
                                num2 = null;
                            }
                            if (num2 != null) {
                                i = num2.intValue();
                            } else {
                                i = 1;
                            }
                            trackFormat2.setInteger(IMediaFormat.KEY_COLOR_STANDARD, i);
                            Object a3 = n().f8046a.a(IMediaFormat.KEY_COLOR_TRANSFER);
                            if (a3 instanceof Integer) {
                                num3 = (Integer) a3;
                            } else {
                                num3 = null;
                            }
                            if (num3 != null) {
                                i2 = num3.intValue();
                            } else {
                                i2 = 3;
                            }
                            trackFormat2.setInteger(IMediaFormat.KEY_COLOR_TRANSFER, i2);
                            Object a4 = n().f8046a.a(IMediaFormat.KEY_COLOR_RANGE);
                            if (a4 instanceof Integer) {
                                num4 = (Integer) a4;
                            } else {
                                num4 = null;
                            }
                            if (num4 != null) {
                                i3 = num4.intValue();
                            } else {
                                i3 = 2;
                            }
                            trackFormat2.setInteger(IMediaFormat.KEY_COLOR_RANGE, i3);
                            cj.f(str, new z(trackFormat2));
                            MediaCodec t2 = t(trackFormat2);
                            if (t2 == null) {
                                cj.g(str, null, a0.INSTANCE);
                                wkc.b();
                                Result.Companion companion3 = Result.Companion;
                                obj = Result.m99constructorimpl(ResultKt.createFailure(new VideoFrameProviderException.VideoMediaCodecCreateException(" failed to create MediaCodec")));
                            } else {
                                HandlerThread handlerThread = this.G;
                                handlerThread.start();
                                this.H = new Handler(handlerThread.getLooper(), new hz5(this, 1));
                                this.h = trackFormat2;
                                this.f = wkc;
                                this.g = t2;
                                String name = t2.getCodecInfo().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                this.j = new String[]{name};
                                this.u = AbsFrameProviderCtrl.State.Prepared;
                                Result.Companion companion4 = Result.Companion;
                                return Result.m99constructorimpl(Unit.INSTANCE);
                            }
                        } else {
                            cj.g(str, null, new b0(this));
                            wkc.b();
                            Result.Companion companion5 = Result.Companion;
                            obj = Result.m99constructorimpl(ResultKt.createFailure(new VideoFrameProviderException.VideoIllegalTrackIndexException("no video track found in " + uri)));
                        }
                    }
                } else {
                    throw new IllegalStateException("frame provider(contentType: " + ib8.d + " has been released.");
                }
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void e(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "focusPts");
        Lazy lazy = this.J;
        ehm m2 = ehm.m2(((jhm) lazy.getValue()).f5505a);
        cj.e(this.k, new w(ehm, m2, this));
        KProperty<?> kProperty = K[0];
        this.C.setValue(this, kProperty, (ehm) RangesKt___RangesKt.coerceIn(m2, (jhm) lazy.getValue()));
    }

    public final void g(MediaFormat mediaFormat) {
        Lazy lazy = y85.f12449a;
        if (((Boolean) y85.f12449a.getValue()).booleanValue()) {
            mediaFormat.setString("vendor.dolby.codec.output.colormode.value", "bt2020_teotf:hlg_tmax:2000");
            return;
        }
        MediaCodec mediaCodec = this.g;
        MediaCodec mediaCodec2 = null;
        if (mediaCodec == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
            mediaCodec = null;
        }
        if (mediaCodec.getParameterDescriptor("vendor.dolby.codec.transfer.value") != null) {
            Bundle a2 = yn.a("vendor.dolby.codec.transfer.value", "transfer.hlg");
            MediaCodec mediaCodec3 = this.g;
            if (mediaCodec3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
            } else {
                mediaCodec2 = mediaCodec3;
            }
            mediaCodec2.setParameters(a2);
            return;
        }
        mediaFormat.setInteger("color-transfer-request", 7);
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final qyc getMetadata() {
        return o();
    }

    public final boolean h(int i) {
        Object obj;
        Object obj2;
        int i2;
        Boolean bool;
        Object obj3;
        Object obj4;
        wkc wkc = this.f;
        wkc wkc2 = null;
        MediaCodec mediaCodec = null;
        if (wkc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
            wkc = null;
        }
        boolean a2 = wkc.a();
        boolean z2 = true;
        String str = this.k;
        if (!a2) {
            wkc wkc3 = this.f;
            if (wkc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                wkc3 = null;
            }
            int coerceIn = RangesKt.coerceIn(((int) wkc3.f11729a.getSampleSize()) + 1024, 1, (int) PreCacheConfig.DEFAULT_MAX_CACHE_DIR_SIZE);
            try {
                Result.Companion companion = Result.Companion;
                String[] strArr = this.j;
                if (strArr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("codecNames");
                    strArr = null;
                }
                obj = Result.m99constructorimpl(MediaCodec.LinearBlock.obtain(coerceIn, strArr));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj);
            if (r11 != null) {
                cj.d(str, null, new h(r11, coerceIn), 2);
                return false;
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            MediaCodec.LinearBlock linearBlock = (MediaCodec.LinearBlock) obj;
            if (linearBlock == null) {
                cj.d(str, null, new C0714i(coerceIn), 2);
                return false;
            }
            ByteBuffer map = linearBlock.map();
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            map.clear();
            try {
                wkc wkc4 = this.f;
                if (wkc4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                    wkc4 = null;
                }
                wkc4.getClass();
                Intrinsics.checkNotNullParameter(map, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
                obj2 = Result.m99constructorimpl(Integer.valueOf(RangesKt.coerceAtLeast(wkc4.f11729a.readSampleData(map, 0), 0)));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj2);
            if (r7 == null) {
                int intValue = ((Number) obj2).intValue();
                wkc wkc5 = this.f;
                if (wkc5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                    wkc5 = null;
                }
                MediaExtractor mediaExtractor = wkc5.f11729a;
                if (mediaExtractor.getSampleFlags() <= 0 || (mediaExtractor.getSampleFlags() & 1) == 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                wkc wkc6 = this.f;
                if (wkc6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                    wkc6 = null;
                }
                MediaExtractor mediaExtractor2 = wkc6.f11729a;
                if (mediaExtractor2.getSampleFlags() <= 0 || (4 & mediaExtractor2.getSampleFlags()) == 0) {
                    z2 = false;
                }
                if (z2) {
                    i2 |= 8;
                }
                try {
                    MediaCodec mediaCodec2 = this.g;
                    if (mediaCodec2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                        mediaCodec2 = null;
                    }
                    MediaCodec.QueueRequest flags = mediaCodec2.getQueueRequest(i).setFlags(i2);
                    wkc wkc7 = this.f;
                    if (wkc7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                        wkc7 = null;
                    }
                    flags.setPresentationTimeUs(wkc7.f11729a.getSampleTime()).setLinearBlock(linearBlock, 0, intValue).queue();
                    bool = Result.m99constructorimpl(Boolean.TRUE);
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.Companion;
                    bool = Result.m99constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m106isSuccessimpl(bool)) {
                    ((Boolean) bool).booleanValue();
                    wkc wkc8 = this.f;
                    if (wkc8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                    } else {
                        wkc2 = wkc8;
                    }
                    wkc2.f11729a.advance();
                }
                Throwable r13 = Result.m102exceptionOrNullimpl(bool);
                if (r13 != null) {
                    cj.c(str, r13, new f(linearBlock));
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.m105isFailureimpl(bool)) {
                    bool = bool2;
                }
                return ((Boolean) bool).booleanValue();
            }
            cj.c(str, r7, g.INSTANCE);
            this.f13762a.c(new b.d(ContentType.VIDEO));
            return false;
        } else if (this.q) {
            return true;
        } else {
            try {
                Result.Companion companion5 = Result.Companion;
                String[] strArr2 = this.j;
                if (strArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("codecNames");
                    strArr2 = null;
                }
                obj3 = Result.m99constructorimpl(MediaCodec.LinearBlock.obtain(64, strArr2));
            } catch (Throwable th4) {
                Result.Companion companion6 = Result.Companion;
                obj3 = Result.m99constructorimpl(ResultKt.createFailure(th4));
            }
            Throwable r8 = Result.m102exceptionOrNullimpl(obj3);
            if (r8 != null) {
                cj.c(str, r8, new jfn(i, this));
                obj3 = null;
            }
            MediaCodec.LinearBlock linearBlock2 = (MediaCodec.LinearBlock) obj3;
            if (linearBlock2 == null) {
                cj.d("VideoFrameProviderImpl", null, new kfn(i), 2);
                return false;
            }
            ByteBuffer map2 = linearBlock2.map();
            Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
            map2.clear();
            try {
                MediaCodec mediaCodec3 = this.g;
                if (mediaCodec3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                } else {
                    mediaCodec = mediaCodec3;
                }
                mediaCodec.getQueueRequest(i).setFlags(4).setPresentationTimeUs(0).setLinearBlock(linearBlock2, 0, 64).queue();
                obj4 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion7 = Result.Companion;
                obj4 = Result.m99constructorimpl(ResultKt.createFailure(th5));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj4);
            if (r0 != null) {
                cj.c(str, r0, new hfn(i, this));
            }
            cj.a(str, ifn.INSTANCE);
            this.q = true;
            return true;
        }
    }

    public final void i() {
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            cj.f(this.k, k.INSTANCE);
            this.p.clear();
            this.o.clear();
            jhm jhm = hhm.f5082a;
            this.t = new ghm(0);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean isReady() {
        if (!this.u.isStarted() || !this.z) {
            return false;
        }
        return true;
    }

    public final ehm j() {
        return (ehm) this.C.getValue(this, K[0]);
    }

    /* renamed from: k */
    public final c a(ehm ehm) {
        Integer num;
        int i;
        boolean z2;
        int i2;
        Intrinsics.checkNotNullParameter(ehm, RequestParamConstant.PARAM_KEY_TIME_OUT);
        boolean isStarted = this.u.isStarted();
        String str = this.k;
        Integer num2 = null;
        if (!isStarted) {
            cj.d(str, null, new j(this), 2);
            return null;
        }
        Image l2 = l(ehm);
        if (l2 == null) {
            cj.d(str, null, new lfn(ehm), 2);
            return null;
        }
        ghm b2 = hhm.b(l2.getTimestamp());
        qu quVar = new qu(o());
        Object a2 = o().a(IMediaFormat.KEY_ROTATION);
        if (a2 != null) {
            quVar.b(a2, IMediaFormat.KEY_ROTATION);
        }
        Object a3 = n().f8046a.a(IMediaFormat.KEY_FRAME_RATE);
        if (a3 instanceof Integer) {
            num = (Integer) a3;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = -1;
        }
        Integer valueOf = Integer.valueOf(i);
        int intValue = valueOf.intValue();
        if (intValue == -1 || intValue == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            num2 = valueOf;
        }
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 30;
        }
        return new c(l2.getHardwareBuffer(), b2, new ghm((long) (1000000.0f / ((float) i2))), quVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x011c, code lost:
        if (r16.A != false) goto L_0x0120;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x011e, code lost:
        r16.A = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0120, code lost:
        r8 = r0.f13771a;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.media.Image l(com.oplus.aiunit.vision.ehm r17) {
        /*
        // Method dump skipped, instructions count: 338
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.codec.frameprovider.impl.i.l(com.oplus.aiunit.vision.ehm):android.media.Image");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0061 A[Catch: all -> 0x007a, LOOP:0: B:11:0x0048->B:23:0x0061, LOOP_END, TryCatch #0 {all -> 0x007a, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0011, B:8:0x002c, B:10:0x003e, B:12:0x004a, B:23:0x0061, B:32:0x006f, B:34:0x0075), top: B:45:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x005f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int m(android.media.MediaCodec r10) {
        /*
            r9 = this;
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x007a
            android.media.MediaCodecInfo r1 = r10.getCodecInfo()     // Catch: all -> 0x007a
            android.media.MediaFormat r2 = r9.h     // Catch: all -> 0x007a
            if (r2 != 0) goto L_0x0011
            java.lang.String r2 = "inputFormatInternal"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)     // Catch: all -> 0x007a
            r2 = r0
        L_0x0011:
            java.lang.String r2 = com.oplus.aiunit.vision.flc.b(r2)     // Catch: all -> 0x007a
            android.media.MediaCodecInfo$CodecCapabilities r1 = r1.getCapabilitiesForType(r2)     // Catch: all -> 0x007a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: all -> 0x007a
            int[] r2 = r1.colorFormats     // Catch: all -> 0x007a
            java.lang.String r3 = "colorFormats"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: all -> 0x007a
            r3 = 54
            boolean r2 = kotlin.collections.ArraysKt.contains(r2, r3)     // Catch: all -> 0x007a
            r4 = 1
            if (r2 != 0) goto L_0x0069
            java.lang.String r10 = r10.getName()     // Catch: all -> 0x007a
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r2)     // Catch: all -> 0x007a
            java.lang.String r2 = "c2.mtk"
            boolean r10 = kotlin.text.StringsKt.startsWith(r10, r2, r4)     // Catch: all -> 0x007a
            r2 = 0
            if (r10 == 0) goto L_0x0068
            android.media.MediaCodecInfo$CodecProfileLevel[] r10 = r1.profileLevels     // Catch: all -> 0x007a
            java.lang.String r5 = "profileLevels"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r5)     // Catch: all -> 0x007a
            int r5 = r10.length     // Catch: all -> 0x007a
            r6 = r2
        L_0x0048:
            if (r6 >= r5) goto L_0x0064
            r7 = r10[r6]     // Catch: all -> 0x007a
            int r7 = r7.profile     // Catch: all -> 0x007a
            r8 = 4096(0x1000, float:5.74E-42)
            if (r7 == r8) goto L_0x005c
            r8 = 2
            if (r7 == r8) goto L_0x005c
            r8 = 8192(0x2000, float:1.148E-41)
            if (r7 != r8) goto L_0x005a
            goto L_0x005c
        L_0x005a:
            r7 = r2
            goto L_0x005d
        L_0x005c:
            r7 = r4
        L_0x005d:
            if (r7 == 0) goto L_0x0061
            r10 = r4
            goto L_0x0065
        L_0x0061:
            int r6 = r6 + 1
            goto L_0x0048
        L_0x0064:
            r10 = r2
        L_0x0065:
            if (r10 == 0) goto L_0x0068
            goto L_0x0069
        L_0x0068:
            r4 = r2
        L_0x0069:
            if (r4 == 0) goto L_0x006c
            goto L_0x006d
        L_0x006c:
            r1 = r0
        L_0x006d:
            if (r1 == 0) goto L_0x0074
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x007a
            goto L_0x0075
        L_0x0074:
            r10 = r0
        L_0x0075:
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)     // Catch: all -> 0x007a
            goto L_0x0085
        L_0x007a:
            r10 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
        L_0x0085:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r10)
            if (r1 != 0) goto L_0x008d
            r0 = r10
            goto L_0x0097
        L_0x008d:
            com.oplus.gallery.cobox.codec.frameprovider.impl.i$v r10 = new com.oplus.gallery.cobox.codec.frameprovider.impl.i$v
            r10.<init>(r9)
            java.lang.String r9 = "VideoFrameProviderImpl"
            com.oplus.aiunit.vision.cj.c(r9, r1, r10)
        L_0x0097:
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L_0x00a0
            int r9 = r0.intValue()
            goto L_0x00a2
        L_0x00a0:
            r9 = 35
        L_0x00a2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.codec.frameprovider.impl.i.m(android.media.MediaCodec):int");
    }

    public final ogn n() {
        return new ogn(o());
    }

    public final qu o() {
        return (qu) this.I.getValue();
    }

    public final void p(int i) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            MediaCodec mediaCodec = this.g;
            if (mediaCodec == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                mediaCodec = null;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            cj.c("VideoFrameProviderImpl", r1, g0.INSTANCE);
        }
    }

    public final void q(int i) {
        if (i != 0) {
            Handler handler = this.H;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                handler = null;
            }
            handler.removeMessages(i);
            return;
        }
        throw new IllegalArgumentException("message what 0 isn't removed for pending Runnable");
    }

    public final void r(g.b bVar) {
        boolean z2;
        Object obj;
        HardwareBuffer hardwareBuffer;
        Surface surface = this.E;
        if (surface != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        MediaCodec mediaCodec = null;
        if (surface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surface");
            surface = null;
        }
        boolean isValid = surface.isValid() & z2;
        try {
            Result.Companion companion = Result.Companion;
            if (!isValid && (hardwareBuffer = bVar.b.getHardwareBuffer()) != null) {
                hardwareBuffer.close();
            }
            MediaCodec mediaCodec2 = this.g;
            if (mediaCodec2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
            } else {
                mediaCodec = mediaCodec2;
            }
            mediaCodec.releaseOutputBuffer(bVar.f13768a, isValid);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            cj.c(this.k, r0, new h0(bVar, this));
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void release() {
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            if (d.f13774a[this.u.ordinal()] != 4) {
                HandlerThread handlerThread = this.G;
                if (handlerThread.isAlive()) {
                    Handler handler = this.H;
                    if (handler == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                        handler = null;
                    }
                    handler.removeCallbacksAndMessages(null);
                }
                handlerThread.quitSafely();
                MediaCodec mediaCodec = this.g;
                String str = this.k;
                if (mediaCodec != null) {
                    Result.Companion companion = Result.Companion;
                    mediaCodec.release();
                    Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r1 != null) {
                        cj.c(str, r1, new c0(this));
                    }
                }
                this.B = 0;
                this.v = null;
                wkc wkc = this.f;
                if (wkc != null) {
                    Result.Companion companion2 = Result.Companion;
                    wkc.b();
                    Throwable r12 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r12 != null) {
                        cj.c(str, r12, new d0(this));
                    }
                }
                ImageReader imageReader = this.F;
                if (imageReader != null) {
                    Result.Companion companion3 = Result.Companion;
                    imageReader.close();
                    Throwable r13 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r13 != null) {
                        cj.c(str, r13, new e0(this));
                    }
                }
                this.u = AbsFrameProviderCtrl.State.Released;
                cj.e(str, f0.INSTANCE);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void s(Handler handler, int i, Function1<? super Message, Unit> function1) {
        Message obtainMessage = handler.obtainMessage(i);
        Intrinsics.checkNotNullExpressionValue(obtainMessage, "obtainMessage(...)");
        function1.invoke(obtainMessage);
        obtainMessage.sendToTarget();
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean stop() {
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            int i = d.f13774a[this.u.ordinal()];
            String str = this.k;
            if (i == 3) {
                cj.g(str, null, new m0(this));
                return true;
            } else if (i != 4) {
                MediaCodec mediaCodec = this.g;
                if (mediaCodec != null) {
                    Result.Companion companion = Result.Companion;
                    mediaCodec.stop();
                    Object r0 = Result.m99constructorimpl(Boolean.TRUE);
                    Throwable r2 = Result.m102exceptionOrNullimpl(r0);
                    if (r2 != null) {
                        cj.c(str, r2, n0.INSTANCE);
                        r0 = Boolean.FALSE;
                    }
                    boolean booleanValue = ((Boolean) r0).booleanValue();
                    this.r = false;
                    ReentrantLock reentrantLock2 = this.w;
                    reentrantLock2.lock();
                    this.z = false;
                    this.A = false;
                    this.x.signalAll();
                    Unit unit = Unit.INSTANCE;
                    reentrantLock2.unlock();
                    i();
                    q(1);
                    q(2);
                    q(3);
                    this.u = AbsFrameProviderCtrl.State.Prepared;
                    return booleanValue;
                }
                throw new IllegalStateException("VideoFrameProvider has not been prepared.");
            } else {
                ContentType contentType = this.e.d;
                throw new IllegalStateException("frame provider(contentType: " + contentType + ") has been released.");
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final MediaCodec t(MediaFormat mediaFormat) {
        boolean z2;
        MediaCodec mediaCodec;
        Object obj;
        Object obj2;
        boolean z3;
        MediaCodec mediaCodec2;
        boolean z4;
        String b2 = flc.b(mediaFormat);
        if (b2.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        MediaCodec mediaCodec3 = null;
        if (z2) {
            return null;
        }
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : ArraysKt.asList(codecInfos)) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj3;
            if (!mediaCodecInfo.isHardwareAccelerated() || mediaCodecInfo.isEncoder()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4) {
                arrayList.add(obj3);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                mediaCodec = null;
                break;
            }
            MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) it.next();
            try {
                Result.Companion companion = Result.Companion;
                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo2.getCapabilitiesForType(b2);
                if (capabilitiesForType == null || !capabilitiesForType.isFormatSupported(mediaFormat)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    mediaCodecInfo2 = null;
                }
                if (mediaCodecInfo2 != null) {
                    mediaCodec2 = MediaCodec.createByCodecName(mediaCodecInfo2.getName());
                } else {
                    mediaCodec2 = null;
                }
                obj2 = Result.m99constructorimpl(mediaCodec2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj2)) {
                obj2 = null;
            }
            mediaCodec = (MediaCodec) obj2;
            if (mediaCodec != null) {
                break;
            }
        }
        if (mediaCodec != null) {
            return mediaCodec;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            obj = Result.m99constructorimpl(MediaCodec.createDecoderByType(b2));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            cj.c(this.k, r1, new o0(b2));
        }
        if (!Result.m105isFailureimpl(obj)) {
            mediaCodec3 = obj;
        }
        return mediaCodec3;
    }

    /* compiled from: VideoFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public final class c implements w58 {

        /* renamed from: a  reason: collision with root package name */
        public final HardwareBuffer f13773a;
        public final ehm b;
        public final ehm c;
        public final qyc d;

        public c(HardwareBuffer hardwareBuffer, ghm ghm, ghm ghm2, qu quVar) {
            Intrinsics.checkNotNullParameter(ghm, "presentationTime");
            Intrinsics.checkNotNullParameter(ghm2, "duration");
            Intrinsics.checkNotNullParameter(quVar, TtmlNode.TAG_METADATA);
            this.f13773a = hardwareBuffer;
            this.b = ghm;
            this.c = ghm2;
            this.d = quVar;
            ContentType contentType = ContentType.VIDEO;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final ehm a() {
            throw null;
        }

        @Override // com.oplus.aiunit.vision.w58
        /* renamed from: getContent */
        public final Object mo83getContent() {
            return this.f13773a;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final qyc getMetadata() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final void b(SyncFenceCompat syncFenceCompat) {
        }
    }
}
