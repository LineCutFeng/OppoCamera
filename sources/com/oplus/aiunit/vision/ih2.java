package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ButtonConfigResourceTable.kt */
/* loaded from: classes9.dex */
public final class ih2 implements rw1 {

    /* compiled from: ButtonConfigResourceTable.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $newVersion;
        final /* synthetic */ int $oldVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$oldVersion = i;
            this.$newVersion = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downDatabase] oldVersion=" + this.$oldVersion + ", newVersion=" + this.$newVersion;
        }
    }

    /* compiled from: ButtonConfigResourceTable.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $newVersion;
        final /* synthetic */ int $oldVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.$oldVersion = i;
            this.$newVersion = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateDatabase] oldVersion=" + this.$oldVersion + ", newVersion=" + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.c("ButtonConfigResourceTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.c("ButtonConfigResourceTable", 3, new b(i, i2));
        m65.c(sQLiteDatabase, "button_config_resource");
        m65.g(sQLiteDatabase, "button_config_resource");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS button_config_resource (_id INTEGER PRIMARY KEY AUTOINCREMENT,button_type_code TEXT DEFAULT NULL UNIQUE,button_type_name TEXT DEFAULT NULL UNIQUE,button_picture_color TEXT,button_picture_url TEXT,button_picture_file_path TEXT,button_side_picture_url TEXT,button_side_picture_file_path TEXT,corner_mark_url TEXT,corner_mark_file_path TEXT,button_text_color TEXT,button_text_font TEXT,button_text_font_path TEXT,font_zip_md5 TEXT,online_time TEXT,offline_time TEXT,tips_already_show INTEGER DEFAULT 0);");
        m65.Q(sQLiteDatabase, "button_config_resource");
        m65.h(sQLiteDatabase, "button_config_resource");
    }
}
