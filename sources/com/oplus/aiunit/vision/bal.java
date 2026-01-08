package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;

/* compiled from: StickerItemDao_Impl.java */
/* loaded from: classes10.dex */
public final class bal extends EntityDeletionOrUpdateAdapter<StickerItem> {
    public bal(StickerDatabase stickerDatabase) {
        super(stickerDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, StickerItem stickerItem) {
        StickerItem stickerItem2 = stickerItem;
        supportSQLiteStatement.bindLong(1, (long) stickerItem2.getId());
        if (stickerItem2.getName() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, stickerItem2.getName());
        }
        supportSQLiteStatement.bindLong(3, (long) stickerItem2.getPosition());
        if (stickerItem2.getStickerCategoryId() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, stickerItem2.getStickerCategoryId());
        }
        if (stickerItem2.getRequestTime() == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindLong(5, stickerItem2.getRequestTime().longValue());
        }
        if (stickerItem2.getFilePath() == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, stickerItem2.getFilePath());
        }
        if (stickerItem2.getFileUrl() == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, stickerItem2.getFileUrl());
        }
        if (stickerItem2.getFileMd5() == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, stickerItem2.getFileMd5());
        }
        if (stickerItem2.getThumbnailPath() == null) {
            supportSQLiteStatement.bindNull(9);
        } else {
            supportSQLiteStatement.bindString(9, stickerItem2.getThumbnailPath());
        }
        if (stickerItem2.getThumbnailUrl() == null) {
            supportSQLiteStatement.bindNull(10);
        } else {
            supportSQLiteStatement.bindString(10, stickerItem2.getThumbnailUrl());
        }
        if (stickerItem2.getThumbnailMd5() == null) {
            supportSQLiteStatement.bindNull(11);
        } else {
            supportSQLiteStatement.bindString(11, stickerItem2.getThumbnailMd5());
        }
        supportSQLiteStatement.bindLong(12, (long) stickerItem2.getVersion());
        supportSQLiteStatement.bindLong(13, (long) stickerItem2.getValid());
        supportSQLiteStatement.bindLong(14, (long) stickerItem2.getNewData());
        supportSQLiteStatement.bindLong(15, (long) stickerItem2.getBuildIn());
        supportSQLiteStatement.bindLong(16, (long) stickerItem2.getDownloadState());
        if (stickerItem2.getDisplayName() == null) {
            supportSQLiteStatement.bindNull(17);
        } else {
            supportSQLiteStatement.bindString(17, stickerItem2.getDisplayName());
        }
        supportSQLiteStatement.bindLong(18, (long) stickerItem2.getId());
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE OR ABORT `sticker_item` SET `id` = ?,`name` = ?,`position` = ?,`category_id` = ?,`request_time` = ?,`file_path` = ?,`file_url` = ?,`file_md5` = ?,`thumbnail_path` = ?,`thumbnail_url` = ?,`thumbnail_md5` = ?,`version` = ?,`is_valid` = ?,`is_new` = ?,`is_build_in` = ?,`download_state` = ?,`display_name` = ? WHERE `id` = ?";
    }
}
