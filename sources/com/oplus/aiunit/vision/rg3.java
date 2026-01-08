package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;

/* compiled from: CloudIOFileRoomDao_CloudCkSpecialBase_Impl.java */
/* loaded from: classes6.dex */
public final class rg3 extends SharedSQLiteStatement {
    public rg3(CloudDataBase cloudDataBase) {
        super(cloudDataBase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE cloudIOFile SET status=?, error_code=?, sub_error_code=?, error_msg=?, update_time=?, priority=?, extra=?, record_id=?, space_id=?, limit_type=?, ignore_space_logic=? WHERE module=? AND zone=? AND type=? AND file_uri=? AND md5=? AND share_info=?";
    }
}
