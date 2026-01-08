package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem;

/* compiled from: TextTranslateDao_Impl.java */
/* loaded from: classes11.dex */
public final class zxl extends EntityInsertionAdapter<TextTranslateItem> {
    public zxl(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, TextTranslateItem textTranslateItem) {
        TextTranslateItem textTranslateItem2 = textTranslateItem;
        if (textTranslateItem2.getId() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, textTranslateItem2.getId());
        }
        if (textTranslateItem2.getLanguageCode() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, textTranslateItem2.getLanguageCode());
        }
        if (textTranslateItem2.getLanguageText() == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, textTranslateItem2.getLanguageText());
        }
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `text_translate` (`text_id`,`language_code`,`language_text`) VALUES (?,?,?)";
    }
}
