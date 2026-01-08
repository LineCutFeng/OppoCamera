package com.oplus.aiunit.vision;

/* compiled from: WatermarkDownloadAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class xpn implements x41<z2j> {

    /* renamed from: a  reason: collision with root package name */
    public final x41<z2j> f12222a;

    public xpn(fqn fqn) {
        this.f12222a = fqn;
    }

    @Override // com.oplus.aiunit.vision.x41
    public final void onFailed(int i, String str) {
        x41<z2j> x41 = this.f12222a;
        if (x41 != null) {
            x41.onFailed(i, str);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.x41
    public final void onSuccess(z2j z2j) {
        z2j z2j2 = z2j;
        x41<z2j> x41 = this.f12222a;
        if (x41 != null) {
            x41.onSuccess(z2j2);
        }
    }
}
