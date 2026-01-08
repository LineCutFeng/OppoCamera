package com.oplus.aiunit.vision;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class rbf extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCastingSection f9359a;

    public rbf(PhotoCastingSection photoCastingSection) {
        this.f9359a = photoCastingSection;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        PhotoCastingSection photoCastingSection = this.f9359a;
        photoCastingSection.getClass();
        photoCastingSection.f = -f2;
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
