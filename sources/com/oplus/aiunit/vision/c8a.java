package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* compiled from: IDataChangeObserver.kt */
/* loaded from: classes9.dex */
public interface c8a {
    void a(w35 w35);

    void e(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map, boolean z);
}
