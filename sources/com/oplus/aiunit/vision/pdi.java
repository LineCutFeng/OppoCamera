package com.oplus.aiunit.vision;

/* compiled from: QuickSortSet.java */
/* loaded from: classes8.dex */
public final class pdi {

    /* renamed from: a  reason: collision with root package name */
    public a f8447a;
    public a b;
    public int c = 0;

    /* compiled from: QuickSortSet.java */
    /* loaded from: classes8.dex */
    public static class a implements Comparable<a> {

        /* renamed from: a  reason: collision with root package name */
        public a f8448a;
        public a b;
        public final kmb c;

        public a(kmb kmb) {
            this.c = kmb;
        }

        public final int a() {
            kmb kmb = this.c;
            return kmb.f6382a + kmb.b;
        }

        public final int b() {
            kmb kmb = this.c;
            return kmb.f6382a + kmb.b + kmb.c;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            return this.c.compareTo(aVar.c);
        }

        public final String d() {
            String str = this.c.d;
            if (str == null) {
                return "";
            }
            return str;
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (!(obj instanceof a) || this.c.compareTo(((a) obj).c) != 0) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            return super.hashCode();
        }
    }
}
