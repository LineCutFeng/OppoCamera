package com.oplus.aiunit.vision;

/* compiled from: AiRepairEditor.java */
/* loaded from: classes10.dex */
public final class v80 implements abe {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zae f11129a;

    public v80(zae zae) {
        this.f11129a = zae;
    }

    @Override // com.oplus.aiunit.vision.abe
    public final void onError(int i, String str) {
        this.f11129a.onFail(i, str);
    }

    @Override // com.oplus.aiunit.vision.abe
    public final void onSuccess() {
        this.f11129a.onFinish(null);
    }
}
