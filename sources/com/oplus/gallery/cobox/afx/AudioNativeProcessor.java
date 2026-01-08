package com.oplus.gallery.cobox.afx;

import com.oplus.aiunit.vision.mc1;
import com.oplus.aiunit.vision.mg2;
import com.oplus.aiunit.vision.qgd;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioNativeProcessor.kt */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006*\u0001$\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b&\u0010'J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H J'\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH J\u0011\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0004H J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J'\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f0\u0016¢\u0006\u0002\b\u0018J\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0006\u0010\u001c\u001a\u00020\u000fR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0019\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010%¨\u0006)"}, d2 = {"Lcom/oplus/gallery/cobox/afx/AudioNativeProcessor;", "", "", "type", "", "native_init", "handel", "sampleRate", "bitDepth", "channelLayout", "nConfig", "", "Lcom/oplus/gallery/cobox/afx/AudioFrameBuffer;", "inputBuffers", "nProcess", "", "nRelease", "size", "Ljava/nio/ByteBuffer;", "nativeCallBufferAllocator", "Lcom/oplus/aiunit/vision/mc1;", "parameters", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/mg2;", "Lkotlin/ExtensionFunctionType;", "bufferProvider", "config", "process", "release", "Lcom/oplus/aiunit/vision/qgd;", "nativeProcessorType", "Lcom/oplus/aiunit/vision/qgd;", "getNativeProcessorType", "()Lcom/oplus/aiunit/vision/qgd;", "nativeHandel", "J", "com/oplus/gallery/cobox/afx/AudioNativeProcessor$a", "Lcom/oplus/gallery/cobox/afx/AudioNativeProcessor$a;", "<init>", "(Lcom/oplus/aiunit/vision/qgd;)V", "Companion", "libcobox_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AudioNativeProcessor {
    public static final Companion Companion = new Companion();
    private final a bufferProvider = new a();
    private long nativeHandel;
    private final qgd nativeProcessorType;

    /* compiled from: AudioNativeProcessor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H ¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/cobox/afx/AudioNativeProcessor$Companion;", "", "()V", "setEnableLog", "", "enable", "", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Companion {
        public final native void setEnableLog(boolean z);
    }

    /* compiled from: AudioNativeProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class a implements mg2 {

        /* renamed from: a  reason: collision with root package name */
        public Function1<? super Integer, ? extends ByteBuffer> f13756a = C0706a.INSTANCE;
        public Function1<? super ByteBuffer, Unit> b;

        /* compiled from: AudioNativeProcessor.kt */
        /* renamed from: com.oplus.gallery.cobox.afx.AudioNativeProcessor$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0706a extends Lambda implements Function1<Integer, ByteBuffer> {
            public static final C0706a INSTANCE = new C0706a();

            public C0706a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ByteBuffer invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final ByteBuffer invoke(int i) {
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i);
                Intrinsics.checkNotNullExpressionValue(allocateDirect, "allocateDirect(...)");
                return allocateDirect;
            }
        }

        @Override // com.oplus.aiunit.vision.mg2
        public final void a(Function1<? super ByteBuffer, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.b = function1;
        }

        @Override // com.oplus.aiunit.vision.mg2
        public final void b(Function1<? super Integer, ? extends ByteBuffer> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.f13756a = function1;
        }
    }

    static {
        System.loadLibrary("cobox");
    }

    public AudioNativeProcessor(qgd qgd) {
        Intrinsics.checkNotNullParameter(qgd, "nativeProcessorType");
        this.nativeProcessorType = qgd;
        this.nativeHandel = native_init(qgd.f8983a);
    }

    private final native int nConfig(long j, int i, int i2, int i3);

    private final native List<AudioFrameBuffer> nProcess(long j, List<AudioFrameBuffer> list);

    private final native void nRelease(long j);

    private final ByteBuffer nativeCallBufferAllocator(int i) {
        return (ByteBuffer) this.bufferProvider.f13756a.invoke(Integer.valueOf(i));
    }

    private final native long native_init(int i);

    public final int config(mc1 mc1, Function1<? super mg2, Unit> function1) {
        Intrinsics.checkNotNullParameter(mc1, "parameters");
        Intrinsics.checkNotNullParameter(function1, "bufferProvider");
        function1.invoke(this.bufferProvider);
        return nConfig(this.nativeHandel, mc1.f7112a, mc1.b, mc1.c);
    }

    public final qgd getNativeProcessorType() {
        return this.nativeProcessorType;
    }

    public final List<AudioFrameBuffer> process(List<AudioFrameBuffer> list) {
        Intrinsics.checkNotNullParameter(list, "inputBuffers");
        return nProcess(this.nativeHandel, list);
    }

    public final void release() {
        nRelease(this.nativeHandel);
        this.nativeHandel = 0;
    }
}
