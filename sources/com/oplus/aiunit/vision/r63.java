package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseTrackUtils.kt */
/* loaded from: classes8.dex */
public final class r63 extends Lambda implements Function1<Set<? extends Integer>, String> {
    public static final r63 INSTANCE = new r63();

    public r63() {
        super(1);
    }

    public final String invoke(Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "types");
        Intrinsics.checkNotNullParameter(set, "sceneIdList");
        Intrinsics.checkNotNullParameter("count(_id)", "projectWhere");
        String str = " SELECT count(_id) FROM local_media WHERE media_id IN ( SELECT media_id FROM local_media WHERE (cshot_id = 0 ) AND " + y63.b() + " AND _data IN (" + y63.i(set) + ")) OR media_id IN ( SELECT media_id FROM local_media WHERE (cshot_id != 0 ) AND ((relative_path LIKE '" + x53.f11975a + "') OR (relative_path LIKE '" + x53.b + "')) AND _data IN (" + y63.i(set) + ") GROUP BY cshot_id HAVING _data =  MIN (_data))";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Set<? extends Integer> set) {
        return invoke((Set<Integer>) set);
    }
}
