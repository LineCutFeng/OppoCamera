package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Process;
import com.oplus.ocs.base.common.api.AuthenticateCustomer;
import com.oplus.ocs.base.common.api.b;

/* loaded from: classes11.dex */
public final class ibo implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AuthenticateCustomer f5439a;

    public ibo(AuthenticateCustomer authenticateCustomer) {
        this.f5439a = authenticateCustomer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AuthenticateCustomer authenticateCustomer = this.f5439a;
        authenticateCustomer.getClass();
        Context context = authenticateCustomer.c;
        new c8b(context, context.getPackageName(), authenticateCustomer.d, Process.myPid(), authenticateCustomer.g, new b(authenticateCustomer)).connect();
    }
}
