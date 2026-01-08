package com.heytap.cloudkit.libcommon.netrequest;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libcommon.config.CloudEnv;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.common.LogLevel;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.env.HttpDnsConfig;
import com.oplus.aiunit.vision.s65;
import com.oplus.aiunit.vision.tr4;
import com.oplus.aiunit.vision.tsb;

@Keep
/* loaded from: classes6.dex */
public class TapHttpControl {
    private static final String TAG = "TapHttpControl";
    private final Context context;
    private String productId = "taphttp_1777";

    private TapHttpControl(@NonNull Context context) {
        this.context = context;
    }

    private void setEnv(CloudConfig cloudConfig, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        if (cloudConfig == null || cloudConfig.getEnv() != CloudEnv.RELEASE) {
            tr4.f(obj, "setEnv", new Class[]{obj2.getClass()}, new Object[]{obj2});
            tr4.f(obj, "setLogLevel", new Class[]{obj4.getClass()}, new Object[]{obj4});
            return;
        }
        tr4.f(obj, "setEnv", new Class[]{obj3.getClass()}, new Object[]{obj3});
        tr4.f(obj, "setLogLevel", new Class[]{obj5.getClass()}, new Object[]{obj5});
    }

    @Keep
    public static TapHttpControl with(@NonNull Context context) {
        return new TapHttpControl(context);
    }

    public Object build() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object h = tr4.h("com.heytap.okhttp.extension.HeyConfig$Builder", null, null);
        if (h == null) {
            return null;
        }
        tr4.f(h, "setAppId", new Class[]{String.class}, new String[]{this.productId});
        CloudConfig cloudConfig = tsb.c;
        try {
            String integrationAppVersionCode = CloudDeviceInfoUtil.getIntegrationAppVersionCode(this.context);
            String upperCase = CloudDeviceInfoUtil.getDeviceRegionMark(this.context).toUpperCase();
            boolean isCN = CloudDeviceInfoUtil.isCN();
            Class cls = Boolean.TYPE;
            tr4.f(h, "useHttpDns", new Class[]{HttpDnsConfig.class}, new Object[]{tr4.h("com.heytap.httpdns.env.HttpDnsConfig", new Class[]{cls, String.class, String.class, cls}, new Object[]{Boolean.valueOf(isCN), upperCase, integrationAppVersionCode, Boolean.valueOf(isCN)})});
            ApiEnv apiEnv = ApiEnv.RELEASE;
            Object[] enumConstants = ApiEnv.class.getEnumConstants();
            obj = null;
            obj2 = null;
            for (Object obj5 : enumConstants) {
                if (obj5.toString().equalsIgnoreCase("RELEASE")) {
                    obj2 = obj5;
                }
                if (obj5.toString().equalsIgnoreCase("TEST")) {
                    obj = obj5;
                }
            }
            LogLevel logLevel = LogLevel.LEVEL_VERBOSE;
            Object[] enumConstants2 = LogLevel.class.getEnumConstants();
            obj3 = null;
            obj4 = null;
            for (Object obj6 : enumConstants2) {
                if (obj6.toString().equalsIgnoreCase("LEVEL_DEBUG")) {
                    obj3 = obj6;
                }
                if (obj6.toString().equalsIgnoreCase("LEVEL_NONE")) {
                    obj4 = obj6;
                }
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("build exception:");
            sb.append(e);
            sb.append(", ");
            s65.a(e, sb, TAG);
        }
        if (obj4 == null) {
            return null;
        }
        setEnv(cloudConfig, h, obj, obj2, obj3, obj4);
        return tr4.f(h, "build", new Class[]{Context.class}, new Object[]{this.context});
    }
}
