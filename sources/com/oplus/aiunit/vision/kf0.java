package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class kf0 extends Lambda implements Function1<OperationType, List<Pair<? extends ContentValues, ? extends ContentValues>>> {
    public static final kf0 INSTANCE = new kf0();

    public kf0() {
        super(1);
    }

    public final List<Pair<ContentValues, ContentValues>> invoke(OperationType operationType) {
        Intrinsics.checkNotNullParameter(operationType, "it");
        return new ArrayList();
    }
}
