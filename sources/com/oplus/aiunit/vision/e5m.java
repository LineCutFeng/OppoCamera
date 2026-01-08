package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderType;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderVendor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailDecoderHelper.kt */
/* loaded from: classes9.dex */
public final class e5m {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3553a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ThumbnailDecoderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Boolean.valueOf(lm5.c(context));
        }
    }

    /* compiled from: ThumbnailDecoderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateDecoderConfig, displayHDRSupported == " + ((Boolean) e5m.f3553a.getValue()).booleanValue() + ", use TBL";
        }
    }

    @JvmStatic
    public static final z85 a(qwb qwb, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(qwb, "mediaItem");
        if (jkn.e(qwb)) {
            return vin.e;
        }
        String J = qwb.J();
        if (TextUtils.isEmpty(J)) {
            z2 = false;
        } else {
            z2 = J.contains("0master_video_log_");
        }
        if (z2) {
            if (ps7.g()) {
                return vin.e;
            }
            return vin.f11284a;
        } else if (!jkn.d(qwb)) {
            return vin.f11284a;
        } else {
            if (z) {
                return vin.b;
            }
            return vin.e;
        }
    }

    @JvmStatic
    public static final z85 b(z85 z85, wn9 wn9) {
        Intrinsics.checkNotNullParameter(z85, "decoderConfig");
        Intrinsics.checkNotNullParameter(wn9, "hardwareDecoderConfig");
        if (!((Boolean) f3553a.getValue()).booleanValue()) {
            kg8.c("ThumbnailDecoderHelper", 3, b.INSTANCE);
            return vin.f11284a;
        } else if (z85.f12887a != DecoderVendor.MEICAM || z85.b != DecoderType.HARD) {
            return z85;
        } else {
            boolean z = wn9.b;
            if (z && wn9.c) {
                return vin.d;
            }
            if (z) {
                return vin.c;
            }
            return z85;
        }
    }
}
