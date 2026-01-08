package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;
import com.heytap.cloudkit.libcommon.db.io.CloudSliceRule;

/* compiled from: CloudSliceRuleDao_Impl.java */
/* loaded from: classes6.dex */
public final class cr3 extends EntityInsertionAdapter<CloudSliceRule> {
    public cr3(CloudPublicBase cloudPublicBase) {
        super(cloudPublicBase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, CloudSliceRule cloudSliceRule) {
        CloudSliceRule cloudSliceRule2 = cloudSliceRule;
        if (cloudSliceRule2.getRuleId() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, cloudSliceRule2.getRuleId());
        }
        supportSQLiteStatement.bindLong(2, cloudSliceRule2.getSmallFileThreshold());
        supportSQLiteStatement.bindLong(3, cloudSliceRule2.isEnableEncryption() ? 1 : 0);
        if (cloudSliceRule2.getLargeFileRulesJson() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, cloudSliceRule2.getLargeFileRulesJson());
        }
        supportSQLiteStatement.bindLong(5, cloudSliceRule2.getTime());
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR IGNORE INTO `CloudSliceRule` (`rule_id`,`small_file_threshold`,`enable_encryption`,`large_file_rules`,`time`) VALUES (?,?,?,?,?)";
    }
}
