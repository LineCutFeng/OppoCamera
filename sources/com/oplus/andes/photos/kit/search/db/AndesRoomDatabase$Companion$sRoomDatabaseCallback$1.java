package com.oplus.andes.photos.kit.search.db;

import android.util.Pair;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.aiunit.vision.yzb;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesRoomDatabase.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/andes/photos/kit/search/db/AndesRoomDatabase$Companion$sRoomDatabaseCallback$1", "Landroidx/room/RoomDatabase$Callback;", "libsearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AndesRoomDatabase$Companion$sRoomDatabaseCallback$1 extends RoomDatabase.Callback {
    @Override // androidx.room.RoomDatabase.Callback
    public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
        Intrinsics.checkNotNullParameter(supportSQLiteDatabase, "db");
        super.onCreate(supportSQLiteDatabase);
        List<Pair<String, String>> attachedDbs = supportSQLiteDatabase.getAttachedDbs();
        yzb.a("AndesRoomDatabase", "[onCreate] SupportSQLiteDatabase attachedDbs: " + attachedDbs);
    }

    @Override // androidx.room.RoomDatabase.Callback
    public final void onDestructiveMigration(SupportSQLiteDatabase supportSQLiteDatabase) {
        Intrinsics.checkNotNullParameter(supportSQLiteDatabase, "db");
        List<Pair<String, String>> attachedDbs = supportSQLiteDatabase.getAttachedDbs();
        yzb.a("AndesRoomDatabase", "[onCreate] SupportSQLiteDatabase attachedDbs: " + attachedDbs);
        super.onDestructiveMigration(supportSQLiteDatabase);
    }
}
