package com.oplus.cloudkitlib.base;

import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.dmp.sdk.BusinessConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudTypeIOFile.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/oplus/cloudkitlib/base/CloudTypeIOFile;", "Lcom/heytap/cloudkit/libsync/service/CloudIOFile;", "Lcom/heytap/cloudkit/libsync/service/CloudDataType;", "cloudDataType", "Lcom/heytap/cloudkit/libsync/service/CloudDataType;", "getCloudDataType", "()Lcom/heytap/cloudkit/libsync/service/CloudDataType;", "<init>", "(Lcom/heytap/cloudkit/libsync/service/CloudDataType;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class CloudTypeIOFile extends CloudIOFile {
    public static final a Companion = new a();
    private static final String TAG = "CloudTypeIOFile";
    private final CloudDataType cloudDataType;

    /* compiled from: CloudTypeIOFile.kt */
    /* loaded from: classes7.dex */
    public static final class a {
        public static CloudTypeIOFile a(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
            Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
            CloudTypeIOFile cloudTypeIOFile = new CloudTypeIOFile(cloudDataType);
            cloudTypeIOFile.set(cloudIOFile);
            return cloudTypeIOFile;
        }
    }

    public CloudTypeIOFile() {
        this(null, 1, null);
    }

    public final CloudDataType getCloudDataType() {
        return this.cloudDataType;
    }

    public CloudTypeIOFile(CloudDataType cloudDataType) {
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        this.cloudDataType = cloudDataType;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CloudTypeIOFile(com.heytap.cloudkit.libsync.service.CloudDataType r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
        /*
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L_0x000b
            com.heytap.cloudkit.libsync.service.CloudDataType r1 = com.heytap.cloudkit.libsync.service.CloudDataType.PRIVATE
            java.lang.String r2 = "PRIVATE"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        L_0x000b:
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cloudkitlib.base.CloudTypeIOFile.<init>(com.heytap.cloudkit.libsync.service.CloudDataType, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
