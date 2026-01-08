package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.foundation.codec.CompressQuality;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.io.ByteArrayOutputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EncodeUtils.kt */
/* loaded from: classes9.dex */
public final class k77 {

    /* compiled from: EncodeUtils.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6184a;

        static {
            int[] iArr = new int[CompressQuality.values().length];
            try {
                iArr[CompressQuality.LOSSLESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CompressQuality.HIGH_QUALITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CompressQuality.MIDDLE_QUALITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CompressQuality.LOW_QUALITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f6184a = iArr;
        }
    }

    public static final byte[] a(Bitmap bitmap, CompressQuality compressQuality, Function1<? super Integer, byte[]> function1, Function1<? super byte[], Unit> function12) {
        Bitmap.CompressFormat compressFormat;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(compressQuality, IMediaFormat.KEY_QUALITY);
        Intrinsics.checkNotNullParameter(function1, "getBuffer");
        Intrinsics.checkNotNullParameter(function12, "recycleBuffer");
        if (compressQuality == CompressQuality.LOSSLESS) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        int c = c(compressQuality);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(compressFormat, "cf");
        Intrinsics.checkNotNullParameter(function1, "getBuffer");
        Intrinsics.checkNotNullParameter(function12, "recycleBuffer");
        if (!qxi.k(c, 0, 100)) {
            return new byte[0];
        }
        bl7 bl7 = new bl7(function1, function12);
        if (bitmap.getConfig() == Bitmap.Config.ALPHA_8) {
            ihe.f5501a.getClass();
            ihe.b(bitmap, bl7);
        } else {
            bitmap.compress(compressFormat, c, bl7);
        }
        return bl7.toByteArray();
    }

    public static final byte[] b(Bitmap bitmap, CompressQuality compressQuality) {
        Bitmap.CompressFormat compressFormat;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(compressQuality, IMediaFormat.KEY_QUALITY);
        if (compressQuality == CompressQuality.LOSSLESS) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        int c = c(compressQuality);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(compressFormat, "cf");
        if (!qxi.k(c, 0, 100)) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
        bitmap.compress(compressFormat, c, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final int c(CompressQuality compressQuality) {
        int i = a.f6184a[compressQuality.ordinal()];
        if (i == 1 || i == 2) {
            return 100;
        }
        if (i == 3) {
            return 95;
        }
        if (i == 4) {
            return 90;
        }
        throw new NoWhenBranchMatchedException();
    }
}
