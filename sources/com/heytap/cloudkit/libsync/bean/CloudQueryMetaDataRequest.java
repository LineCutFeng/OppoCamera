package com.heytap.cloudkit.libsync.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class CloudQueryMetaDataRequest {
    private final List<CloudMetaDataComparator> comparators;
    private final String sysRecordType;
    private final String zone;

    public CloudQueryMetaDataRequest(String str, String str2, List<CloudMetaDataComparator> list) {
        this.zone = str;
        this.sysRecordType = str2;
        this.comparators = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudQueryMetaDataRequest{zone='");
        sb.append(this.zone);
        sb.append("', sysRecordType='");
        return vdo.a(sb, this.sysRecordType, "'}");
    }
}
