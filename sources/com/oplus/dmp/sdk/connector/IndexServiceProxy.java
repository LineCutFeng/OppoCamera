package com.oplus.dmp.sdk.connector;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.dl2;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.common.CommConstants;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.connector.api.IResponse;
import com.oplus.dmp.sdk.connector.impl.AbsConnector;
import com.oplus.dmp.sdk.connector.impl.provider.ProviderBundleConnector;

/* loaded from: classes5.dex */
public class IndexServiceProxy {
    private final AbsConnector<Bundle> mConnectorImpl = new ProviderBundleConnector(BusinessConstants.BUSINESS_PROVIDER_AUTH, "index");

    /* loaded from: classes5.dex */
    public static class StatedBundle {
        private static final int BUNDLE_OVER_SIZE = 3;
        private static final int OTHERS = 1;
        private static final int REMOTE_EXCEPTION = 2;
        private static final int SUCCESS = 0;
        private static final String TAG = "IndexServiceProxy.StatedBundle";
        private Bundle mInner;
        private final String mMessage;
        private final int mState;

        public /* synthetic */ StatedBundle(int i, String str, int i2) {
            this(i, str);
        }

        /* access modifiers changed from: private */
        public void setData(Bundle bundle) {
            this.mInner = bundle;
        }

        public Bundle getData() {
            return this.mInner;
        }

        public String getMessage() {
            return this.mMessage;
        }

        public boolean isBundleOverSize() {
            if (this.mState == 3) {
                return true;
            }
            return false;
        }

        public boolean isSuccess() {
            if (this.mState == 0) {
                return true;
            }
            return false;
        }

        private StatedBundle(int i, String str) {
            this.mMessage = str;
            this.mState = i;
            if (i != 0) {
                Logger.e(TAG, dl2.a("StatedBundle state:", i, ", msg:", str), new Object[0]);
            }
        }
    }

    private boolean isBundleOverrunError(String str) {
        if (TextUtils.isEmpty(str) || !str.contains(CommConstants.BUNDLE_OVERRUN_ERROR_MSG)) {
            return false;
        }
        return true;
    }

    public Bundle call(Bundle bundle) {
        return this.mConnectorImpl.request(null, bundle);
    }

    @NonNull
    public StatedBundle callWithState(Bundle bundle) {
        IResponse<Bundle> requestWithStatus = this.mConnectorImpl.requestWithStatus(null, bundle);
        if (requestWithStatus.getBody() != null) {
            StatedBundle statedBundle = new StatedBundle(0, requestWithStatus.getMessage(), 0);
            statedBundle.setData(requestWithStatus.getBody());
            return statedBundle;
        } else if (isBundleOverrunError(requestWithStatus.getMessage())) {
            return new StatedBundle(3, requestWithStatus.getMessage(), 0);
        } else {
            return new StatedBundle(2, requestWithStatus.getMessage(), 0);
        }
    }
}
