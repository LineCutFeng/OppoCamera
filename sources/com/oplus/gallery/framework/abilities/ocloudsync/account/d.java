package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.account.acverify.AcVerifyEnvironment;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountManager.kt */
/* loaded from: classes9.dex */
public final class d implements AcCallback<AcApiResponse<Object>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccountManager.b f14181a;
    public final /* synthetic */ Function1<AccountManager.a, Unit> b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$a, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(AccountManager.b bVar, Function1<? super AccountManager.a, Unit> function1) {
        this.f14181a = bVar;
        this.b = function1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public final void call(AcApiResponse<Object> acApiResponse) {
        AcApiResponse<Object> acApiResponse2 = acApiResponse;
        Intrinsics.checkNotNullParameter(acApiResponse2, "response");
        if (acApiResponse2.isSuccess()) {
            Object data = acApiResponse2.getData();
            kg8.b("AccountManager.AccountSDKAccess", 3, "getCallback login return " + data);
            this.f14181a.getClass();
            String c = AccountManager.b.c();
            Function1<AccountManager.a, Unit> function1 = this.b;
            if (function1 != null) {
                kg8.b("AccountManager.AccountSDKAccess", 3, "getLoginAccountInfo");
                AcAccountManager.getClient(AcVerifyEnvironment.f14179a.getAppId()).getAccountInfo(new e(c, function1));
                return;
            }
            return;
        }
        int code = acApiResponse2.getCode();
        String msg = acApiResponse2.getMsg();
        if (msg == null) {
            msg = "getCallback error none msg";
        }
        kg8.b("AccountManager.AccountSDKAccess", 3, dl2.a("getCallback login error ", code, " , ", msg));
        if (code == -2016) {
            fw4.b(y41.f12395a, c.INSTANCE);
        }
    }
}
