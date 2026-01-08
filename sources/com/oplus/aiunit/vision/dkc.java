package com.oplus.aiunit.vision;

import org.apache.commons.codec.language.bm.Rule;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class dkc implements yda, bkl, Rule.RPattern {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f3313a;

    public /* synthetic */ dkc(String str) {
        this.f3313a = str;
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return lda.b("cpc close: ", this.f3313a);
    }

    @Override // com.oplus.aiunit.vision.yda
    public final void i() {
        kg8.I("MediaExpandParser", "isWatermarkPhoto crash file =" + que.b.a(this.f3313a));
    }

    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
    public final boolean isMatch(CharSequence charSequence) {
        return Rule.startsWith(charSequence, this.f3313a);
    }
}
