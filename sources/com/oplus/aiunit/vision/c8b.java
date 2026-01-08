package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.api.BaseInternalClient;
import com.oplus.ocs.base.common.api.IAuthenticateCustomer;
import com.oplus.ocs.base.common.api.InternalCustomer;
import com.oplus.ocs.base.common.constant.InternalClientConstants;
import com.oplus.ocs.base.utils.ServiceCheck;

/* loaded from: classes11.dex */
public final class c8b extends BaseInternalClient {
    public c8b(Context context, String str, String str2) {
        super(context, str, str2, 0, false, null);
    }

    @Override // com.oplus.ocs.base.common.api.BaseInternalClient
    public final IAuthenticateCustomer buildAuthenticateCustomer(Context context, BaseInternalClient baseInternalClient, IAuthenticationListener iAuthenticationListener) {
        if (ud1.f10759a == null) {
            synchronized (ud1.class) {
                if (ud1.f10759a == null) {
                    ud1.f10759a = new ud1();
                }
            }
        }
        ud1.f10759a.getClass();
        if (ServiceCheck.check(context, InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW)) {
            return new hjd(context, baseInternalClient, iAuthenticationListener);
        }
        if (ServiceCheck.check(context, "com.coloros.ocs.opencapabilityservice")) {
            return new InternalCustomer(context, baseInternalClient, iAuthenticationListener);
        }
        return null;
    }

    public c8b(Context context, String str, String str2, int i, String str3, IAuthenticationListener.Stub stub) {
        super(context, str, str2, i, true, true, str3, stub);
    }
}
