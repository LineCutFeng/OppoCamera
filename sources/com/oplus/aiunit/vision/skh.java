package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.PowerManager;
import com.heytap.addon.app.OplusWhiteListManager;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PowerManagerUtils.java */
/* loaded from: classes9.dex */
public final class skh {

    /* renamed from: a  reason: collision with root package name */
    public static volatile PowerManager f9968a;

    public static void a(Context context) {
        if (context != null) {
            kg8.d("PowerManagerUtils", "[addStageProtect] app = " + context.getPackageName());
            Intrinsics.checkNotNullParameter(context, "context");
            Lazy lazy = LazyKt.lazy(new mie(context));
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            ((OplusWhiteListManager) lazy.getValue()).addStageProtectInfo(packageName, SDKConfig.ACCOUNT_INTERVAL_TIME);
        }
    }

    public static PowerManager b() {
        if (f9968a == null) {
            synchronized (PowerManager.class) {
                if (f9968a == null) {
                    f9968a = (PowerManager) zt4.f13129a.getSystemService("power");
                }
            }
        }
        return f9968a;
    }

    public static boolean c() {
        PowerManager b = b();
        if (b != null) {
            return b.isInteractive();
        }
        return true;
    }

    public static void d(Context context) {
        if (context != null) {
            kg8.d("PowerManagerUtils", "[removeStageProtect] app = " + context.getPackageName());
            Intrinsics.checkNotNullParameter(context, "context");
            Lazy lazy = LazyKt.lazy(new mie(context));
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            ((OplusWhiteListManager) lazy.getValue()).removeStageProtectInfo(packageName);
        }
    }
}
