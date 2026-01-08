package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.Process;
import androidx.annotation.DrawableRes;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.foundation.networkaccess.exception.NetException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import org.apache.commons.io.IOUtils;

/* compiled from: DrawableResUtils.kt */
/* loaded from: classes8.dex */
public final class fw5 implements AppAbilityBrokerImpl.b, nan, t1a {

    /* renamed from: a  reason: collision with root package name */
    public static final fw5 f4303a = new fw5();
    public static final fw5 b = new fw5();
    public static boolean c;

    public static uvd a(ns1 ns1) {
        OkHttpClient okHttpClient;
        Response response;
        String str = ns1.f7739a;
        long currentTimeMillis = System.currentTimeMillis();
        HttpUrl httpUrl = HttpUrl.get(str);
        h0a a2 = h0a.a();
        if (httpUrl.isHttps()) {
            okHttpClient = a2.b;
            if (okHttpClient == null) {
                throw new NetException("mOkHttpsClient is NULL,HTTP is not initialized", new NullPointerException().getCause());
            }
        } else {
            okHttpClient = a2.f4876a;
            if (okHttpClient == null) {
                throw new NetException("mOkHttpsClient is NULL,HTTP is not initialized", new NullPointerException().getCause());
            }
        }
        try {
            response = okHttpClient.newCall(ns1.a()).execute();
        } catch (Exception e) {
            kg8.o("OkhttpImpl", "[doRequest] Exception " + f87.e(e.toString()), null);
            response = null;
        }
        StringBuilder sb = new StringBuilder("[doRequest]  spend : ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("OkhttpImpl", sb.toString(), null);
        return new uvd(response);
    }

    @JvmStatic
    public static final String c(@DrawableRes int i) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Resources resources = context.getResources();
        return "android.resource://" + resources.getResourcePackageName(i) + IOUtils.DIR_SEPARATOR_UNIX + resources.getResourceTypeName(i) + IOUtils.DIR_SEPARATOR_UNIX + resources.getResourceEntryName(i);
    }

    public static void d(int[] iArr, int[] iArr2, float[] fArr, int i, int i2) {
        int i3 = i - 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i4 + 1;
            int i7 = iArr[i6];
            int i8 = iArr[i4];
            float f = ((float) (iArr2[i6] - iArr2[i4])) / ((float) (i7 - i8));
            while (i8 < iArr[i6] && i5 < i2) {
                float f2 = (((float) (i5 - iArr[i4])) * f) + ((float) iArr2[i4]);
                fArr[i5] = f2;
                fArr[i5] = ((Number) tgc.f(Float.valueOf(f2), Float.valueOf(0.0f), Float.valueOf(1023.0f))).floatValue();
                i5++;
                i8++;
            }
            i4 = i6;
        }
        fArr[i2 - 1] = (float) iArr2[i3];
        fArr[0] = 0.0f;
    }

    @Override // com.oplus.aiunit.vision.nan
    public Object b(JsonReader jsonReader, float f) {
        return Float.valueOf(ceb.d(jsonReader) * f);
    }

    @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.b
    public boolean check() {
        return Process.isIsolated();
    }

    @Override // com.oplus.aiunit.vision.t1a
    public void g(boolean z) {
        c = z;
    }

    @Override // com.oplus.aiunit.vision.t1a
    public boolean isDownloading() {
        return c;
    }
}
