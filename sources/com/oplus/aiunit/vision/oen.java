package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class oen implements pic {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ jen f8016a;

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ MediaCodec.CodecException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaCodec.CodecException codecException) {
            super(0);
            this.$e = codecException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            this.$e.printStackTrace();
            Unit unit = Unit.INSTANCE;
            return "[createVideoEncoder][onError] video encoder except:" + unit;
        }
    }

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ MediaCodec.BufferInfo $info;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MediaCodec.BufferInfo bufferInfo) {
            super(0);
            this.$info = bufferInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return aw.a("[createVideoEncoder][onOutputBufferAvailable], video encoder info:", this.$info.presentationTimeUs);
        }
    }

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ MediaFormat $format;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MediaFormat mediaFormat) {
            super(0);
            this.$format = mediaFormat;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            MediaFormat mediaFormat = this.$format;
            return "[createVideoEncoder][onOutputFormatChanged] video encoder format:" + mediaFormat;
        }
    }

    public oen(jen jen) {
        this.f8016a = jen;
    }

    @Override // com.oplus.aiunit.vision.pic
    public final void a(MediaCodec mediaCodec) {
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
    }

    @Override // com.oplus.aiunit.vision.pic
    public final void b(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
        Intrinsics.checkNotNullParameter(codecException, "e");
        cj.d("VideoExporterImpl", null, new a(codecException), 2);
        this.f8016a.c(ExportErrorCode.EXPORT_RUNTIME_VIDEO_ENCODER_ERROR);
    }

    @Override // com.oplus.aiunit.vision.pic
    public final void c(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
        Intrinsics.checkNotNullParameter(bufferInfo, "info");
        cj.a("VideoExporterImpl", new b(bufferInfo));
        int i2 = bufferInfo.flags & 4;
        jen jen = this.f8016a;
        if (i2 != 0) {
            jen.d(2, null);
        } else {
            jen.d(1, new sgn(mediaCodec, i, bufferInfo));
        }
    }

    @Override // com.oplus.aiunit.vision.pic
    public final void d(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
        Intrinsics.checkNotNullParameter(mediaFormat, "format");
        cj.a("VideoExporterImpl", new c(mediaFormat));
        this.f8016a.d(0, null);
    }
}
