package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.common.LogLevel;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.okhttp.extension.HeyConfig;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* compiled from: CloudCallChainManager.kt */
/* loaded from: classes11.dex */
public final class yd3 {

    /* renamed from: a  reason: collision with root package name */
    public static final ApiEnv f12505a;

    static {
        ApiEnv apiEnv;
        h.z.getClass();
        if (h.B) {
            apiEnv = ApiEnv.TEST;
        } else {
            apiEnv = ApiEnv.RELEASE;
        }
        f12505a = apiEnv;
    }

    @JvmStatic
    public static final void a(OkHttpClient.Builder builder) {
        boolean z;
        Intrinsics.checkNotNullParameter(builder, "builder");
        HeyConfig.Builder builder2 = new HeyConfig.Builder();
        ApiEnv apiEnv = f12505a;
        builder2.setEnv(apiEnv);
        if (ApiEnv.RELEASE == apiEnv) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.e("CloudCallChainManager", "initClientBuilder, AppTrace open debug", null);
            builder2.setLogLevel(LogLevel.LEVEL_VERBOSE);
        } else {
            builder2.setLogLevel(LogLevel.LEVEL_WARNING);
        }
        String str = (String) eik.f3703a.getValue();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        builder2.setRegionAndVersion(str, String.valueOf(m51.b(context)));
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        builder.config(builder2.build(context2));
        kg8.e("CloudCallChainManager", "initClientBuilder regionCode = CN, env = " + apiEnv, null);
    }
}
