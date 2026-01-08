package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.room.Room;
import com.oplus.gallery.foundation.networkaccess.db.DownloadDb;

/* compiled from: DownloadDbClient.java */
/* loaded from: classes9.dex */
public final class ss5 {
    public static volatile ss5 b;

    /* renamed from: a  reason: collision with root package name */
    public final DownloadDb f10053a;

    public ss5(Context context) {
        this.f10053a = (DownloadDb) Room.databaseBuilder(context.getApplicationContext(), DownloadDb.class, "downloadMsg.db").fallbackToDestructiveMigration().build();
    }

    public static ss5 a(Context context) {
        if (b == null) {
            synchronized (ss5.class) {
                if (b == null) {
                    b = new ss5(context);
                }
            }
        }
        return b;
    }
}
