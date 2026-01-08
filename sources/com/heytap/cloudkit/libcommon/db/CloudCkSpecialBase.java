package com.heytap.cloudkit.libcommon.db;

import androidx.room.Database;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.fk3;
import com.oplus.aiunit.vision.rv3;
import com.oplus.aiunit.vision.vq3;

@Database(entities = {CloudIOFile.class, fk3.class, vq3.class, rv3.class}, exportSchema = false, version = 2)
/* loaded from: classes6.dex */
public abstract class CloudCkSpecialBase extends CloudDataBase {
}
