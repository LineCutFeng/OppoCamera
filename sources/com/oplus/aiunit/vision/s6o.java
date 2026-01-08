package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.adobe.internal.xmp.XMPException;
import com.oplus.gallery.videoeditorpage.resource.data.File;
import com.oplus.tblplayer.Constants;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XMPPathParser.java */
/* loaded from: classes.dex */
public final class s6o {
    public static void a() {
        if (!j()) {
            kg8.n("ThreadUtils", "This method must be executed on the main thread !!!");
        }
    }

    public static void b() {
        if (j()) {
            kg8.n("ThreadUtils", "This method must not be executed on the main thread !!!");
        }
    }

    public static final int c(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static void d(File file) {
        File[] listFiles;
        if (file != null) {
            try {
                if (!file.isFile()) {
                    if (!(!file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0)) {
                        for (File file2 : listFiles) {
                            d(file2);
                        }
                    }
                } else if (!file.delete()) {
                    kg8.o("FileUtil", "failed to delete file", null);
                }
            } catch (Exception e) {
                r6o.a("deleteFile exception:", e, "FileUtil", null);
            }
        }
    }

    public static void e(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (file.isDirectory()) {
                    File[] listFiles = file.listFiles();
                    if (listFiles == null) {
                        kg8.K("FileUtil", "files is null", null);
                        return;
                    }
                    for (File file2 : listFiles) {
                        e(file2.getAbsolutePath());
                    }
                }
                if (!file.isDirectory()) {
                    kg8.e("FileUtil", "deleteFile " + file.getAbsolutePath(), null);
                    file.delete();
                    return;
                }
                File[] listFiles2 = file.listFiles();
                if (listFiles2 == null) {
                    kg8.K("FileUtil", "files is null", null);
                } else if (listFiles2.length == 0) {
                    kg8.e("FileUtil", "deleteDirectory " + file.getAbsolutePath(), null);
                    file.delete();
                }
            } catch (Exception e) {
                kg8.l("FileUtil", 3, "deleteFolderFile, fail:" + e.getMessage(), null);
            }
        }
    }

    public static final void f(SupportSQLiteDatabase supportSQLiteDatabase) {
        Intrinsics.checkParameterIsNotNull(supportSQLiteDatabase, "$this$endTransactionSafety");
        try {
            if (supportSQLiteDatabase.inTransaction()) {
                supportSQLiteDatabase.endTransaction();
            }
        } catch (Throwable unused) {
        }
    }

    public static q6o g(String str, String str2) {
        e6o e6o;
        t6o t6o;
        int i;
        int i2;
        t6o t6o2;
        if (str == null || str2 == null) {
            throw new XMPException("Parameter must not be null", 4);
        }
        q6o q6o = new q6o(0);
        int i3 = 0;
        while (i3 < str2.length() && "/[*".indexOf(str2.charAt(i3)) < 0) {
            i3++;
        }
        if (i3 != 0) {
            String n = n(str, str2.substring(0, i3));
            v6o v6o = k6o.f6181a;
            synchronized (v6o) {
                e6o = (e6o) v6o.c.get(n);
            }
            int i4 = 3;
            if (e6o == null) {
                q6o.a(new t6o(str, Integer.MIN_VALUE));
                q6o.a(new t6o(n, 1));
            } else {
                q6o.a(new t6o(e6o.c(), Integer.MIN_VALUE));
                t6o t6o3 = new t6o(n(e6o.c(), e6o.a()), 1);
                t6o3.c = true;
                t6o3.d = e6o.b().f11278a;
                q6o.a(t6o3);
                if (e6o.b().c(4096)) {
                    t6o t6o4 = new t6o("[?xml:lang='x-default']", 5);
                    t6o4.c = true;
                    t6o4.d = e6o.b().f11278a;
                    q6o.a(t6o4);
                } else if (e6o.b().c(512)) {
                    t6o t6o5 = new t6o("[1]", 3);
                    t6o5.c = true;
                    t6o5.d = e6o.b().f11278a;
                    q6o.a(t6o5);
                }
            }
            int i5 = 0;
            int i6 = 0;
            while (i3 < str2.length()) {
                if (str2.charAt(i3) == '/' && (i3 = i3 + 1) >= str2.length()) {
                    throw new XMPException("Empty XMPPath segment", 102);
                } else if (str2.charAt(i3) != '*' || ((i3 = i3 + 1) < str2.length() && str2.charAt(i3) == '[')) {
                    if (str2.charAt(i3) != '[') {
                        i5 = i3;
                        while (i5 < str2.length() && "/[*".indexOf(str2.charAt(i5)) < 0) {
                            i5++;
                        }
                        if (i5 != i3) {
                            t6o = new t6o(str2.substring(i3, i5), 1);
                            i = i5;
                        } else {
                            throw new XMPException("Empty XMPPath segment", 102);
                        }
                    } else {
                        int i7 = i3 + 1;
                        if ('0' > str2.charAt(i7) || str2.charAt(i7) > '9') {
                            int i8 = i7;
                            while (i8 < str2.length() && str2.charAt(i8) != ']' && str2.charAt(i8) != '=') {
                                i8++;
                            }
                            if (i8 >= str2.length()) {
                                throw new XMPException("Missing ']' or '=' for array index", 102);
                            } else if (str2.charAt(i8) != ']') {
                                int i9 = i8 + 1;
                                char charAt = str2.charAt(i9);
                                if (charAt == '\'' || charAt == '\"') {
                                    int i10 = i9 + 1;
                                    while (i10 < str2.length()) {
                                        if (str2.charAt(i10) == charAt) {
                                            int i11 = i10 + 1;
                                            if (i11 >= str2.length() || str2.charAt(i11) != charAt) {
                                                break;
                                            }
                                            i10 = i11;
                                        }
                                        i10++;
                                    }
                                    if (i10 < str2.length()) {
                                        t6o = new t6o(null, 6);
                                        i2 = i10 + 1;
                                        i5 = i8;
                                        if (i2 < str2.length() || str2.charAt(i2) != ']') {
                                            throw new XMPException("Missing ']' for array index", 102);
                                        }
                                        i = i2 + 1;
                                        t6o.f10233a = str2.substring(i3, i);
                                        i3 = i7;
                                    } else {
                                        throw new XMPException("No terminating quote for array selector", 102);
                                    }
                                } else {
                                    throw new XMPException("Invalid quote in array selector", 102);
                                }
                            } else if ("[last()".equals(str2.substring(i3, i8))) {
                                i7 = i8;
                                t6o2 = new t6o(null, 4);
                            } else {
                                throw new XMPException("Invalid non-numeric array index", 102);
                            }
                        } else {
                            while (i7 < str2.length() && '0' <= str2.charAt(i7) && str2.charAt(i7) <= '9') {
                                i7++;
                            }
                            t6o2 = new t6o(null, i4);
                        }
                        t6o = t6o2;
                        i2 = i7;
                        i7 = i6;
                        if (i2 < str2.length()) {
                        }
                        throw new XMPException("Missing ']' for array index", 102);
                    }
                    int i12 = t6o.b;
                    if (i12 == 1) {
                        if (t6o.f10233a.charAt(0) == '@') {
                            String str3 = Constants.STRING_VALUE_UNSET + t6o.f10233a.substring(1);
                            t6o.f10233a = str3;
                            if (!"?xml:lang".equals(str3)) {
                                throw new XMPException("Only xml:lang allowed with '@'", 102);
                            }
                        }
                        if (t6o.f10233a.charAt(0) == '?') {
                            i3++;
                            t6o.b = 2;
                        }
                        l(str2.substring(i3, i5));
                    } else if (i12 == 6) {
                        if (t6o.f10233a.charAt(1) == '@') {
                            String str4 = "[?" + t6o.f10233a.substring(2);
                            t6o.f10233a = str4;
                            if (!str4.startsWith("[?xml:lang=")) {
                                throw new XMPException("Only xml:lang allowed with '@'", 102);
                            }
                        }
                        if (t6o.f10233a.charAt(1) == '?') {
                            i3++;
                            t6o.b = 5;
                            l(str2.substring(i3, i5));
                            q6o.a(t6o);
                            i6 = i3;
                            i4 = 3;
                            i3 = i;
                        }
                    }
                    q6o.a(t6o);
                    i6 = i3;
                    i4 = 3;
                    i3 = i;
                } else {
                    throw new XMPException("Missing '[' after '*'", 102);
                }
            }
            return q6o;
        }
        throw new XMPException("Empty initial XMPPath step", 102);
    }

    /* JADX INFO: finally extract failed */
    public static boolean h(String str) {
        ParcelFileDescriptor parcelFileDescriptor;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith(UriUtils.CONTENT_PREFIX)) {
            return new File(str).exists();
        }
        try {
            Uri parse = Uri.parse(str);
            int i = w7n.f11594a;
            parcelFileDescriptor = null;
            try {
                parcelFileDescriptor = zt4.f13129a.getContentResolver().openFileDescriptor(parse, "r");
                if (parcelFileDescriptor != null) {
                    if (parcelFileDescriptor.getFileDescriptor() != null) {
                        t9n.b(parcelFileDescriptor);
                        return true;
                    }
                }
            } catch (Exception e) {
                kg8.j(3, "UriUtils", "checkUriExist, fail:" + e.getMessage());
            }
            t9n.b(parcelFileDescriptor);
            return false;
        } catch (Throwable th) {
            t9n.b(parcelFileDescriptor);
            throw th;
        }
    }

    public static boolean i(String str) {
        try {
        } catch (Exception e) {
            kg8.I("FileUtil", "isFileEixist, " + e);
        }
        if (hyl.a(str)) {
            return false;
        }
        File file = new File(str);
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
        }
        return false;
    }

    public static boolean j() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static String k(java.io.File file) {
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                bufferedReader.close();
                inputStreamReader.close();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            kg8.o("FileUtil", "readFromFile, error : " + e.getMessage(), null);
        }
        return sb.toString();
    }

    public static void l(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf > 0) {
            String substring = str.substring(0, indexOf);
            if (p9n.d(substring)) {
                if (k6o.f6181a.b(substring) == null) {
                    throw new XMPException("Unknown namespace prefix for qualified name", 102);
                }
                return;
            }
        }
        throw new XMPException("Ill-formed qualified name", 102);
    }

    public static void m(String str) {
        boolean[] zArr = p9n.f8401a;
        boolean z = false;
        if (str.length() <= 0 || p9n.c(str.charAt(0))) {
            int i = 1;
            while (true) {
                if (i >= str.length()) {
                    z = true;
                    break;
                } else if (!p9n.b(str.charAt(i))) {
                    break;
                } else {
                    i++;
                }
            }
        }
        if (!z) {
            throw new XMPException("Bad XML name", 102);
        }
    }

    public static String n(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new XMPException("Schema namespace URI is required", 101);
        } else if (str2.charAt(0) == '?' || str2.charAt(0) == '@') {
            throw new XMPException("Top level name must not be a qualifier", 102);
        } else if (str2.indexOf(47) >= 0 || str2.indexOf(91) >= 0) {
            throw new XMPException("Top level name must be simple", 102);
        } else {
            v6o v6o = k6o.f6181a;
            String a2 = v6o.a(str);
            if (a2 != null) {
                int indexOf = str2.indexOf(58);
                if (indexOf < 0) {
                    m(str2);
                    return a2.concat(str2);
                }
                m(str2.substring(0, indexOf));
                m(str2.substring(indexOf));
                String substring = str2.substring(0, indexOf + 1);
                String a3 = v6o.a(str);
                if (a3 == null) {
                    throw new XMPException("Unknown schema namespace prefix", 101);
                } else if (substring.equals(a3)) {
                    return str2;
                } else {
                    throw new XMPException("Schema namespace URI and prefix mismatch", 101);
                }
            } else {
                throw new XMPException("Unregistered schema namespace URI", 101);
            }
        }
    }
}
