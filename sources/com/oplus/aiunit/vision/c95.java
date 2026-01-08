package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.google.gson.Gson;
import com.oplus.aisubsystem.sdk.common.utils.GsonUtilsKt;
import com.oplus.gallery.foundation.ui.R$style;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.io.FileDescriptor;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.StringTokenizer;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DecoderWrapper.kt */
@Deprecated(message = "TODO yaoweihe 后续重构去掉DecoderWrapper")
/* loaded from: classes10.dex */
public final class c95 {
    public static int a(byte[] bArr) {
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    public static byte[] b(EllipticCurve ellipticCurve, ECPoint eCPoint, boolean z) {
        boolean z2;
        byte[] bArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (eCPoint == ECPoint.POINT_INFINITY) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return new byte[1];
        }
        int fieldSize = (ellipticCurve.getField().getFieldSize() + 7) / 8;
        BigInteger affineX = eCPoint.getAffineX();
        BigInteger affineY = eCPoint.getAffineY();
        if (z) {
            bArr = new byte[fieldSize + 1];
            if (affineY.testBit(0)) {
                bArr[0] = 3;
            } else {
                bArr[0] = 2;
            }
            byte[] byteArray = affineX.toByteArray();
            if (byteArray.length > fieldSize) {
                i4 = byteArray.length - fieldSize;
            } else {
                i4 = 0;
            }
            if (byteArray.length < fieldSize) {
                i5 = fieldSize - byteArray.length;
            }
            System.arraycopy(byteArray, i4, bArr, i5 + 1, Math.min(byteArray.length, fieldSize));
        } else {
            bArr = new byte[(fieldSize * 2) + 1];
            bArr[0] = 4;
            byte[] byteArray2 = affineX.toByteArray();
            byte[] byteArray3 = affineY.toByteArray();
            if (byteArray2.length > fieldSize) {
                i = byteArray2.length - fieldSize;
            } else {
                i = 0;
            }
            if (byteArray2.length < fieldSize) {
                i2 = fieldSize - byteArray2.length;
            } else {
                i2 = 0;
            }
            System.arraycopy(byteArray2, i, bArr, i2 + 1, Math.min(byteArray2.length, fieldSize));
            if (byteArray3.length > fieldSize) {
                i3 = byteArray3.length - fieldSize;
            } else {
                i3 = 0;
            }
            if (byteArray3.length < fieldSize) {
                i5 = fieldSize - byteArray3.length;
            }
            System.arraycopy(byteArray3, i3, bArr, i5 + 1 + fieldSize, Math.min(byteArray3.length, fieldSize));
        }
        return bArr;
    }

    public static final Object c(String str, Type type) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(new Gson().fromJson(str, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            Log.e(GsonUtilsKt.GSON_TAG, Intrinsics.stringPlus("fromJson exception: ", r4), r4);
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    public static BigInteger d(int i, int i2, byte[] bArr) {
        if (!(i == 0 && i2 == bArr.length)) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }

    @JvmStatic
    public static final g52 e(FileDescriptor fileDescriptor) {
        boolean z;
        Intrinsics.checkNotNullParameter(fileDescriptor, "fileDescriptor");
        g52 g52 = new g52(fileDescriptor);
        if (g52.f4422a != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return g52;
        }
        return null;
    }

    @JvmStatic
    @JvmOverloads
    public static final g52 f(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "filePath");
        g52 g52 = new g52(str);
        if (g52.f4422a != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return g52;
        }
        return null;
    }

    public static ArrayList g(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return arrayList;
    }

    public static final boolean h(vam vam) {
        ExtraMap extraMap;
        if (vam == null || (extraMap = vam.f) == null) {
            return true;
        }
        return extraMap.getBoolean("isSelectionEnable", true);
    }

    public static final Context i(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        int i = configuration.mcc;
        configuration.mcc = (Long.hashCode(Thread.currentThread().getId()) & Integer.MAX_VALUE) % 1000;
        Context createConfigurationContext = context.createConfigurationContext(configuration);
        createConfigurationContext.setTheme(R$style.CommonDefaultTheme);
        COUIThemeOverlay.getInstance().applyThemeOverlays(createConfigurationContext);
        createConfigurationContext.getResources().getConfiguration().mcc = i;
        Intrinsics.checkNotNull(createConfigurationContext);
        return createConfigurationContext;
    }

    public static final String j(Object obj) {
        Object obj2;
        String str = null;
        if (obj == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj2 = Result.m99constructorimpl(new Gson().toJson(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
        if (r1 != null) {
            Log.e(GsonUtilsKt.GSON_TAG, Intrinsics.stringPlus("toJson exception: ", r1), r1);
        }
        if (!Result.m105isFailureimpl(obj2)) {
            str = obj2;
        }
        return str;
    }
}
