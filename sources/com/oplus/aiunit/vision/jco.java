package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: CollectLog.java */
/* loaded from: classes.dex */
public final class jco implements tco {

    /* renamed from: a  reason: collision with root package name */
    public final ado f5843a;

    public jco(ndo ndo) {
        this.f5843a = ndo;
    }

    public static String b(cco cco) {
        String str;
        long j;
        StringBuilder sb = new StringBuilder();
        String str2 = cco.b;
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
            sb.append("|");
        }
        StringBuilder sb2 = new StringBuilder();
        HashMap<String, String> hashMap = cco.e;
        if (hashMap != null) {
            Iterator<Map.Entry<String, String>> it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                String str3 = null;
                try {
                    String key = next.getKey();
                    try {
                        str3 = next.getValue();
                    } catch (Throwable unused) {
                    }
                    str = str3;
                    str3 = key;
                } catch (Throwable unused2) {
                    str = null;
                }
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str)) {
                    long j2 = 0;
                    if ("RAMSize".equals(str3)) {
                        StringBuilder sb3 = new StringBuilder();
                        try {
                            j = Long.parseLong(str);
                        } catch (Throwable unused3) {
                            j = 0;
                        }
                        sb3.append(new DecimalFormat("##.##").format((double) (((float) j) / 1048576.0f)));
                        sb3.append("GB");
                        str = sb3.toString();
                    }
                    if ("InternalFreeSpace".equals(str3)) {
                        StringBuilder sb4 = new StringBuilder();
                        try {
                            j2 = Long.parseLong(str);
                        } catch (Throwable unused4) {
                        }
                        sb4.append(new DecimalFormat("##.##").format((double) (((float) j2) / 1048576.0f)));
                        sb4.append("GB");
                        str = sb4.toString();
                    }
                    sb2.append(str3);
                    sb2.append(EventType.EventAssociationExtra.JOINT);
                    sb2.append(str);
                    if (it.hasNext()) {
                        sb2.append(", ");
                    }
                }
            }
            sb2.append("|");
        }
        sb.append(sb2.toString());
        sb.append(cco.f2727a);
        return sb.toString();
    }

    public final void a(cco cco) {
        ado ado = this.f5843a;
        if (ado != null && (cco.f2727a instanceof String)) {
            ((ndo) ado).b(cco.d, b(cco), cco.c, 104);
        }
    }
}
