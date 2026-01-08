package com.oplus.aiunit.vision;

/* compiled from: BaseEmbeddingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class gp1 implements s9a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fp1 f4689a;

    public gp1(fp1 fp1) {
        this.f4689a = fp1;
    }

    @Override // com.oplus.aiunit.vision.s9a
    public final void onError(int i, String str) {
        kg8.l(this.f4689a.getTag(), 3, dl2.a("createEngine. code: ", i, ", msg: ", str), null);
    }
}
