package com.oplus.aiunit.vision;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EdrUtilsWrapper.kt */
/* loaded from: classes6.dex */
public abstract class px6 {

    /* compiled from: EdrUtilsWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends px6 {

        /* renamed from: a  reason: collision with root package name */
        public static final a f8727a = new a();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return true;
        }

        public final int hashCode() {
            return 437132607;
        }

        public final String toString() {
            return "FORCE_UPDATE_IMMEDIATELY";
        }
    }

    /* compiled from: EdrUtilsWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class b extends px6 {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<View> f8728a;
        public final long b;

        public b(WeakReference<View> weakReference, long j) {
            Intrinsics.checkNotNullParameter(weakReference, "viewRef");
            this.f8728a = weakReference;
            this.b = j;
        }

        public final long a() {
            return this.b;
        }

        public final WeakReference<View> b() {
            return this.f8728a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f8728a, bVar.f8728a) && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (this.f8728a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FrameSync(viewRef=");
            sb.append(this.f8728a);
            sb.append(", frameNumber=");
            return mu7.a(sb, this.b, ')');
        }
    }

    /* compiled from: EdrUtilsWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class c extends px6 {

        /* renamed from: a  reason: collision with root package name */
        public static final c f8729a = new c();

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
            return -1309858021;
        }

        public final String toString() {
            return "IMMEDIATELY";
        }
    }

    /* compiled from: EdrUtilsWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class d extends px6 {

        /* renamed from: a  reason: collision with root package name */
        public static final d f8730a = new d();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return true;
        }

        public final int hashCode() {
            return -311653477;
        }

        public final String toString() {
            return "NONE";
        }
    }

    /* compiled from: EdrUtilsWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class e extends px6 {

        /* renamed from: a  reason: collision with root package name */
        public static final e f8731a = new e();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return true;
        }

        public final int hashCode() {
            return 2125186145;
        }

        public final String toString() {
            return "ON_DRAW";
        }
    }
}
