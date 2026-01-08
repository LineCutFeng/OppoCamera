package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.tii;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FixedInsidePresentationTransformStrategy.kt */
/* loaded from: classes8.dex */
public final class e28 implements PresentationTransformStrategy {

    /* renamed from: a  reason: collision with root package name */
    public Function0<ipm> f3518a;

    public e28() {
        Configs.PresentationView presentationView = Configs.PresentationView.DetailView;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void b(Configs.PresentationView presentationView) {
        Intrinsics.checkNotNullParameter(presentationView, "<set-?>");
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void c(tii tii, k38 k38, k38 k382, g38 g38) {
        Intrinsics.checkNotNullParameter(tii, "constraintArea");
        Intrinsics.checkNotNullParameter(k38, "containerSize");
        Intrinsics.checkNotNullParameter(k382, "contentSize");
        Intrinsics.checkNotNullParameter(g38, "outOperatingTransform");
        g38.s();
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void d(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void i(tii tii, k38 k38, k38 k382, g38 g38, boolean z) {
        Intrinsics.checkNotNullParameter(tii, "constraintArea");
        Intrinsics.checkNotNullParameter(k38, "containerSize");
        Intrinsics.checkNotNullParameter(k382, "contentSize");
        Intrinsics.checkNotNullParameter(g38, "outSnapbackTransform");
        LinkedList linkedList = tii.d;
        tii b = tii.b.b();
        try {
            b.q3(0.0f, 0.0f, k38.b(), k38.a());
            tii a2 = hnh.a(k382, b);
            LinkedList linkedList2 = g38.g;
            b = g38.a.a();
            b.s();
            b.a1(a2.m2(), a2.L1(), 1.0f);
            float[] fArr = a2.f8797a;
            b.L1(fArr[0], fArr[1], 0.0f);
            g38.s();
            g38.m(b);
            th = null;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final boolean j() {
        return false;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void k(Function0<ipm> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.f3518a = function0;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void l(MotionEvent motionEvent, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void e() {
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void f() {
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void a(float f, float f2) {
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void g(float f, float f2) {
    }
}
