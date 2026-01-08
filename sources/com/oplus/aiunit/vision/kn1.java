package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.aiunit.vision.kn1;
import com.platform.account.net.app.AppConfig;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: BaseBizkRequestBean.java */
/* loaded from: classes4.dex */
public abstract class kn1<Request extends kn1<Request>> {
    @hkd
    private static final String ADD = "&";
    private final String bizk;
    @hkd
    private String sign;
    private final long timestamp;

    public kn1() {
        Bundle bundle;
        String str;
        AppConfig appConfig = m21.b;
        if (appConfig == null || TextUtils.isEmpty(appConfig.getRequestBizKey())) {
            Context context = m21.f7015a;
            String d = bse.d("ikkg}f|&kdamf|&ixxcmq");
            int i = l01.f6563a;
            try {
                bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException e) {
                jn3.a("ApkInfoHelper", "getMetaData = " + e);
                bundle = null;
            }
            if (bundle == null) {
                jn3.a("PackageSignUtil", "APP SDK could not found <meta-data>");
            } else {
                str = bundle.getString(d);
                if (TextUtils.isEmpty(str)) {
                    jn3.a("PackageSignUtil", "APP SDK found an invalid " + d + ": null.");
                }
                this.bizk = str;
            }
            str = "";
            this.bizk = str;
        } else {
            this.bizk = m21.b.getRequestBizKey();
        }
        this.timestamp = System.currentTimeMillis();
    }

    private String signAddKey(String str) {
        if (!TextUtils.isEmpty(str) && !str.endsWith("&")) {
            str = str.concat("&");
        }
        StringBuilder b = zm7.b(str, "key=");
        b.append(bse.d(">KqnAXCMLCN8ZAZ;nl|N{Y55"));
        return b.toString();
    }

    public String getBizk() {
        return this.bizk;
    }

    public String getSign() {
        return this.sign;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void sign(Request request) {
        Object obj;
        String str = null;
        if (request != null) {
            ArrayList arrayList = new ArrayList();
            try {
                ArrayList arrayList2 = new ArrayList();
                for (Class<?> cls = request.getClass(); cls != Object.class; cls = cls.getSuperclass()) {
                    arrayList2.addAll(Arrays.asList(cls.getDeclaredFields()));
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Field field = (Field) it.next();
                    field.setAccessible(true);
                    if (field.getAnnotation(hkd.class) == null && (obj = field.get(request)) != null && obj != "" && !TextUtils.isEmpty(obj.toString())) {
                        if (obj instanceof String[]) {
                            obj = Arrays.toString((String[]) obj);
                        }
                        String name = field.getName();
                        if (!TextUtils.isEmpty(null)) {
                            throw null;
                        } else if (!"$jacocoData".equals(name)) {
                            arrayList.add(name + "=" + obj + "&");
                        }
                    }
                }
            } catch (IllegalAccessException e) {
                jn3.a("UCSignHelper", "filterSourceList 2" + e.getMessage());
            } catch (IllegalArgumentException e2) {
                jn3.a("UCSignHelper", "filterSourceList 1" + e2.getMessage());
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                String[] strArr = (String[]) arrayList.toArray(new String[size]);
                Arrays.sort(strArr, String.CASE_INSENSITIVE_ORDER);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < size; i++) {
                    sb.append(strArr[i]);
                }
                str = sb.toString();
            }
        }
        this.sign = s58.H(signAddKey(str));
    }
}
