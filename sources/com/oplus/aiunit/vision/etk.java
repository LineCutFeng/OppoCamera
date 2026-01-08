package com.oplus.aiunit.vision;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public abstract class etk {

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class c extends etk {

        /* renamed from: a  reason: collision with root package name */
        public final int f3843a;
        public final boolean b;
        public final int c;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public c(int r4) {
            /*
                r3 = this;
                r0 = r4 & 2
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L_0x0008
                r0 = r1
                goto L_0x0009
            L_0x0008:
                r0 = r2
            L_0x0009:
                r4 = r4 & 4
                if (r4 == 0) goto L_0x0011
                int r2 = com.oplus.aiunit.vision.m6m.d(r2)
            L_0x0011:
                r3.<init>(r1, r2)
                r3.f3843a = r1
                r3.b = r0
                r3.c = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.etk.c.<init>(int):void");
        }

        @Override // com.oplus.aiunit.vision.etk
        public final int a() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.etk
        public final int b() {
            return this.f3843a;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f3843a == (cVar = (c) obj).f3843a && this.b == cVar.b && this.c == cVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + rd5.a(this.b, Integer.hashCode(this.f3843a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MicroThumb(type=");
            sb.append(this.f3843a);
            sb.append(", isSquareStyle=");
            sb.append(this.b);
            sb.append(", thumbnailType=");
            return kj1.a(sb, this.c, ')');
        }
    }

    public etk(int i, int i2) {
    }

    public abstract int a();

    public abstract int b();

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends etk {

        /* renamed from: a  reason: collision with root package name */
        public final int f3841a;
        public final int b;

        public /* synthetic */ a() {
            this(m6m.b());
        }

        @Override // com.oplus.aiunit.vision.etk
        public final int a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.etk
        public final int b() {
            return this.f3841a;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f3841a == (aVar = (a) obj).f3841a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f3841a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FullResolution(type=");
            sb.append(this.f3841a);
            sb.append(", thumbnailType=");
            return kj1.a(sb, this.b, ')');
        }

        public a(int i) {
            super(5, i);
            this.f3841a = 5;
            this.b = i;
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends etk {

        /* renamed from: a  reason: collision with root package name */
        public final int f3842a;
        public final int b;

        public /* synthetic */ b(int i) {
            this(i, m6m.b());
        }

        @Override // com.oplus.aiunit.vision.etk
        public final int a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.etk
        public final int b() {
            return this.f3842a;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f3842a == (bVar = (b) obj).f3842a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f3842a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FullThumb(type=");
            sb.append(this.f3842a);
            sb.append(", thumbnailType=");
            return kj1.a(sb, this.b, ')');
        }

        public b(int i, int i2) {
            super(i, i2);
            this.f3842a = i;
            this.b = i2;
        }
    }
}
