package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsMetaData.kt */
/* loaded from: classes7.dex */
public abstract class wn<T> extends CloudMetaDataRecord {

    /* renamed from: a  reason: collision with root package name */
    public T f11770a;

    public wn(CloudMetaDataRecord cloudMetaDataRecord) {
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "cloudMetaDataRecord");
        a(cloudMetaDataRecord);
    }

    public final void a(CloudMetaDataRecord cloudMetaDataRecord) {
        setSysRecordId(cloudMetaDataRecord.getSysRecordId());
        setSysVersion(cloudMetaDataRecord.getSysVersion());
        setSysUniqueId(cloudMetaDataRecord.getSysUniqueId());
        setSysProtocolVersion(cloudMetaDataRecord.getSysProtocolVersion());
        setSysRecordType(cloudMetaDataRecord.getSysRecordType());
        setSysDataType(cloudMetaDataRecord.getSysDataType());
        setOperatorType(cloudMetaDataRecord.getOperatorType());
        setSysStatus(cloudMetaDataRecord.getSysStatus());
        setSysCreateTime(cloudMetaDataRecord.getSysCreateTime());
        setSysUpdateTime(cloudMetaDataRecord.getSysUpdateTime());
        setFields(cloudMetaDataRecord.getFields());
        setFileInfos(cloudMetaDataRecord.getFileInfos());
    }

    public wn(CloudMetaDataRecord cloudMetaDataRecord, T t) {
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "cloudMetaDataRecord");
        a(cloudMetaDataRecord);
        this.f11770a = t;
    }
}
