package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;

/* compiled from: CaptionStylesDao_Impl.java */
/* loaded from: classes11.dex */
public final class m43 extends EntityInsertionAdapter<CaptionStyleItem> {
    public m43(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, CaptionStyleItem captionStyleItem) {
        CaptionStyleItem captionStyleItem2 = captionStyleItem;
        supportSQLiteStatement.bindLong(1, captionStyleItem2.getId());
        if (captionStyleItem2.getResourceId() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, captionStyleItem2.getResourceId());
        }
        if (captionStyleItem2.getResourceUrl() == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, captionStyleItem2.getResourceUrl());
        }
        if (captionStyleItem2.getZhIconUrl() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, captionStyleItem2.getZhIconUrl());
        }
        if (captionStyleItem2.getEnIconUrl() == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, captionStyleItem2.getEnIconUrl());
        }
        supportSQLiteStatement.bindLong(6, (long) captionStyleItem2.getDownloadState());
        supportSQLiteStatement.bindLong(7, (long) captionStyleItem2.getBuiltin());
        if (captionStyleItem2.getLocalPath() == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, captionStyleItem2.getLocalPath());
        }
        supportSQLiteStatement.bindLong(9, captionStyleItem2.getUpdatedDate());
        supportSQLiteStatement.bindLong(10, (long) captionStyleItem2.getOrderNum());
        if (captionStyleItem2.getResourceMd5() == null) {
            supportSQLiteStatement.bindNull(11);
        } else {
            supportSQLiteStatement.bindString(11, captionStyleItem2.getResourceMd5());
        }
        if (captionStyleItem2.getFontId() == null) {
            supportSQLiteStatement.bindNull(12);
        } else {
            supportSQLiteStatement.bindString(12, captionStyleItem2.getFontId());
        }
        if (captionStyleItem2.getVersion() == null) {
            supportSQLiteStatement.bindNull(13);
        } else {
            supportSQLiteStatement.bindString(13, captionStyleItem2.getVersion());
        }
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `caption_styles` (`id`,`style_id`,`style_url`,`zh_icon_url`,`en_icon_url`,`download_state`,`builtin`,`local_path`,`updated_date`,`order_num`,`resource_md5`,`font_id`,`version`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
