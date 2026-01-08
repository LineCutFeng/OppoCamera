package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.ocs.ipu.watermark.R$string;
import com.oplus.aiunit.vision.tdj;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RegionConverter.java */
/* loaded from: classes11.dex */
public class hni implements tdj.a<ix2, String> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5147a;
    public final List<String> b;

    public hni(Context context, gho gho) {
        List<String> list;
        this.f5147a = context;
        if (gho != null) {
            Object obj = gho.b;
            if (((yl4) obj) != null) {
                list = ((yl4) obj).a();
                this.b = list;
            }
        }
        list = null;
        this.b = list;
    }

    public static boolean e(String str) {
        if (TextUtils.isEmpty(str) || "null".equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public String a(ix2 ix2) {
        boolean z;
        if (ix2 == null) {
            return "";
        }
        if (TextUtils.isEmpty(ix2.g) || !TextUtils.isEmpty(ix2.f) || !TextUtils.isEmpty(ix2.e) || !TextUtils.isEmpty(ix2.d) || !TextUtils.isEmpty(ix2.c)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        return f(ix2);
    }

    public final String c(ix2 ix2) {
        int i;
        StringBuilder sb = new StringBuilder();
        String[] strArr = {ix2.f, ix2.e, ix2.d};
        HashSet hashSet = new HashSet();
        int i2 = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            if (hashSet.contains(strArr[i3])) {
                strArr[i3] = null;
            } else {
                hashSet.add(strArr[i3]);
            }
        }
        boolean b = gzb.b(this.f5147a);
        if (b) {
            i = 0;
            while (i2 < 3) {
                String str = strArr[i2];
                if (!TextUtils.isEmpty(str)) {
                    if (1 < i) {
                        break;
                    }
                    if (!sb.toString().isEmpty()) {
                        sb.append("，");
                    }
                    sb.append(str);
                    i++;
                }
                i2++;
            }
        } else {
            for (int i4 = 2; i4 >= 0; i4--) {
                String str2 = strArr[i4];
                if (!TextUtils.isEmpty(str2)) {
                    if (1 < i2) {
                        break;
                    }
                    if (!sb.toString().isEmpty()) {
                        sb.append(", ");
                    }
                    sb.append(str2);
                    i2++;
                }
            }
            i = i2;
        }
        d(sb, ix2, i, b);
        return sb.toString();
    }

    public void d(StringBuilder sb, ix2 ix2, int i, boolean z) {
        if (1 == i && !TextUtils.isEmpty(ix2.c)) {
            if (z) {
                sb.append("，");
                sb.append(ix2.c);
                return;
            }
            sb.insert(0, ", ").insert(0, ix2.c);
        }
    }

    public String f(ix2 ix2) {
        boolean z;
        boolean z2;
        List<String> list;
        boolean z3;
        boolean z4 = false;
        if ("CN".equals(ix2.h)) {
            z = true;
        } else {
            String str = ix2.g;
            if (TextUtils.isEmpty(str)) {
                z = false;
            } else {
                z = str.toLowerCase().contains(this.f5147a.getResources().getString(R$string.camera_china).toLowerCase());
            }
        }
        if (z && !gzb.e) {
            return c(ix2);
        }
        AtomicBoolean atomicBoolean = gzb.f4865a;
        String str2 = ix2.h;
        yl4 yl4 = (yl4) gzb.b.b;
        if (yl4 != null) {
            List<String> g = yl4.g();
            if (g == null || g.isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(ix2.e)) {
                for (String str3 : g) {
                    if (str2.equalsIgnoreCase(str3)) {
                        z2 = true;
                        break;
                    }
                }
            }
        }
        z2 = false;
        if (z2) {
            return ix2.e;
        }
        if (gzb.c(ix2)) {
            return ix2.f;
        }
        if (!e(ix2.d)) {
            if (!TextUtils.isEmpty(ix2.d) && (list = this.b) != null) {
                Iterator<String> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (ix2.d.endsWith(it.next())) {
                            z4 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (!z4 || e(ix2.c)) {
                return ix2.d;
            }
            return ix2.c;
        } else if (!e(ix2.c)) {
            return ix2.c;
        } else {
            if (!e(ix2.e)) {
                return ix2.e;
            }
            if (!e(ix2.f)) {
                return ix2.f;
            }
            return "";
        }
    }
}
