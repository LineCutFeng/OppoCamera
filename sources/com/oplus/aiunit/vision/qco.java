package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Process;
import com.oplus.ocs.base.common.api.NewAuthenticateCustomer;
import com.oplus.ocs.base.common.api.d;

/* loaded from: classes11.dex */
public final class qco implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NewAuthenticateCustomer f8927a;

    public qco(NewAuthenticateCustomer newAuthenticateCustomer) {
        this.f8927a = newAuthenticateCustomer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NewAuthenticateCustomer newAuthenticateCustomer = this.f8927a;
        newAuthenticateCustomer.getClass();
        Context context = newAuthenticateCustomer.c;
        new c8b(context, context.getPackageName(), newAuthenticateCustomer.d, Process.myPid(), newAuthenticateCustomer.g, new d(newAuthenticateCustomer)).connect();
    }
}
