package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudStatusHelperAgent.kt */
@SourceDebugExtension({"SMAP\nCloudStatusHelperAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudStatusHelperAgent.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/agent/CloudStatusHelperAgent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
/* loaded from: classes9.dex */
public final class sr3 {

    /* renamed from: a  reason: collision with root package name */
    public static rr3 f10045a;

    @JvmStatic
    public static final synchronized void a(s8n s8n) {
        synchronized (sr3.class) {
            Intrinsics.checkNotNullParameter(s8n, "listener");
            Context context = null;
            if (f10045a != null) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                qr3.f(context2, f10045a);
                f10045a = null;
            }
            qkl qkl = qkl.f9039a;
            qkl.getClass();
            if (qkl.c()) {
                qkl.g(s8n);
            } else {
                qkl.g(null);
                f10045a = new rr3(s8n);
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                qr3.e(context, f10045a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Pair<java.lang.Integer, java.lang.Integer> b(int r7) {
        /*
            com.oplus.aiunit.vision.au3 r0 = com.oplus.aiunit.vision.au3.d()
            boolean r0 = r0.a()
            com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState r1 = com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState.CLOSE
            int r1 = r1.state
            r2 = 0
            java.lang.String r3 = "CloudStatusHelperAgent"
            r4 = 0
            if (r7 != r1) goto L_0x0013
            goto L_0x0036
        L_0x0013:
            com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState r1 = com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState.OPEN_ALL
            int r1 = r1.state
            r5 = 1
            if (r7 != r1) goto L_0x001d
            r0 = r5
            r4 = r0
            goto L_0x0036
        L_0x001d:
            com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState r1 = com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState.OPEN_ONLY_WIFI
            int r1 = r1.state
            if (r7 != r1) goto L_0x0030
            com.oplus.aiunit.vision.au3 r1 = com.oplus.aiunit.vision.au3.d()
            boolean r1 = r1.g(r4, r4)
            if (r1 == 0) goto L_0x002e
            r0 = r4
        L_0x002e:
            r4 = r5
            goto L_0x0036
        L_0x0030:
            java.lang.String r1 = "splitAlbumSync, error,state:"
            com.oplus.aiunit.vision.z2c.a(r1, r7, r3, r2)
        L_0x0036:
            java.lang.String r1 = "splitAlbumSync, status = "
            java.lang.String r5 = ", albumSyncStatus = "
            java.lang.String r6 = ", mobileDataSync = "
            java.lang.StringBuilder r7 = com.oplus.aiunit.vision.bl2.a(r1, r7, r5, r4, r6)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.oplus.aiunit.vision.kg8.e(r3, r7, r2)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.<init>(r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sr3.b(int):kotlin.Pair");
    }
}
