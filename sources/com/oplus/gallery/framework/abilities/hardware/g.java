package com.oplus.gallery.framework.abilities.hardware;

import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.h9f;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IHardwareAbility.kt */
/* loaded from: classes9.dex */
public interface g {

    /* compiled from: IHardwareAbility.kt */
    /* loaded from: classes9.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f14149a;

        /* compiled from: IHardwareAbility.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.hardware.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0793a extends a {
            public static final C0793a b = new C0793a();

            public C0793a() {
                super(1);
            }
        }

        /* compiled from: IHardwareAbility.kt */
        /* loaded from: classes9.dex */
        public static final class b extends a {
            public static final b b = new b();

            public b() {
                super(3);
            }
        }

        /* compiled from: IHardwareAbility.kt */
        /* loaded from: classes9.dex */
        public static final class c extends a {
            public static final c b = new c();

            public c() {
                super(0);
            }
        }

        /* compiled from: IHardwareAbility.kt */
        /* loaded from: classes9.dex */
        public static final class d extends a {
        }

        /* compiled from: IHardwareAbility.kt */
        /* loaded from: classes9.dex */
        public static final class e extends a {
            public static final e b = new e();

            public e() {
                super(2);
            }
        }

        public a(int i) {
            this.f14149a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14149a == ((a) obj).f14149a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return getClass().hashCode();
        }

        public final String toString() {
            if (Intrinsics.areEqual(this, c.b)) {
                return "NormalMode";
            }
            if (Intrinsics.areEqual(this, C0793a.b)) {
                return "LegacyPowerSaveMode";
            }
            if (Intrinsics.areEqual(this, b.b)) {
                return "MixPowerSaveMode";
            }
            if (Intrinsics.areEqual(this, e.b)) {
                return "SuperPowerSaveMode";
            }
            return "Mode: " + this.f14149a;
        }
    }

    /* compiled from: IHardwareAbility.kt */
    /* loaded from: classes9.dex */
    public interface b {
        @MainThread
        void a(a aVar);
    }

    void a(h9f h9f);

    void b(boolean z);

    void c(h9f h9f);

    a d();
}
