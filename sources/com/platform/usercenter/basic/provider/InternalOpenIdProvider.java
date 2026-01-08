package com.platform.usercenter.basic.provider;

import android.content.Context;

/* loaded from: classes4.dex */
public class InternalOpenIdProvider<T> implements IOpenIdProvider<OpenIdBean> {
    private static final String NULL_OUID_MARK = "0000000000000000000000000000000000000000000000000000000000000000";
    private static final String TAG = "InternalOpenIdProvider";
    private final Context mContext;

    public InternalOpenIdProvider(Context context) {
        this.mContext = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x005d A[Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080, TryCatch #2 {Exception -> 0x0080, NoClassDefFoundError -> 0x0085, blocks: (B:3:0x0003, B:5:0x000d, B:7:0x0013, B:9:0x001e, B:11:0x0024, B:14:0x0034, B:16:0x003c, B:18:0x0044, B:22:0x004f, B:23:0x0055, B:25:0x005d, B:27:0x0065, B:29:0x006d, B:31:0x0075), top: B:38:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006d A[Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080, TryCatch #2 {Exception -> 0x0080, NoClassDefFoundError -> 0x0085, blocks: (B:3:0x0003, B:5:0x000d, B:7:0x0013, B:9:0x001e, B:11:0x0024, B:14:0x0034, B:16:0x003c, B:18:0x0044, B:22:0x004f, B:23:0x0055, B:25:0x005d, B:27:0x0065, B:29:0x006d, B:31:0x0075), top: B:38:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0074  */
    @Override // com.platform.usercenter.basic.provider.IOpenIdProvider
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.platform.usercenter.basic.provider.OpenIdBean create() {
        /*
            r9 = this;
            java.lang.String r0 = "InternalOpenIdProvider"
            r1 = 0
            android.os.Looper r2 = android.os.Looper.myLooper()     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            android.os.Looper r3 = android.os.Looper.getMainLooper()     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            if (r2 != r3) goto L_0x0013
            java.lang.String r9 = "StdIDSDK Cannot run on MainThread"
            com.platform.usercenter.tools.log.UCLogUtil.i(r0, r9)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            return r1
        L_0x0013:
            android.content.Context r9 = r9.mContext     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            com.oplus.aiunit.vision.s8l.c(r9)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            boolean r9 = com.oplus.aiunit.vision.s8l.d()     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            if (r9 != 0) goto L_0x0024
            java.lang.String r9 = "isSupported stdId = false"
            com.platform.usercenter.tools.log.UCLogUtil.i(r0, r9)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            return r1
        L_0x0024:
            r9 = 27
            com.oplus.aiunit.vision.r8l r9 = com.oplus.aiunit.vision.s8l.b(r9)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            java.lang.String r2 = r9.f9330a     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            java.lang.String r4 = ""
            if (r3 == 0) goto L_0x003b
            java.lang.String r2 = "1 is NULL"
            com.platform.usercenter.tools.log.UCLogUtil.i(r0, r2)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            r3 = r4
            goto L_0x003c
        L_0x003b:
            r3 = r2
        L_0x003c:
            java.lang.String r2 = r9.b     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            boolean r5 = android.text.TextUtils.isEmpty(r2)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            if (r5 != 0) goto L_0x004f
            java.lang.String r5 = "0000000000000000000000000000000000000000000000000000000000000000"
            boolean r5 = android.text.TextUtils.equals(r5, r2)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            if (r5 == 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r5 = r2
            goto L_0x0055
        L_0x004f:
            java.lang.String r2 = "2 is NULL"
            com.platform.usercenter.tools.log.UCLogUtil.i(r0, r2)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            r5 = r4
        L_0x0055:
            java.lang.String r2 = r9.e     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            boolean r6 = android.text.TextUtils.isEmpty(r2)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            if (r6 == 0) goto L_0x0064
            java.lang.String r2 = "4 is NULL"
            com.platform.usercenter.tools.log.UCLogUtil.i(r0, r2)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            r6 = r4
            goto L_0x0065
        L_0x0064:
            r6 = r2
        L_0x0065:
            java.lang.String r9 = r9.d     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            boolean r2 = android.text.TextUtils.isEmpty(r9)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            if (r2 == 0) goto L_0x0074
            java.lang.String r9 = "5 is NULL"
            com.platform.usercenter.tools.log.UCLogUtil.i(r0, r9)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            r7 = r4
            goto L_0x0075
        L_0x0074:
            r7 = r9
        L_0x0075:
            com.platform.usercenter.basic.provider.OpenIdBean r9 = new com.platform.usercenter.basic.provider.OpenIdBean     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            java.lang.String r8 = ""
            r2 = r9
            r4 = r5
            r5 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: NoClassDefFoundError -> 0x0085, Exception -> 0x0080
            return r9
        L_0x0080:
            r9 = move-exception
            com.platform.usercenter.tools.log.UCLogUtil.e(r0, r9)
            goto L_0x008d
        L_0x0085:
            r9 = move-exception
            java.lang.String r9 = r9.getMessage()
            com.platform.usercenter.tools.log.UCLogUtil.e(r0, r9)
        L_0x008d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.platform.usercenter.basic.provider.InternalOpenIdProvider.create():com.platform.usercenter.basic.provider.OpenIdBean");
    }
}
