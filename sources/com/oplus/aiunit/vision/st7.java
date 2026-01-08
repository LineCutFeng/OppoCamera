package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.File;

/* compiled from: File.java */
/* loaded from: classes12.dex */
public final class st7 implements Comparable<st7> {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final File f10070a;
    public final File b;

    static {
        e93.b("File");
        String str = File.separator;
        char c2 = File.separatorChar;
    }

    public st7(String str) {
        File file = new File(str);
        this.b = file;
        this.f10070a = file;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(st7 st7) {
        return this.b.compareTo(st7.b);
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (obj instanceof st7) {
            if (this.b.compareTo(((st7) obj).b) == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return this.f10070a.hashCode();
    }

    @Override // java.lang.Object
    @NonNull
    public final String toString() {
        return this.f10070a.getPath();
    }
}
