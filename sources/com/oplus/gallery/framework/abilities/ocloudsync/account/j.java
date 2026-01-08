package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.heytap.cloudkit.libcommon.provider.LogoutDeleteDataResult;
import com.oplus.aiunit.vision.ed3;
import com.oplus.aiunit.vision.fd3;
import com.oplus.aiunit.vision.gd3;
import com.oplus.aiunit.vision.k6a;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudAccountAgentImpl.kt */
/* loaded from: classes9.dex */
public final class j implements k6a {
    @Override // com.oplus.aiunit.vision.k6a
    public final void a(gd3 gd3) {
        Intrinsics.checkNotNullParameter(gd3, Constants.METHOD_CALLBACK);
    }

    @Override // com.oplus.aiunit.vision.k6a
    public final LogoutDeleteDataResult b(boolean z) {
        return new LogoutDeleteDataResult(0, "");
    }

    @Override // com.oplus.aiunit.vision.k6a
    public final void c(fd3 fd3) {
        Intrinsics.checkNotNullParameter(fd3, Constants.METHOD_CALLBACK);
        ed3 ed3 = new ed3();
        AccountManager.a c = AccountManager.f14172a.c();
        ed3.d = c.f14174a;
        ed3.c = c.a();
        ed3.f3641a = c.b();
        ed3.b = c.c();
        fd3.a(ed3);
    }
}
