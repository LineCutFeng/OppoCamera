package com.oplus.aiunit.vision;

/* compiled from: MultiModalEngineProxy.java */
/* loaded from: classes7.dex */
public final class wbd {

    /* renamed from: a  reason: collision with root package name */
    public vda f11633a;
    public pma b;
    public float c = 1.0f;
    public final ubd d = new ubd(this);
    public final vbd e = new vbd(this);

    /* compiled from: MultiModalEngineProxy.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final wbd f11634a = new wbd();
    }

    public final Float a() {
        vda vda;
        long currentTimeMillis = System.currentTimeMillis();
        float f = 1.0f;
        if (this.c == 1.0f && (vda = this.f11633a) != null) {
            if (vda.h() != null) {
                f = this.f11633a.h().floatValue();
            }
            this.c = f;
        }
        yzb.a("MultiModalEngineProxy", "[getThreshold] mMultiModalThreshold: " + this.c + ", cost time: " + yzb.f(currentTimeMillis));
        return Float.valueOf(this.c);
    }
}
