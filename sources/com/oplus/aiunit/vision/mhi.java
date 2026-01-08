package com.oplus.aiunit.vision;

/* compiled from: RecordsSolution.kt */
/* loaded from: classes8.dex */
public final class mhi implements za7 {

    /* renamed from: a  reason: collision with root package name */
    public final pb7 f7188a;
    public final a b = new a(this);

    /* compiled from: RecordsSolution.kt */
    /* loaded from: classes8.dex */
    public static final class a extends unb<vn4> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ mhi f7189a;

        public a(mhi mhi) {
            this.f7189a = mhi;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.unb
        public final vn4 a(int i) {
            return new lhi(this.f7189a, i);
        }

        @Override // com.oplus.aiunit.vision.unb
        public final int b() {
            return this.f7189a.f7188a.c.size();
        }
    }

    public mhi(nhi nhi, int i) {
        this.f7188a = nhi.f7603a.e.get(i);
    }

    @Override // com.oplus.aiunit.vision.za7
    public final a b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.za7
    public final String getId() {
        return this.f7188a.f8414a;
    }

    @Override // com.oplus.aiunit.vision.za7
    public final String getParent() {
        return this.f7188a.b;
    }
}
