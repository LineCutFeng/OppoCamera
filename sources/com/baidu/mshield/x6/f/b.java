package com.baidu.mshield.x6.f;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.mshield.b.e.a;
import com.baidu.sec.privacy.f.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* compiled from: BDIDUtils.java */
/* loaded from: classes.dex */
public class b {
    public static void a(Context context, String str, String str2) {
        TextUtils.isEmpty(str);
    }

    public static String b(Context context) {
        String str;
        String a2;
        try {
            if (com.baidu.mshield.x6.c.b.b()) {
                str = new com.baidu.mshield.x6.b.b(context).Q();
            } else {
                str = new com.baidu.mshield.x6.b.b(context).A();
            }
            if (TextUtils.isEmpty(str)) {
                if (com.baidu.mshield.x6.c.b.b()) {
                    str = b(context, "x_o_b_d");
                } else {
                    str = b(context, "x_b_d");
                }
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            if (com.baidu.mshield.x6.c.b.b()) {
                a2 = a(context, ".x_o_b_d");
            } else {
                a2 = a(context, ".x_b_d");
            }
            return a2;
        } catch (Throwable th) {
            f.b(th);
            return "";
        }
    }

    public static void c(Context context) {
        try {
            com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(context);
            String b = b(context);
            if (!TextUtils.isEmpty(b) && !bVar.l()) {
                if (a(b)) {
                    a(context, 1);
                    a(context, 2);
                    a(context, 3);
                } else {
                    return;
                }
            }
            bVar.f(true);
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public static void d(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (com.baidu.mshield.x6.c.b.b()) {
                    new com.baidu.mshield.x6.b.b(context).q(str);
                    b(context, str, "x_o_b_d");
                    a(context, str, ".x_o_b_d");
                    return;
                }
                new com.baidu.mshield.x6.b.b(context).i(str);
                b(context, str, "x_b_d");
                a(context, str, ".x_b_d");
            } catch (Throwable th) {
                while (true) {
                    f.b(th);
                    return;
                }
            }
        }
    }

    public static void e(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                new com.baidu.mshield.x6.b.b(context).y(str);
                b(context, str, "g_b_d_v");
                a(context, str, ".g_b_d_v");
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public static String a(Context context, String str) {
        try {
            if (!c.d(context) || !k.a(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"})) {
                return "";
            }
            File a2 = a.a(context, Environment.getExternalStorageDirectory() + File.separator + str);
            if (a2 == null || !a2.exists()) {
                return "";
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(a2));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    bufferedReader.close();
                    return sb.toString().trim();
                }
            }
        } catch (Throwable th) {
            f.b(th);
            return "";
        }
    }

    public static void c(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (com.baidu.mshield.x6.c.b.b()) {
                    new com.baidu.mshield.x6.b.b(context).p(str);
                    b(context, str, "g_m_o_bs");
                    a(context, str, ".g_m_o_bs");
                    return;
                }
                new com.baidu.mshield.x6.b.b(context).f(str);
                b(context, str, "g_m_b_s");
                a(context, str, ".g_m_b_s");
            } catch (Throwable th) {
                while (true) {
                    f.b(th);
                    return;
                }
            }
        }
    }

    public static void b(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && k.a(context, new String[]{"android.permission.WRITE_SETTINGS"})) {
            try {
                a.a(context, str2, str);
            } catch (Throwable th) {
                f.b(th);
            }
        }
    }

    public static boolean a(String str) {
        try {
        } catch (Throwable th) {
            f.b(th);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.length() > 70) {
            return true;
        }
        return false;
    }

    public static String b(Context context, String str) {
        try {
            return a.d(context, str);
        } catch (Throwable th) {
            f.b(th);
            return "";
        }
    }

    public static void a(Context context, int i) {
        String str;
        String str2;
        try {
            com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(context);
            if (i == 1) {
                if (com.baidu.mshield.x6.c.b.b()) {
                    bVar.q("");
                    str = "x_o_b_d";
                    str2 = ".x_o_b_d";
                } else {
                    bVar.i("");
                    str = "x_b_d";
                    str2 = ".x_b_d";
                }
            } else if (i == 2) {
                bVar.y("");
                str = "g_b_d_v";
                str2 = ".g_b_d_v";
            } else if (i == 3) {
                bVar.k("");
                str = "g_c_o_m";
                str2 = ".g_c_o_m";
            } else {
                str = "";
                str2 = str;
            }
            if (!TextUtils.isEmpty(str) && k.a(context, new String[]{"android.permission.WRITE_SETTINGS"})) {
                a.a(context, str, "");
            }
            if (!TextUtils.isEmpty(str2) && c.d(context) && k.a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                File a2 = a.a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                if (a2 != null && a2.exists()) {
                    a2.delete();
                }
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public static String a(Context context) {
        String str;
        String str2;
        String str3;
        try {
            if (com.baidu.mshield.x6.c.b.b()) {
                str3 = new com.baidu.mshield.x6.b.b(context).Q();
                str2 = b(context, "x_o_b_d");
                str = a(context, ".x_o_b_d");
            } else {
                str3 = new com.baidu.mshield.x6.b.b(context).A();
                str2 = b(context, "x_b_d");
                str = a(context, ".x_b_d");
            }
            boolean a2 = k.a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
            boolean a3 = k.a(context, new String[]{"android.permission.WRITE_SETTINGS"});
            if (!a2 || !a3) {
                if (!a2 || a3) {
                    if (a2 || !a3) {
                        if (!TextUtils.isEmpty(str3)) {
                            return "2";
                        }
                        return "4";
                    } else if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2)) {
                        return "1";
                    } else {
                        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
                            return "2";
                        }
                        if (!TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
                            return "4";
                        }
                        return "3";
                    }
                } else if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str)) {
                    return "1";
                } else {
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str)) {
                        return "2";
                    }
                    if (!TextUtils.isEmpty(str3) || TextUtils.isEmpty(str)) {
                        return "4";
                    }
                    return "3";
                }
            } else if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
                return "1";
            } else {
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                    return "2";
                }
                if (!TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                    return "4";
                }
                return "3";
            }
        } catch (Throwable th) {
            f.b(th);
            return "4";
        }
    }
}
