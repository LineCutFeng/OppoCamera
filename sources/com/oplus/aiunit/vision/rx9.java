package com.oplus.aiunit.vision;

import com.heytap.okhttp.extension.HeyConfig;
import java.util.concurrent.ExecutorService;

/* compiled from: HeyCenterHelper.kt */
/* loaded from: classes6.dex */
public final class rx9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0a f9678a;
    public final /* synthetic */ HeyConfig b;
    public final /* synthetic */ ExecutorService c;
    public final /* synthetic */ j0c d;

    public rx9(s0a s0a, HeyConfig heyConfig, ExecutorService executorService, j0c j0c) {
        this.f9678a = s0a;
        this.b = heyConfig;
        this.c = executorService;
        this.d = j0c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ac, code lost:
        com.oplus.aiunit.vision.zce.f12936a = com.oplus.aiunit.vision.zce.b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0024, B:25:0x009e, B:27:0x00a2, B:32:0x00ac, B:33:0x00b0, B:9:0x002f, B:20:0x0069, B:21:0x0070, B:22:0x0072, B:24:0x007a), top: B:38:0x0024 }] */
    @Override // java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            com.oplus.aiunit.vision.s0a r0 = r11.f9678a
            r0.e()
            java.lang.String r0 = com.oplus.aiunit.vision.zce.f12936a
            com.heytap.okhttp.extension.HeyConfig r0 = r11.b
            android.content.Context r0 = r0.context
            com.oplus.aiunit.vision.j0c r11 = r11.d
            java.lang.String r1 = "get adg from clientIdUtils "
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.String r2 = "logger"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r2)
            java.lang.String r2 = com.oplus.aiunit.vision.zce.b
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x00b7
            java.lang.Object r2 = com.oplus.aiunit.vision.zce.c
            monitor-enter(r2)
            java.lang.String r3 = com.oplus.aiunit.vision.zce.b     // Catch: all -> 0x00b4
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: all -> 0x00b4
            if (r3 == 0) goto L_0x00b0
            r3 = 8
            r4 = 1
            java.lang.String r5 = "com.heytap.openid"
            java.lang.String r6 = r0.getPackageName()     // Catch: all -> 0x0096
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: all -> 0x0096
            r5 = r5 ^ r4
            r6 = 12
            r7 = 0
            if (r5 == 0) goto L_0x0072
            java.lang.String r5 = "Got duid from stdIdSDK:"
            com.oplus.aiunit.vision.s8l.c(r0)     // Catch: all -> 0x0067
            boolean r8 = com.oplus.aiunit.vision.s8l.d()     // Catch: all -> 0x0067
            if (r8 == 0) goto L_0x0065
            java.lang.String r8 = "DUID"
            r9 = 4
            java.lang.String r8 = com.oplus.aiunit.vision.mhc.f(r9, r8)     // Catch: all -> 0x0067
            java.lang.String r9 = "OpenIdHelper"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: all -> 0x0063
            r10.<init>(r5)     // Catch: all -> 0x0063
            r10.append(r8)     // Catch: all -> 0x0063
            java.lang.String r5 = r10.toString()     // Catch: all -> 0x0063
            com.oplus.aiunit.vision.j0c.b(r11, r9, r5, r7, r6)     // Catch: all -> 0x0063
            goto L_0x0070
        L_0x0063:
            r5 = move-exception
            goto L_0x0069
        L_0x0065:
            r8 = r7
            goto L_0x0070
        L_0x0067:
            r5 = move-exception
            r8 = r7
        L_0x0069:
            java.lang.String r9 = "OpenIdHelper"
            java.lang.String r10 = "get stdId crash error "
            com.oplus.aiunit.vision.j0c.b(r11, r9, r10, r5, r3)     // Catch: all -> 0x0096
        L_0x0070:
            com.oplus.aiunit.vision.zce.b = r8     // Catch: all -> 0x0096
        L_0x0072:
            java.lang.String r5 = com.oplus.aiunit.vision.zce.b     // Catch: all -> 0x0096
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: all -> 0x0096
            if (r5 == 0) goto L_0x009e
            com.oplus.aiunit.vision.fc3 r5 = com.oplus.aiunit.vision.fc3.b     // Catch: all -> 0x0096
            java.lang.String r0 = r5.a(r0)     // Catch: all -> 0x0096
            com.oplus.aiunit.vision.zce.b = r0     // Catch: all -> 0x0096
            java.lang.String r0 = "OpenIdHelper"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0096
            r5.<init>(r1)     // Catch: all -> 0x0096
            java.lang.String r1 = com.oplus.aiunit.vision.zce.b     // Catch: all -> 0x0096
            r5.append(r1)     // Catch: all -> 0x0096
            java.lang.String r1 = r5.toString()     // Catch: all -> 0x0096
            com.oplus.aiunit.vision.j0c.b(r11, r0, r1, r7, r6)     // Catch: all -> 0x0096
            goto L_0x009e
        L_0x0096:
            r0 = move-exception
            java.lang.String r1 = "OpenIdHelper"
            java.lang.String r5 = "heytap getClientId error"
            com.oplus.aiunit.vision.j0c.b(r11, r1, r5, r0, r3)     // Catch: all -> 0x00b4
        L_0x009e:
            java.lang.String r11 = com.oplus.aiunit.vision.zce.b     // Catch: all -> 0x00b4
            if (r11 == 0) goto L_0x00aa
            int r11 = r11.length()     // Catch: all -> 0x00b4
            if (r11 != 0) goto L_0x00a9
            goto L_0x00aa
        L_0x00a9:
            r4 = 0
        L_0x00aa:
            if (r4 != 0) goto L_0x00b0
            java.lang.String r11 = com.oplus.aiunit.vision.zce.b     // Catch: all -> 0x00b4
            com.oplus.aiunit.vision.zce.f12936a = r11     // Catch: all -> 0x00b4
        L_0x00b0:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00b4
            monitor-exit(r2)
            goto L_0x00b7
        L_0x00b4:
            r11 = move-exception
            monitor-exit(r2)
            throw r11
        L_0x00b7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rx9.run():void");
    }
}
