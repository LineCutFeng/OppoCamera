package com.oplus.gallery.photoeditor.editingvvm.sticker.db;

import androidx.core.content.ContentValuesKt;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerDatabase.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/sticker/db/StickerDatabase$Companion$MIGRATION_3_4$1", "Landroidx/room/migration/Migration;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerDatabase$Companion$MIGRATION_3_4$1 extends Migration {
    public StickerDatabase$Companion$MIGRATION_3_4$1() {
        super(3, 4);
    }

    @Override // androidx.room.migration.Migration
    public final void migrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        Intrinsics.checkNotNullParameter(supportSQLiteDatabase, "db");
        supportSQLiteDatabase.execSQL("update sticker_category set position = position + 1 where position > 0");
        supportSQLiteDatabase.execSQL("ALTER TABLE sticker_item ADD COLUMN display_name TEXT");
        supportSQLiteDatabase.insert("sticker_category", 2, ContentValuesKt.contentValuesOf(TuplesKt.to("category_id", "custom"), TuplesKt.to("name", "自定义"), TuplesKt.to("position", 1), TuplesKt.to(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, "ic_tab_custom")));
    }
}
