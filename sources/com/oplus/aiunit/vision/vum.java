package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;

/* compiled from: TransitionDao_Impl.java */
/* loaded from: classes11.dex */
public final class vum extends EntityInsertionAdapter<TransitionItem> {
    public vum(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, TransitionItem transitionItem) {
        TransitionItem transitionItem2 = transitionItem;
        if (transitionItem2.getId() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, transitionItem2.getId());
        }
        if (transitionItem2.getNameId() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, transitionItem2.getNameId());
        }
        if (transitionItem2.getNameUrl() == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, transitionItem2.getNameUrl());
        }
        if (transitionItem2.getIconUrl() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, transitionItem2.getIconUrl());
        }
        if (transitionItem2.getIconPath() == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, transitionItem2.getIconPath());
        }
        if (transitionItem2.getResourceUrl() == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, transitionItem2.getResourceUrl());
        }
        if (transitionItem2.getResourcePath() == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, transitionItem2.getResourcePath());
        }
        if (transitionItem2.getResourceMd5() == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, transitionItem2.getResourceMd5());
        }
        supportSQLiteStatement.bindLong(9, (long) transitionItem2.getDownloadState());
        supportSQLiteStatement.bindLong(10, (long) transitionItem2.getBuiltin());
        supportSQLiteStatement.bindLong(11, (long) transitionItem2.getOrderNum());
        if (transitionItem2.getVersion() == null) {
            supportSQLiteStatement.bindNull(12);
        } else {
            supportSQLiteStatement.bindString(12, transitionItem2.getVersion());
        }
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `transition` (`_id`,`name_id`,`name_url`,`icon_url`,`icon_path`,`resource_url`,`resource_path`,`resource_md5`,`download_state`,`builtin`,`order_num`,`version`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
