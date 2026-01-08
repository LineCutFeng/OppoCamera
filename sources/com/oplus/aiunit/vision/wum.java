package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;

/* compiled from: TransitionDao_Impl.java */
/* loaded from: classes11.dex */
public final class wum extends EntityDeletionOrUpdateAdapter<TransitionItem> {
    public wum(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, TransitionItem transitionItem) {
        TransitionItem transitionItem2 = transitionItem;
        if (transitionItem2.getId() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, transitionItem2.getId());
        }
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM `transition` WHERE `_id` = ?";
    }
}
