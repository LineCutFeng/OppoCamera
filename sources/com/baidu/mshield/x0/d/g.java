package com.baidu.mshield.x0.d;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.mshield.b.c.a;
import com.baidu.mshield.b.f.e;
import com.baidu.sec.privacy.f.c;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.util.UUID;

/* compiled from: NewUid.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static String f998a = "";

    public static String b(Context context) {
        if (TextUtils.isEmpty(f998a)) {
            f998a = new g().f(context);
        }
        return f998a;
    }

    public String a(Context context) {
        String a2 = e.a(context);
        if (!TextUtils.isEmpty("") || !TextUtils.isEmpty(a2)) {
            return "0|" + e.a("" + a2);
        }
        return "1|" + e.a(UUID.randomUUID().toString());
    }

    public final void c(Context context, String str) {
    }

    public String d(Context context) {
        try {
        } catch (Throwable th) {
            d.a(th);
        }
        if (!a(context, "android.permission.READ_EXTERNAL_STORAGE")) {
            return "";
        }
        if (!c.d(context)) {
            a.a("getNewUidBySdCard isCanRequestNetBackground=false");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        String str = File.separator;
        sb.append(str);
        sb.append(".zp");
        sb.append(str);
        sb.append(".icosc");
        File a2 = com.baidu.mshield.b.e.a.a(context, sb.toString());
        if (a2.exists()) {
            return a(a2);
        }
        return "";
    }

    public String e(Context context) {
        try {
            return b(context, "com.q.zi.i");
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public final String f(Context context) {
        boolean z;
        boolean z2;
        String c = c(context);
        boolean z3 = false;
        if (TextUtils.isEmpty(c)) {
            c = e(context);
            z = true;
            if (TextUtils.isEmpty(c)) {
                c = d(context);
                if (TextUtils.isEmpty(c)) {
                    c = a(context);
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = true;
                }
                if (!z3 || TextUtils.isEmpty(c(context))) {
                    new com.baidu.mshield.x0.l.c(context).a(c);
                }
                if (!z || TextUtils.isEmpty(e(context))) {
                    a(context, "com.q.zi.i", c);
                }
                if (a(context, "android.permission.WRITE_EXTERNAL_STORAGE") && (z2 || TextUtils.isEmpty(d(context)))) {
                    c(context, c);
                }
                return c;
            }
            z2 = false;
            z3 = true;
        } else {
            z2 = false;
        }
        z = z2;
        if (!z3) {
        }
        new com.baidu.mshield.x0.l.c(context).a(c);
        if (!z) {
        }
        a(context, "com.q.zi.i", c);
        if (a(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            c(context, c);
        }
        return c;
    }

    public String c(Context context) {
        try {
            com.baidu.mshield.x0.l.c cVar = new com.baidu.mshield.x0.l.c(context);
            String c = cVar.c();
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
            String b = cVar.b();
            if (TextUtils.isEmpty(b)) {
                return "";
            }
            cVar.b(b);
            return b;
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public final String a(File file) {
        Throwable th;
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
            try {
                char[] cArr = new char[8192];
                CharArrayWriter charArrayWriter = new CharArrayWriter();
                while (true) {
                    int read = fileReader.read(cArr);
                    if (read <= 0) {
                        break;
                    }
                    charArrayWriter.write(cArr, 0, read);
                }
                String charArrayWriter2 = charArrayWriter.toString();
                try {
                    fileReader.close();
                } catch (Throwable th2) {
                    d.a(th2);
                }
                return charArrayWriter2;
            } catch (Throwable th3) {
                th = th3;
                try {
                    d.a(th);
                    return null;
                } finally {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable th4) {
                            d.a(th4);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileReader = null;
        }
    }

    public final String b(Context context, String str) {
        try {
            return com.baidu.mshield.b.e.a.d(context, str);
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public final boolean a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public final boolean a(Context context, String str, String str2) {
        try {
            com.baidu.mshield.b.e.a.a(context, str, str2);
            return true;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }
}
