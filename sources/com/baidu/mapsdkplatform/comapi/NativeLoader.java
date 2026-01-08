package com.baidu.mapsdkplatform.comapi;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.vdo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public class NativeLoader {

    /* renamed from: a  reason: collision with root package name */
    private static final String f871a = "NativeLoader";
    private static Context b;
    private static NativeLoader e;
    private static final Set<String> c = new HashSet();
    private static final Set<String> d = new HashSet();
    private static c f = c.ARMEABI;
    private static boolean g = false;
    private static String h = null;

    /* loaded from: classes.dex */
    public class a implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f872a;

        public a(String str) {
            this.f872a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (str != null && str.contains("libBaiduMapSDK_") && !str.contains(this.f872a)) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f873a;

        static {
            int[] iArr = new int[c.values().length];
            f873a = iArr;
            try {
                iArr[c.ARM64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f873a[c.ARMV7.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f873a[c.ARMEABI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f873a[c.X86_64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f873a[c.X86.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        ARMEABI("armeabi"),
        ARMV7("armeabi-v7a"),
        ARM64("arm64-v8a"),
        X86("x86"),
        X86_64("x86_64");
        
        private String g;

        c(String str) {
            this.g = str;
        }

        public String a() {
            return this.g;
        }
    }

    private NativeLoader() {
    }

    public static void a(boolean z, String str) {
        g = z;
        h = str;
    }

    private boolean b(String str) {
        try {
            Set<String> set = c;
            synchronized (set) {
                if (set.contains(str)) {
                    return true;
                }
                System.loadLibrary(str);
                synchronized (set) {
                    set.add(str);
                }
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return a(str);
        }
    }

    private boolean c(String str, String str2) {
        c cVar = c.ARMEABI;
        if (a(str2, cVar)) {
            return g(str2, str);
        }
        Log.e(f871a, fu.a(new StringBuilder("found lib "), cVar.a(), "/", str, ".so error"));
        return false;
    }

    private boolean d(String str, String str2) {
        if (!a(str2, c.ARMV7)) {
            return c(str, str2);
        }
        return g(str2, str);
    }

    private boolean e(String str, String str2) {
        if (!a(str2, c.X86_64)) {
            return f(str, str2);
        }
        return g(str2, str);
    }

    private boolean f(String str, String str2) {
        if (!a(str2, c.X86)) {
            return d(str, str2);
        }
        return g(str2, str);
    }

    private boolean g(String str, String str2) {
        try {
            System.loadLibrary(new File(b(), str).getAbsolutePath());
            Set<String> set = c;
            synchronized (set) {
                set.add(str2);
            }
            a(str, str2);
            return true;
        } catch (Throwable th) {
            Set<String> set2 = d;
            synchronized (set2) {
                try {
                    set2.add(str2);
                    a(th);
                    return false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static synchronized NativeLoader getInstance() {
        NativeLoader nativeLoader;
        synchronized (NativeLoader.class) {
            if (e == null) {
                e = new NativeLoader();
                f = c();
            }
            nativeLoader = e;
        }
        return nativeLoader;
    }

    public static void setContext(Context context) {
        b = context;
    }

    public synchronized boolean loadLibrary(String str) {
        if (!g) {
            return b(str);
        }
        String str2 = h;
        if (str2 == null || str2.isEmpty()) {
            Log.e(f871a, "Given custom so file path is null, please check!");
            return false;
        }
        return a(str);
    }

    private boolean a(String str) {
        boolean z;
        String mapLibraryName = System.mapLibraryName(str);
        Set<String> set = c;
        synchronized (set) {
            if (set.contains(str)) {
                return true;
            }
            int i = b.f873a[f.ordinal()];
            if (i == 1) {
                z = b(str, mapLibraryName);
            } else if (i == 2) {
                z = d(str, mapLibraryName);
            } else if (i == 3) {
                z = c(str, mapLibraryName);
            } else if (i == 4) {
                z = e(str, mapLibraryName);
            } else if (i != 5) {
                z = false;
            } else {
                z = f(str, mapLibraryName);
            }
            synchronized (set) {
                set.add(str);
            }
            return z;
        }
    }

    private static boolean d() {
        return Process.is64Bit();
    }

    private boolean b(String str, String str2) {
        if (!a(str2, c.ARM64)) {
            return d(str, str2);
        }
        return g(str2, str);
    }

    private String b() {
        if (b == null) {
            return "";
        }
        File file = new File(b.getFilesDir(), "libs" + File.separator + f.a());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    @TargetApi(21)
    private static c c() {
        String str = Build.SUPPORTED_ABIS[0];
        if (str == null) {
            return c.ARMEABI;
        }
        if (str.contains("arm") && str.contains("v7")) {
            f = c.ARMV7;
        }
        if (str.contains("arm") && str.contains("64") && d()) {
            f = c.ARM64;
        }
        if (str.contains("x86")) {
            if (str.contains("64")) {
                f = c.X86_64;
            } else {
                f = c.X86;
            }
        }
        return f;
    }

    private boolean a(String str, c cVar) {
        String str2;
        Throwable th;
        ZipFile zipFile;
        Exception e2;
        File file = new File(b(), str);
        if (file.exists() && file.length() > 0) {
            return true;
        }
        String a2 = vdo.a(new StringBuilder(), a(cVar), str);
        if (!g) {
            str2 = a();
        } else {
            str2 = h;
        }
        if (str2 == null || str2.isEmpty()) {
            return false;
        }
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str2);
            } catch (Exception e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
            zipFile = zipFile2;
        }
        try {
            ZipEntry entry = zipFile.getEntry(a2);
            if (entry == null) {
                try {
                    zipFile.close();
                } catch (IOException e4) {
                    Log.e(f871a, "Release file failed", e4);
                }
                return false;
            }
            a(zipFile.getInputStream(entry), new FileOutputStream(new File(b(), str)));
            try {
                zipFile.close();
            } catch (IOException e5) {
                Log.e(f871a, "Release file failed", e5);
            }
            return true;
        } catch (Exception e6) {
            e2 = e6;
            zipFile2 = zipFile;
            Log.e(f871a, "Copy library file error", e2);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e7) {
                    Log.e(f871a, "Release file failed", e7);
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException e8) {
                    Log.e(f871a, "Release file failed", e8);
                }
            }
            throw th;
        }
    }

    private void a(String str, String str2) {
        if (str != null && !str.isEmpty() && str.contains("libBaiduMapSDK_")) {
            try {
                String[] split = str.split("_v");
                if (split.length > 1) {
                    File[] listFiles = new File(b()).listFiles(new a(split[1]));
                    if (!(listFiles == null || listFiles.length == 0)) {
                        for (File file : listFiles) {
                            file.delete();
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    @TargetApi(8)
    private String a() {
        if (b == null) {
            return "";
        }
        return b.getPackageCodePath();
    }

    private void a(Throwable th) {
        Log.e(f871a, "loadException", th);
        Iterator<String> it = d.iterator();
        while (it.hasNext()) {
            String str = f871a;
            Log.e(str, it.next() + " Failed to load.");
        }
    }

    private void a(InputStream inputStream, FileOutputStream fileOutputStream) {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    Log.e(f871a, "Close InputStream error", e2);
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    Log.e(f871a, "Close OutputStream error", e3);
                }
                throw th;
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e4) {
            Log.e(f871a, "Close InputStream error", e4);
        }
        try {
            fileOutputStream.close();
        } catch (IOException e5) {
            Log.e(f871a, "Close OutputStream error", e5);
        }
    }

    private String a(c cVar) {
        return vdo.a(new StringBuilder("lib/"), cVar.a(), "/");
    }
}
