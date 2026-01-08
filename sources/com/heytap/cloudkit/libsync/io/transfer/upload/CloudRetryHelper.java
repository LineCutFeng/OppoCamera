package com.heytap.cloudkit.libsync.io.transfer.upload;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.aiunit.vision.kj1;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class CloudRetryHelper {

    /* loaded from: classes6.dex */
    public static class CloudRetryResult {
        private final boolean isNeedReleaseSpace;
        private final boolean isRetry;
        private final int subServerErrorCode;

        public CloudRetryResult(boolean z, boolean z2, int i) {
            this.isRetry = z;
            this.isNeedReleaseSpace = z2;
            this.subServerErrorCode = i;
        }

        public boolean isNeedReleaseSpace() {
            return this.isNeedReleaseSpace;
        }

        public boolean isRetry() {
            return this.isRetry;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CloudRetryResult{isRetry=");
            sb.append(this.isRetry);
            sb.append(", isNeedReleaseSpace=");
            sb.append(this.isNeedReleaseSpace);
            sb.append(", subServerErrorCode=");
            return kj1.a(sb, this.subServerErrorCode, '}');
        }
    }

    public static CloudRetryResult getRetryErrorCode(CloudKitError cloudKitError) {
        if (cloudKitError.getSubServerErrorCode() == 9532) {
            return new CloudRetryResult(true, false, cloudKitError.getSubServerErrorCode());
        }
        if (cloudKitError.getSubServerErrorCode() == 9539) {
            return new CloudRetryResult(true, true, cloudKitError.getSubServerErrorCode());
        }
        if (cloudKitError.getSubServerErrorCode() == 9405) {
            return new CloudRetryResult(true, true, cloudKitError.getSubServerErrorCode());
        }
        return new CloudRetryResult(false, false, -1);
    }
}
