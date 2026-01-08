package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: CustomViewTarget.java */
/* loaded from: classes5.dex */
public abstract class r15<T extends View, Z> implements osl<Z> {
    @IdRes
    public static final int c = R$id.glide_custom_view_target_tag;

    /* renamed from: a  reason: collision with root package name */
    public final a f9232a;
    public final T b;

    /* compiled from: CustomViewTarget.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static final class a {
        @Nullable
        @VisibleForTesting
        public static Integer d;

        /* renamed from: a  reason: collision with root package name */
        public final View f9233a;
        public final ArrayList b = new ArrayList();
        @Nullable
        public ViewTreeObserver$OnPreDrawListenerC0420a c;

        /* compiled from: CustomViewTarget.java */
        /* renamed from: com.oplus.aiunit.vision.r15$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC0420a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a  reason: collision with root package name */
            public final WeakReference<a> f9234a;

            public ViewTreeObserver$OnPreDrawListenerC0420a(@NonNull a aVar) {
                this.f9234a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                boolean z;
                boolean z2;
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f9234a.get();
                if (aVar != null) {
                    ArrayList arrayList = aVar.b;
                    if (!arrayList.isEmpty()) {
                        int c = aVar.c();
                        int b = aVar.b();
                        boolean z3 = false;
                        if (c > 0 || c == Integer.MIN_VALUE) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (b > 0 || b == Integer.MIN_VALUE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = true;
                            }
                        }
                        if (z3) {
                            Iterator it = new ArrayList(arrayList).iterator();
                            while (it.hasNext()) {
                                ((ctk) it.next()).b(c, b);
                            }
                            ViewTreeObserver viewTreeObserver = aVar.f9233a.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnPreDrawListener(aVar.c);
                            }
                            aVar.c = null;
                            arrayList.clear();
                        }
                    }
                }
                return true;
            }
        }

        public a(@NonNull View view) {
            this.f9233a = view;
        }

        public final int a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            View view = this.f9233a;
            if (view.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            Context context = view.getContext();
            if (d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                im5.b(windowManager);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return d.intValue();
        }

        public final int b() {
            int i;
            View view = this.f9233a;
            int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                i = layoutParams.height;
            } else {
                i = 0;
            }
            return a(view.getHeight(), i, paddingBottom);
        }

        public final int c() {
            int i;
            View view = this.f9233a;
            int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                i = layoutParams.width;
            } else {
                i = 0;
            }
            return a(view.getWidth(), i, paddingRight);
        }
    }

    public r15(@NonNull T t) {
        this.b = t;
        this.f9232a = new a(t);
    }

    @Override // com.oplus.aiunit.vision.osl
    @Nullable
    public final mui a() {
        Object tag = this.b.getTag(c);
        if (tag == null) {
            return null;
        }
        if (tag instanceof mui) {
            return (mui) tag;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void b(@Nullable mui mui) {
        this.b.setTag(c, mui);
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void c(@Nullable Drawable drawable) {
        a aVar = this.f9232a;
        ViewTreeObserver viewTreeObserver = aVar.f9233a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(aVar.c);
        }
        aVar.c = null;
        aVar.b.clear();
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void f(@NonNull ctk ctk) {
        this.f9232a.b.remove(ctk);
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void j(@NonNull ctk ctk) {
        boolean z;
        boolean z2;
        a aVar = this.f9232a;
        int c2 = aVar.c();
        int b = aVar.b();
        boolean z3 = false;
        if (c2 > 0 || c2 == Integer.MIN_VALUE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (b > 0 || b == Integer.MIN_VALUE) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = true;
            }
        }
        if (z3) {
            ctk.b(c2, b);
            return;
        }
        ArrayList arrayList = aVar.b;
        if (!arrayList.contains(ctk)) {
            arrayList.add(ctk);
        }
        if (aVar.c == null) {
            ViewTreeObserver viewTreeObserver = aVar.f9233a.getViewTreeObserver();
            a.ViewTreeObserver$OnPreDrawListenerC0420a aVar2 = new a.ViewTreeObserver$OnPreDrawListenerC0420a(aVar);
            aVar.c = aVar2;
            viewTreeObserver.addOnPreDrawListener(aVar2);
        }
    }

    public final String toString() {
        return "Target for: " + this.b;
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStart() {
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStop() {
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void h(@Nullable Drawable drawable) {
    }
}
