package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$string;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SynergyTouchInterceptor.kt */
/* loaded from: classes8.dex */
public final class nol {

    /* renamed from: a  reason: collision with root package name */
    public final Function2<Float, Float, Set<fue>> f7686a;
    public float b;
    public float c;
    public final int d;
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, ? extends java.util.Set<com.oplus.aiunit.vision.fue>> */
    /* JADX WARN: Multi-variable type inference failed */
    public nol(Function2<? super Float, ? super Float, ? extends Set<fue>> function2) {
        Intrinsics.checkNotNullParameter(function2, "selectedPathsGetter");
        this.f7686a = function2;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.d = context.getResources().getDimensionPixelSize(R$dimen.business_synergy_drag_slop);
    }

    public final boolean a(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        boolean b = e01.n().b(motionEvent);
        this.g = b;
        boolean z = false;
        if (b) {
            this.b = motionEvent.getX();
            this.c = motionEvent.getY();
            return false;
        } else if (!e01.n().d(motionEvent)) {
            return false;
        } else {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.e = false;
                this.f = false;
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
            } else if (action == 2 && !this.e) {
                float abs = Math.abs(motionEvent.getX() - this.b);
                float abs2 = Math.abs(motionEvent.getY() - this.c);
                if (((float) Math.sqrt((double) ((abs2 * abs2) + (abs * abs)))) > ((float) this.d)) {
                    this.e = true;
                    Set<fue> invoke = this.f7686a.invoke(Float.valueOf(this.b), Float.valueOf(this.c));
                    if (invoke == null || invoke.isEmpty()) {
                        z = true;
                    }
                    if (!z) {
                        e01.n().a(invoke);
                        this.f = true;
                    }
                }
            }
            return this.f;
        }
    }

    public final boolean b() {
        if (!this.g) {
            return false;
        }
        if (!e01.n().c()) {
            kim.g(R$string.main_multi_screen_service_initializing);
            return true;
        }
        Set<fue> invoke = this.f7686a.invoke(Float.valueOf(this.b), Float.valueOf(this.c));
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (!zu5.a(invoke.size(), context)) {
            kg8.e("SynergyTouchInterceptor", "onInterceptLongPressEvent, Exceeded the limit of number of shares!", null);
            return true;
        }
        if (!invoke.isEmpty()) {
            e01.n().a(invoke);
        }
        return true;
    }
}
