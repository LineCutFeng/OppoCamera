package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Queries.kt */
/* loaded from: classes8.dex */
public final class c54 extends Lambda implements Function2<String, ra7, Unit> {
    final /* synthetic */ e54 $query;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c54(e54 e54) {
        super(2);
        this.$query = e54;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, ra7 ra7) {
        invoke(str, ra7);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, ra7 ra7) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
        this.$query.b((x44) ra7);
    }
}
