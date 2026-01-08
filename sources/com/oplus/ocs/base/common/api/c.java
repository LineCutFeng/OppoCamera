package com.oplus.ocs.base.common.api;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import com.oplus.aiunit.vision.ud1;
import com.oplus.ocs.base.common.constant.InternalClientConstants;
import com.oplus.ocs.base.utils.ServiceCheck;

/* loaded from: classes11.dex */
public abstract class c<T extends IBinder> extends BaseApiClient<T> {
    public c(Context context, Looper looper) {
        super(context, looper);
    }

    @Override // com.oplus.ocs.base.common.api.BaseApiClient
    public IAuthenticateCustomer buildAuthenticateCustomer(Context context, String str, BaseClientHandler baseClientHandler, OnServiceStateChangeListener onServiceStateChangeListener, String str2) {
        if (ud1.f10759a == null) {
            synchronized (ud1.class) {
                if (ud1.f10759a == null) {
                    ud1.f10759a = new ud1();
                }
            }
        }
        ud1.f10759a.getClass();
        if (ServiceCheck.check(context, InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW)) {
            return new NewAuthenticateCustomer(context, str, baseClientHandler, onServiceStateChangeListener, str2);
        }
        if (ServiceCheck.check(context, "com.coloros.ocs.opencapabilityservice")) {
            return new AuthenticateCustomer(context, str, baseClientHandler, onServiceStateChangeListener, str2);
        }
        return null;
    }
}
