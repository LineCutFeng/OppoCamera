package com.heytap.nearx.cloudconfig.basekit.sp;

import android.content.Context;
import android.content.SharedPreferences;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.k73;
import com.oplus.aiunit.vision.sd5;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.Soundex;

/* compiled from: SPUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\rJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006J\u0016\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006J\u0016\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\rJ\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0010J\u0016\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0012J\u0016\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/heytap/nearx/cloudconfig/basekit/sp/SPUtils;", "", "()V", "context", "Landroid/content/Context;", "sharePreferenceKey", "", "spConfig", "Landroid/content/SharedPreferences;", "clearSpByKey", "", "key", "getSpBoolean", "", IndexProtocol.CONFIG_DFT_VAL, "getSpInt", "", "getSpLong", "", "getSpString", "init", "spSuffix", "updateSpBoolean", "value", "updateSpInt", "updateSpLong", "updateSpString", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class SPUtils {
    private static Context context = null;
    private static SharedPreferences spConfig;
    public static final SPUtils INSTANCE = new SPUtils();
    private static final String sharePreferenceKey = "common";

    private SPUtils() {
    }

    public static /* synthetic */ boolean getSpBoolean$default(SPUtils sPUtils, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return sPUtils.getSpBoolean(str, z);
    }

    public static /* synthetic */ int getSpInt$default(SPUtils sPUtils, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return sPUtils.getSpInt(str, i);
    }

    public static /* synthetic */ long getSpLong$default(SPUtils sPUtils, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return sPUtils.getSpLong(str, j);
    }

    public static /* synthetic */ String getSpString$default(SPUtils sPUtils, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return sPUtils.getSpString(str, str2);
    }

    public final void clearSpByKey(String str) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        sharedPreferences.edit().remove(str).apply();
        LogUtils.d$default(LogUtils.INSTANCE, "clearSpByKey", if3.a("update sp data. {", str, "} "), null, new Object[0], 4, null);
    }

    public final boolean getSpBoolean(String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        return sharedPreferences.getBoolean(str, z);
    }

    public final int getSpInt(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        return sharedPreferences.getInt(str, i);
    }

    public final long getSpLong(String str, long j) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        return sharedPreferences.getLong(str, j);
    }

    public final String getSpString(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Intrinsics.checkParameterIsNotNull(str2, IndexProtocol.CONFIG_DFT_VAL);
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        return sharedPreferences.getString(str, str2);
    }

    public final void init(Context context2, String str) {
        Intrinsics.checkParameterIsNotNull(context2, "context");
        Intrinsics.checkParameterIsNotNull(str, "spSuffix");
        context = context2;
        SharedPreferences sharedPreferences = context2.getSharedPreferences(sd5.a(new StringBuilder(), sharePreferenceKey, Soundex.SILENT_MARKER, str), 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…x\", Context.MODE_PRIVATE)");
        spConfig = sharedPreferences;
    }

    public final void updateSpBoolean(String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        sharedPreferences.edit().putBoolean(str, z).apply();
        LogUtils logUtils = LogUtils.INSTANCE;
        LogUtils.d$default(logUtils, "updateSpBoolean", "update sp data. {" + str + " -> " + z + "} ", null, new Object[0], 4, null);
    }

    public final void updateSpInt(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        sharedPreferences.edit().putInt(str, i).apply();
        LogUtils logUtils = LogUtils.INSTANCE;
        LogUtils.d$default(logUtils, "updateSpInt", "update sp data. {" + str + " -> " + i + "} ", null, new Object[0], 4, null);
    }

    public final void updateSpLong(String str, long j) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        sharedPreferences.edit().putLong(str, j).apply();
        LogUtils logUtils = LogUtils.INSTANCE;
        LogUtils.d$default(logUtils, "updateSpLong", "update sp data. {" + str + " -> " + j + "} ", null, new Object[0], 4, null);
    }

    public final void updateSpString(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        SharedPreferences sharedPreferences = spConfig;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spConfig");
        }
        sharedPreferences.edit().putString(str, str2).apply();
        LogUtils.d$default(LogUtils.INSTANCE, "updateSpStr", k73.b("update sp data. {", str, " -> ", str2, "} "), null, new Object[0], 4, null);
    }
}
