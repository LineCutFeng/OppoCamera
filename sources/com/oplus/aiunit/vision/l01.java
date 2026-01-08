package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;

/* compiled from: ApkInfoHelper.java */
/* loaded from: classes4.dex */
public final class l01 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f6563a = 0;

    static {
        bse.d("kge&gxxg&}{mzkmf|mz");
        bse.d("kge&gxd}{&~ax");
        bse.d("kge&`mq|ix&}{mzkmf|mz");
        bse.d("kge&`mq|ix&~ax");
        bse.d("kge&gxxg&}{mzkmf|mz");
        bse.d("kge&gxd}{&~ax");
        e7j.h(AccountHelper.OP_ACCOUNT_PACKAGE_NAME_XOR8);
        bse.d("kge&`mq|ix&}{mzkmf|mz");
        bse.d("kge&`mq|ix&~ax");
    }

    public static int a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (Exception e) {
            jn3.a("ApkInfoHelper", e.toString());
            return 0;
        }
    }
}
