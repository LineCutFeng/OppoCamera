package com.oplus.aiunit.vision;

/* compiled from: Frame.kt */
/* loaded from: classes8.dex */
public abstract class rb8 {

    /* compiled from: Frame.kt */
    /* loaded from: classes8.dex */
    public static final class a extends rb8 {

        /* renamed from: a  reason: collision with root package name */
        public static final a f9356a = new a();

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
            return -840797517;
        }

        public final String toString() {
            return "CPU";
        }
    }

    /* compiled from: Frame.kt */
    /* loaded from: classes8.dex */
    public static final class b extends rb8 {

        /* renamed from: a  reason: collision with root package name */
        public static final b f9357a = new b();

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
            return -840793673;
        }

        public final String toString() {
            return "GPU";
        }
    }
}
