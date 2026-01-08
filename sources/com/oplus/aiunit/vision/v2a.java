package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.List;
import kotlin.Pair;
import kotlin.ranges.IntRange;

/* compiled from: AlbumDataCacheManager.kt */
/* loaded from: classes8.dex */
public interface v2a {
    int a();

    List<qlc> b(IntRange intRange);

    int c();

    boolean d(Pair<? extends OperationType, Pair<ContentValues, ContentValues>> pair);

    void e(List list, IntRange intRange);

    void f(int i);

    boolean g();

    int getItemCount();

    int h(fue fue);

    void i(int i);

    void j(int i);
}
