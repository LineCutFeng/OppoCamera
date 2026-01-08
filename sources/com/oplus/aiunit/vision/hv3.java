package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;

/* compiled from: CloudTrackDao_Impl.java */
/* loaded from: classes6.dex */
public final class hv3 extends EntityInsertionAdapter<CloudTrackEntity> {
    public hv3(CloudPublicBase cloudPublicBase) {
        super(cloudPublicBase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, CloudTrackEntity cloudTrackEntity) {
        CloudTrackEntity cloudTrackEntity2 = cloudTrackEntity;
        supportSQLiteStatement.bindLong(1, cloudTrackEntity2.getTrackId());
        if (cloudTrackEntity2.getTrackContent() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, cloudTrackEntity2.getTrackContent());
        }
        supportSQLiteStatement.bindLong(3, (long) cloudTrackEntity2.getTrackType());
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `CloudTrackEntity` (`track_id`,`track_content`,`track_type`) VALUES (nullif(?, 0),?,?)";
    }
}
