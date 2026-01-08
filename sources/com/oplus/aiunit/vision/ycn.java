package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEdgeEffect.kt */
/* loaded from: classes10.dex */
public interface ycn {

    /* compiled from: VideoEdgeEffect.kt */
    /* loaded from: classes10.dex */
    public static final class a implements ycn {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f12499a = false;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f12499a == ((a) obj).f12499a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f12499a);
        }

        public final String toString() {
            return lg2.c(new StringBuilder("EnableEdgeEffect(enable="), this.f12499a, ')');
        }
    }

    /* compiled from: VideoEdgeEffect.kt */
    /* loaded from: classes10.dex */
    public static final class b implements ycn {

        /* renamed from: a  reason: collision with root package name */
        public final float f12500a;

        public b(float f) {
            this.f12500a = f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && Float.compare(this.f12500a, ((b) obj).f12500a) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.f12500a);
        }

        public final String toString() {
            return tue.b(new StringBuilder("RemoveFuzzyEdge(displayPercent="), this.f12500a, ')');
        }
    }

    /* compiled from: VideoEdgeEffect.kt */
    /* loaded from: classes10.dex */
    public static final class c implements ycn {

        /* renamed from: a  reason: collision with root package name */
        public static final c f12501a = new c();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return true;
        }

        public final int hashCode() {
            return 708384075;
        }

        public final String toString() {
            return "ResetToDefault";
        }
    }

    /* compiled from: VideoEdgeEffect.kt */
    /* loaded from: classes10.dex */
    public static final class d implements ycn {

        /* renamed from: a  reason: collision with root package name */
        public final RectF f12502a;
        public final float b;

        public d(RectF rectF, float f) {
            this.f12502a = rectF;
            this.b = f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f12502a, dVar.f12502a) && Float.compare(this.b, dVar.b) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            RectF rectF = this.f12502a;
            if (rectF == null) {
                i = 0;
            } else {
                i = rectF.hashCode();
            }
            return Float.hashCode(this.b) + (i * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ScaleContent(contentRect=");
            sb.append(this.f12502a);
            sb.append(", scale=");
            return tue.b(sb, this.b, ')');
        }
    }
}
