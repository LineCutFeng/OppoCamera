package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qgd;
import com.oplus.gallery.cobox.afx.AudioFrameBuffer;
import com.oplus.gallery.cobox.afx.AudioNativeProcessor;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioResample.kt */
/* loaded from: classes8.dex */
public final class uc1 implements oc1 {

    /* renamed from: a  reason: collision with root package name */
    public mc1 f10745a;
    public AudioNativeProcessor b;
    public final a c = new a();

    /* compiled from: AudioResample.kt */
    /* loaded from: classes8.dex */
    public static final class a implements mg2 {

        /* renamed from: a  reason: collision with root package name */
        public Function1<? super Integer, ? extends ByteBuffer> f10746a = C0480a.INSTANCE;
        public Function1<? super ByteBuffer, Unit> b = b.INSTANCE;

        /* compiled from: AudioResample.kt */
        /* renamed from: com.oplus.aiunit.vision.uc1$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0480a extends Lambda implements Function1<Integer, ByteBuffer> {
            public static final C0480a INSTANCE = new C0480a();

            public C0480a() {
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

        /* compiled from: AudioResample.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<ByteBuffer, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            public final void invoke(ByteBuffer byteBuffer) {
                Intrinsics.checkNotNullParameter(byteBuffer, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ByteBuffer byteBuffer) {
                invoke(byteBuffer);
                return Unit.INSTANCE;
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
            this.f10746a = function1;
        }
    }

    @Override // com.oplus.aiunit.vision.oc1
    public final List<AudioFrameBuffer> a(List<AudioFrameBuffer> list) {
        Intrinsics.checkNotNullParameter(list, "multiBuffers");
        AudioNativeProcessor audioNativeProcessor = this.b;
        if (audioNativeProcessor != null) {
            return audioNativeProcessor.process(list);
        }
        return null;
    }

    public final int b(mc1 mc1, Function1<? super mg2, Unit> function1) {
        Intrinsics.checkNotNullParameter(mc1, "parameters");
        Intrinsics.checkNotNullParameter(function1, "bufferProvider");
        this.f10745a = mc1;
        function1.invoke(this.c);
        AudioNativeProcessor audioNativeProcessor = new AudioNativeProcessor(qgd.b.b);
        this.b = audioNativeProcessor;
        Intrinsics.checkNotNull(audioNativeProcessor);
        mc1 mc12 = this.f10745a;
        if (mc12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            mc12 = null;
        }
        return audioNativeProcessor.config(mc12, new vc1(this));
    }

    @Override // com.oplus.aiunit.vision.oc1
    public final void release() {
        AudioNativeProcessor audioNativeProcessor = this.b;
        if (audioNativeProcessor != null) {
            audioNativeProcessor.release();
        }
    }
}
