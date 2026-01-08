package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.rn;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveCoverProXDRInterceptors.kt */
/* loaded from: classes10.dex */
public final class zwd implements rn.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ axd f13169a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public zwd(axd axd, zfi zfi) {
        this.f13169a = axd;
        this.b = zfi;
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void c(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        this.f13169a.c(this.b);
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onProgress(int i) {
        axd axd = this.f13169a;
        if (!axd.b && axd.c != i) {
            axd.c = i;
            axd.f2132a.invoke(new NotificationAction.g(null, null, true, i, null, null, null, 115));
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onSuccess() {
        axd axd = this.f13169a;
        if (!axd.b) {
            kg8.b("ModelDownloadInterceptor", 3, "[downloadSuccess]");
            jxd.e = null;
            axd.b();
            axd.f2132a.invoke(new NotificationAction.g(null, null, false, 0, null, null, null, 123));
            hca.a<Bundle, Unit> aVar = this.b;
            aVar.a(aVar.getParam());
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onCancel() {
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onStart() {
    }
}
