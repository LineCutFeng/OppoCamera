package com.baidu.mshield.x0.l;

import com.baidu.mshield.x0.d.d;
import org.json.JSONObject;

/* compiled from: ReportConfigInfo.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public String f1012a;
    public String b;
    public String c;
    public String d;
    public String e;

    public static b a(String str) {
        b bVar = new b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            bVar.f1012a = jSONObject.optString("0");
            bVar.c = jSONObject.optString("1");
            bVar.d = jSONObject.optString("2");
            bVar.e = jSONObject.optString("3");
            bVar.b = jSONObject.optString("4");
            return bVar;
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            d.a(th);
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.d;
        if (str == null) {
            if (bVar.d != null) {
                return false;
            }
        } else if (!str.equals(bVar.d)) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null) {
            if (bVar.e != null) {
                return false;
            }
        } else if (!str2.equals(bVar.e)) {
            return false;
        }
        String str3 = this.b;
        if (str3 == null) {
            if (bVar.b != null) {
                return false;
            }
        } else if (!str3.equals(bVar.b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = 1;
        try {
            String str = this.d;
            int i4 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i5 = (i + 31) * 31;
            String str2 = this.e;
            if (str2 == null) {
                i2 = 0;
            } else {
                i2 = str2.hashCode();
            }
            i3 = i2 + i5;
            int i6 = i3 * 31;
            String str3 = this.b;
            if (str3 != null) {
                i4 = str3.hashCode();
            }
            return i6 + i4;
        } catch (Throwable th) {
            d.a(th);
            return i3;
        }
    }
}
