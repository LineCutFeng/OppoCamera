package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.tfg;
import com.oplus.aiunit.vision.ygc;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMotionCallback.kt */
/* loaded from: classes10.dex */
public final class e8d implements tfg {

    /* renamed from: a  reason: collision with root package name */
    public static final e8d f3580a = new e8d();

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean a() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean b(int i, ky8 ky8) {
        Intrinsics.checkNotNullParameter(ky8, "animControl");
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean e(int i) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final void f(int i, tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean g(int i) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean h(int i, tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
        return true;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean i(int i, boolean z) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean j(int i, tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean k() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final void l(int i, tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean m(int i, ky8 ky8, float f, float f2) {
        Intrinsics.checkNotNullParameter(ky8, "animControl");
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final boolean n(int i, ky8 ky8, float f, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(ky8, "animControl");
        return false;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final ygc.a o(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar) {
        Intrinsics.checkNotNullParameter(tx0, "animControl");
        Intrinsics.checkNotNullParameter(motionEvent, "eventStart");
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        Intrinsics.checkNotNullParameter(aVar, "axisDistance");
        ygc.a aVar2 = ygc.f;
        Intrinsics.checkNotNullExpressionValue(aVar2, "emptyMatrix()");
        return aVar2;
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final ygc.a q(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar) {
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
    public final void p(int i) {
    }

    @Override // com.oplus.aiunit.vision.tfg
    public final void d(float f, int i) {
    }
}
