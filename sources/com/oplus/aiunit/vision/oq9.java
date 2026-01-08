package com.oplus.aiunit.vision;

/* compiled from: HdrImageEditScene.kt */
/* loaded from: classes10.dex */
public final class oq9 extends agj {
    public final /* synthetic */ fq9 f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oq9(fq9 fq9, long j) {
        super(j);
        this.f = fq9;
    }

    @Override // com.oplus.aiunit.vision.agj
    public final void b() {
        Boolean bool;
        boolean z;
        StringBuilder sb = new StringBuilder("onBurnInWarn. ");
        fq9 fq9 = this.f;
        gr9 s = fq9.s();
        if (s != null) {
            bool = Boolean.valueOf(s.d);
        } else {
            bool = null;
        }
        sb.append(bool);
        kg8.b("HdrImageEditScene", 3, sb.toString());
        gr9 s2 = fq9.s();
        if (s2 == null || !s2.d) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            gr9 s3 = fq9.s();
            if (s3 != null) {
                s3.e = true;
            }
            tp9 tp9 = fq9.u;
            if (tp9 != null) {
                tp9.e(tp9, false, false, 3);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.agj
    public final boolean c() {
        boolean z;
        fq9 fq9 = this.f;
        gr9 s = fq9.s();
        boolean z2 = true;
        if (s == null || !s.d) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            gr9 s2 = fq9.s();
            if (s2 != null) {
                s2.e = false;
            }
            tp9 tp9 = fq9.u;
            if (tp9 != null) {
                tp9.e(tp9, true, false, 2);
            }
        } else {
            z2 = false;
        }
        u4c.a("onHighlightScreen. result ", z2, "HdrImageEditScene", 3);
        return z2;
    }
}
