package com.oplus.gallery.foundation.networkaccess.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.oplus.aiunit.vision.at5;
import com.oplus.aiunit.vision.ct5;
import com.oplus.aiunit.vision.f8n;
import com.oplus.aiunit.vision.h8n;

@Database(entities = {h8n.class, ct5.class}, exportSchema = false, version = 2)
/* loaded from: classes9.dex */
public abstract class DownloadDb extends RoomDatabase {
    public abstract at5 c();

    public abstract f8n d();
}
