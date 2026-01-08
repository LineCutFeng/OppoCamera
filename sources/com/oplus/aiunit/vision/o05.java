package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.usercenter.accountsdk.utils.GsonUtil;
import com.oplus.channel.client.data.Action;
import com.platform.usercenter.tools.algorithm.MD5Util;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomAlbumMetaData.kt */
/* loaded from: classes9.dex */
public final class o05 extends wn<n05> {
    public Integer b;
    public Integer c;

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o05(CloudMetaDataRecord cloudMetaDataRecord) {
        super(cloudMetaDataRecord);
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "record");
        this.f11770a = ydb.c(getFields(), n05.class);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o05(CloudMetaDataRecord cloudMetaDataRecord, n05 n05) {
        super(cloudMetaDataRecord, n05);
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "record");
        Intrinsics.checkNotNullParameter(n05, "customAlbumFields");
        n05 n052 = (n05) this.f11770a;
        if (n052 != null) {
            if (TextUtils.isEmpty(getSysRecordId())) {
                setSysRecordId(MD5Util.md5Hex(n052.d() + n052.c() + System.currentTimeMillis()));
                setOperatorType(Action.LIFE_CIRCLE_VALUE_CREATE);
            } else if (getSysVersion() == 0) {
                setOperatorType(Action.LIFE_CIRCLE_VALUE_CREATE);
            } else {
                setOperatorType("replace");
            }
            setSysDataType(1);
            setSysRecordType("dir_info");
            setSysProtocolVersion(0);
            setFields(GsonUtil.toJson(this.f11770a));
        }
    }
}
