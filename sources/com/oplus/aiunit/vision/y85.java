package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DecoderCapability.kt */
/* loaded from: classes8.dex */
public final class y85 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f12449a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: DecoderCapability.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            Lazy lazy = y85.f12449a;
            try {
                Result.Companion companion = Result.Companion;
                MediaCodec createDecoderByType = MediaCodec.createDecoderByType("video/dolby-vision");
                Intrinsics.checkNotNullExpressionValue(createDecoderByType, "createDecoderByType(...)");
                createDecoderByType.configure(MediaFormat.createVideoFormat("video/dolby-vision", 100, 100), (Surface) null, (MediaCrypto) null, 0);
                boolean containsKey = createDecoderByType.getOutputFormat().containsKey("feature-oplus-dolby-vision-color-mode");
                createDecoderByType.release();
                obj = Result.m99constructorimpl(Boolean.valueOf(containsKey));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Boolean) obj;
        }
    }
}
