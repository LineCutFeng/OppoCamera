package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: GalleryScanMonitor.kt */
/* loaded from: classes9.dex */
public final class zm8 extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f13056a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zm8(Context context, Handler handler) {
        super(handler);
        this.f13056a = context;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        an8.b(this.f13056a);
    }
}
