package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.cq5;
import com.oplus.aiunit.vision.fvi;
import com.oplus.aiunit.vision.l9n;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.vn9;
import com.oplus.aiunit.vision.y67;
import java.io.File;

/* compiled from: RequestManagerRetriever.java */
/* loaded from: classes5.dex */
public final class b implements Handler.Callback {
    public static final a e = new a();

    /* renamed from: a  reason: collision with root package name */
    public volatile fvi f1277a;
    public final AbstractC0063b b;
    public final cq5 c;
    public final a d;

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes5.dex */
    public class a implements AbstractC0063b {
    }

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface AbstractC0063b {
    }

    public b(@Nullable AbstractC0063b bVar) {
        new ArrayMap();
        bVar = bVar == null ? e : bVar;
        this.b = bVar;
        this.d = new a(bVar);
        File file = vn9.d;
        this.c = new cq5();
    }

    @Nullable
    public static Activity a(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @NonNull
    public final fvi b(@NonNull Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        if (context != null) {
            char[] cArr = l9n.f6675a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                z = true;
            } else {
                z = false;
            }
            if (z && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        return b(fragmentActivity.getApplicationContext());
                    }
                    if (!fragmentActivity.isDestroyed()) {
                        this.c.getClass();
                        Activity a2 = a(fragmentActivity);
                        if (a2 == null || !a2.isFinishing()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        return this.d.a(fragmentActivity, com.bumptech.glide.a.a(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), z3);
                    }
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                } else if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return b(contextWrapper.getBaseContext());
                    }
                }
            }
            if (this.f1277a == null) {
                synchronized (this) {
                    if (this.f1277a == null) {
                        com.bumptech.glide.a a3 = com.bumptech.glide.a.a(context.getApplicationContext());
                        AbstractC0063b bVar = this.b;
                        r51 r51 = new r51();
                        y67 y67 = new y67();
                        Context applicationContext = context.getApplicationContext();
                        ((a) bVar).getClass();
                        this.f1277a = new fvi(a3, r51, y67, applicationContext);
                    }
                }
            }
            return this.f1277a;
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public final boolean handleMessage(Message message) {
        return false;
    }
}
