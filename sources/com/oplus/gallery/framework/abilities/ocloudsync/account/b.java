package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: AccountManager.kt */
/* loaded from: classes9.dex */
public final class b implements AcCallback<AcApiResponse<AcAccountToken>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef<String> f14180a;
    public final /* synthetic */ AccountManager.b b;
    public final /* synthetic */ Function0<Unit> c;
    public final /* synthetic */ Object d;

    public b(Ref.ObjectRef objectRef, AccountManager.b bVar, AccountManager.g gVar, Object obj) {
        this.f14180a = objectRef;
        this.b = bVar;
        this.c = gVar;
        this.d = obj;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public final void call(AcApiResponse<AcAccountToken> acApiResponse) {
        AcApiResponse<AcAccountToken> acApiResponse2 = acApiResponse;
        Intrinsics.checkNotNullParameter(acApiResponse2, "response");
        if (acApiResponse2.isSuccess()) {
            Ref.ObjectRef<String> objectRef = this.f14180a;
            this.b.getClass();
            objectRef.element = AccountManager.b.c();
            Function0<Unit> function0 = this.c;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            kg8.b("AccountManager.AccountSDKAccess", 3, "[authorizationLogin] error code:" + acApiResponse2.getCode() + ", msg:" + acApiResponse2.getMsg());
        }
        Object obj = this.d;
        synchronized (obj) {
            obj.notify();
            Unit unit = Unit.INSTANCE;
        }
    }
}
