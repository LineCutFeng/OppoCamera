package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountManager.kt */
/* loaded from: classes9.dex */
public final class e implements AcCallback<AcApiResponse<AcAccountInfo>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<AccountManager.a, Unit> f14182a;
    public final /* synthetic */ String b;

    public e(String str, Function1 function1) {
        this.f14182a = function1;
        this.b = str;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public final void call(AcApiResponse<AcAccountInfo> acApiResponse) {
        String str;
        String str2;
        String str3;
        AcApiResponse<AcAccountInfo> acApiResponse2 = acApiResponse;
        Intrinsics.checkNotNullParameter(acApiResponse2, "response");
        if (acApiResponse2.isSuccess()) {
            kg8.b("AccountManager.AccountSDKAccess", 3, "getLoginAccountInfo success return " + acApiResponse2);
            str2 = "-200";
            str = "success";
        } else {
            kg8.b("AccountManager.AccountSDKAccess", 3, "getLoginAccountInfo error  " + acApiResponse2.getCode() + " , " + acApiResponse2.getMsg());
            str2 = String.valueOf(acApiResponse2.getCode());
            str = String.valueOf(acApiResponse2.getMsg());
        }
        Function1<AccountManager.a, Unit> function1 = this.f14182a;
        if (function1 != null && (str3 = this.b) != null) {
            AccountManager accountManager = AccountManager.f14172a;
            function1.invoke(AccountManager.a(acApiResponse2.getData(), str3, str2, str));
        }
    }
}
