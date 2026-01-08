package com.oplus.aiunit.vision;

import com.baidu.mapauto.auth.net.a;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadFileSizeComparator.kt */
/* loaded from: classes7.dex */
public final class ws5 implements Comparator<CloudIOFile> {
    public static int a(CloudIOFile cloudIOFile, CloudIOFile cloudIOFile2) {
        boolean z;
        Intrinsics.checkNotNullParameter(cloudIOFile, a.b);
        Intrinsics.checkNotNullParameter(cloudIOFile2, "b");
        String cloudThumbInfo = cloudIOFile.getCloudThumbInfo();
        String cloudThumbInfo2 = cloudIOFile2.getCloudThumbInfo();
        boolean z2 = false;
        if (Intrinsics.areEqual(cloudThumbInfo, cloudThumbInfo2)) {
            return 0;
        }
        if (cloudThumbInfo == null || cloudThumbInfo.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 1;
        }
        if (cloudThumbInfo2 == null || cloudThumbInfo2.length() == 0) {
            z2 = true;
        }
        if (z2) {
            return -1;
        }
        if (cloudThumbInfo.length() != cloudThumbInfo2.length()) {
            return cloudThumbInfo.length() - cloudThumbInfo2.length();
        }
        Intrinsics.checkNotNull(cloudThumbInfo2);
        return cloudThumbInfo.compareTo(cloudThumbInfo2);
    }
}
