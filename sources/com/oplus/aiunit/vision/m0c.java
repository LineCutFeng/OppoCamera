package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: Logger.java */
/* loaded from: classes11.dex */
public final class m0c {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<String, String> f6993a = new HashMap<>();

    public static <T> void a(String str, @NonNull Function<T, String> function, T t) {
        Log.d(e(str), function.apply(t));
    }

    public static void b(String str, @NonNull Supplier<String> supplier) {
        Log.d(e(str), supplier.get());
    }

    public static void c(String str, String str2) {
        Log.e(e(str), str2);
    }

    public static void d(String str, String str2, Exception exc) {
        Log.e(e(str), str2, exc);
    }

    public static String e(String str) {
        HashMap<String, String> hashMap = f6993a;
        if (hashMap.get(str) == null) {
            hashMap.put(str, String.format("IPU_WM_%s", str));
        }
        return hashMap.get(str);
    }

    public static void f(String str, @NonNull Supplier<String> supplier) {
        Log.v(e(str), supplier.get());
    }
}
