package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;

/* compiled from: CloudTrackDao_Impl.java */
/* loaded from: classes6.dex */
public final class iv3 extends EntityDeletionOrUpdateAdapter<CloudTrackEntity> {
    public iv3(CloudPublicBase cloudPublicBase) {
        super(cloudPublicBase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, CloudTrackEntity cloudTrackEntity) {
        supportSQLiteStatement.bindLong(1, cloudTrackEntity.getTrackId());
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM `CloudTrackEntity` WHERE `track_id` = ?";
    }
}
