package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Application;
import android.util.Log;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.api.a;
import com.oplus.ocs.base.common.api.e;
import com.oplus.view.OplusEdrUtils;
import java.util.ArrayList;

/* compiled from: DisplayUnitClient.java */
/* loaded from: classes11.dex */
public final class jm5 extends e<a.c.C1054a, jm5> {
    public static final ArrayList b = new ArrayList();
    public static final a<a.c.C1054a> c = new a<>(new tl5(), new a.f());
    @SuppressLint({"StaticFieldLeak"})
    public static jm5 d = null;

    /* renamed from: a  reason: collision with root package name */
    public boolean f5954a = false;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @TargetApi(23)
    public jm5(Application application) {
        super(application, c, (a.c) null, new jc3(b));
        application.getPackageName();
        Log.i("DisplayUnitClient", "new DisplayUnitClient");
        checkCapability();
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public final void checkAuthResult(CapabilityInfo capabilityInfo) {
        boolean z;
        super.checkAuthResult(capabilityInfo);
        if (capabilityInfo.getAuthResult().getErrrorCode() == 1001) {
            z = true;
        } else {
            z = false;
        }
        this.f5954a = z;
        al2.a(new StringBuilder("checkAuthResult: "), this.f5954a, "DisplayUnitClient");
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public final int getVersion() {
        return 100000;
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public final boolean hasFeature(String str) {
        str.getClass();
        if (!str.equals("HDR_VISION")) {
            if (str.equals("DOLBY_VISION") && OplusEdrUtils.getEdrFeatureVersion(1) > 0) {
                return true;
            }
            return false;
        } else if (OplusEdrUtils.getEdrFeatureVersion(5) > 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public final void init() {
    }
}
