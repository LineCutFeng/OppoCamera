package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;

/* compiled from: Option.java */
/* loaded from: classes5.dex */
public final class sie<T> {
    public static final a e = new a();

    /* renamed from: a  reason: collision with root package name */
    public final T f9937a;
    public final b<T> b;
    public final String c;
    public volatile byte[] d;

    /* compiled from: Option.java */
    /* loaded from: classes5.dex */
    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t, @NonNull MessageDigest messageDigest);
    }

    public sie(@NonNull String str, @Nullable T t, @NonNull b<T> bVar) {
        if (!TextUtils.isEmpty(str)) {
            this.c = str;
            this.f9937a = t;
            this.b = bVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    @NonNull
    public static sie a(@NonNull Object obj, @NonNull String str) {
        return new sie(str, obj, e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sie) {
            return this.c.equals(((sie) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return vdo.a(new StringBuilder("Option{key='"), this.c, "'}");
    }

    /* compiled from: Option.java */
    /* loaded from: classes5.dex */
    public class a implements b<Object> {
        @Override // com.oplus.aiunit.vision.sie.b
        public final void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }
}
