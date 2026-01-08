package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: GestureRecognizer.java */
/* loaded from: classes9.dex */
public final class jy8 implements l9e {

    /* renamed from: a  reason: collision with root package name */
    public final t5n f6090a;
    public final f0a b;
    public final GestureDetector c;
    public final kdj d;

    public jy8(Context context, l9e l9e) {
        this.f6090a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.f6090a = new t5n(l9e);
        this.b = new f0a(l9e);
        GestureDetector gestureDetector = new GestureDetector(context, l9e);
        this.c = gestureDetector;
        this.d = new kdj(l9e);
        gestureDetector.setOnDoubleTapListener(l9e);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0119, code lost:
        if (r2 != 4) goto L_0x0133;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x013f A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(android.view.MotionEvent r15) {
        /*
        // Method dump skipped, instructions count: 333
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jy8.a(android.view.MotionEvent):boolean");
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean g() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean o() {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
