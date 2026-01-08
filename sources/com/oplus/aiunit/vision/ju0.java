package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.search.data.QueryResultEntry;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class ju0 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        String str = ((QueryResultEntry) obj).mName;
        if (str == null) {
            str = "";
        }
        return !str.contains(",");
    }
}
