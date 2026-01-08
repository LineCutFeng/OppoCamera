package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: DiskLruCache.java */
/* loaded from: classes9.dex */
public final class fl5 implements Closeable {
    public static final Charset o = StandardCharsets.UTF_8;

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f4183a;
    public final tt7 b;
    public final tt7 c;
    public final int d;
    public final long e;
    public final int f;
    public final boolean g;
    public BufferedWriter i;
    public int k;
    public long h = 0;
    public final LinkedHashMap<String, c> j = new LinkedHashMap<>(0, 0.75f, true);
    public long l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final a n = new a();

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes9.dex */
    public class a implements Callable<Void> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final Void call() {
            synchronized (fl5.this) {
                fl5 fl5 = fl5.this;
                if (fl5.i == null) {
                    return null;
                }
                fl5.q1();
                if (fl5.this.Q()) {
                    fl5.this.Y0();
                    fl5.this.k = 0;
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes9.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        public final c f4185a;
        public boolean b;

        public b(c cVar) {
            this.f4185a = cVar;
        }

        public final void a() {
            fl5 fl5 = fl5.this;
            if (fl5.g) {
                kg8.d("DiskLruCache", "abort, is read only, return");
            } else {
                fl5.a(fl5, this, false);
            }
        }

        public final void b() {
            fl5 fl5 = fl5.this;
            if (fl5.g) {
                kg8.I("DiskLruCache", "commit, is read only!return");
            } else if (this.b) {
                fl5.a(fl5, this, false);
                fl5.a1(this.f4185a.f4187a);
            } else {
                fl5.a(fl5, this, true);
            }
        }

        public final a c() {
            a aVar;
            synchronized (fl5.this) {
                if (this.f4185a.d == this) {
                    aVar = new a(new FileOutputStream(this.f4185a.b(0).b));
                } else {
                    throw new IllegalStateException();
                }
            }
            return aVar;
        }

        /* compiled from: DiskLruCache.java */
        /* loaded from: classes9.dex */
        public class a extends FilterOutputStream {
            public a(FileOutputStream fileOutputStream) {
                super(fileOutputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    b.this.b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    b.this.b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    b.this.b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    b.this.b = true;
                }
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes9.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f4187a;
        public final long[] b;
        public boolean c;
        public b d;

        public c(String str) {
            this.f4187a = str;
            this.b = new long[fl5.this.f];
        }

        public final tt7 a(int i) {
            tt7 tt7 = fl5.this.f4183a;
            return new tt7(tt7, this.f4187a + "." + i);
        }

        public final tt7 b(int i) {
            tt7 tt7 = fl5.this.f4183a;
            return new tt7(tt7, this.f4187a + "." + i + ".tmp");
        }

        public final String c() {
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
    /* loaded from: classes9.dex */
    public final class d implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public final InputStream[] f4188a;

        public d(InputStream[] inputStreamArr) {
            this.f4188a = inputStreamArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            InputStream[] inputStreamArr = this.f4188a;
            for (InputStream inputStream : inputStreamArr) {
                Charset charset = fl5.o;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public fl5(tt7 tt7, int i, int i2, long j, boolean z) {
        this.f4183a = tt7;
        this.d = i;
        File file = tt7.b;
        this.b = new tt7(file, "journal");
        this.c = new tt7(file, "journal.tmp");
        this.f = i2;
        this.e = j;
        this.g = z;
    }

    public static void L1(String str) {
        if (str.contains(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR) || str.contains("\n") || str.contains("\r")) {
            throw new IllegalArgumentException(if3.a("keys must not contain spaces or newlines: \"", str, "\""));
        }
    }

    public static fl5 X(tt7 tt7, int i, int i2, long j, boolean z) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            fl5 fl5 = new fl5(tt7, i, i2, j, z);
            tt7 tt72 = fl5.b;
            if (tt72.e()) {
                try {
                    fl5.G0();
                    if (!z) {
                        fl5.n0();
                    }
                    fl5.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(tt72.b, true), o), 8192);
                    return fl5;
                } catch (IOException e) {
                    kg8.K("DiskLruCache", "open, open failed", e);
                    if (z) {
                        fl5.close();
                    } else {
                        fl5.close();
                        k(fl5.f4183a);
                    }
                }
            }
            tt7.x();
            fl5 fl52 = new fl5(tt7, i, i2, j, z);
            fl52.Y0();
            return fl52;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    public static void a(fl5 fl5, b bVar, boolean z) {
        synchronized (fl5) {
            c cVar = bVar.f4185a;
            if (cVar.d == bVar) {
                if (z && !cVar.c) {
                    for (int i = 0; i < fl5.f; i++) {
                        if (!cVar.b(i).e()) {
                            bVar.a();
                            throw new IllegalStateException("edit didn't create file " + i);
                        }
                    }
                }
                for (int i2 = 0; i2 < fl5.f; i2++) {
                    tt7 b2 = cVar.b(i2);
                    if (!z) {
                        m(b2);
                    } else if (b2.e()) {
                        tt7 a2 = cVar.a(i2);
                        b2.b.renameTo(a2.b);
                        long j = cVar.b[i2];
                        long t = a2.t();
                        cVar.b[i2] = t;
                        fl5.h = (fl5.h - j) + t;
                    }
                }
                fl5.k++;
                cVar.d = null;
                if (!cVar.c && !z) {
                    fl5.j.remove(cVar.f4187a);
                    fl5.i.write("REMOVE " + cVar.f4187a + '\n');
                    if (fl5.h <= fl5.e || fl5.Q()) {
                        fl5.m.submit(fl5.n);
                    }
                }
                cVar.c = true;
                fl5.i.write("CLEAN " + cVar.f4187a + cVar.c() + '\n');
                if (z) {
                    fl5.l++;
                    cVar.getClass();
                }
                if (fl5.h <= fl5.e) {
                }
                fl5.m.submit(fl5.n);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public static void k(tt7 tt7) {
        tt7[] u = tt7.u();
        if (u != null) {
            for (tt7 tt72 : u) {
                if (tt72.p()) {
                    k(tt72);
                }
                if (!tt72.d()) {
                    throw new IOException("failed to delete file: " + tt72);
                }
            }
            return;
        }
        throw new IllegalArgumentException("not a directory: " + tt7);
    }

    public static void m(tt7 tt7) {
        kg8.d("DiskLruCache", "deleteIfExists, delete === " + tt7.j());
        if (tt7.e() && !tt7.d()) {
            throw new IOException();
        }
    }

    public static String t0(BufferedInputStream bufferedInputStream) {
        StringBuilder sb = new StringBuilder(80);
        while (true) {
            int read = bufferedInputStream.read();
            if (read == -1) {
                throw new EOFException();
            } else if (read == 10) {
                int length = sb.length();
                if (length > 0) {
                    int i = length - 1;
                    if (sb.charAt(i) == '\r') {
                        sb.setLength(i);
                    }
                }
                return sb.toString();
            } else {
                sb.append((char) read);
            }
        }
    }

    public final void G0() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.b.b), 8192);
        try {
            String t0 = t0(bufferedInputStream);
            String t02 = t0(bufferedInputStream);
            String t03 = t0(bufferedInputStream);
            String t04 = t0(bufferedInputStream);
            String t05 = t0(bufferedInputStream);
            if (!"libcore.io.DiskLruCache".equals(t0) || !"1".equals(t02) || !Integer.toString(this.d).equals(t03) || !Integer.toString(this.f).equals(t04) || !"".equals(t05)) {
                throw new IOException("unexpected journal header: [" + t0 + ", " + t02 + ", " + t04 + ", " + t05 + "]");
            }
            while (true) {
                try {
                    try {
                        U0(t0(bufferedInputStream));
                    } catch (EOFException unused) {
                        bufferedInputStream.close();
                        return;
                    }
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused2) {
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final boolean Q() {
        int i = this.k;
        if (i < 2000 || i < this.j.size() || this.g) {
            return false;
        }
        return true;
    }

    public final void U0(String str) {
        String[] split = str.split(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        if (split.length >= 2) {
            String str2 = split[1];
            boolean equals = split[0].equals("REMOVE");
            LinkedHashMap<String, c> linkedHashMap = this.j;
            if (!equals || split.length != 2 || this.g) {
                c cVar = linkedHashMap.get(str2);
                if (cVar == null) {
                    cVar = new c(str2);
                    linkedHashMap.put(str2, cVar);
                }
                if (split[0].equals("CLEAN") && split.length == this.f + 2) {
                    cVar.c = true;
                    cVar.d = null;
                    int length = split.length;
                    int length2 = split.length;
                    if (2 > length) {
                        throw new IllegalArgumentException();
                    } else if (2 <= length2) {
                        int i = length - 2;
                        int min = Math.min(i, length2 - 2);
                        Object[] objArr = (Object[]) Array.newInstance(split.getClass().getComponentType(), i);
                        System.arraycopy(split, 2, objArr, 0, min);
                        String[] strArr = (String[]) objArr;
                        if (strArr.length == fl5.this.f) {
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                try {
                                    cVar.b[i2] = Long.parseLong(strArr[i2]);
                                } catch (NumberFormatException unused) {
                                    throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
                                }
                            }
                            return;
                        }
                        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
                    } else {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                } else if (split[0].equals("DIRTY") && split.length == 2) {
                    cVar.d = new b(cVar);
                } else if (!split[0].equals("READ") || split.length != 2) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
            } else {
                linkedHashMap.remove(str2);
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    public final synchronized void Y0() {
        BufferedWriter bufferedWriter = this.i;
        if (bufferedWriter != null) {
            bufferedWriter.close();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(this.c.b, true);
        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(fileOutputStream, o), 8192);
        bufferedWriter2.write("libcore.io.DiskLruCache");
        bufferedWriter2.write("\n");
        bufferedWriter2.write("1");
        bufferedWriter2.write("\n");
        bufferedWriter2.write(Integer.toString(this.d));
        bufferedWriter2.write("\n");
        bufferedWriter2.write(Integer.toString(this.f));
        bufferedWriter2.write("\n");
        bufferedWriter2.write("\n");
        for (c cVar : this.j.values()) {
            if (cVar.d != null) {
                bufferedWriter2.write("DIRTY " + cVar.f4187a + '\n');
            } else {
                bufferedWriter2.write("CLEAN " + cVar.f4187a + cVar.c() + '\n');
            }
        }
        bufferedWriter2.close();
        fileOutputStream.close();
        tt7 tt7 = this.c;
        tt7 tt72 = this.b;
        tt7.getClass();
        tt7.b.renameTo(tt72.b);
        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b.b, true), o), 8192);
    }

    public final synchronized boolean a1(String str) {
        if (this.g) {
            kg8.K("DiskLruCache", "remove, is read only,can not remove ,return false", null);
            return false;
        }
        c();
        L1(str);
        c cVar = this.j.get(str);
        if (cVar != null && cVar.d == null) {
            for (int i = 0; i < this.f; i++) {
                tt7 a2 = cVar.a(i);
                if (a2.d()) {
                    long j = this.h;
                    long[] jArr = cVar.b;
                    this.h = j - jArr[i];
                    jArr[i] = 0;
                } else {
                    throw new IOException("failed to delete " + a2);
                }
            }
            this.k++;
            this.i.append((CharSequence) ("REMOVE " + str + '\n'));
            this.j.remove(str);
            if (Q()) {
                this.m.submit(this.n);
            }
            return true;
        }
        return false;
    }

    public final void c() {
        if (this.i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.i != null) {
            Iterator it = new ArrayList(this.j.values()).iterator();
            while (it.hasNext()) {
                b bVar = ((c) it.next()).d;
                if (bVar != null) {
                    bVar.a();
                }
            }
            q1();
            this.i.close();
            this.i = null;
        }
    }

    public final b n(String str) {
        b bVar = null;
        if (this.g) {
            kg8.K("DiskLruCache", "edit, is read only return null", null);
            return null;
        }
        synchronized (this) {
            c();
            L1(str);
            c cVar = this.j.get(str);
            if (cVar == null) {
                cVar = new c(str);
                this.j.put(str, cVar);
            } else if (cVar.d != null) {
                kg8.K("DiskLruCache", "edit, another edit is in progress", null);
            }
            bVar = new b(cVar);
            cVar.d = bVar;
            BufferedWriter bufferedWriter = this.i;
            bufferedWriter.write("DIRTY " + str + '\n');
            this.i.flush();
        }
        return bVar;
    }

    public final void n0() {
        if (this.g) {
            kg8.d("DiskLruCache", "processJournal, is read only");
            return;
        }
        m(this.c);
        Iterator<c> it = this.j.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            b bVar = next.d;
            int i = this.f;
            int i2 = 0;
            if (bVar == null) {
                while (i2 < i) {
                    this.h += next.b[i2];
                    i2++;
                }
            } else {
                next.d = null;
                while (i2 < i) {
                    kg8.d("DiskLruCache", "processJournal, delete === " + next.a(i2).j() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + next.b(i2).j());
                    m(next.a(i2));
                    m(next.b(i2));
                    i2++;
                }
                it.remove();
            }
        }
    }

    public final void q1() {
        kg8.d("DiskLruCache", "trimToSize");
        while (this.h > this.e && !this.g) {
            a1(this.j.entrySet().iterator().next().getKey());
        }
    }

    public final synchronized d s(String str) {
        c();
        L1(str);
        c cVar = this.j.get(str);
        if (cVar == null) {
            kg8.K("DiskLruCache", "get, entry is null", null);
            return null;
        } else if (!cVar.c) {
            kg8.K("DiskLruCache", "get, entry is not readable", null);
            return null;
        } else {
            InputStream[] inputStreamArr = new InputStream[this.f];
            for (int i = 0; i < this.f; i++) {
                try {
                    inputStreamArr[i] = new FileInputStream(cVar.a(i).b);
                } catch (FileNotFoundException e) {
                    kg8.K("DiskLruCache", "get, entry file not found", e);
                    return null;
                }
            }
            this.k++;
            this.i.append((CharSequence) ("READ " + str + '\n'));
            if (Q()) {
                this.m.submit(this.n);
            }
            return new d(inputStreamArr);
        }
    }
}
