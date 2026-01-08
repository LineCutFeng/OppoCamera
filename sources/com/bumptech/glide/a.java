package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.manager.b;
import com.bumptech.glide.module.AppGlideModule;
import com.oplus.aiunit.vision.bwc;
import com.oplus.aiunit.vision.f2c;
import com.oplus.aiunit.vision.fvi;
import com.oplus.aiunit.vision.h87;
import com.oplus.aiunit.vision.i2c;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.l9n;
import com.oplus.aiunit.vision.lr4;
import com.oplus.aiunit.vision.rni;
import com.oplus.aiunit.vision.u42;
import com.oplus.aiunit.vision.vxb;
import com.oplus.aiunit.vision.x69;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Glide.java */
/* loaded from: classes5.dex */
public final class a implements ComponentCallbacks2 {
    @GuardedBy("Glide.class")
    public static volatile a h;
    public static volatile boolean i;

    /* renamed from: a  reason: collision with root package name */
    public final u42 f1249a;
    public final bwc b;
    public final c c;
    public final k61 d;
    public final b e;
    public final lr4 f;
    @GuardedBy("managers")
    public final ArrayList g = new ArrayList();

    /* compiled from: Glide.java */
    /* renamed from: com.bumptech.glide.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface AbstractC0056a {
    }

    public a(@NonNull Context context, @NonNull h87 h87, @NonNull bwc bwc, @NonNull u42 u42, @NonNull k61 k61, @NonNull b bVar, @NonNull lr4 lr4, int i2, @NonNull b bVar2, @NonNull ArrayMap arrayMap, @NonNull List list, @NonNull ArrayList arrayList, @Nullable AppGlideModule appGlideModule, @NonNull x69 x69) {
        MemoryCategory memoryCategory = MemoryCategory.LOW;
        this.f1249a = u42;
        this.d = k61;
        this.b = bwc;
        this.e = bVar;
        this.f = lr4;
        this.c = new c(context, k61, new rni(this, arrayList, appGlideModule), new vxb(), bVar2, arrayMap, list, h87, x69, i2);
    }

    @NonNull
    public static a a(@NonNull Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (h == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
            } catch (InstantiationException e2) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
            }
            synchronized (a.class) {
                if (h == null) {
                    if (!i) {
                        i = true;
                        c(context, generatedAppGlideModule);
                        i = false;
                    } else {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                }
            }
        }
        return h;
    }

    @NonNull
    public static b b(@Nullable Context context) {
        if (context != null) {
            return a(context).e;
        }
        throw new NullPointerException("You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0143 A[LOOP:3: B:52:0x013d->B:54:0x0143, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x02c4  */
    @androidx.annotation.GuardedBy("Glide.class")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(@androidx.annotation.NonNull android.content.Context r34, @androidx.annotation.Nullable com.bumptech.glide.GeneratedAppGlideModule r35) {
        /*
        // Method dump skipped, instructions count: 716
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.a.c(android.content.Context, com.bumptech.glide.GeneratedAppGlideModule):void");
    }

    @NonNull
    public static fvi e(@NonNull Context context) {
        return b(context).b(context);
    }

    @NonNull
    public static fvi f(@NonNull Fragment fragment) {
        boolean z;
        b b = b(fragment.getContext());
        b.getClass();
        if (fragment.getContext() != null) {
            char[] cArr = l9n.f6675a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return b.b(fragment.getContext().getApplicationContext());
            }
            if (fragment.getActivity() != null) {
                fragment.getActivity();
                b.c.getClass();
            }
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Context context = fragment.getContext();
            return b.d.a(context, a(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
        }
        throw new NullPointerException("You cannot start a load on a fragment before it is attached or after it is destroyed");
    }

    public final void d(fvi fvi) {
        synchronized (this.g) {
            if (this.g.contains(fvi)) {
                this.g.remove(fvi);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        l9n.a();
        ((f2c) this.b).e(0);
        this.f1249a.d();
        this.d.d();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        long j;
        l9n.a();
        synchronized (this.g) {
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                ((fvi) it.next()).getClass();
            }
        }
        i2c i2c = (i2c) this.b;
        i2c.getClass();
        if (i2 >= 40) {
            i2c.e(0);
        } else if (i2 >= 20 || i2 == 15) {
            synchronized (i2c) {
                j = i2c.b;
            }
            i2c.e(j / 2);
        }
        this.f1249a.c(i2);
        this.d.c(i2);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
