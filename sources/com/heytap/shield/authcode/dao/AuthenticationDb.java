package com.heytap.shield.authcode.dao;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.oplus.aiunit.vision.ee1;
import com.oplus.aiunit.vision.zd1;

@Database(entities = {ee1.class}, exportSchema = false, version = 1)
/* loaded from: classes6.dex */
public abstract class AuthenticationDb extends RoomDatabase {

    /* renamed from: a  reason: collision with root package name */
    public static volatile AuthenticationDb f1562a;

    public static AuthenticationDb d(Context context) {
        if (f1562a == null) {
            synchronized (AuthenticationDb.class) {
                if (f1562a == null) {
                    f1562a = (AuthenticationDb) Room.databaseBuilder(context.getApplicationContext(), AuthenticationDb.class, "authentication.db").allowMainThreadQueries().build();
                }
            }
        }
        return f1562a;
    }

    public abstract zd1 c();
}
