package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.tfg;
import com.oplus.aiunit.vision.ygc;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMotionCallback.kt */
/* loaded from: classes10.dex */
public class kng implements tfg {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoPager f6394a;

    /* compiled from: PhotoMotionCallback.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;
        final /* synthetic */ kng this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, kng kng) {
            super(0);
            this.$slot = i;
            this.this$0 = kng;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSwipeInterrupting] slot: " + this.$slot + " set isUserInputEnabled as " + this.this$0.f6394a.m();
        }
    }

    /* compiled from: PhotoMotionCallback.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;
        final /* synthetic */ kng this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, kng kng) {
            super(0);
            this.$slot = i;
            this.this$0 = kng;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSwipeInterrupting] slot: " + this.$slot + " set isUserInputEnabled as " + this.this$0.f6394a.m() + " ignored, current focus is " + this.this$0.f6394a.getCurrentSelection() + " and isUserInputEnabled is " + this.this$0.f6394a.m();
        }
    }

    public kng(PhotoPager photoPager) {
        Intrinsics.checkNotNullParameter(photoPager, "pager");
        this.f6394a = photoPager;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean a() {
        return this instanceof CShotPagerSection.a;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean b(int i, ky8 ky8) {
        Intrinsics.checkNotNullParameter(ky8, "animControl");
        if (this.f6394a.getCurrentSelection() == i) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean e(int i) {
        if (this.f6394a.getCurrentSelection() == i) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public void f(int i, tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean g(int i) {
        if (this.f6394a.getCurrentSelection() == i) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean h(int i, tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
        if (this.f6394a.getCurrentSelection() == i) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean i(int i, boolean z) {
        PhotoPager photoPager = this.f6394a;
        if (photoPager.getCurrentSelection() == i) {
            photoPager.setUserInputEnabled(!z);
            n85.b("PhotoPagerMotionCallback", new a(i, this));
        } else {
            n85.b("PhotoPagerMotionCallback", new b(i, this));
        }
        return k();
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean j(int i, tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
        if (this.f6394a.getCurrentSelection() == i) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean k() {
        return !this.f6394a.m();
    }

    @Override // com.oplus.aiunit.vision.tfg
    public void l(int i, tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean m(int i, ky8 ky8, float f, float f2) {
        Intrinsics.checkNotNullParameter(ky8, "animControl");
        if (this.f6394a.getCurrentSelection() == i) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public boolean n(int i, ky8 ky8, float f, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(ky8, "animControl");
        if (this.f6394a.getCurrentSelection() == i) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public ygc.a o(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
        Intrinsics.checkNotNullParameter(motionEvent, "eventStart");
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        Intrinsics.checkNotNullParameter(aVar, "axisDistance");
        ygc.a aVar2 = ygc.f;
        Intrinsics.checkNotNullExpressionValue(aVar2, "emptyMatrix()");
        return aVar2;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public ygc.a q(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
        Intrinsics.checkNotNullParameter(motionEvent, "eventStart");
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        Intrinsics.checkNotNullParameter(aVar, "axisDistance");
        ygc.a aVar2 = ygc.f;
        Intrinsics.checkNotNullExpressionValue(aVar2, "emptyMatrix()");
        return aVar2;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final void c() {
    }

    @Override // com.oplus.aiunit.vision.tfg
    public void p(int i) {
    }

    @Override // com.oplus.aiunit.vision.tfg
    public void d(float f, int i) {
    }
}
