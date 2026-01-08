package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultAlbumMetaData.kt */
/* loaded from: classes9.dex */
public final class m95 extends wn<l95> {
    public final o05 b;

    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m95(CloudMetaDataRecord cloudMetaDataRecord) {
        super(cloudMetaDataRecord);
        String str;
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "record");
        this.f11770a = ydb.c(getFields(), l95.class);
        CloudMetaDataRecord cloudMetaDataRecord2 = new CloudMetaDataRecord();
        cloudMetaDataRecord2.setSysRecordId(getSysRecordId());
        cloudMetaDataRecord2.setSysVersion(getSysVersion());
        cloudMetaDataRecord2.setSysProtocolVersion(getSysProtocolVersion());
        cloudMetaDataRecord2.setSysRecordType(getSysRecordType());
        cloudMetaDataRecord2.setSysDataType(getSysDataType());
        cloudMetaDataRecord2.setOperatorType(getOperatorType());
        cloudMetaDataRecord2.setSysStatus(getSysStatus());
        cloudMetaDataRecord2.setSysCreateTime(getSysCreateTime());
        cloudMetaDataRecord2.setSysUpdateTime(getSysUpdateTime());
        l95 l95 = (l95) this.f11770a;
        if (l95 != null) {
            str = l95.b();
        } else {
            str = null;
        }
        cloudMetaDataRecord2.setFields(str);
        o05 o05 = new o05(cloudMetaDataRecord2);
        this.b = o05;
        l95 l952 = (l95) this.f11770a;
        if (l952 != null) {
            Intrinsics.checkNotNull(o05);
            o05.b = l952.a();
        }
    }
}
