package com.oplus.aiunit.vision;

/* compiled from: EncryptProtocol.java */
/* loaded from: classes10.dex */
public final class d87 implements x41<syi<tq4>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ abe f3159a;
    public final /* synthetic */ e87 b;

    public d87(e87 e87, v80 v80) {
        this.b = e87;
        this.f3159a = v80;
    }

    @Override // com.oplus.aiunit.vision.x41
    public final void onFailed(int i, String str) {
        abe abe = this.f3159a;
        if (abe != null) {
            abe.onError(i, str);
        }
        kg8.n("EncryptProtocol", "onFailed. code = " + i + ", msg = " + str);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.x41
    public final void onSuccess(syi<tq4> syi) {
        syi<tq4> syi2 = syi;
        abe abe = this.f3159a;
        if (syi2 == null) {
            kg8.n("EncryptProtocol", "responseData is null.");
            if (abe != null) {
                abe.onError(1025, null);
                return;
            }
            return;
        }
        if (!this.b.d(syi2.a())) {
            if (abe != null) {
                abe.onError(1025, null);
            }
        } else if (abe != null) {
            abe.onSuccess();
        }
    }
}
