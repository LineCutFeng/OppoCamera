package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.common.LogLevel;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.DynamicAreaHost;
import com.heytap.nearx.cloudconfig.Env;
import com.heytap.nearx.cloudconfig.device.ApkBuildInfo;
import com.heytap.okhttp.extension.HeyConfig;
import com.oplus.aiunit.vision.qx9;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: FileExt.kt */
@SourceDebugExtension({"SMAP\nFileExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileExt.kt\ncom/oplus/gallery/foundation/util/ext/FileExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
/* loaded from: classes9.dex */
public final class uu7 {
    public static final CloudConfigCtrl a(qx9 qx9, HeyConfig heyConfig) {
        String str;
        CloudConfigCtrl cloudConfigCtrl;
        boolean z;
        Env env;
        ija ija = heyConfig.iPv6Config;
        c51 c51 = heyConfig.appTraceConfig;
        k1a k1a = heyConfig.statConfig;
        ApiEnv apiEnv = heyConfig.apiEnv;
        String str2 = heyConfig.cloudProductId;
        String str3 = heyConfig.cloudRegion;
        LogLevel logLevel = heyConfig.logLevel;
        String str4 = heyConfig.channelId;
        String str5 = heyConfig.builderNum;
        Context context = qx9.g;
        Intrinsics.checkNotNullExpressionValue(str2, "cloudProductId");
        if (!StringsKt.isBlank(str2)) {
            Intrinsics.checkNotNullExpressionValue(str3, "cloudRegion");
            Intrinsics.checkNotNullExpressionValue(apiEnv, "apiEnv");
            Intrinsics.checkNotNullExpressionValue(str4, "channelId");
            Intrinsics.checkNotNullExpressionValue(str5, "builderNum");
            Intrinsics.checkNotNullExpressionValue(logLevel, "logLevel");
            Intrinsics.checkNotNullExpressionValue(k1a, "statConfig");
            qx9.k.getClass();
            Object b = qx9.c.b(aka.class);
            if (b != null) {
                zx9 zx9 = new zx9((aka) b);
                CloudConfigCtrl.Builder areaHost = new CloudConfigCtrl.Builder().productId(str2).areaHost(new DynamicAreaHost());
                Intrinsics.checkNotNullParameter(apiEnv, "$this$isDebug");
                int i = f01.f3906a[apiEnv.ordinal()];
                if (i == 1 || i == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    env = Env.TEST;
                } else {
                    env = Env.RELEASE;
                }
                str = str2;
                CloudConfigCtrl.Builder networkCallback = areaHost.apiEnv(env).logLevel(logLevel).setBuildInfo(new ApkBuildInfo(str4, str5, str3, 0, null, 24, null)).statisticHandler(new wx9(k1a), k1a.c).exceptionHandler(new xx9(qx9)).setHttpClient(zx9).networkCallback(new yx9());
                networkCallback.defaultConfigs(new vx9(ija, c51), e0a.class, o2k.class, a5j.class, lg9.class);
                cloudConfigCtrl = networkCallback.build(context);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.heytap.common.iinterface.IRequestHandler");
            }
        } else {
            str = str2;
            cloudConfigCtrl = null;
        }
        if (cloudConfigCtrl != null) {
            tx9 tx9 = new tx9(cloudConfigCtrl, str);
            Intrinsics.checkNotNullParameter(tx9, "interceptor");
            qx9.f.add(tx9);
            ux9 ux9 = new ux9(cloudConfigCtrl);
            Intrinsics.checkNotNullParameter(ux9, "interceptor");
            qx9.e.add(ux9);
        }
        return cloudConfigCtrl;
    }

    public static int[] b(InputStream inputStream) {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(byteOrder, "byteOrder");
        ByteBuffer wrap = ByteBuffer.wrap(ByteStreamsKt.readBytes(inputStream));
        wrap.order(byteOrder);
        IntBuffer asIntBuffer = wrap.asIntBuffer();
        int[] iArr = new int[asIntBuffer.remaining()];
        asIntBuffer.get(iArr);
        return iArr;
    }
}
