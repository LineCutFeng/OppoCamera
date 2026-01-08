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
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ViewTarget.java */
@Deprecated
/* loaded from: classes5.dex */
public abstract class vmn<T extends View, Z> extends sw1<Z> {
    public static final int c = R$id.glide_custom_view_target_tag;

    /* renamed from: a  reason: collision with root package name */
    public final T f11332a;
    public final a b;

    /* compiled from: ViewTarget.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static final class a {
        @Nullable
        @VisibleForTesting
        public static Integer d;

        /* renamed from: a  reason: collision with root package name */
        public final View f11333a;
        public final ArrayList b = new ArrayList();
        @Nullable
        public ViewTreeObserver$OnPreDrawListenerC0515a c;

        /* compiled from: ViewTarget.java */
        /* renamed from: com.oplus.aiunit.vision.vmn$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC0515a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a  reason: collision with root package name */
            public final WeakReference<a> f11334a;

            public ViewTreeObserver$OnPreDrawListenerC0515a(@NonNull a aVar) {
                this.f11334a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                boolean z;
                boolean z2;
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f11334a.get();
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
                            ViewTreeObserver viewTreeObserver = aVar.f11333a.getViewTreeObserver();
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
            this.f11333a = view;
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
            View view = this.f11333a;
            if (view.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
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
            View view = this.f11333a;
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
            View view = this.f11333a;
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

    public vmn(@NonNull T t) {
        im5.b(t);
        this.f11332a = t;
        this.b = new a(t);
    }

    @Override // com.oplus.aiunit.vision.osl
    @Nullable
    public final mui a() {
        Object tag = this.f11332a.getTag(c);
        if (tag == null) {
            return null;
        }
        if (tag instanceof mui) {
            return (mui) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void b(@Nullable mui mui) {
        this.f11332a.setTag(c, mui);
    }

    @Override // com.oplus.aiunit.vision.osl
    @CallSuper
    public void c(@Nullable Drawable drawable) {
        a aVar = this.b;
        ViewTreeObserver viewTreeObserver = aVar.f11333a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(aVar.c);
        }
        aVar.c = null;
        aVar.b.clear();
    }

    @Override // com.oplus.aiunit.vision.osl
    @CallSuper
    public final void f(@NonNull ctk ctk) {
        this.b.b.remove(ctk);
    }

    @Override // com.oplus.aiunit.vision.osl
    @CallSuper
    public final void j(@NonNull ctk ctk) {
        boolean z;
        boolean z2;
        a aVar = this.b;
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
            ViewTreeObserver viewTreeObserver = aVar.f11333a.getViewTreeObserver();
            a.ViewTreeObserver$OnPreDrawListenerC0515a aVar2 = new a.ViewTreeObserver$OnPreDrawListenerC0515a(aVar);
            aVar.c = aVar2;
            viewTreeObserver.addOnPreDrawListener(aVar2);
        }
    }

    public final String toString() {
        return "Target for: " + this.f11332a;
    }
}
