package com.heytap.cloudkit.libcommon.db;

import androidx.room.Database;
import com.heytap.cloudkit.libcommon.db.io.CloudSliceRule;
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.br3;
import com.oplus.aiunit.vision.fk3;
import com.oplus.aiunit.vision.gv3;
import com.oplus.aiunit.vision.rv3;
import com.oplus.aiunit.vision.vq3;

@Database(entities = {CloudIOFile.class, CloudSliceRule.class, fk3.class, vq3.class, rv3.class, CloudTrackEntity.class}, exportSchema = false, version = 3)
/* loaded from: classes6.dex */
public abstract class CloudPublicBase extends CloudDataBase {
    public abstract br3 m();

    public abstract gv3 n();
}
