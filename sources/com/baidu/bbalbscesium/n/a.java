package com.baidu.bbalbscesium.n;

import android.content.Context;
import com.baidu.bbalbscesium.k.b.c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a {
    private static final String c = "Cesium";
    private static final boolean d = false;
    private static final String e = ".cesium";

    /* renamed from: a  reason: collision with root package name */
    private Context f541a;
    private C0014a b;

    /* renamed from: com.baidu.bbalbscesium.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0014a {

        /* renamed from: a  reason: collision with root package name */
        private File f542a;
        private String b;
        private C0014a c;
        private boolean d = true;

        public C0014a(File file) {
            this.f542a = file;
            this.b = file.getName();
        }

        public C0014a a(File file) {
            if (!this.d) {
                ArrayList arrayList = new ArrayList();
                C0014a aVar = this;
                do {
                    arrayList.add(aVar.c());
                    aVar = aVar.d();
                } while (aVar != null);
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    file = new File(file, (String) arrayList.get(size));
                }
                return new C0014a(file);
            }
            throw new IllegalStateException("isolate session is not support");
        }

        public C0014a b(String str) {
            return new C0014a(str, this);
        }

        public String c() {
            return this.b;
        }

        public C0014a d() {
            return this.c;
        }

        public C0014a(String str, C0014a aVar) {
            this.b = str;
            this.c = aVar;
        }

        public File a(String str) {
            return new File(this.f542a, str);
        }

        public File b() {
            File file = this.f542a;
            if (file != null) {
                return file;
            }
            File file2 = this.c == null ? new File(a.this.a(), this.b) : new File(this.c.b(), this.b);
            this.f542a = file2;
            return file2;
        }

        public String a(String str, boolean z) {
            return a.a(b(), str, "UTF-8", z);
        }

        public void a() {
            b().mkdirs();
        }

        public boolean a(String str, String str2, boolean z) {
            return a.a(b(), str, str2, "UTF-8", z);
        }
    }

    public a(Context context) {
        this.f541a = context;
        b().mkdirs();
    }

    private File b() {
        return new File(a(), e);
    }

    public File a() {
        return new File(this.f541a.getApplicationInfo().dataDir);
    }

    public synchronized C0014a c() {
        if (this.b == null) {
            this.b = new C0014a(e, null);
        }
        return this.b;
    }

    public static String a(File file, String str, String str2, boolean z) {
        FileInputStream fileInputStream;
        Throwable th;
        a(file);
        File file2 = new File(file, str);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file2);
            } catch (Exception unused) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
                byteArrayOutputStream = byteArrayOutputStream2;
            }
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, read);
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (z) {
                    byteArray = new c().a(byteArray);
                }
                String str3 = new String(byteArray, str2);
                com.baidu.bbalbscesium.o.c.a(fileInputStream);
                com.baidu.bbalbscesium.o.c.a(byteArrayOutputStream2);
                return str3;
            } catch (Exception unused2) {
                byteArrayOutputStream = byteArrayOutputStream2;
                com.baidu.bbalbscesium.o.c.a(fileInputStream);
                com.baidu.bbalbscesium.o.c.a(byteArrayOutputStream);
                return "";
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = byteArrayOutputStream2;
                com.baidu.bbalbscesium.o.c.a(fileInputStream);
                com.baidu.bbalbscesium.o.c.a(byteArrayOutputStream);
                throw th;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static void a(File file) {
        file.mkdirs();
    }

    public static boolean a(File file, String str, String str2, String str3, boolean z) {
        Throwable th;
        FileOutputStream fileOutputStream;
        a(file);
        File file2 = new File(file, str);
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file2);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (z) {
                fileOutputStream.write(new c().b(str2.getBytes()));
            } else {
                fileOutputStream.write(str2.getBytes(str3));
            }
            com.baidu.bbalbscesium.o.c.a(fileOutputStream);
            return true;
        } catch (Exception unused2) {
            fileOutputStream2 = fileOutputStream;
            com.baidu.bbalbscesium.o.c.a(fileOutputStream2);
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            com.baidu.bbalbscesium.o.c.a(fileOutputStream2);
            throw th;
        }
    }
}
