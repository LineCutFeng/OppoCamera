package com.oplus.gallery.cobox.codec.frameprovider.impl;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.hardware.SyncFenceCompat;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.flc;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.ghm;
import com.oplus.aiunit.vision.glc;
import com.oplus.aiunit.vision.hb1;
import com.oplus.aiunit.vision.hb8;
import com.oplus.aiunit.vision.hhm;
import com.oplus.aiunit.vision.ib8;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.jb1;
import com.oplus.aiunit.vision.jhm;
import com.oplus.aiunit.vision.kb1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lb1;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.mc1;
import com.oplus.aiunit.vision.nc1;
import com.oplus.aiunit.vision.oc1;
import com.oplus.aiunit.vision.qb1;
import com.oplus.aiunit.vision.qu;
import com.oplus.aiunit.vision.qyc;
import com.oplus.aiunit.vision.s7c;
import com.oplus.aiunit.vision.syc;
import com.oplus.aiunit.vision.tb1;
import com.oplus.aiunit.vision.uc1;
import com.oplus.aiunit.vision.w58;
import com.oplus.aiunit.vision.wkc;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.zfb;
import com.oplus.aiunit.vision.zxh;
import com.oplus.gallery.cobox.afx.AudioFrameBuffer;
import com.oplus.gallery.cobox.assets.b;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.frameprovider.abnormal.AudioFrameProviderException;
import com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl;
import com.oplus.gallery.cobox.codec.frameprovider.impl.a;
import com.oplus.gallery.cobox.codec.frameprovider.impl.c;
import com.oplus.gallery.cobox.codec.frameprovider.impl.e;
import com.oplus.gallery.cobox.codec.frameprovider.impl.f;
import com.oplus.gallery.cobox.codec.frameprovider.impl.g;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.tbl.exoplayer2.audio.DefaultAudioSink;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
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

/* compiled from: AudioFrameProviderImpl.kt */
@SourceDebugExtension({"SMAP\nAudioFrameProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/AudioFrameProviderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,830:1\n1#2:831\n1#2:844\n1855#3,2:832\n1603#3,9:834\n1855#3:843\n1856#3:845\n1612#3:846\n*S KotlinDebug\n*F\n+ 1 AudioFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/AudioFrameProviderImpl\n*L\n646#1:844\n629#1:832,2\n646#1:834,9\n646#1:843\n646#1:845\n646#1:846\n*E\n"})
/* loaded from: classes8.dex */
public final class a extends AbsFrameProviderCtrl {
    public static final /* synthetic */ KProperty<Object>[] C = {it1.a(a.class, "focusPts", "getFocusPts()Lcom/oplus/gallery/cobox/misc/Timestamp;", 0)};
    public qyc A;
    public final Lazy B;
    public final Context d;
    public final ib8 e;
    public wkc f;
    public MediaCodec g;
    public MediaFormat h;
    public MediaFormat i;
    public String[] j;
    public boolean p;
    public boolean q;
    public long u;
    public Handler w;
    public int k = -1;
    public int l = -1;
    public final ReentrantLock m = new ReentrantLock();
    public final LinkedList n = new LinkedList();
    public final LinkedList o = new LinkedList();
    public AbsFrameProviderCtrl.State r = AbsFrameProviderCtrl.State.Idle;
    public final ReentrantLock s = new ReentrantLock();
    public final LinkedList t = new LinkedList();
    public final HandlerThread v = new HandlerThread("AudioFrameProviderImpl");
    public final yfb x = zfb.b(new ghm(0), new Function2<ehm, ehm, Unit>(this) { // from class: com.oplus.gallery.cobox.codec.frameprovider.impl.a.j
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
            a aVar = (a) this.receiver;
            KProperty<Object>[] kPropertyArr = a.C;
            synchronized (aVar) {
                if (!aVar.r.isStarted()) {
                    cj.e("AudioFrameProviderImpl", new d(aVar));
                    return;
                }
                if (ehm2.Q(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US).q1(ehm) < 0) {
                    Handler handler = aVar.w;
                    if (handler == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                        handler = null;
                    }
                    a.n(aVar, handler, 3);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    });
    public final long y = DefaultAudioSink.MIN_AUDIO_UNDERRUN_OFFSET_US;
    public final Lazy z = LazyKt.lazy(new e(this));

    /* compiled from: AudioFrameProviderImpl.kt */
    /* renamed from: com.oplus.gallery.cobox.codec.frameprovider.impl.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0709a implements hb1 {

        /* renamed from: a  reason: collision with root package name */
        public final ByteBuffer f13764a;
        public final int b = 0;
        public final int c;
        public final ehm d;
        public final ehm e;
        public final qyc f;

        public C0709a(ByteBuffer byteBuffer, int i, ghm ghm, ghm ghm2, qu quVar) {
            Intrinsics.checkNotNullParameter(ghm, "presentationTime");
            Intrinsics.checkNotNullParameter(ghm2, "duration");
            Intrinsics.checkNotNullParameter(quVar, TtmlNode.TAG_METADATA);
            this.f13764a = byteBuffer;
            this.c = i;
            this.d = ghm;
            this.e = ghm2;
            this.f = quVar;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final ehm a() {
            throw null;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final void b(SyncFenceCompat syncFenceCompat) {
            ByteBuffer byteBuffer = this.f13764a;
            if (byteBuffer != null) {
                byteBuffer.clear();
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0709a)) {
                return false;
            }
            C0709a aVar = (C0709a) obj;
            if (Intrinsics.areEqual(this.f13764a, aVar.f13764a) && this.b == aVar.b && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f)) {
                return true;
            }
            return false;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.hb1, com.oplus.aiunit.vision.w58
        /* renamed from: getContent */
        public final ByteBuffer mo83getContent() {
            return this.f13764a;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final qyc getMetadata() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.hb1
        public final int getSize() {
            return this.c;
        }

        public final int hashCode() {
            int i;
            ByteBuffer byteBuffer = this.f13764a;
            if (byteBuffer == null) {
                i = 0;
            } else {
                i = byteBuffer.hashCode();
            }
            int a2 = l65.a(this.c, l65.a(this.b, i * 31, 31), 31);
            int hashCode = this.e.hashCode();
            return this.f.hashCode() + ((hashCode + ((this.d.hashCode() + a2) * 31)) * 31);
        }

        public final String toString() {
            return "AudioFrameImpl(content=" + this.f13764a + ", offset=" + this.b + ", size=" + this.c + ", presentationTime=" + this.d + ", duration=" + this.e + ", metadata=" + this.f + ")";
        }

        @Override // com.oplus.aiunit.vision.hb1, com.oplus.aiunit.vision.w58
        /* renamed from: getContent  reason: collision with other method in class */
        public final ByteBuffer mo83getContent() {
            return this.f13764a;
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onStart] Failed to start audio decoder";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public final class b extends MediaCodec.Callback {

        /* compiled from: AudioFrameProviderImpl.kt */
        /* renamed from: com.oplus.gallery.cobox.codec.frameprovider.impl.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0710a extends Lambda implements Function0<String> {
            final /* synthetic */ MediaCodec.CodecException $e;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0710a(MediaCodec.CodecException codecException) {
                super(0);
                this.$e = codecException;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return lda.b("[MediaCodecCallback.onError] error=", this.$e.getMessage());
            }
        }

        /* compiled from: AudioFrameProviderImpl.kt */
        /* renamed from: com.oplus.gallery.cobox.codec.frameprovider.impl.a$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0711b extends Lambda implements Function0<String> {
            final /* synthetic */ int $index;
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0711b(int i, Throwable th) {
                super(0);
                this.$index = i;
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return dl2.a("[MediaCodecCallback.onDrainOutputBuffer] codec=0x%08X, index=", this.$index, ", error=", this.$it.getMessage());
            }
        }

        /* compiled from: AudioFrameProviderImpl.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ MediaFormat $format;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(a aVar, MediaFormat mediaFormat) {
                super(0);
                this.this$0 = aVar;
                this.$format = mediaFormat;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                a aVar = this.this$0;
                int i = aVar.k;
                int i2 = aVar.l;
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
            Intrinsics.checkNotNullParameter(codecException, "e");
            a aVar = a.this;
            ReentrantLock reentrantLock = aVar.m;
            reentrantLock.lock();
            try {
                cj.g("AudioFrameProviderImpl", codecException, new C0710a(codecException));
                aVar.f13762a.c(new b.d(ContentType.AUDIO));
                MediaCodec mediaCodec2 = aVar.g;
                if (mediaCodec2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                    mediaCodec2 = null;
                }
                mediaCodec2.reset();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            Intrinsics.checkNotNullParameter(mediaCodec, "codec");
            a aVar = a.this;
            ReentrantLock reentrantLock = aVar.m;
            reentrantLock.lock();
            try {
                aVar.n.add(new g.a(i));
                Handler handler = aVar.w;
                if (handler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                    handler = null;
                }
                a.n(aVar, handler, 1);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            Intrinsics.checkNotNullParameter(mediaCodec, "codec");
            Intrinsics.checkNotNullParameter(bufferInfo, "info");
            a aVar = a.this;
            ReentrantLock reentrantLock = aVar.m;
            reentrantLock.lock();
            try {
                Result.Companion companion = Result.Companion;
                Object r6 = Result.m99constructorimpl(mediaCodec.getOutputFrame(i));
                Throwable r1 = Result.m102exceptionOrNullimpl(r6);
                Handler handler = null;
                if (r1 == null) {
                    Intrinsics.checkNotNullExpressionValue(r6, "getOrElse(...)");
                    aVar.o.add(new g.b(i, (MediaCodec.OutputFrame) r6, bufferInfo));
                    Handler handler2 = aVar.w;
                    if (handler2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                    } else {
                        handler = handler2;
                    }
                    a.n(aVar, handler, 2);
                } else {
                    cj.d("AudioFrameProviderImpl", null, new C0711b(i, r1), 2);
                    a.g(i, aVar);
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Intrinsics.checkNotNullParameter(mediaCodec, "codec");
            Intrinsics.checkNotNullParameter(mediaFormat, "format");
            a aVar = a.this;
            ReentrantLock reentrantLock = aVar.m;
            reentrantLock.lock();
            try {
                aVar.i = mediaFormat;
                Intrinsics.checkNotNullParameter(mediaFormat, "data");
                aVar.A = new glc(mediaFormat);
                Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
                aVar.k = RangesKt.coerceAtLeast(mediaFormat.getInteger("num-input-slots", -1), 1);
                Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
                aVar.l = RangesKt.coerceAtLeast(mediaFormat.getInteger("num-output-slots", -1), 1);
                cj.g("AudioFrameProviderImpl", null, new c(aVar, mediaFormat));
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ContentType contentType = this.this$0.e.d;
            return "[stop] frame provider(contentType: " + contentType + ") has been stopped.";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13766a;
        public static final /* synthetic */ int[] b;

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
            try {
                iArr[MediaType.AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13766a = iArr;
            int[] iArr2 = new int[AbsFrameProviderCtrl.State.values().length];
            try {
                iArr2[AbsFrameProviderCtrl.State.Prepared.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AbsFrameProviderCtrl.State.Started.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AbsFrameProviderCtrl.State.Stopped.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AbsFrameProviderCtrl.State.Released.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AbsFrameProviderCtrl.State.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stop] Failed to stop audio decoder - it may have been released already";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<uc1> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final uc1 invoke() {
            uc1 uc1 = new uc1();
            a aVar = this.this$0;
            KProperty<Object>[] kPropertyArr = a.C;
            hb8.a k = aVar.k();
            hb8.a k2 = aVar.k();
            uc1.b(new mc1(k.b, aVar.k().f4999a * 8, k2.c), nc1.INSTANCE);
            return uc1;
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<jhm> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jhm invoke() {
            qyc qyc = this.this$0.e.b;
            Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
            return syc.a(qyc);
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $blockSize;
        final /* synthetic */ int $dataSize;
        final /* synthetic */ int $index;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2, int i3, a aVar) {
            super(0);
            this.$index = i;
            this.$dataSize = i2;
            this.$blockSize = i3;
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            int i = this.$index;
            int i2 = this.$dataSize;
            int i3 = this.$blockSize;
            wkc wkc = this.this$0.f;
            if (wkc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                wkc = null;
            }
            long sampleTime = wkc.f11729a.getSampleTime();
            jhm jhm = hhm.f5082a;
            ghm ghm = new ghm(sampleTime);
            StringBuilder a2 = bl2.a("[enqueueInput]index=", i, ", dataSize=", i2, ", blockSize=");
            a2.append(i3);
            a2.append(", pts:");
            a2.append(ghm);
            return a2.toString();
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ MediaCodec.LinearBlock $inputBufferBlock;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(MediaCodec.LinearBlock linearBlock) {
            super(0);
            this.$inputBufferBlock = linearBlock;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.b(new Object[]{Integer.valueOf(this.$inputBufferBlock.hashCode())}, 1, "[enqueueInput] linearBlock=0x%08X, ", "format(...)");
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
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

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $blockSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i) {
            super(0);
            this.$blockSize = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.b(new Object[]{Integer.valueOf(this.$blockSize)}, 1, "[enqueueInput] obtain LinearBlock failed, size=0x%08X", "format(...)");
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFrame] the FrameProvider has not been started.";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFrame] there is no available frames in audio FrameProvider";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ ehm $focusPts;
        final /* synthetic */ ehm $newFocusPts;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(ehm ehm, ehm ehm2, a aVar) {
            super(0);
            this.$focusPts = ehm;
            this.$newFocusPts = ehm2;
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ehm ehm = this.$focusPts;
            ehm ehm2 = this.$newFocusPts;
            a aVar = this.this$0;
            KProperty<Object>[] kPropertyArr = a.C;
            return "[moveFocus] focusPts: " + ehm + " -> " + ehm2 + ", timestampRange: " + ((jhm) aVar.z.getValue());
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ContentType contentType = this.this$0.e.d;
            return "[prepare] frame provider(contentType: " + contentType + ") has been prepared";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepare] empty track";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ MediaFormat $inputFormat;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(MediaFormat mediaFormat) {
            super(0);
            this.$inputFormat = mediaFormat;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            MediaFormat mediaFormat = this.$inputFormat;
            return "[prepare]inputFormat:" + mediaFormat;
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String[] strArr = this.this$0.j;
            if (strArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("codecNames");
                strArr = null;
            }
            return "[prepare] -- codecNames:" + strArr;
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepare] failed to create MediaCodec";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ a $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(a aVar) {
            super(0);
            this.$this_run = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return zxh.a("[prepare] no audio track found in ", this.$this_run.e.f5416a);
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release] Failed to release audio decoder";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release] Failed to release mediaExtractor";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<String> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[resampleAudioData], No valid input frames after processing all output buffers";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function1<g.b, Boolean> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(a aVar) {
            super(1);
            this.this$0 = aVar;
        }

        public final Boolean invoke(g.b bVar) {
            a.g(bVar.f13768a, this.this$0);
            return Boolean.TRUE;
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<String> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[resampleAudioData] failed, please check the log in libafx";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<String> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ContentType contentType = this.this$0.e.d;
            return "[start] frame provider(contentType: " + contentType + ") has been started.";
        }
    }

    /* compiled from: AudioFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[start] Failed to configure audio decoder, please check if the decoder supports the specified parameters!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, ib8 ib8) {
        super(ib8);
        qyc qyc;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ib8, "params");
        this.d = context;
        this.e = ib8;
        jhm jhm = hhm.f5082a;
        int[] iArr = c.f13766a;
        MediaType mediaType = ib8.c;
        int i2 = iArr[mediaType.ordinal()];
        qyc qyc2 = ib8.b;
        if (i2 == 1) {
            Object a2 = qyc2.a("live-video");
            if (a2 instanceof qyc) {
                qyc = (qyc) a2;
            } else {
                qyc = null;
            }
            qyc2 = qyc;
            if (qyc2 == null) {
                Pair[] pairArr = new Pair[0];
                Intrinsics.checkNotNullParameter(pairArr, "data");
                qyc2 = new s7c(MapsKt.toMap(pairArr));
            }
        } else if (!(i2 == 2 || i2 == 3)) {
            throw new IllegalArgumentException("mediaType:" + mediaType + " is not supported");
        }
        this.A = qyc2;
        this.B = LazyKt.lazy(new d(this));
    }

    public static final void g(int i2, a aVar) {
        Object obj;
        aVar.getClass();
        try {
            Result.Companion companion = Result.Companion;
            MediaCodec mediaCodec = aVar.g;
            if (mediaCodec == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                mediaCodec = null;
            }
            mediaCodec.releaseOutputBuffer(i2, false);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            cj.c("AudioFrameProviderImpl", r1, qb1.INSTANCE);
        }
    }

    public static void n(a aVar, Handler handler, int i2) {
        tb1 tb1 = tb1.INSTANCE;
        aVar.getClass();
        Message obtainMessage = handler.obtainMessage(i2);
        Intrinsics.checkNotNullExpressionValue(obtainMessage, "obtainMessage(...)");
        tb1.invoke((tb1) obtainMessage);
        obtainMessage.sendToTarget();
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final w58<?> a(ehm ehm) {
        long j2 = this.y;
        Intrinsics.checkNotNullParameter(ehm, RequestParamConstant.PARAM_KEY_TIME_OUT);
        Handler handler = null;
        if (!this.r.isStarted()) {
            cj.d("AudioFrameProviderImpl", null, k.INSTANCE, 2);
            return null;
        }
        ReentrantLock reentrantLock = this.s;
        reentrantLock.lock();
        LinkedList linkedList = this.t;
        try {
            if (linkedList.isEmpty()) {
                cj.a("AudioFrameProviderImpl", l.INSTANCE);
                return null;
            }
            AudioFrameBuffer audioFrameBuffer = (AudioFrameBuffer) linkedList.peek();
            if (audioFrameBuffer == null) {
                return null;
            }
            long pts = audioFrameBuffer.getPts();
            jhm jhm = hhm.f5082a;
            hb8.a k2 = k();
            ByteBuffer h2 = h((int) RangesKt.coerceIn((((long) (k().b * (k2.f4999a * k2.c))) * j2) / 1000000, 1L, Long.MAX_VALUE));
            this.u -= (long) h2.limit();
            qu quVar = new qu(this.A);
            quVar.c(MapsKt.mutableMapOf(TuplesKt.to("audio-bit-depth", Integer.valueOf(k().f4999a)), TuplesKt.to(IMediaFormat.KEY_SAMPLE_RATE, Integer.valueOf(k().b)), TuplesKt.to(IMediaFormat.KEY_CHANNEL_COUNT, Integer.valueOf(k().c))));
            C0709a aVar = new C0709a(h2, h2.limit(), new ghm(pts), new ghm(j2), quVar);
            reentrantLock.unlock();
            Handler handler2 = this.w;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
            } else {
                handler = handler2;
            }
            n(this, handler, 1);
            return aVar;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object c() {
        Object obj;
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            int i2 = c.b[this.r.ordinal()];
            MediaCodec mediaCodec = null;
            if (i2 != 2) {
                ib8 ib8 = this.e;
                if (i2 == 4) {
                    throw new IllegalStateException("frame provider(contentType: " + ib8.d + ") has been released.");
                } else if (i2 != 5) {
                    MediaCodec mediaCodec2 = this.g;
                    if (mediaCodec2 != null) {
                        b bVar = new b();
                        Handler handler = this.w;
                        if (handler == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                            handler = null;
                        }
                        mediaCodec2.setCallback(bVar, handler);
                        Result.Companion companion = Result.Companion;
                        MediaCodec mediaCodec3 = this.g;
                        if (mediaCodec3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                            mediaCodec3 = null;
                        }
                        MediaFormat mediaFormat = this.h;
                        if (mediaFormat == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("inputFormatInternal");
                            mediaFormat = null;
                        }
                        mediaCodec3.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 2);
                        Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                        if (r1 != null) {
                            cj.c("AudioFrameProviderImpl", r1, z.INSTANCE);
                            MediaCodec mediaCodec4 = this.g;
                            if (mediaCodec4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                                mediaCodec4 = null;
                            }
                            mediaCodec4.setCallback(null);
                            obj = Result.m99constructorimpl(ResultKt.createFailure(new AudioFrameProviderException.AudioMediaCodecConfigFailureException("Failed to configure audio decoder")));
                        } else {
                            MediaCodec mediaCodec5 = this.g;
                            if (mediaCodec5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                                mediaCodec5 = null;
                            }
                            MediaFormat outputFormat = mediaCodec5.getOutputFormat();
                            Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                            this.i = outputFormat;
                            this.q = false;
                            MediaCodec mediaCodec6 = this.g;
                            if (mediaCodec6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                            } else {
                                mediaCodec = mediaCodec6;
                            }
                            mediaCodec.start();
                            Throwable r12 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                            if (r12 != null) {
                                cj.c("AudioFrameProviderImpl", r12, a0.INSTANCE);
                                obj = Result.m99constructorimpl(ResultKt.createFailure(new AudioFrameProviderException.AudioMediaCodecStartFailureException("Failed to start audio decoder")));
                            } else {
                                this.r = AbsFrameProviderCtrl.State.Started;
                                this.f13762a.d();
                                return Result.m99constructorimpl(Unit.INSTANCE);
                            }
                        }
                    } else {
                        throw new IllegalStateException("AudioFrameProviderImpl has not been prepared.");
                    }
                } else {
                    throw new IllegalStateException("frame provider(contentType: " + ib8.d + ") has not been prepared.");
                }
            } else {
                cj.g("AudioFrameProviderImpl", null, new y(this));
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
        MediaCodec mediaCodec;
        boolean z2;
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            int i2 = c.b[this.r.ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                cj.g("AudioFrameProviderImpl", null, new n(this));
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } else {
                ib8 ib8 = this.e;
                if (i2 != 4) {
                    wkc wkc = new wkc();
                    MediaExtractor mediaExtractor = wkc.f11729a;
                    wkc.c(this.d, ib8.f5416a, ib8.b);
                    int trackCount = mediaExtractor.getTrackCount();
                    if (trackCount <= 0) {
                        cj.g("AudioFrameProviderImpl", null, o.INSTANCE);
                        wkc.b();
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(new AudioFrameProviderException.AudioIllegalTrackCountException("empty track")));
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
                            if (StringsKt__StringsJVMKt.startsWith$default(flc.b(trackFormat), "audio/", false, 2, null)) {
                                break;
                            }
                        }
                        Integer num2 = num;
                        if (num2 != null) {
                            int intValue = num2.intValue();
                            mediaExtractor.selectTrack(intValue);
                            MediaFormat trackFormat2 = mediaExtractor.getTrackFormat(intValue);
                            Intrinsics.checkNotNullExpressionValue(trackFormat2, "getTrackFormat(...)");
                            flc.a(trackFormat2);
                            cj.a("AudioFrameProviderImpl", new p(trackFormat2));
                            String findDecoderForFormat = new MediaCodecList(1).findDecoderForFormat(trackFormat2);
                            if (findDecoderForFormat != null) {
                                mediaCodec = MediaCodec.createByCodecName(findDecoderForFormat);
                            } else {
                                String b2 = flc.b(trackFormat2);
                                if (b2.length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    mediaCodec = MediaCodec.createDecoderByType(b2);
                                } else {
                                    mediaCodec = null;
                                }
                            }
                            if (mediaCodec == null) {
                                cj.g("AudioFrameProviderImpl", null, r.INSTANCE);
                                wkc.b();
                                Result.Companion companion3 = Result.Companion;
                                return Result.m99constructorimpl(ResultKt.createFailure(new AudioFrameProviderException.AudioMediaCodecCreateException("failed to create MediaCodec")));
                            }
                            HandlerThread handlerThread = this.v;
                            handlerThread.start();
                            this.w = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.ib1
                                /* JADX DEBUG: Failed to insert an additional move for type inference into block B:119:? */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: com.oplus.gallery.cobox.codec.frameprovider.impl.g$a */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.String */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: com.oplus.gallery.cobox.codec.frameprovider.ContentType */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: com.oplus.gallery.cobox.codec.frameprovider.ContentType */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: com.oplus.gallery.cobox.codec.frameprovider.ContentType */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // android.os.Handler.Callback
                                public final boolean handleMessage(Message message) {
                                    ReentrantLock reentrantLock2;
                                    a aVar = a.this;
                                    Intrinsics.checkNotNullParameter(aVar, "this$0");
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    aVar.getClass();
                                    int i3 = message.what;
                                    ReentrantLock reentrantLock3 = aVar.s;
                                    ReentrantLock reentrantLock4 = aVar.m;
                                    wkc wkc2 = null;
                                    Handler handler = null;
                                    if (i3 != 1) {
                                        AbsFrameProviderCtrl.a aVar2 = aVar.f13762a;
                                        reentrantLock3 = reentrantLock3;
                                        if (i3 == 2) {
                                            aVar.l(2);
                                            if (!aVar.r.isStarted()) {
                                                cj.d("AudioFrameProviderImpl", null, new c(aVar), 2);
                                                reentrantLock3 = reentrantLock3;
                                            } else {
                                                reentrantLock4.lock();
                                                try {
                                                    if (aVar.o.isEmpty()) {
                                                        cj.a("AudioFrameProviderImpl", ob1.INSTANCE);
                                                    } else {
                                                        if (!aVar.q) {
                                                            cj.a("AudioFrameProviderImpl", new pb1(aVar));
                                                            aVar.q = true;
                                                            aVar2.d();
                                                        }
                                                        List<AudioFrameBuffer> m2 = aVar.m();
                                                        reentrantLock4.unlock();
                                                        reentrantLock3.lock();
                                                        try {
                                                            for (AudioFrameBuffer audioFrameBuffer : m2) {
                                                                aVar.t.add(audioFrameBuffer);
                                                                aVar.u += (long) audioFrameBuffer.getBufferArray().limit();
                                                            }
                                                            Unit unit = Unit.INSTANCE;
                                                        } finally {
                                                        }
                                                    }
                                                } finally {
                                                }
                                            }
                                        } else if (i3 == 3) {
                                            aVar.l(3);
                                            String str = "mediaCodec";
                                            reentrantLock4.lock();
                                            try {
                                                if (!aVar.r.isStarted()) {
                                                    cj.e("AudioFrameProviderImpl", new e(aVar));
                                                    reentrantLock2 = str;
                                                } else {
                                                    cj.a("AudioFrameProviderImpl", new sb1(aVar));
                                                    Result.Companion companion4 = Result.Companion;
                                                    wkc wkc3 = aVar.f;
                                                    if (wkc3 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                                                        wkc3 = null;
                                                    }
                                                    wkc3.f11729a.seekTo(((ehm) aVar.x.getValue(aVar, a.C[0])).u2(), 0);
                                                    if (Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE)) != null) {
                                                        ContentType contentType = ContentType.AUDIO;
                                                        aVar2.c(new b.d(contentType));
                                                        reentrantLock2 = contentType;
                                                    } else {
                                                        MediaCodec mediaCodec2 = aVar.g;
                                                        if (mediaCodec2 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException(str);
                                                            mediaCodec2 = null;
                                                        }
                                                        mediaCodec2.flush();
                                                        if (Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE)) != null) {
                                                            ContentType contentType2 = ContentType.AUDIO;
                                                            aVar2.c(new b.d(contentType2));
                                                            reentrantLock2 = contentType2;
                                                        } else {
                                                            aVar.j();
                                                            MediaCodec mediaCodec3 = aVar.g;
                                                            if (mediaCodec3 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException(str);
                                                                mediaCodec3 = null;
                                                            }
                                                            mediaCodec3.start();
                                                            if (Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE)) != null) {
                                                                ContentType contentType3 = ContentType.AUDIO;
                                                                aVar2.c(new b.d(contentType3));
                                                                reentrantLock2 = contentType3;
                                                            } else {
                                                                aVar.p = false;
                                                                reentrantLock2 = str;
                                                            }
                                                        }
                                                    }
                                                }
                                                Unit unit2 = Unit.INSTANCE;
                                                reentrantLock4.unlock();
                                                Handler handler2 = aVar.w;
                                                if (handler2 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                                                } else {
                                                    handler = handler2;
                                                }
                                                a.n(aVar, handler, 1);
                                                reentrantLock3 = reentrantLock2;
                                            } finally {
                                            }
                                        }
                                    } else {
                                        aVar.l(1);
                                        if (!aVar.r.isStarted()) {
                                            cj.d("AudioFrameProviderImpl", null, new com.oplus.gallery.cobox.codec.frameprovider.impl.b(aVar), 2);
                                            reentrantLock3 = reentrantLock3;
                                        } else {
                                            reentrantLock3.lock();
                                            try {
                                                jhm jhm = hhm.f5082a;
                                                hb8.a k2 = aVar.k();
                                                long coerceIn = RangesKt.coerceIn(((aVar.y * ((long) 3)) * ((long) (aVar.k().b * (k2.f4999a * k2.c)))) / 1000000, 1L, Long.MAX_VALUE);
                                                if (aVar.u > coerceIn) {
                                                    cj.a("AudioFrameProviderImpl", new nb1(aVar, coerceIn));
                                                } else {
                                                    Unit unit3 = Unit.INSTANCE;
                                                    reentrantLock3.unlock();
                                                    reentrantLock4.lock();
                                                    try {
                                                        if (!aVar.r.isStarted()) {
                                                            cj.d("AudioFrameProviderImpl", null, new f(aVar), 2);
                                                        } else {
                                                            LinkedList linkedList = aVar.n;
                                                            boolean isEmpty = linkedList.isEmpty();
                                                            if (isEmpty) {
                                                                cj.a("AudioFrameProviderImpl", ub1.INSTANCE);
                                                            } else {
                                                                if (aVar.p) {
                                                                    wkc wkc4 = aVar.f;
                                                                    if (wkc4 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                                                                    } else {
                                                                        wkc2 = wkc4;
                                                                    }
                                                                    boolean a2 = wkc2.a();
                                                                    if (a2) {
                                                                        cj.e("AudioFrameProviderImpl", vb1.INSTANCE);
                                                                    }
                                                                }
                                                                g.a aVar3 = (g.a) linkedList.poll();
                                                                if (aVar3 == 0) {
                                                                    cj.a("AudioFrameProviderImpl", wb1.INSTANCE);
                                                                } else {
                                                                    Intrinsics.checkNotNull(aVar3);
                                                                    if (!aVar.i(aVar3.f13767a)) {
                                                                        linkedList.add(aVar3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } finally {
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                    return true;
                                }
                            });
                            this.h = trackFormat2;
                            this.f = wkc;
                            this.g = mediaCodec;
                            String name = mediaCodec.getCodecInfo().getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            this.j = new String[]{name};
                            this.r = AbsFrameProviderCtrl.State.Prepared;
                            cj.a("AudioFrameProviderImpl", new q(this));
                            Result.Companion companion4 = Result.Companion;
                            return Result.m99constructorimpl(Unit.INSTANCE);
                        }
                        cj.g("AudioFrameProviderImpl", null, new s(this));
                        wkc.b();
                        Result.Companion companion5 = Result.Companion;
                        return Result.m99constructorimpl(ResultKt.createFailure(new AudioFrameProviderException.AudioIllegalTrackIndexException("no audio track found in " + ib8.f5416a)));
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
        Lazy lazy = this.z;
        ehm m2 = ehm.m2(((jhm) lazy.getValue()).f5505a);
        cj.e("AudioFrameProviderImpl", new m(ehm, m2, this));
        KProperty<?> kProperty = C[0];
        this.x.setValue(this, kProperty, (ehm) RangesKt___RangesKt.coerceIn(m2, (jhm) lazy.getValue()));
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final qyc getMetadata() {
        return this.A;
    }

    public final ByteBuffer h(int i2) {
        ByteBuffer allocate = ByteBuffer.allocate(i2);
        int i3 = i2;
        while (true) {
            if (i3 <= 0) {
                break;
            }
            LinkedList linkedList = this.t;
            AudioFrameBuffer audioFrameBuffer = (AudioFrameBuffer) linkedList.peek();
            if (audioFrameBuffer == null) {
                break;
            }
            int remaining = audioFrameBuffer.getBufferArray().remaining();
            if (remaining <= 0) {
                linkedList.poll();
                break;
            }
            int min = Math.min(remaining, i3);
            byte[] bArr = new byte[min];
            audioFrameBuffer.getBufferArray().get(bArr);
            allocate.put(bArr);
            i3 -= min;
            if (audioFrameBuffer.getBufferArray().remaining() <= 0) {
                linkedList.poll();
            }
        }
        allocate.flip();
        if (i3 > 0) {
            byte[] bArr2 = new byte[i2 - i3];
            allocate.get(bArr2);
            ByteBuffer wrap = ByteBuffer.wrap(bArr2);
            Intrinsics.checkNotNull(wrap);
            return wrap;
        }
        Intrinsics.checkNotNull(allocate);
        return allocate;
    }

    public final boolean i(int i2) {
        Object obj;
        int i3;
        Boolean bool;
        Object obj2;
        Object obj3;
        wkc wkc = this.f;
        wkc wkc2 = null;
        MediaCodec mediaCodec = null;
        if (wkc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
            wkc = null;
        }
        boolean z2 = true;
        if (!wkc.a()) {
            wkc wkc3 = this.f;
            if (wkc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                wkc3 = null;
            }
            int coerceIn = RangesKt.coerceIn(Math.toIntExact(wkc3.f11729a.getSampleSize()), 0, (int) BmLocated.ALIGN_RIGHT_BOTTOM);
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
                cj.d("AudioFrameProviderImpl", null, new h(r11, coerceIn), 2);
                return false;
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            MediaCodec.LinearBlock linearBlock = (MediaCodec.LinearBlock) obj;
            if (linearBlock == null) {
                cj.d("AudioFrameProviderImpl", null, new i(coerceIn), 2);
                return false;
            }
            ByteBuffer map = linearBlock.map();
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            map.clear();
            wkc wkc4 = this.f;
            if (wkc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                wkc4 = null;
            }
            wkc4.getClass();
            Intrinsics.checkNotNullParameter(map, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
            int coerceAtLeast = RangesKt.coerceAtLeast(wkc4.f11729a.readSampleData(map, 0), 0);
            cj.a("AudioFrameProviderImpl", new f(i2, coerceAtLeast, coerceIn, this));
            wkc wkc5 = this.f;
            if (wkc5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                wkc5 = null;
            }
            MediaExtractor mediaExtractor = wkc5.f11729a;
            if (mediaExtractor.getSampleFlags() <= 0 || (mediaExtractor.getSampleFlags() & 1) == 0) {
                i3 = 0;
            } else {
                i3 = 1;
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
                i3 |= 8;
            }
            try {
                MediaCodec mediaCodec2 = this.g;
                if (mediaCodec2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                    mediaCodec2 = null;
                }
                MediaCodec.QueueRequest flags = mediaCodec2.getQueueRequest(i2).setFlags(i3);
                wkc wkc7 = this.f;
                if (wkc7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                    wkc7 = null;
                }
                flags.setPresentationTimeUs(wkc7.f11729a.getSampleTime()).setLinearBlock(linearBlock, 0, coerceAtLeast).queue();
                bool = Result.m99constructorimpl(Boolean.TRUE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                bool = Result.m99constructorimpl(ResultKt.createFailure(th2));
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
                cj.c("AudioFrameProviderImpl", r13, new g(linearBlock));
            }
            Boolean bool2 = Boolean.FALSE;
            if (Result.m105isFailureimpl(bool)) {
                bool = bool2;
            }
            return ((Boolean) bool).booleanValue();
        } else if (this.p) {
            return true;
        } else {
            try {
                Result.Companion companion4 = Result.Companion;
                String[] strArr2 = this.j;
                if (strArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("codecNames");
                    strArr2 = null;
                }
                obj2 = Result.m99constructorimpl(MediaCodec.LinearBlock.obtain(64, strArr2));
            } catch (Throwable th3) {
                Result.Companion companion5 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable r8 = Result.m102exceptionOrNullimpl(obj2);
            if (r8 != null) {
                cj.c("AudioFrameProviderImpl", r8, new lb1(i2, this));
                obj2 = null;
            }
            MediaCodec.LinearBlock linearBlock2 = (MediaCodec.LinearBlock) obj2;
            if (linearBlock2 == null) {
                cj.d("AudioFrameProviderImpl", null, new mb1(i2), 2);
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
                mediaCodec.getQueueRequest(i2).setFlags(4).setPresentationTimeUs(0).setLinearBlock(linearBlock2, 0, 64).queue();
                obj3 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion6 = Result.Companion;
                obj3 = Result.m99constructorimpl(ResultKt.createFailure(th4));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj3);
            if (r0 != null) {
                cj.c("AudioFrameProviderImpl", r0, new jb1(i2, this));
            }
            cj.a("AudioFrameProviderImpl", kb1.INSTANCE);
            this.p = true;
            return true;
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean isReady() {
        return this.r.isStarted();
    }

    public final void j() {
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            this.o.clear();
            this.n.clear();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            reentrantLock = this.s;
            reentrantLock.lock();
            try {
                this.t.clear();
                this.u = 0;
            } finally {
            }
        } finally {
        }
    }

    public final hb8.a k() {
        hb8.a aVar;
        hb8 hb8 = this.e.e;
        if (hb8 instanceof hb8.a) {
            aVar = (hb8.a) hb8;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return new hb8.a(Configs.AudioSampleRate.SAMPLE_RATE_44100.getSampleRage(), Configs.AudioChannelLayout.CHANNEL_LAYOUT_STEREO.getCount());
        }
        return aVar;
    }

    public final void l(int i2) {
        if (i2 != 0) {
            Handler handler = this.w;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                handler = null;
            }
            handler.removeMessages(i2);
            return;
        }
        throw new IllegalArgumentException("message what 0 isn't removed for pending Runnable");
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d5 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:3:0x0009, B:6:0x0010, B:7:0x0014, B:9:0x0023, B:10:0x0027, B:26:0x0051, B:28:0x0057, B:29:0x005b, B:31:0x0066, B:32:0x006f, B:35:0x0077, B:37:0x0086, B:39:0x009f, B:41:0x00a5, B:42:0x00aa, B:45:0x00b1, B:47:0x00b6, B:50:0x00d5, B:52:0x00da, B:54:0x00e1, B:57:0x00ee, B:59:0x00fc, B:62:0x0109, B:38:0x0089), top: B:68:0x0009 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00d8 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.gallery.cobox.afx.AudioFrameBuffer> m() {
        /*
        // Method dump skipped, instructions count: 282
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.codec.frameprovider.impl.a.m():java.util.List");
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void release() {
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            if (c.b[this.r.ordinal()] != 4) {
                HandlerThread handlerThread = this.v;
                if (handlerThread.isAlive()) {
                    Handler handler = this.w;
                    if (handler == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                        handler = null;
                    }
                    handler.removeCallbacksAndMessages(null);
                }
                handlerThread.quitSafely();
                MediaCodec mediaCodec = this.g;
                if (mediaCodec != null) {
                    Result.Companion companion = Result.Companion;
                    mediaCodec.release();
                    Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r1 != null) {
                        cj.c("AudioFrameProviderImpl", r1, t.INSTANCE);
                    }
                }
                wkc wkc = this.f;
                if (wkc != null) {
                    Result.Companion companion2 = Result.Companion;
                    wkc.b();
                    Throwable r12 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r12 != null) {
                        cj.c("AudioFrameProviderImpl", r12, u.INSTANCE);
                    }
                }
                ((oc1) this.B.getValue()).release();
                this.r = AbsFrameProviderCtrl.State.Released;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean stop() {
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            int i2 = c.b[this.r.ordinal()];
            if (i2 == 3) {
                cj.g("AudioFrameProviderImpl", null, new b0(this));
                return true;
            } else if (i2 != 4) {
                MediaCodec mediaCodec = this.g;
                if (mediaCodec != null) {
                    Result.Companion companion = Result.Companion;
                    mediaCodec.stop();
                    Object r0 = Result.m99constructorimpl(Boolean.TRUE);
                    Throwable r2 = Result.m102exceptionOrNullimpl(r0);
                    if (r2 != null) {
                        cj.c("AudioFrameProviderImpl", r2, c0.INSTANCE);
                        r0 = Boolean.FALSE;
                    }
                    boolean booleanValue = ((Boolean) r0).booleanValue();
                    this.q = false;
                    j();
                    l(1);
                    l(2);
                    l(3);
                    this.r = AbsFrameProviderCtrl.State.Prepared;
                    return booleanValue;
                }
                throw new IllegalStateException("AudioFrameProviderImpl has not been prepared.");
            } else {
                ContentType contentType = this.e.d;
                throw new IllegalStateException("frame provider(contentType: " + contentType + ") has been released.");
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
