package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.gallery.business_lib.api.IMediaDBSyncDM;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecoveryAIData.kt */
/* loaded from: classes9.dex */
public final class lii implements sae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IMediaDBSyncDM f6786a;
    public final /* synthetic */ nk1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ jii d;
    public final /* synthetic */ Context e;

    public lii(IMediaDBSyncDM iMediaDBSyncDM, nk1 nk1, String str, jii jii, Application application) {
        this.f6786a = iMediaDBSyncDM;
        this.b = nk1;
        this.c = str;
        this.d = jii;
        this.e = application;
    }

    @Override // com.oplus.aiunit.vision.sae
    public final void a() {
        this.f6786a.n(this);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        nk1 nk1 = this.b;
        nk1.u(context, this.c);
        kg8.b("RecoveryAIData", 3, "execute result true");
        String g = nk1.g();
        this.d.getClass();
        jii.a(this.e, g, false, true);
    }

    @Override // com.oplus.aiunit.vision.sae
    public final void b() {
    }
}
