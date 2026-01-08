package com.oplus.aiunit.vision;

/* compiled from: PhotoDetailsConstants.kt */
/* loaded from: classes7.dex */
public interface gof {

    /* compiled from: PhotoDetailsConstants.kt */
    /* loaded from: classes7.dex */
    public static final class a implements gof {

        /* renamed from: a  reason: collision with root package name */
        public final int f4681a;

        public a(int i) {
            this.f4681a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f4681a == ((a) obj).f4681a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f4681a);
        }

        public final String toString() {
            return kj1.a(new StringBuilder("FormatType(type="), this.f4681a, ')');
        }
    }

    /* compiled from: PhotoDetailsConstants.kt */
    /* loaded from: classes7.dex */
    public static final class b implements gof {

        /* renamed from: a  reason: collision with root package name */
        public final int f4682a;

        public b(int i) {
            this.f4682a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f4682a == ((b) obj).f4682a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f4682a);
        }

        public final String toString() {
            return kj1.a(new StringBuilder("SpecialTag(type="), this.f4682a, ')');
        }
    }
}
