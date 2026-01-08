package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: L.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public final class hgb {

    /* renamed from: a  reason: collision with root package name */
    public static int f5054a;
    public static volatile hid b;
    public static volatile shd c;

    /* compiled from: L.java */
    /* loaded from: classes7.dex */
    public class a implements wz6 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f5055a;

        public a(Context context) {
            this.f5055a = context;
        }
    }

    public static void a() {
        int i = f5054a;
        if (i > 0) {
            f5054a = i - 1;
        }
    }

    @Nullable
    public static shd b(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        shd shd = c;
        if (shd == null) {
            synchronized (shd.class) {
                shd = c;
                if (shd == null) {
                    shd = new shd(new a(applicationContext));
                    c = shd;
                }
            }
        }
        return shd;
    }
}
