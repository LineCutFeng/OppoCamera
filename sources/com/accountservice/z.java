package com.accountservice;

import android.content.Context;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.l01;
import com.oplus.aiunit.vision.o2n;
import com.oplus.aiunit.vision.oid;
import com.oplus.aiunit.vision.r2n;
import com.platform.usercenter.common.net.AcNetworkBase;
import com.platform.usercenter.common.util.AcLogUtil;

/* compiled from: AcIDNetworkUtil.java */
/* loaded from: classes.dex */
public class z extends AcNetworkBase {

    /* renamed from: a  reason: collision with root package name */
    public static volatile z f448a = null;
    public static boolean b = false;

    public z(Context context) {
        super(context);
    }

    public static z a(Context context) {
        if (f448a == null) {
            synchronized (z.class) {
                if (f448a == null) {
                    f448a = new z(context);
                }
            }
        }
        if (b) {
            super.init(context);
            b = false;
        }
        return f448a;
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase
    public void init(Context context) {
        super.init(context);
        b = false;
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase
    public boolean isOpen() {
        return false;
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase
    public boolean isOverseaOnePlus() {
        boolean z;
        if (!o2n.f(this.mContext) || !r2n.f9257a || l01.a(this.mContext, e7j.h(AccountHelper.OP_ACCOUNT_PACKAGE_NAME_XOR8)) < 82800) {
            z = false;
        } else {
            z = true;
        }
        AcLogUtil.i("AcIDNetworkUtil", "set isOverseaOp $isOverseaOp");
        return z;
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase
    public oid.a setNetworkBuilder(String str, oid.a aVar) {
        if (aVar != null) {
            aVar.c = new a0(this.mContext);
        }
        return aVar;
    }
}
