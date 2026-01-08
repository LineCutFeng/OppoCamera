package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.heytap.cloudkit.libcommon.db.io.CloudSliceRule;

/* compiled from: CloudSliceRuleDao.java */
@Dao
/* loaded from: classes6.dex */
public interface br3 {
    @Insert(onConflict = 5)
    long a(CloudSliceRule cloudSliceRule);

    @Query("SELECT * FROM CloudSliceRule  ORDER BY ROWID DESC LIMIT 1")
    @Transaction
    CloudSliceRule b();

    @Query("SELECT * FROM CloudSliceRule WHERE rule_id = (:ruleId)")
    @Transaction
    CloudSliceRule c(String str);
}
