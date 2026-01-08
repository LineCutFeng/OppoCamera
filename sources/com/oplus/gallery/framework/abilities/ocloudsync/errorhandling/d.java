package com.oplus.gallery.framework.abilities.ocloudsync.errorhandling;

import com.oplus.aiunit.vision.mu7;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ErrorHandlingStrategy.kt */
/* loaded from: classes9.dex */
public abstract class d {

    /* compiled from: ErrorHandlingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14187a = new a();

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
            return -544822177;
        }

        public final String toString() {
            return "Continue";
        }
    }

    /* compiled from: ErrorHandlingStrategy.kt */
    /* loaded from: classes9.dex */
    public static abstract class b {

        /* compiled from: ErrorHandlingStrategy.kt */
        /* loaded from: classes9.dex */
        public static final class a extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14188a = new a();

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
                return 148225844;
            }

            public final String toString() {
                return "DynamicDelay";
            }
        }

        /* compiled from: ErrorHandlingStrategy.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.errorhandling.d$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0800b extends b {

            /* renamed from: a  reason: collision with root package name */
            public final long f14189a;

            public C0800b(long j) {
                this.f14189a = j;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0800b) && this.f14189a == ((C0800b) obj).f14189a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Long.hashCode(this.f14189a);
            }

            public final String toString() {
                return mu7.a(new StringBuilder("FixedDelay(delay="), this.f14189a, ')');
            }
        }
    }

    /* compiled from: ErrorHandlingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends d {

        /* renamed from: a  reason: collision with root package name */
        public final b f14190a;

        public c(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "delayStrategy");
            this.f14190a = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && Intrinsics.areEqual(this.f14190a, ((c) obj).f14190a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f14190a.hashCode();
        }

        public final String toString() {
            return "Retry(delayStrategy=" + this.f14190a + ')';
        }
    }

    /* compiled from: ErrorHandlingStrategy.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.errorhandling.d$d  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0801d extends d {

        /* renamed from: a  reason: collision with root package name */
        public static final C0801d f14191a = new C0801d();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0801d)) {
                return false;
            }
            C0801d dVar = (C0801d) obj;
            return true;
        }

        public final int hashCode() {
            return -403692614;
        }

        public final String toString() {
            return "Stop";
        }
    }
}
