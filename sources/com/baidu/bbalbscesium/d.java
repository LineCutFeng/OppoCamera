package com.baidu.bbalbscesium;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bbalbscesium.k.d.e;
import com.baidu.bbalbscesium.m.b;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.wdo;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d {
    private static final String c = "CuidBuddyInfoManager";
    private static final boolean d = false;
    private static final String e = "com.baidu.intent.action.GALAXY";
    private static final String f = "galaxy_data";
    private static final String g = "galaxy_sf";

    /* renamed from: a  reason: collision with root package name */
    private com.baidu.bbalbscesium.k.d.d f486a;
    private List b;

    /* access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Comparator {
        public a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            int i = cVar2.b - cVar.b;
            if (i != 0) {
                return i;
            }
            boolean z = cVar.d;
            if (z && cVar2.d) {
                return 0;
            }
            if (z) {
                return -1;
            }
            if (cVar2.d) {
                return 1;
            }
            return i;
        }
    }

    public d() {
        a();
    }

    private static String a(byte[] bArr) {
        String str;
        StringBuilder sb;
        if (bArr != null) {
            String str2 = "";
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb = wdo.a(str2);
                    str = "0";
                } else {
                    sb = new StringBuilder();
                    str = str2;
                }
                str2 = vdo.a(sb, str, hexString);
            }
            return str2.toLowerCase();
        }
        throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
    }

    public List b(Context context) {
        List list = this.b;
        if (list != null) {
            return list;
        }
        a(context);
        List a2 = a(context, new Intent(e), true);
        this.b = a2;
        return a2;
    }

    public List a(Context context, Intent intent, boolean z) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : queryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (!(activityInfo == null || activityInfo.applicationInfo == null)) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString(f);
                            if (!TextUtils.isEmpty(string)) {
                                byte[] a2 = b.a(string.getBytes(UCHeaderHelperV2.UTF_8));
                                JSONObject jSONObject = new JSONObject(new String(a2));
                                c cVar = new c();
                                cVar.b = jSONObject.getInt(IMediaFormat.KEY_PRIORITY);
                                cVar.f485a = resolveInfo.activityInfo.applicationInfo;
                                if (context.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cVar.d = true;
                                }
                                if (z) {
                                    String string2 = bundle.getString(g);
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i = 0; i < length; i++) {
                                            strArr[i] = jSONArray.getString(i);
                                        }
                                        if (a(strArr, a(packageInfo.signatures))) {
                                            byte[] a3 = a(b.a(string2.getBytes()), this.f486a);
                                            if (a3 != null && Arrays.equals(a3, com.baidu.bbalbscesium.m.d.a(a2))) {
                                                cVar.c = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(cVar);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    private void a() {
        this.f486a = new e(e.a(), e.b());
    }

    public boolean a(Context context) {
        List a2 = a(context, new Intent(e).setPackage(context.getPackageName()), true);
        if (a2 == null || a2.size() == 0) {
            for (int i = 0; i < 3; i++) {
                Log.w(c, "galaxy lib host missing meta-data,make sure you know the right way to integrate galaxy");
            }
            return false;
        }
        boolean z = ((c) a2.get(0)).c;
        if (!z) {
            for (int i2 = 0; i2 < 3; i2++) {
                Log.w(c, "galaxy config err, In the release version of the signature should be matched");
            }
        }
        return z;
    }

    private boolean a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    private static byte[] a(byte[] bArr, com.baidu.bbalbscesium.k.d.d dVar) {
        com.baidu.bbalbscesium.k.d.a a2 = com.baidu.bbalbscesium.k.d.a.a();
        a2.a(2, dVar);
        return a2.a(bArr);
    }

    private String[] a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = a(com.baidu.bbalbscesium.m.d.a(signatureArr[i].toByteArray()));
        }
        return strArr;
    }
}
