package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlideUpEvent.kt */
/* loaded from: classes9.dex */
public abstract class a0 {

    /* compiled from: SlideUpEvent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends a0 {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14445a = new a();
    }

    /* compiled from: SlideUpEvent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends a0 {

        /* renamed from: a  reason: collision with root package name */
        public static final b f14446a = new b();
    }

    /* compiled from: SlideUpEvent.kt */
    /* loaded from: classes9.dex */
    public static final class c extends a0 {

        /* renamed from: a  reason: collision with root package name */
        public final MotionEvent f14447a;
        public final MotionEvent b;

        public c(MotionEvent motionEvent, MotionEvent motionEvent2) {
            Intrinsics.checkNotNullParameter(motionEvent, "eventStart");
            Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
            this.f14447a = motionEvent;
            this.b = motionEvent2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f14447a, cVar.f14447a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f14447a.hashCode() * 31);
        }

        public final String toString() {
            return "SlidingUp(eventStart=" + this.f14447a + ", eventEnd=" + this.b + ')';
        }
    }
}
