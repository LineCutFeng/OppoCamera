package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimateInterpolator.kt */
/* loaded from: classes9.dex */
public interface jca {

    /* compiled from: AnimateInterpolator.kt */
    /* loaded from: classes9.dex */
    public static final class a implements jca {

        /* renamed from: a  reason: collision with root package name */
        public final Interpolator f5834a;
        public final long b;

        public a(long j, Interpolator interpolator) {
            Intrinsics.checkNotNullParameter(interpolator, "interpolator");
            this.f5834a = interpolator;
            this.b = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f5834a, aVar.f5834a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (this.f5834a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InterpolatorConfig(interpolator=");
            sb.append(this.f5834a);
            sb.append(", animateDuration=");
            return mu7.a(sb, this.b, ')');
        }
    }

    /* compiled from: AnimateInterpolator.kt */
    /* loaded from: classes9.dex */
    public static final class b implements jca {

        /* renamed from: a  reason: collision with root package name */
        public static final b f5835a = new b();
    }
}
