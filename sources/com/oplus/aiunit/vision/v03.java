package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;

/* compiled from: CaptionFontsDao_Impl.java */
/* loaded from: classes11.dex */
public final class v03 extends EntityInsertionAdapter<CaptionFontItem> {
    public v03(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, CaptionFontItem captionFontItem) {
        CaptionFontItem captionFontItem2 = captionFontItem;
        supportSQLiteStatement.bindLong(1, captionFontItem2.getId());
        if (captionFontItem2.getResourceId() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, captionFontItem2.getResourceId());
        }
        if (captionFontItem2.getFontNameId() == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, captionFontItem2.getFontNameId());
        }
        if (captionFontItem2.getFontNameResourceUrl() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, captionFontItem2.getFontNameResourceUrl());
        }
        if (captionFontItem2.getFontNameResourceLocalPath() == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, captionFontItem2.getFontNameResourceLocalPath());
        }
        if (captionFontItem2.getResourceUrl() == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, captionFontItem2.getResourceUrl());
        }
        if (captionFontItem2.getZhIconUrl() == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, captionFontItem2.getZhIconUrl());
        }
        if (captionFontItem2.getEnIconUrl() == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, captionFontItem2.getEnIconUrl());
        }
        supportSQLiteStatement.bindLong(9, (long) captionFontItem2.getDownloadState());
        supportSQLiteStatement.bindLong(10, (long) captionFontItem2.getBuiltin());
        if (captionFontItem2.getLocalPath() == null) {
            supportSQLiteStatement.bindNull(11);
        } else {
            supportSQLiteStatement.bindString(11, captionFontItem2.getLocalPath());
        }
        supportSQLiteStatement.bindLong(12, captionFontItem2.getUpdatedDate());
        supportSQLiteStatement.bindLong(13, (long) captionFontItem2.getOrderNum());
        if (captionFontItem2.getResourceMd5() == null) {
            supportSQLiteStatement.bindNull(14);
        } else {
            supportSQLiteStatement.bindString(14, captionFontItem2.getResourceMd5());
        }
        if (captionFontItem2.getVersion() == null) {
            supportSQLiteStatement.bindNull(15);
        } else {
            supportSQLiteStatement.bindString(15, captionFontItem2.getVersion());
        }
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `caption_fonts` (`id`,`font_id`,`font_name_id`,`font_name_resource_url`,`font_name_resource_local_path`,`font_url`,`zh_icon_url`,`en_icon_url`,`download_state`,`builtin`,`local_path`,`updated_date`,`order_num`,`resource_md5`,`version`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
