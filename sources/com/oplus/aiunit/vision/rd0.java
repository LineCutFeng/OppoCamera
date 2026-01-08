package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class rd0 extends Lambda implements Function1<Integer, cge> {
    final /* synthetic */ int $albumId;
    final /* synthetic */ String $albumPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rd0(int i, String str) {
        super(1);
        this.$albumId = i;
        this.$albumPath = str;
    }

    public final cge invoke(Integer num) {
        Intrinsics.checkNotNullParameter(num, "it");
        int i = this.$albumId;
        String i2 = a.i(this.$albumPath);
        String str = this.$albumPath;
        Intrinsics.checkNotNullExpressionValue(str, "$albumPath");
        return new cge(i, i2, str, 1, UseType.INSERT);
    }
}
