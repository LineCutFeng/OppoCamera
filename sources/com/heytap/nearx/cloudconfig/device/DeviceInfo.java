package com.heytap.nearx.cloudconfig.device;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import com.oplus.aiunit.vision.lda;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: DeviceInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0006J\u0006\u0010\u0012\u001a\u00020\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\u00068FX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8FX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/heytap/nearx/cloudconfig/device/DeviceInfo;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "OBRAND_ROM_VERSION", "", "romVersion", "getRomVersion", "()Ljava/lang/String;", "romVersion$delegate", "Lkotlin/Lazy;", "versionCode", "", "getVersionCode", "()I", "versionCode$delegate", "dateWithFormat", "getPackageName", "isConnectNet", "", "isHexDigit", "character", "", "replaceNonHexChar", "string", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class DeviceInfo {
    private static final int NETWORK_CLASS_UNKNOWN = 0;
    private static final int NETWORK_TYPE_UNKNOWN = 0;
    private final Context context;
    public static final Companion Companion = new Companion(null);
    private static final byte[] OS_NAME = {67, 111, 108, 111, 114, 79, 83};
    private static final String EXTRAS_KEY_UNKNOWN = "unknown";
    private static final String EXTRAS_KEY_ZERO = "0";
    private static final int EXTRAS_KEY_CLIENT_ID_LEN = 15;
    private static final String MCS_HIDDEN_SD_CARD_FOLDER = MCS_HIDDEN_SD_CARD_FOLDER;
    private static final String MCS_HIDDEN_SD_CARD_FOLDER = MCS_HIDDEN_SD_CARD_FOLDER;
    private static final String MCS_FILE_SUFFIX_NAME = MCS_FILE_SUFFIX_NAME;
    private static final String MCS_FILE_SUFFIX_NAME = MCS_FILE_SUFFIX_NAME;
    private static final String MCS_CONTROL_PULL_MSG_INFO_FILE_NAME = lda.b("mcs_msg", MCS_FILE_SUFFIX_NAME);
    private static final String EXTRAS_KEY_CLIENT_ID = EXTRAS_KEY_CLIENT_ID;
    private static final String EXTRAS_KEY_CLIENT_ID = EXTRAS_KEY_CLIENT_ID;
    private static final String TAG = "DeviceInfo";
    private static final String CARRIER_CHINA_MOBILE = CARRIER_CHINA_MOBILE;
    private static final String CARRIER_CHINA_MOBILE = CARRIER_CHINA_MOBILE;
    private static final String CARRIER_CHINA_UNION = CARRIER_CHINA_UNION;
    private static final String CARRIER_CHINA_UNION = CARRIER_CHINA_UNION;
    private static final String CARRIER_CHINA_TELCOM = CARRIER_CHINA_TELCOM;
    private static final String CARRIER_CHINA_TELCOM = CARRIER_CHINA_TELCOM;
    private static final String CARRIER_OTHER = CARRIER_OTHER;
    private static final String CARRIER_OTHER = CARRIER_OTHER;
    private static final String CARRIER_BGP = CARRIER_BGP;
    private static final String CARRIER_BGP = CARRIER_BGP;
    private static final String CARRIER_WIFI = "wifi";
    private static final String CARRIER_NONE = "none";
    private static final String UNKNOWN = "unknown";
    private static final String WIFI = "wifi";
    private static final String MOBILE = MOBILE;
    private static final String MOBILE = MOBILE;
    private static String sCarrierStatus = "none";
    private static String sLastCarrierStatus = "none";
    private static final int NETWORK_TYPE_UNAVAILABLE = -1;
    private static final int NETWORK_TYPE_WIFI = Const.STEP_CHECK_UPDATE_FAILED;
    private static final int NETWORK_CLASS_WIFI = Const.STEP_CHECK_UPDATE_FAILED;
    private static final int NETWORK_CLASS_UNAVAILABLE = -1;
    private static final int NETWORK_CLASS_2_G = 1;
    private static final int NETWORK_CLASS_3_G = 2;
    private static final int NETWORK_CLASS_4_G = 3;
    private static final int NETWORK_CLASS_5_G = 4;
    private static final int NETWORK_TYPE_GPRS = 1;
    private static final int NETWORK_TYPE_EDGE = 2;
    private static final int NETWORK_TYPE_UMTS = 3;
    private static final int NETWORK_TYPE_CDMA = 4;
    private static final int NETWORK_TYPE_EVDO_0 = 5;
    private static final int NETWORK_TYPE_EVDO_A = 6;
    private static final int NETWORK_TYPE_1xRTT = 7;
    private static final int NETWORK_TYPE_HSDPA = 8;
    private static final int NETWORK_TYPE_HSUPA = 9;
    private static final int NETWORK_TYPE_HSPA = 10;
    private static final int NETWORK_TYPE_IDEN = 11;
    private static final int NETWORK_TYPE_EVDO_B = 12;
    private static final int NETWORK_TYPE_LTE = 13;
    private static final int NETWORK_TYPE_EHRPD = 14;
    private static final int NETWORK_TYPE_HSPAP = 15;
    private static final int NETWORK_TYPE_NR = 20;
    private final Lazy versionCode$delegate = LazyKt.lazy(new Function0<Integer>(this) { // from class: com.heytap.nearx.cloudconfig.device.DeviceInfo$versionCode$2
        final /* synthetic */ DeviceInfo this$0;

        {
            this.this$0 = r1;
        }

        /* Return type fixed from 'int' to match base method */
        /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            try {
                return this.this$0.context.getPackageManager().getPackageInfo(this.this$0.context.getPackageName(), 0).versionCode;
            } catch (Throwable th) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String str = DeviceInfo.TAG;
                Intrinsics.checkExpressionValueIsNotNull(str, "TAG");
                String message = th.getMessage();
                if (message == null) {
                    message = "getVersionCodeError";
                }
                logUtils.w(str, message, th, new Object[0]);
                return null;
            }
        }
    });
    private final String OBRAND_ROM_VERSION = HeaderInfoHelper.RO_BUILD_ID;
    private final Lazy romVersion$delegate = LazyKt.lazy(new Function0<String>(this) { // from class: com.heytap.nearx.cloudconfig.device.DeviceInfo$romVersion$2
        final /* synthetic */ DeviceInfo this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return SystemPropertyReflect.INSTANCE.get(this.this$0.OBRAND_ROM_VERSION, "");
        }
    });

    /* compiled from: DeviceInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010@\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u0012H\u0002J\u0010\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020DH\u0007R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006R\u000e\u0010\n\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0006R\u000e\u0010\u0010\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0006R\u000e\u0010\u001a\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0012XD¢\u0006\u0002\n\u0000R\u0011\u00104\u001a\u000205¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0016\u00108\u001a\n 9*\u0004\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010:\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0006R\u0014\u0010<\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0006R\u000e\u0010>\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/heytap/nearx/cloudconfig/device/DeviceInfo$Companion;", "", "()V", "CARRIER_BGP", "", "getCARRIER_BGP", "()Ljava/lang/String;", "CARRIER_CHINA_MOBILE", "CARRIER_CHINA_TELCOM", "getCARRIER_CHINA_TELCOM", "CARRIER_CHINA_UNION", "CARRIER_NONE", "CARRIER_OTHER", "getCARRIER_OTHER", "CARRIER_WIFI", "getCARRIER_WIFI", "EXTRAS_KEY_CLIENT_ID", "EXTRAS_KEY_CLIENT_ID_LEN", "", "EXTRAS_KEY_UNKNOWN", "EXTRAS_KEY_ZERO", "MCS_CONTROL_PULL_MSG_INFO_FILE_NAME", "MCS_FILE_SUFFIX_NAME", "MCS_HIDDEN_SD_CARD_FOLDER", "MOBILE", "getMOBILE", "NETWORK_CLASS_2_G", "NETWORK_CLASS_3_G", "NETWORK_CLASS_4_G", "NETWORK_CLASS_5_G", "NETWORK_CLASS_UNAVAILABLE", "NETWORK_CLASS_UNKNOWN", "NETWORK_CLASS_WIFI", "NETWORK_TYPE_1xRTT", "NETWORK_TYPE_CDMA", "NETWORK_TYPE_EDGE", "NETWORK_TYPE_EHRPD", "NETWORK_TYPE_EVDO_0", "NETWORK_TYPE_EVDO_A", "NETWORK_TYPE_EVDO_B", "NETWORK_TYPE_GPRS", "NETWORK_TYPE_HSDPA", "NETWORK_TYPE_HSPA", "NETWORK_TYPE_HSPAP", "NETWORK_TYPE_HSUPA", "NETWORK_TYPE_IDEN", "NETWORK_TYPE_LTE", "NETWORK_TYPE_NR", "NETWORK_TYPE_UMTS", "NETWORK_TYPE_UNAVAILABLE", "NETWORK_TYPE_UNKNOWN", "NETWORK_TYPE_WIFI", "OS_NAME", "", "getOS_NAME", "()[B", "TAG", "kotlin.jvm.PlatformType", "UNKNOWN", "getUNKNOWN", EventRuleEntity.ACCEPT_NET_WIFI, "getWIFI", "sCarrierStatus", "sLastCarrierStatus", "getNetworkClassByType", "networkType", "getNetworkType", "context", "Landroid/content/Context;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        private final int getNetworkClassByType(int i) {
            if (i == DeviceInfo.NETWORK_TYPE_UNAVAILABLE) {
                return DeviceInfo.NETWORK_CLASS_UNAVAILABLE;
            }
            if (i == DeviceInfo.NETWORK_TYPE_WIFI) {
                return DeviceInfo.NETWORK_CLASS_WIFI;
            }
            if (i == DeviceInfo.NETWORK_TYPE_GPRS || i == DeviceInfo.NETWORK_TYPE_EDGE || i == DeviceInfo.NETWORK_TYPE_CDMA || i == DeviceInfo.NETWORK_TYPE_1xRTT || i == DeviceInfo.NETWORK_TYPE_IDEN) {
                return DeviceInfo.NETWORK_CLASS_2_G;
            }
            if (i == DeviceInfo.NETWORK_TYPE_UMTS || i == DeviceInfo.NETWORK_TYPE_EVDO_0 || i == DeviceInfo.NETWORK_TYPE_EVDO_A || i == DeviceInfo.NETWORK_TYPE_HSDPA || i == DeviceInfo.NETWORK_TYPE_HSUPA || i == DeviceInfo.NETWORK_TYPE_HSPA || i == DeviceInfo.NETWORK_TYPE_EVDO_B || i == DeviceInfo.NETWORK_TYPE_EHRPD || i == DeviceInfo.NETWORK_TYPE_HSPAP) {
                return DeviceInfo.NETWORK_CLASS_3_G;
            }
            if (i == DeviceInfo.NETWORK_TYPE_LTE) {
                return DeviceInfo.NETWORK_CLASS_4_G;
            }
            return i == DeviceInfo.NETWORK_TYPE_NR ? DeviceInfo.NETWORK_CLASS_5_G : DeviceInfo.NETWORK_CLASS_UNKNOWN;
        }

        public final String getCARRIER_BGP() {
            return DeviceInfo.CARRIER_BGP;
        }

        public final String getCARRIER_CHINA_TELCOM() {
            return DeviceInfo.CARRIER_CHINA_TELCOM;
        }

        public final String getCARRIER_OTHER() {
            return DeviceInfo.CARRIER_OTHER;
        }

        public final String getCARRIER_WIFI() {
            return DeviceInfo.CARRIER_WIFI;
        }

        public final String getMOBILE() {
            return DeviceInfo.MOBILE;
        }

        @SuppressLint({"MissingPermission"})
        public final String getNetworkType(Context context) {
            Object systemService;
            Intrinsics.checkParameterIsNotNull(context, "context");
            int i = DeviceInfo.NETWORK_TYPE_UNKNOWN;
            try {
                systemService = context.getSystemService("connectivity");
            } catch (Throwable th) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String str = DeviceInfo.TAG;
                Intrinsics.checkExpressionValueIsNotNull(str, "TAG");
                String message = th.getMessage();
                if (message == null) {
                    message = "getNetworkTypeError";
                }
                logUtils.w(str, message, th, new Object[0]);
            }
            if (systemService != null) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
                    i = DeviceInfo.NETWORK_TYPE_UNAVAILABLE;
                } else {
                    int type = activeNetworkInfo.getType();
                    if (type == 1) {
                        i = DeviceInfo.NETWORK_TYPE_WIFI;
                    } else if (type == 0) {
                        i = activeNetworkInfo.getSubtype();
                    }
                }
                int networkClassByType = getNetworkClassByType(i);
                if (networkClassByType == DeviceInfo.NETWORK_CLASS_WIFI) {
                    return EventRuleEntity.ACCEPT_NET_WIFI;
                }
                if (networkClassByType == DeviceInfo.NETWORK_CLASS_2_G) {
                    return "2G";
                }
                if (networkClassByType == DeviceInfo.NETWORK_CLASS_3_G) {
                    return "3G";
                }
                if (networkClassByType == DeviceInfo.NETWORK_CLASS_4_G) {
                    return EventRuleEntity.ACCEPT_NET_4G;
                }
                if (networkClassByType == DeviceInfo.NETWORK_CLASS_5_G) {
                    return EventRuleEntity.ACCEPT_NET_5G;
                }
                return "UNKNOWN";
            }
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }

        public final byte[] getOS_NAME() {
            return DeviceInfo.OS_NAME;
        }

        public final String getUNKNOWN() {
            return DeviceInfo.UNKNOWN;
        }

        public final String getWIFI() {
            return DeviceInfo.WIFI;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DeviceInfo(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.context = context;
    }

    public final String dateWithFormat() {
        String format = new SimpleDateFormat("yy-MM-dd HH:mm:ss-SSS").format(new Date());
        Intrinsics.checkExpressionValueIsNotNull(format, "format.format(date)");
        return format;
    }

    public final String getPackageName() {
        try {
            String str = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).packageName;
            Intrinsics.checkExpressionValueIsNotNull(str, "info.packageName");
            return str;
        } catch (Throwable th) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String str2 = TAG;
            Intrinsics.checkExpressionValueIsNotNull(str2, "TAG");
            String message = th.getMessage();
            if (message == null) {
                message = "getPackageNameError";
            }
            logUtils.w(str2, message, th, new Object[0]);
            return "0";
        }
    }

    public final String getRomVersion() {
        return (String) this.romVersion$delegate.getValue();
    }

    public final int getVersionCode() {
        return ((Number) this.versionCode$delegate.getValue()).intValue();
    }

    @SuppressLint({"MissingPermission"})
    public final boolean isConnectNet() {
        try {
            Object systemService = this.context.getSystemService("connectivity");
            if (systemService != null) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    return false;
                }
                if (activeNetworkInfo.isAvailable() || activeNetworkInfo.isConnected()) {
                    return true;
                }
                return false;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        } catch (Exception e) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String str = TAG;
            Intrinsics.checkExpressionValueIsNotNull(str, "TAG");
            String message = e.getMessage();
            if (message == null) {
                message = "isConnectNetError";
            }
            logUtils.w(str, message, e, new Object[0]);
            return false;
        }
    }

    public final boolean isHexDigit(byte b) {
        if ((b < ((byte) 48) || b > ((byte) 57)) && ((b < ((byte) 97) || b > ((byte) 122)) && (b < ((byte) 65) || b > ((byte) 90)))) {
            return false;
        }
        return true;
    }

    public final String replaceNonHexChar(String str) {
        Intrinsics.checkParameterIsNotNull(str, "string");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            if (!isHexDigit(bytes[i])) {
                bytes[i] = (byte) 48;
            }
        }
        return new String(bytes, Charsets.UTF_8);
    }
}
