package com.oplus.dmp.sdk.appsearch;

import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.q15;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class DmpDatabaseManager {
    private static final String TAG = "DmpDatabaseManager";
    private static volatile DmpDatabaseManager sInstance;
    private Map<String, DmpDatabase> mDatabases = new HashMap();

    private DmpDatabaseManager() {
    }

    public static DmpDatabaseManager getInstance() {
        if (sInstance == null) {
            synchronized (DmpDatabaseManager.class) {
                if (sInstance == null) {
                    sInstance = new DmpDatabaseManager();
                }
            }
        }
        return sInstance;
    }

    public void addDatabase(String str, String str2) {
        String a2 = fq.a(str, "#", str2);
        if (!this.mDatabases.containsKey(a2)) {
            this.mDatabases.put(a2, new DmpDatabase(str, str2));
        }
    }

    public void clear() {
        this.mDatabases.clear();
    }

    public Map<String, DmpDatabase> getAllDatabases() {
        return this.mDatabases;
    }

    public DmpDatabase getDatabase(String str, String str2) {
        return this.mDatabases.get(fq.a(str, "#", str2));
    }

    public void removeDatabase(String str, String str2) {
        this.mDatabases.remove(fq.a(str, "#", str2));
    }

    public String toString() {
        return q15.b(new StringBuilder("DatabaseManager{databases="), this.mDatabases, '}');
    }

    public void updateDatabase(DmpDatabase dmpDatabase) {
        String str = dmpDatabase.getDonateApp() + "#" + dmpDatabase.getDatabaseName();
        Logger.i(TAG, "updateDatabase: key = " + str + ", database = " + dmpDatabase, new Object[0]);
        this.mDatabases.put(str, dmpDatabase);
    }
}
