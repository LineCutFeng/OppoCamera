package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import kotlin.Pair;

/* compiled from: AlbumDataCacheManager.kt */
/* loaded from: classes8.dex */
public interface w2a {
    qwb a(ContentValues contentValues);

    int b(qlc qlc, ContentValues contentValues);

    OperationType c(OperationType operationType, Pair<ContentValues, ContentValues> pair);

    int d(qlc qlc, qlc qlc2);
}
