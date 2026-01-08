package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.toolkits.callback.RequestCallback;
import com.oplus.aiunit.vision.uh;

/* compiled from: AIUnitDownloadAbility.kt */
/* loaded from: classes9.dex */
public final class hh implements RequestCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dh f5061a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ x1a c;
    public final /* synthetic */ kh d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ jh g;

    public hh(dh dhVar, Context context, x1a x1a, kh khVar, boolean z, boolean z2, uh.a aVar) {
        this.f5061a = dhVar;
        this.b = context;
        this.c = x1a;
        this.d = khVar;
        this.e = z;
        this.f = z2;
        this.g = aVar;
    }

    @Override // com.oplus.aiunit.toolkits.callback.RequestCallback
    public final void onResult(int i) {
        kg8.e("AIUnitDownloadAbility", "[resultCode:" + i + ']', null);
        this.f5061a.Y0(this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
