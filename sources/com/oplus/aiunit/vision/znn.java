package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WaterMarkTypeButtonTable.kt */
/* loaded from: classes9.dex */
public final class znn implements rw1 {

    /* compiled from: WaterMarkTypeButtonTable.kt */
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

    /* compiled from: WaterMarkTypeButtonTable.kt */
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
            return "[downDatabase] oldVersion=" + this.$oldVersion + ", newVersion=" + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("WaterMarkTypeButtonTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            kg8.b("WaterMarkTypeButtonTable", 3, "CREATE TABLE IF NOT EXISTS watermark_type_button (_id INTEGER PRIMARY KEY AUTOINCREMENT,type_button_id TEXT NOT NULL,type_button_text_id TEXT DEFAULT NULL,type_button_statue INTEGER DEFAULT -1,bg_color TEXT DEFAULT NULL,bg_pic_url TEXT DEFAULT NULL,bg_pic_filepath TEXT DEFAULT NULL,bg_pic_md5 TEXT DEFAULT NULL,side_icon_url TEXT DEFAULT NULL,side_icon_filepath TEXT DEFAULT NULL,side_md5 TEXT DEFAULT NULL,text_color TEXT DEFAULT NULL,font_url TEXT DEFAULT NULL,font_filepath TEXT DEFAULT NULL,version TEXT DEFAULT NULL,font_md5 TEXT DEFAULT NULL);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS watermark_type_button (_id INTEGER PRIMARY KEY AUTOINCREMENT,type_button_id TEXT NOT NULL,type_button_text_id TEXT DEFAULT NULL,type_button_statue INTEGER DEFAULT -1,bg_color TEXT DEFAULT NULL,bg_pic_url TEXT DEFAULT NULL,bg_pic_filepath TEXT DEFAULT NULL,bg_pic_md5 TEXT DEFAULT NULL,side_icon_url TEXT DEFAULT NULL,side_icon_filepath TEXT DEFAULT NULL,side_md5 TEXT DEFAULT NULL,text_color TEXT DEFAULT NULL,font_url TEXT DEFAULT NULL,font_filepath TEXT DEFAULT NULL,version TEXT DEFAULT NULL,font_md5 TEXT DEFAULT NULL);");
        }
        boolean z = true;
        if (1 > i || i >= 2) {
            z = false;
        }
        if (z) {
            kg8.x("WaterMarkTypeButtonTable", 3, new b(i, i2));
            m65.c(sQLiteDatabase, "watermark_type_button");
            m65.g(sQLiteDatabase, "watermark_type_button");
            kg8.b("WaterMarkTypeButtonTable", 3, "CREATE TABLE IF NOT EXISTS watermark_type_button (_id INTEGER PRIMARY KEY AUTOINCREMENT,type_button_id TEXT NOT NULL,type_button_text_id TEXT DEFAULT NULL,type_button_statue INTEGER DEFAULT -1,bg_color TEXT DEFAULT NULL,bg_pic_url TEXT DEFAULT NULL,bg_pic_filepath TEXT DEFAULT NULL,bg_pic_md5 TEXT DEFAULT NULL,side_icon_url TEXT DEFAULT NULL,side_icon_filepath TEXT DEFAULT NULL,side_md5 TEXT DEFAULT NULL,text_color TEXT DEFAULT NULL,font_url TEXT DEFAULT NULL,font_filepath TEXT DEFAULT NULL,version TEXT DEFAULT NULL,font_md5 TEXT DEFAULT NULL);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS watermark_type_button (_id INTEGER PRIMARY KEY AUTOINCREMENT,type_button_id TEXT NOT NULL,type_button_text_id TEXT DEFAULT NULL,type_button_statue INTEGER DEFAULT -1,bg_color TEXT DEFAULT NULL,bg_pic_url TEXT DEFAULT NULL,bg_pic_filepath TEXT DEFAULT NULL,bg_pic_md5 TEXT DEFAULT NULL,side_icon_url TEXT DEFAULT NULL,side_icon_filepath TEXT DEFAULT NULL,side_md5 TEXT DEFAULT NULL,text_color TEXT DEFAULT NULL,font_url TEXT DEFAULT NULL,font_filepath TEXT DEFAULT NULL,version TEXT DEFAULT NULL,font_md5 TEXT DEFAULT NULL);");
            m65.Q(sQLiteDatabase, "watermark_type_button");
            m65.h(sQLiteDatabase, "watermark_type_button");
        }
    }
}
