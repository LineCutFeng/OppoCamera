package com.heytap.cloudkit.libcommon.db;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.dg3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.gk3;
import com.oplus.aiunit.vision.sv3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.wq3;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class CloudDataBase extends RoomDatabase {
    public static final HashMap c = new HashMap();
    public static final a d = new a();
    public static final b e = new b();
    public static final c f = new c();
    public static final d g = new d();

    /* renamed from: a  reason: collision with root package name */
    public volatile bg3 f1502a = null;
    public CloudDataBaseType b;

    /* loaded from: classes6.dex */
    public class a extends Migration {
        public a() {
            super(1, 2);
        }

        @Override // androidx.room.migration.Migration
        public final void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            el3.d("CloudDataBase", "PUBLIC_DB_1_MIGRATION_2 migrate");
            CloudDataBase.c(supportSQLiteDatabase);
        }
    }

    /* loaded from: classes6.dex */
    public class b extends Migration {
        public b() {
            super(1, 2);
        }

        @Override // androidx.room.migration.Migration
        public final void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            el3.d("CloudDataBase", "PRIVATE_DB_1_MIGRATION_2 migrate");
            CloudDataBase.c(supportSQLiteDatabase);
        }
    }

    /* loaded from: classes6.dex */
    public class c extends Migration {
        public c() {
            super(2, 3);
        }

        @Override // androidx.room.migration.Migration
        public final void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            el3.d("CloudDataBase", "PUBLIC_DB_2_MIGRATION_3 migrate");
            CloudDataBase.d(supportSQLiteDatabase);
        }
    }

    /* loaded from: classes6.dex */
    public class d extends Migration {
        public d() {
            super(2, 3);
        }

        @Override // androidx.room.migration.Migration
        public final void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            el3.d("CloudDataBase", "PRIVATE_DB_2_MIGRATION_3 migrate");
            CloudDataBase.d(supportSQLiteDatabase);
        }
    }

    /* loaded from: classes6.dex */
    public static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1503a;

        static {
            int[] iArr = new int[CloudDataBaseType.values().length];
            f1503a = iArr;
            try {
                iArr[CloudDataBaseType.PUBLIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1503a[CloudDataBaseType.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static void c(SupportSQLiteDatabase supportSQLiteDatabase) {
        try {
            supportSQLiteDatabase.execSQL("ALTER TABLE CloudIOFile  ADD COLUMN ignore_space_logic INTEGER NOT NULL DEFAULT 0");
        } catch (SQLiteException e2) {
            el3.b("CloudDataBase", "migrateCloudIOFile_1_2 e:" + e2.getMessage());
            try {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS CloudIOFile");
                supportSQLiteDatabase.execSQL("CREATE TABLE `CloudIOFile` (`record_id` TEXT DEFAULT '', `module` TEXT DEFAULT '', `zone` TEXT DEFAULT '', `type` INTEGER NOT NULL, `file_uri` TEXT DEFAULT '', `md5` TEXT DEFAULT '', `cloud_id` TEXT DEFAULT '', `file_path` TEXT DEFAULT '', `share_info` TEXT DEFAULT '', `cache_uri` TEXT DEFAULT '', `thumb_info` TEXT DEFAULT '', `priority` INTEGER NOT NULL DEFAULT 0, `extra` TEXT DEFAULT '', `server_extra` TEXT DEFAULT '', `check_payload` TEXT DEFAULT '', `limit_type` INTEGER NOT NULL DEFAULT 0, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `file_size` INTEGER NOT NULL, `status` INTEGER NOT NULL, `slice_rule_id` TEXT DEFAULT '', `space_id` TEXT DEFAULT '', `io_url` TEXT DEFAULT '', `complete_url` TEXT DEFAULT '', `error_code` INTEGER NOT NULL, `sub_error_code` INTEGER NOT NULL, `error_msg` TEXT DEFAULT '', `update_time` INTEGER NOT NULL DEFAULT 0, `ignore_space_logic` INTEGER NOT NULL DEFAULT 0)");
            } catch (SQLiteException e3) {
                el3.b("CloudDataBase", "reCreateTable e:" + e3.getMessage());
            }
        }
    }

    public static void d(SupportSQLiteDatabase supportSQLiteDatabase) {
        try {
            supportSQLiteDatabase.execSQL("ALTER TABLE `CloudIOFile` ADD COLUMN `server_md5` TEXT DEFAULT ''");
            supportSQLiteDatabase.execSQL("ALTER TABLE `CloudIOFile` ADD COLUMN `sub_download_type` INTEGER NOT NULL DEFAULT 0");
            supportSQLiteDatabase.execSQL("ALTER TABLE `CloudIOFile` ADD COLUMN `download_support_range` INTEGER NOT NULL DEFAULT 0");
        } catch (SQLiteException e2) {
            el3.b("CloudDataBase", "migrateCloudIOFile_2_3 e:" + e2.getMessage());
        }
    }

    public static CloudDataBase e(CloudDataBaseType cloudDataBaseType) {
        RoomDatabase.Builder databaseBuilder = Room.databaseBuilder(tsb.b, cloudDataBaseType.cloudDataBaseClass, cloudDataBaseType.getDbName());
        int i = e.f1503a[cloudDataBaseType.ordinal()];
        if (i == 1) {
            Log.i("CloudDataBase", "build PUBLIC addMigrations " + cloudDataBaseType.getDbName());
            databaseBuilder.addMigrations(d);
            databaseBuilder.addMigrations(f);
        } else if (i == 2) {
            el3.d("CloudDataBase", "build PRIVATE addMigrations " + cloudDataBaseType.getDbName());
            databaseBuilder.addMigrations(e);
            databaseBuilder.addMigrations(g);
        }
        databaseBuilder.fallbackToDestructiveMigration();
        return (CloudDataBase) databaseBuilder.build();
    }

    public static CloudDataBase j(CloudDataBaseType cloudDataBaseType) {
        HashMap hashMap = c;
        CloudDataBase cloudDataBase = (CloudDataBase) hashMap.get(cloudDataBaseType);
        if (cloudDataBase == null) {
            synchronized (hashMap) {
                if (hashMap.get(cloudDataBaseType) == null) {
                    cloudDataBase = e(cloudDataBaseType);
                    cloudDataBase.b = cloudDataBaseType;
                    hashMap.put(cloudDataBaseType, cloudDataBase);
                } else {
                    cloudDataBase = (CloudDataBase) hashMap.get(cloudDataBaseType);
                }
            }
        }
        return cloudDataBase;
    }

    public static CloudDataBase k(CloudDataType cloudDataType) {
        return j(CloudDataBaseType.getCloudDataBaseType(cloudDataType));
    }

    public final bg3 f() {
        if (this.f1502a == null) {
            synchronized (CloudDataBase.class) {
                if (this.f1502a == null) {
                    this.f1502a = new bg3(this.b);
                }
            }
        }
        return this.f1502a;
    }

    public abstract dg3 g();

    public abstract gk3 h();

    public abstract wq3 i();

    public abstract sv3 l();
}
