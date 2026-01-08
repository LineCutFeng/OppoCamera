package com.oplus.aiunit.vision;

import androidx.annotation.DrawableRes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MenuIcon.kt */
/* loaded from: classes9.dex */
public interface ywc {

    /* compiled from: MenuIcon.kt */
    /* loaded from: classes9.dex */
    public static final class a implements ywc {

        /* renamed from: a  reason: collision with root package name */
        public final String f12746a = "photo_menu_details_func_night.json";
        public final String b = "photo_menu_details_func_light.json";
        public final int c;

        public a(int i) {
            Intrinsics.checkNotNullParameter("photo_menu_details_func_night.json", "darkAsset");
            Intrinsics.checkNotNullParameter("photo_menu_details_func_light.json", "lightAsset");
            this.c = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f12746a, aVar.f12746a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + nl.b(this.b, this.f12746a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Lottie(darkAsset=");
            sb.append(this.f12746a);
            sb.append(", lightAsset=");
            sb.append(this.b);
            sb.append(", state=");
            return kj1.a(sb, this.c, ')');
        }
    }

    /* compiled from: MenuIcon.kt */
    /* loaded from: classes9.dex */
    public static final class b implements ywc {

        /* renamed from: a  reason: collision with root package name */
        public static final b f12747a = new b();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return true;
        }

        public final int hashCode() {
            return 68999073;
        }

        public final String toString() {
            return "NULL";
        }
    }

    /* compiled from: MenuIcon.kt */
    /* loaded from: classes9.dex */
    public static final class c implements ywc {

        /* renamed from: a  reason: collision with root package name */
        public final int f12748a;
        public final int b;

        public c(@DrawableRes int i, @DrawableRes int i2) {
            this.f12748a = i;
            this.b = i2;
        }

        public final int a(twc twc) {
            Intrinsics.checkNotNullParameter(twc, "theme");
            if (twc.b) {
                return this.b;
            }
            return this.f12748a;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f12748a == (cVar = (c) obj).f12748a && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f12748a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Static(darkIcon=");
            sb.append(this.f12748a);
            sb.append(", lightIcon=");
            return kj1.a(sb, this.b, ')');
        }
    }
}
