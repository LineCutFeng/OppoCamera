package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DisplayUnit.java */
/* loaded from: classes11.dex */
public final class im5 {
    public static void a(@NonNull String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    @NonNull
    public static void b(@Nullable Object obj) {
        if (obj == null) {
            throw new NullPointerException("Argument must not be null");
        }
    }

    public static void c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new wzn(true, true, true).a(context, new o1j(null), new p1j(null));
    }

    @TargetApi(23)
    public static jm5 d(Application application) {
        jm5 jm5;
        ArrayList arrayList = jm5.b;
        synchronized (jm5.class) {
            Log.i("DisplayUnitClient", "DisplayUnitClient.initialize");
            jm5 jm52 = jm5.d;
            if (jm52 != null) {
                jm52.addThis2Cache();
            } else {
                jm5.d = new jm5(application);
            }
            jm5 = jm5.d;
        }
        return jm5;
    }
}
