package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: AccountManager.kt */
/* loaded from: classes9.dex */
public final class f implements AcCallback<AcApiResponse<AcAccountToken>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef<String> f14183a;
    public final /* synthetic */ AccountManager.b b;
    public final /* synthetic */ Object c;

    public f(AccountManager.b bVar, Object obj, Ref.ObjectRef objectRef) {
        this.f14183a = objectRef;
        this.b = bVar;
        this.c = obj;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public final void call(AcApiResponse<AcAccountToken> acApiResponse) {
        AcApiResponse<AcAccountToken> acApiResponse2 = acApiResponse;
        Intrinsics.checkNotNullParameter(acApiResponse2, "response");
        if (acApiResponse2.isSuccess()) {
            Ref.ObjectRef<String> objectRef = this.f14183a;
            this.b.getClass();
            objectRef.element = AccountManager.b.c();
        }
        Object obj = this.c;
        synchronized (obj) {
            obj.notify();
            Unit unit = Unit.INSTANCE;
        }
    }
}
