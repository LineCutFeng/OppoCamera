package com.oplus.aiunit.vision;

import android.net.Uri;
import android.text.TextUtils;
import androidx.core.net.UriKt;
import java.io.File;
import java.io.FileFilter;
import java.net.URI;

/* compiled from: File.java */
/* loaded from: classes10.dex */
public final class tt7 implements Comparable<tt7> {
    public static final String c = File.separator;
    public static final char d = File.separatorChar;

    /* renamed from: a  reason: collision with root package name */
    public final File f10516a;
    public final File b;

    public tt7(String str) {
        this(new File(str));
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return d61.c(str);
    }

    public static tt7 h(File file) {
        if (file == null) {
            return null;
        }
        return new tt7(file);
    }

    public final boolean b() {
        return this.b.createNewFile();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(tt7 tt7) {
        return this.b.compareTo(tt7.b);
    }

    public final boolean d() {
        return this.b.delete();
    }

    public final boolean e() {
        return this.b.exists();
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof tt7)) {
            return false;
        }
        if (this.b.compareTo(((tt7) obj).b) == 0) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f10516a.getAbsolutePath();
    }

    public final String g() {
        return new tt7(this.b.getCanonicalPath()).f();
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return this.f10516a.hashCode();
    }

    public final File i() {
        return this.b;
    }

    public final String j() {
        return this.f10516a.getName();
    }

    public final String l() {
        return this.f10516a.getParent();
    }

    public final tt7 n() {
        return h(this.f10516a.getParentFile());
    }

    public final String o() {
        return this.f10516a.getPath();
    }

    public final boolean p() {
        return this.b.isDirectory();
    }

    public final boolean q() {
        return this.b.isFile();
    }

    public final long r() {
        return this.b.lastModified();
    }

    public final long t() {
        return this.b.length();
    }

    @Override // java.lang.Object
    public final String toString() {
        return this.f10516a.getPath();
    }

    public final tt7[] u() {
        File[] listFiles = this.b.listFiles();
        if (listFiles == null) {
            return null;
        }
        tt7[] tt7Arr = new tt7[listFiles.length];
        for (int i = 0; i < listFiles.length; i++) {
            tt7Arr[i] = h(listFiles[i]);
        }
        return tt7Arr;
    }

    public final tt7[] v(FileFilter fileFilter) {
        File[] listFiles = this.b.listFiles(fileFilter);
        if (listFiles == null) {
            return null;
        }
        tt7[] tt7Arr = new tt7[listFiles.length];
        for (int i = 0; i < listFiles.length; i++) {
            tt7Arr[i] = h(listFiles[i]);
        }
        return tt7Arr;
    }

    public final boolean w() {
        return this.b.mkdir();
    }

    public final boolean x() {
        return this.b.mkdirs();
    }

    public final boolean y(long j) {
        return this.b.setLastModified(j);
    }

    public final Uri z() {
        return UriKt.toUri(this.b);
    }

    public tt7(String str, String str2) {
        this(new File(str, str2));
    }

    public tt7(File file, String str) {
        this(new File(file, str));
    }

    public tt7(URI uri) {
        this(new File(uri));
    }

    public tt7(File file) {
        String absolutePath = file.getAbsolutePath();
        if (tad.c(absolutePath, true)) {
            this.f10516a = new File(tad.a(absolutePath));
            this.b = file;
        } else if (tad.c(absolutePath, false)) {
            this.f10516a = file;
            this.b = new File(tad.b(absolutePath));
        } else {
            this.b = file;
            this.f10516a = file;
        }
    }

    public tt7(tt7 tt7, String str) {
        this(tt7.b, str);
    }
}
