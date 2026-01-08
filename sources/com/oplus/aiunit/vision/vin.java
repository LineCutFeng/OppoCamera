package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.videoframe.DecoderType;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderVendor;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoThumbnailDecoderUtils.kt */
/* loaded from: classes10.dex */
public final class vin {

    /* renamed from: a  reason: collision with root package name */
    public static final z85 f11284a;
    public static final z85 b;
    public static final z85 c;
    public static final z85 d;
    public static final z85 e;
    public static final z85 f = new z85(DecoderVendor.SYSTEM);

    /* compiled from: VideoThumbnailDecoderUtils.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11285a;

        static {
            int[] iArr = new int[DecoderVendor.values().length];
            try {
                iArr[DecoderVendor.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DecoderVendor.TBL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DecoderVendor.MEICAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11285a = iArr;
        }
    }

    static {
        DecoderVendor decoderVendor = DecoderVendor.TBL;
        DecoderType decoderType = DecoderType.SOFT;
        f11284a = new z85(decoderVendor, decoderType);
        DecoderVendor decoderVendor2 = DecoderVendor.MEICAM;
        b = new z85(decoderVendor2, DecoderType.HARD);
        c = new z85(decoderVendor2, DecoderType.HARD_WITH_DOLBY_GPU);
        d = new z85(decoderVendor2, DecoderType.HARD_WITH_DOLBY_GPU_P010);
        e = new z85(decoderVendor2, decoderType);
    }

    @JvmStatic
    public static final uin a(z85 z85, boolean z) {
        Intrinsics.checkNotNullParameter(z85, "config");
        int i = a.f11285a[z85.f12887a.ordinal()];
        if (i == 1) {
            return new bbh();
        }
        if (i == 2) {
            return new spl();
        }
        if (i == 3) {
            int i2 = qrc.e;
            if (z) {
                qrc.e = 1;
            }
            if (qrc.f == null) {
                qrc.f = new LinkedBlockingQueue<>(qrc.e);
            }
            return new qrc(z85.b);
        }
        throw new NoWhenBranchMatchedException();
    }
}
