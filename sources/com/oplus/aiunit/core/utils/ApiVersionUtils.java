package com.oplus.aiunit.core.utils;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u0004H\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\fH\u0007J\b\u0010\u000e\u001a\u00020\fH\u0007J\b\u0010\u000f\u001a\u00020\fH\u0007J\b\u0010\u0010\u001a\u00020\fH\u0007J\b\u0010\u0011\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/core/utils/ApiVersionUtils;", "", "()V", "P", "", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", IndexProtocol.METHOD_GET_API_VERSION, "isP", "", "isQ", "isR", "isS", "isT", "isU", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ApiVersionUtils {
    public static final ApiVersionUtils INSTANCE = new ApiVersionUtils();
    private static final int P = 28;
    private static final int Q = 29;
    private static final int R = 30;
    private static final int S = 31;
    private static final int T = 33;
    private static final int U = 34;

    private ApiVersionUtils() {
    }

    @JvmStatic
    public static final int getApiVersion() {
        return Build.VERSION.SDK_INT;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 28)
    public static final boolean isP() {
        return true;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 29)
    public static final boolean isQ() {
        return true;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 30)
    public static final boolean isR() {
        return true;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 31)
    public static final boolean isS() {
        return true;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 33)
    public static final boolean isT() {
        return true;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 34)
    public static final boolean isU() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }
}
