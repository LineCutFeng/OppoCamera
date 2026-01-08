package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.oplus.gallery.photo_page.ui.section.photopagersection.a0;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class wpf extends Lambda implements Function0<GestureDetector> {
    final /* synthetic */ gqf this$0;

    /* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public final int f11807a;
        public final /* synthetic */ gqf b;

        public a(gqf gqf) {
            int i;
            this.b = gqf;
            Context context = gqf.f4703a;
            if (context != null) {
                i = ViewConfiguration.get(context).getScaledTouchSlop();
            } else {
                i = 0;
            }
            this.f11807a = i;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            float x = motionEvent.getX();
            gqf gqf = this.b;
            gqf.r = x;
            gqf.s = motionEvent.getY();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            float x = motionEvent2.getX();
            gqf gqf = this.b;
            float f3 = x - gqf.r;
            float y = motionEvent2.getY() - gqf.s;
            if (gqf.n) {
                boolean z = gqf.q;
                Function1<Boolean, Unit> function1 = gqf.f;
                if (z && y < 0.0f) {
                    gqf.p = true;
                    gqf.q = false;
                    function1.invoke(Boolean.TRUE);
                }
                if (gqf.p && y > 0.0f) {
                    gqf.p = false;
                    gqf.q = true;
                    function1.invoke(Boolean.FALSE);
                }
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            }
            float abs = Math.abs(f3);
            float f4 = (float) this.f11807a;
            if (abs > f4 || Math.abs(y) > f4) {
                if (Math.abs(f3) > Math.abs(y)) {
                    gqf.o = true;
                } else if (y > 0.0f) {
                    gqf.q = true;
                    if (!gqf.u) {
                        gqf.j.invoke((ypf) z.a.f14450a);
                    }
                } else {
                    gqf.p = true;
                    gqf.k.invoke((zpf) a0.a.f14445a);
                }
                gqf.n = true;
            }
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wpf(gqf gqf) {
        super(0);
        this.this$0 = gqf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final GestureDetector invoke() {
        return new GestureDetector(this.this$0.f4703a, new a(this.this$0));
    }
}
