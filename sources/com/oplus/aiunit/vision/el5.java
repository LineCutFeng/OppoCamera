package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.os.StrictMode;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FilenameUtils;

/* compiled from: DiskLruCache.java */
/* loaded from: classes5.dex */
public final class el5 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final File f3736a;
    public final File b;
    public final File c;
    public final File d;
    public final long f;
    public BufferedWriter i;
    public int k;
    public long h = 0;
    public final LinkedHashMap<String, d> j = new LinkedHashMap<>(0, 0.75f, true);
    public long l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());
    public final a n = new a();
    public final int e = 1;
    public final int g = 1;

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes5.dex */
    public class a implements Callable<Void> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final Void call() {
            synchronized (el5.this) {
                el5 el5 = el5.this;
                if (el5.i == null) {
                    return null;
                }
                el5.a1();
                if (el5.this.Q()) {
                    el5.this.U0();
                    el5.this.k = 0;
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes5.dex */
    public static final class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes5.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        public final d f3738a;
        public final boolean[] b;
        public boolean c;

        public c(d dVar) {
            boolean[] zArr;
            this.f3738a = dVar;
            if (dVar.e) {
                zArr = null;
            } else {
                zArr = new boolean[el5.this.g];
            }
            this.b = zArr;
        }

        public final void a() {
            el5.a(el5.this, this, false);
        }

        public final File b() {
            File file;
            synchronized (el5.this) {
                d dVar = this.f3738a;
                if (dVar.f == this) {
                    if (!dVar.e) {
                        this.b[0] = true;
                    }
                    file = dVar.d[0];
                    el5.this.f3736a.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            }
            return file;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes5.dex */
    public final class d {

        /* renamed from: a  reason: collision with root package name */
        public final String f3739a;
        public final long[] b;
        public final File[] c;
        public final File[] d;
        public boolean e;
        public c f;

        public d(String str) {
            this.f3739a = str;
            int i = el5.this.g;
            this.b = new long[i];
            this.c = new File[i];
            this.d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            int length = sb.length();
            for (int i2 = 0; i2 < el5.this.g; i2++) {
                sb.append(i2);
                File[] fileArr = this.c;
                String sb2 = sb.toString();
                File file = el5.this.f3736a;
                fileArr[i2] = new File(file, sb2);
                sb.append(".tmp");
                this.d[i2] = new File(file, sb.toString());
                sb.setLength(length);
            }
        }

        public final String a() {
            StringBuilder sb = new StringBuilder();
            long[] jArr = this.b;
            for (long j : jArr) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes5.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        public final File[] f3740a;

        public e(File[] fileArr) {
            this.f3740a = fileArr;
        }
    }

    public el5(File file, long j) {
        this.f3736a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f = j;
    }

    public static el5 X(File file, long j) {
        if (j > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    Y0(file2, file3, false);
                }
            }
            el5 el5 = new el5(file, j);
            if (el5.b.exists()) {
                try {
                    el5.t0();
                    el5.n0();
                    return el5;
                } catch (IOException e2) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                    el5.close();
                    k9n.a(el5.f3736a);
                }
            }
            file.mkdirs();
            el5 el52 = new el5(file, j);
            el52.U0();
            return el52;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void Y0(File file, File file2, boolean z) {
        if (z) {
            k(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void a(el5 el5, c cVar, boolean z) {
        synchronized (el5) {
            d dVar = cVar.f3738a;
            if (dVar.f == cVar) {
                if (z && !dVar.e) {
                    for (int i = 0; i < el5.g; i++) {
                        if (!cVar.b[i]) {
                            cVar.a();
                            throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                        } else if (!dVar.d[i].exists()) {
                            cVar.a();
                            return;
                        }
                    }
                }
                for (int i2 = 0; i2 < el5.g; i2++) {
                    File file = dVar.d[i2];
                    if (!z) {
                        k(file);
                    } else if (file.exists()) {
                        File file2 = dVar.c[i2];
                        file.renameTo(file2);
                        long j = dVar.b[i2];
                        long length = file2.length();
                        dVar.b[i2] = length;
                        el5.h = (el5.h - j) + length;
                    }
                }
                el5.k++;
                dVar.f = null;
                if (dVar.e || z) {
                    dVar.e = true;
                    el5.i.append((CharSequence) "CLEAN");
                    el5.i.append(' ');
                    el5.i.append((CharSequence) dVar.f3739a);
                    el5.i.append((CharSequence) dVar.a());
                    el5.i.append('\n');
                    if (z) {
                        el5.l++;
                        dVar.getClass();
                    }
                } else {
                    el5.j.remove(dVar.f3739a);
                    el5.i.append((CharSequence) "REMOVE");
                    el5.i.append(' ');
                    el5.i.append((CharSequence) dVar.f3739a);
                    el5.i.append('\n');
                }
                n(el5.i);
                if (el5.h > el5.f || el5.Q()) {
                    el5.m.submit(el5.n);
                }
                return;
            }
            throw new IllegalStateException();
        }
    }

    @TargetApi(26)
    public static void c(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void k(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void n(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void G0(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            LinkedHashMap<String, d> linkedHashMap = this.j;
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    linkedHashMap.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            d dVar = linkedHashMap.get(str2);
            if (dVar == null) {
                dVar = new d(str2);
                linkedHashMap.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                dVar.e = true;
                dVar.f = null;
                if (split.length == el5.this.g) {
                    for (int i2 = 0; i2 < split.length; i2++) {
                        try {
                            dVar.b[i2] = Long.parseLong(split[i2]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(split));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f = new c(dVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    public final boolean Q() {
        int i = this.k;
        if (i < 2000 || i < this.j.size()) {
            return false;
        }
        return true;
    }

    public final synchronized void U0() {
        BufferedWriter bufferedWriter = this.i;
        if (bufferedWriter != null) {
            c(bufferedWriter);
        }
        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), k9n.f6243a));
        bufferedWriter2.write("libcore.io.DiskLruCache");
        bufferedWriter2.write("\n");
        bufferedWriter2.write("1");
        bufferedWriter2.write("\n");
        bufferedWriter2.write(Integer.toString(this.e));
        bufferedWriter2.write("\n");
        bufferedWriter2.write(Integer.toString(this.g));
        bufferedWriter2.write("\n");
        bufferedWriter2.write("\n");
        for (d dVar : this.j.values()) {
            if (dVar.f != null) {
                bufferedWriter2.write("DIRTY " + dVar.f3739a + '\n');
            } else {
                bufferedWriter2.write("CLEAN " + dVar.f3739a + dVar.a() + '\n');
            }
        }
        c(bufferedWriter2);
        if (this.b.exists()) {
            Y0(this.b, this.d, true);
        }
        Y0(this.c, this.b, false);
        this.d.delete();
        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), k9n.f6243a));
    }

    public final void a1() {
        while (this.h > this.f) {
            String key = this.j.entrySet().iterator().next().getKey();
            synchronized (this) {
                if (this.i != null) {
                    d dVar = this.j.get(key);
                    if (dVar != null && dVar.f == null) {
                        for (int i = 0; i < this.g; i++) {
                            File file = dVar.c[i];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.h;
                            long[] jArr = dVar.b;
                            this.h = j - jArr[i];
                            jArr[i] = 0;
                        }
                        this.k++;
                        this.i.append((CharSequence) "REMOVE");
                        this.i.append(' ');
                        this.i.append((CharSequence) key);
                        this.i.append('\n');
                        this.j.remove(key);
                        if (Q()) {
                            this.m.submit(this.n);
                        }
                    }
                } else {
                    throw new IllegalStateException("cache is closed");
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.i != null) {
            Iterator it = new ArrayList(this.j.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f;
                if (cVar != null) {
                    cVar.a();
                }
            }
            a1();
            c(this.i);
            this.i = null;
        }
    }

    public final c m(String str) {
        synchronized (this) {
            if (this.i != null) {
                d dVar = this.j.get(str);
                if (dVar == null) {
                    dVar = new d(str);
                    this.j.put(str, dVar);
                } else if (dVar.f != null) {
                    return null;
                }
                c cVar = new c(dVar);
                dVar.f = cVar;
                this.i.append((CharSequence) "DIRTY");
                this.i.append(' ');
                this.i.append((CharSequence) str);
                this.i.append('\n');
                n(this.i);
                return cVar;
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    public final void n0() {
        k(this.c);
        Iterator<d> it = this.j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            c cVar = next.f;
            int i = this.g;
            int i2 = 0;
            if (cVar == null) {
                while (i2 < i) {
                    this.h += next.b[i2];
                    i2++;
                }
            } else {
                next.f = null;
                while (i2 < i) {
                    k(next.c[i2]);
                    k(next.d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    public final synchronized e s(String str) {
        if (this.i != null) {
            d dVar = this.j.get(str);
            if (dVar == null) {
                return null;
            }
            if (!dVar.e) {
                return null;
            }
            for (File file : dVar.c) {
                if (!file.exists()) {
                    return null;
                }
            }
            this.k++;
            this.i.append((CharSequence) "READ");
            this.i.append(' ');
            this.i.append((CharSequence) str);
            this.i.append('\n');
            if (Q()) {
                this.m.submit(this.n);
            }
            return new e(dVar.c);
        }
        throw new IllegalStateException("cache is closed");
    }

    public final void t0() {
        File file = this.b;
        zdl zdl = new zdl(new FileInputStream(file), k9n.f6243a);
        try {
            String a2 = zdl.a();
            String a3 = zdl.a();
            String a4 = zdl.a();
            String a5 = zdl.a();
            String a6 = zdl.a();
            if (!"libcore.io.DiskLruCache".equals(a2) || !"1".equals(a3) || !Integer.toString(this.e).equals(a4) || !Integer.toString(this.g).equals(a5) || !"".equals(a6)) {
                throw new IOException("unexpected journal header: [" + a2 + ", " + a3 + ", " + a5 + ", " + a6 + "]");
            }
            boolean z = false;
            int i = 0;
            while (true) {
                try {
                    G0(zdl.a());
                    i++;
                } catch (EOFException unused) {
                    this.k = i - this.j.size();
                    if (zdl.e == -1) {
                        z = true;
                    }
                    if (z) {
                        U0();
                    } else {
                        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), k9n.f6243a));
                    }
                    try {
                        zdl.close();
                        return;
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                zdl.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }
}
