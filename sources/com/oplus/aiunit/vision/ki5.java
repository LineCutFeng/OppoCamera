package com.oplus.aiunit.vision;

/* compiled from: DiffEvent.kt */
/* loaded from: classes9.dex */
public abstract class ki5 {

    /* compiled from: DiffEvent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ki5 {

        /* renamed from: a  reason: collision with root package name */
        public final int f6327a;
        public final int b;

        public a(int i, int i2) {
            this.f6327a = i;
            this.b = i2;
        }

        @Override // com.oplus.aiunit.vision.ki5
        public final ki5 a(int i) {
            return new a(this.f6327a + i, this.b);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f6327a == (aVar = (a) obj).f6327a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f6327a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AddEvent(start=");
            sb.append(this.f6327a);
            sb.append(", count=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: DiffEvent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends ki5 {

        /* renamed from: a  reason: collision with root package name */
        public final int f6328a;
        public final int b;

        public b(int i, int i2) {
            this.f6328a = i;
            this.b = i2;
        }

        @Override // com.oplus.aiunit.vision.ki5
        public final ki5 a(int i) {
            return new b(this.f6328a + i, this.b);
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f6328a == (bVar = (b) obj).f6328a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f6328a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChangeEvent(start=");
            sb.append(this.f6328a);
            sb.append(", count=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: DiffEvent.kt */
    /* loaded from: classes9.dex */
    public static final class c extends ki5 {

        /* renamed from: a  reason: collision with root package name */
        public final int f6329a;
        public final int b;

        public c(int i, int i2) {
            this.f6329a = i;
            this.b = i2;
        }

        @Override // com.oplus.aiunit.vision.ki5
        public final ki5 a(int i) {
            return new c(this.f6329a + i, this.b + i);
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f6329a == (cVar = (c) obj).f6329a && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f6329a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MoveEvent(from=");
            sb.append(this.f6329a);
            sb.append(", to=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: DiffEvent.kt */
    /* loaded from: classes9.dex */
    public static final class d extends ki5 {

        /* renamed from: a  reason: collision with root package name */
        public final int f6330a;
        public final int b;

        public d(int i, int i2) {
            this.f6330a = i;
            this.b = i2;
        }

        @Override // com.oplus.aiunit.vision.ki5
        public final ki5 a(int i) {
            return new d(this.f6330a + i, this.b);
        }

        public final boolean equals(Object obj) {
            d dVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.f6330a == (dVar = (d) obj).f6330a && this.b == dVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f6330a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RemoveEvent(start=");
            sb.append(this.f6330a);
            sb.append(", count=");
            return kj1.a(sb, this.b, ')');
        }
    }

    public abstract ki5 a(int i);
}
