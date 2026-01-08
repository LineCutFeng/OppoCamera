package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlideDownEvent.kt */
/* loaded from: classes9.dex */
public abstract class z {

    /* compiled from: SlideDownEvent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends z {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14450a = new a();
    }

    /* compiled from: SlideDownEvent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends z {

        /* renamed from: a  reason: collision with root package name */
        public static final b f14451a = new b();
    }

    /* compiled from: SlideDownEvent.kt */
    /* loaded from: classes9.dex */
    public static final class c extends z {

        /* renamed from: a  reason: collision with root package name */
        public final MotionEvent f14452a;
        public final MotionEvent b;

        public c(MotionEvent motionEvent, MotionEvent motionEvent2) {
            Intrinsics.checkNotNullParameter(motionEvent, "eventStart");
            Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
            this.f14452a = motionEvent;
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
            if (Intrinsics.areEqual(this.f14452a, cVar.f14452a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f14452a.hashCode() * 31);
        }

        public final String toString() {
            return "SlidingDown(eventStart=" + this.f14452a + ", eventEnd=" + this.b + ')';
        }
    }
}
