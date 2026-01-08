package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataFileInfo;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaFileMetaData.kt */
/* loaded from: classes9.dex */
public final class ykc extends wn<xkc> {
    public Integer b;
    public Integer c;
    public Boolean d;
    public final String e;
    public final String f;

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ykc(CloudMetaDataRecord cloudMetaDataRecord) {
        super(cloudMetaDataRecord);
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "record");
        this.f11770a = ydb.c(getFields(), xkc.class);
        if (getFileInfos() != null) {
            List<CloudMetaDataFileInfo> fileInfos = getFileInfos();
            Intrinsics.checkNotNullExpressionValue(fileInfos, "getFileInfos(...)");
            if (!fileInfos.isEmpty()) {
                this.e = getFileInfos().get(0).getOcloudId();
                this.f = getFileInfos().get(0).getFileCheckPayload();
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord
    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaFileMetaData[ itemId: ");
        sb.append(this.b);
        sb.append(" operation: ");
        sb.append(this.c);
        sb.append(" recycle: ");
        sb.append(this.d);
        sb.append(" oCloudId: ");
        sb.append(this.e);
        sb.append(" fileCheckPayload: ");
        sb.append(this.f);
        sb.append(' ');
        return q15.a(sb, super.toString(), ']');
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ykc(CloudMetaDataRecord cloudMetaDataRecord, xkc xkc) {
        super(cloudMetaDataRecord, xkc);
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "record");
        Intrinsics.checkNotNullParameter(xkc, "mediaFileFields");
        setFields(ydb.h(xkc));
    }
}
