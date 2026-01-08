package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.os.HandlerThread;
import android.view.Surface;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaCodecEncoder.kt */
/* loaded from: classes8.dex */
public final class oic {

    /* renamed from: a  reason: collision with root package name */
    public final gin f8069a;
    public Surface b;
    public MediaCodec c;
    public pic d;
    public Pair<MediaCodec, MediaCodec.CodecException> e;
    public final HandlerThread f = de3.a("MediaCodecEncoderCtrl");

    /* compiled from: MediaCodecEncoder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hbd.a("[releaseResources] encoder release fail: ", this.$e);
        }
    }

    /* compiled from: MediaCodecEncoder.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hbd.a("[releaseResources] surface release fail: ", this.$e);
        }
    }

    public oic(gin gin) {
        Intrinsics.checkNotNullParameter(gin, "videoSpec");
        this.f8069a = gin;
    }

    public static void b(MediaCodec mediaCodec, Surface surface) {
        Object obj;
        Unit unit;
        Object obj2;
        Unit unit2;
        try {
            Result.Companion companion = Result.Companion;
            if (mediaCodec != null) {
                mediaCodec.release();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            obj = Result.m99constructorimpl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            cj.d("MediaCodecEncoderCtrl", null, new a(r4), 2);
        }
        if (surface != null) {
            try {
                surface.release();
                unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
        } else {
            unit = null;
        }
        obj2 = Result.m99constructorimpl(unit);
        Throwable r42 = Result.m102exceptionOrNullimpl(obj2);
        if (r42 != null) {
            cj.d("MediaCodecEncoderCtrl", null, new b(r42), 2);
        }
    }

    public final void a() {
        b(this.c, this.b);
        this.c = null;
        this.b = null;
        this.f.quitSafely();
    }
}
