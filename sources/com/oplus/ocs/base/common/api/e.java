package com.oplus.ocs.base.common.api;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.oplus.aiunit.vision.c8b;
import com.oplus.aiunit.vision.jc3;
import com.oplus.aiunit.vision.m9e;
import com.oplus.aiunit.vision.n9e;
import com.oplus.ocs.base.common.api.a;
import com.oplus.ocs.base.common.api.a.c;
import com.oplus.ocs.base.common.api.e;
import com.oplus.ocs.base.common.constant.InternalClientConstants;
import com.oplus.ocs.base.utils.ServiceCheck;

/* loaded from: classes11.dex */
public abstract class e<O extends a.c, R extends e> extends BaseOplusApi<O, R> {
    public e(Context context, a<O> aVar, jc3 jc3) {
        super(context, aVar, null, jc3, true);
    }

    public static boolean checkInternal(Context context) {
        if (ServiceCheck.checkInternal(context, "com.coloros.ocs.opencapabilityservice") || ServiceCheck.checkInternal(context, InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW)) {
            return true;
        }
        return false;
    }

    public static boolean checkInternalOptimize(Context context) {
        if (ServiceCheck.checkInternalOptimize(context, "com.coloros.ocs.opencapabilityservice") || ServiceCheck.checkInternalOptimize(context, InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public boolean checkExist() {
        if (ServiceCheck.check(this.mContext, "com.coloros.ocs.opencapabilityservice") || ServiceCheck.check(this.mContext, InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public void connect4Stat() {
        boolean z;
        String clientName = getClientName();
        if (TextUtils.isEmpty(clientName)) {
            a.AbstractC1053a<?, O> aVar = getApi().f15974a;
            if (aVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                a.e buildClient = aVar.buildClient(this.mContext, Looper.getMainLooper(), this.mClientSettings, null);
                if (buildClient instanceof c) {
                    clientName = ((c) buildClient).getClientName();
                }
            } else {
                throw new IllegalStateException("The ClientBuilder is null");
            }
        }
        if (!TextUtils.isEmpty(clientName)) {
            Context context = this.mContext;
            new c8b(context, context.getPackageName(), clientName).connect4Stat();
        }
    }

    public e(Activity activity, a<O> aVar, O o, jc3 jc3) {
        super(activity, aVar, o, jc3, true);
    }

    public e(Context context, a<O> aVar, O o, jc3 jc3) {
        super(context, aVar, o, jc3, true);
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public R addOnConnectionFailedListener(m9e m9e) {
        return (R) ((e) super.addOnConnectionFailedListener(m9e));
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public R addOnConnectionSucceedListener(n9e n9e) {
        return (R) ((e) super.addOnConnectionSucceedListener(n9e));
    }

    public e(Context context, a<O> aVar, O o, jc3 jc3, boolean z) {
        super(context, aVar, o, jc3, z);
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public R addOnConnectionFailedListener(m9e m9e, Handler handler) {
        return (R) ((e) super.addOnConnectionFailedListener(m9e, handler));
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public R addOnConnectionSucceedListener(n9e n9e, Handler handler) {
        return (R) ((e) super.addOnConnectionSucceedListener(n9e, handler));
    }
}
