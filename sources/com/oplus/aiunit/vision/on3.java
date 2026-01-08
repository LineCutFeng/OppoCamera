package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.cloudkit.libcommon.config.CloudEnv;
import com.heytap.cloudkit.libcommon.netrequest.TapHttpControl;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode301Interceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode402Interceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode429Interceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudLoggingInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudSwitchCloseInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudTokenExpireRetryInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.a;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.b;
import com.oplus.aiunit.vision.mn3;
import java.util.ArrayList;
import okhttp3.OkHttpClient;

/* compiled from: CloudOkHttpProvider.java */
/* loaded from: classes6.dex */
public final class on3 {
    public static OkHttpClient a(Context context, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        zd3 zd3 = new zd3();
        fv3 fv3 = new fv3();
        hq3 hq3 = new hq3();
        vf3 vf3 = new vf3(context);
        zf3 zf3 = new zf3();
        ce3 ce3 = new ce3();
        be3 be3 = new be3();
        b bVar = new b();
        ke3 ke3 = new ke3();
        le3 le3 = new le3();
        CloudTokenExpireRetryInterceptor cloudTokenExpireRetryInterceptor = new CloudTokenExpireRetryInterceptor();
        CloudCode402Interceptor cloudCode402Interceptor = new CloudCode402Interceptor();
        a aVar = new a();
        uq3 uq3 = new uq3();
        je3 je3 = new je3();
        CloudCode301Interceptor cloudCode301Interceptor = new CloudCode301Interceptor();
        CloudCode429Interceptor cloudCode429Interceptor = new CloudCode429Interceptor();
        ie3 ie3 = new ie3();
        he3 he3 = new he3();
        jf3 jf3 = new jf3();
        jq3 jq3 = new jq3();
        kq3 kq3 = new kq3();
        tf3 tf3 = new tf3();
        CloudLoggingInterceptor cloudLoggingInterceptor = new CloudLoggingInterceptor(new nn3());
        if (tsb.c.getEnv() != CloudEnv.RELEASE) {
            cloudLoggingInterceptor.b(CloudLoggingInterceptor.Level.BODY);
        } else {
            cloudLoggingInterceptor.b(CloudLoggingInterceptor.Level.BASIC);
        }
        arrayList.add(zd3);
        arrayList.add(new CloudSwitchCloseInterceptor());
        arrayList.add(fv3);
        arrayList.add(hq3);
        arrayList.add(vf3);
        arrayList.add(ce3);
        arrayList.add(jf3);
        if (z2) {
            arrayList.add(he3);
        } else {
            arrayList.add(ie3);
        }
        if (z) {
            arrayList.add(be3);
            arrayList.add(aVar);
        }
        arrayList.add(uq3);
        arrayList.add(zf3);
        arrayList.add(bVar);
        arrayList.add(je3);
        arrayList.add(cloudCode402Interceptor);
        arrayList.add(ke3);
        arrayList.add(le3);
        arrayList.add(cloudTokenExpireRetryInterceptor);
        arrayList.add(cloudCode301Interceptor);
        arrayList.add(cloudCode429Interceptor);
        arrayList.add(cloudLoggingInterceptor);
        arrayList.add(jq3);
        arrayList.add(kq3);
        arrayList.add(tf3);
        mn3.a aVar2 = new mn3.a();
        aVar2.f7240a = TapHttpControl.with(context).build();
        return mn3.a(aVar2, arrayList, false, false);
    }
}
