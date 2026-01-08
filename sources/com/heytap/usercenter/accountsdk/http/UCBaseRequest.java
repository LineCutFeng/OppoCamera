package com.heytap.usercenter.accountsdk.http;

import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.platform.usercenter.basic.annotation.Host;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.annotation.NoSign;
import com.platform.usercenter.basic.annotation.Path;
import java.util.Locale;

@Keep
@Deprecated
/* loaded from: classes6.dex */
public abstract class UCBaseRequest {
    @NoSign
    private static final String HOST_PATH_FORMAT = "%s%s";

    public String getAnnotationUrl() {
        boolean z;
        if (!getClass().isAnnotationPresent(Host.class) || !getClass().isAnnotationPresent(Path.class)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Path path = (Path) getClass().getAnnotation(Path.class);
            Host host = (Host) getClass().getAnnotation(Host.class);
            if (AccountSDKConfig.sEnv == AccountSDKConfig.ENV.ENV_TEST_1) {
                return String.format(Locale.US, HOST_PATH_FORMAT, host.host_test1(), path.path());
            }
            if (AccountSDKConfig.sEnv == AccountSDKConfig.ENV.ENV_TEST_3) {
                return String.format(Locale.US, HOST_PATH_FORMAT, host.host_test3(), path.path());
            }
            if (AccountSDKConfig.sEnv == AccountSDKConfig.ENV.ENV_DEV) {
                return String.format(Locale.US, HOST_PATH_FORMAT, host.host_dev(), path.path());
            }
            return String.format(Locale.US, HOST_PATH_FORMAT, host.host_release(), path.path());
        }
        throw new IllegalStateException("must make this class of annotations Host and Path");
    }

    public String getRequestBody() {
        return toJsonString();
    }

    public abstract String getUrl();

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0042 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toJsonString() {
        /*
            r7 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.Class r1 = r7.getClass()
        L_0x0009:
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            if (r1 == r2) goto L_0x004a
            java.lang.reflect.Field[] r2 = r1.getDeclaredFields()
            int r3 = r2.length
            r4 = 0
        L_0x0013:
            if (r4 >= r3) goto L_0x0045
            r5 = r2[r4]
            int r6 = r5.getModifiers()
            boolean r6 = java.lang.reflect.Modifier.isStatic(r6)
            if (r6 != 0) goto L_0x0042
            r6 = 1
            r5.setAccessible(r6)
            java.lang.Object r6 = r5.get(r7)     // Catch: IllegalAccessException -> 0x002f, IllegalArgumentException -> 0x002a
            goto L_0x0034
        L_0x002a:
            r6 = move-exception
            r6.printStackTrace()
            goto L_0x0033
        L_0x002f:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0033:
            r6 = 0
        L_0x0034:
            if (r6 == 0) goto L_0x0042
            java.lang.String r5 = r5.getName()     // Catch: JSONException -> 0x003e
            r0.put(r5, r6)     // Catch: JSONException -> 0x003e
            goto L_0x0042
        L_0x003e:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0042:
            int r4 = r4 + 1
            goto L_0x0013
        L_0x0045:
            java.lang.Class r1 = r1.getSuperclass()
            goto L_0x0009
        L_0x004a:
            java.lang.String r7 = r0.toString()
            if (r7 == 0) goto L_0x005e
            java.lang.String r0 = "\\/"
            boolean r1 = r7.contains(r0)
            if (r1 == 0) goto L_0x005e
            java.lang.String r1 = "/"
            java.lang.String r7 = r7.replace(r0, r1)
        L_0x005e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UCBaseRequest param toJson = "
            r0.<init>(r1)
            java.lang.String r1 = com.platform.usercenter.tools.algorithm.Base64Helper.base64Encode(r7)
            r2 = 8
            java.lang.String r1 = com.platform.usercenter.tools.algorithm.XORUtils.encrypt(r1, r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.platform.usercenter.tools.log.UCLogUtil.i(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.usercenter.accountsdk.http.UCBaseRequest.toJsonString():java.lang.String");
    }
}
