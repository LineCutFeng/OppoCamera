package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class l4h extends Lambda implements Function0<String> {
    final /* synthetic */ int $count;
    final /* synthetic */ List<Object> $result;
    final /* synthetic */ int $startOffset;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l4h(List<Object> list, int i, int i2) {
        super(0);
        this.$result = list;
        this.$startOffset = i;
        this.$count = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("adjustDataRange. error! resultSize(");
        nd5.a(this.$result, sb, ") can't less than startOffset(");
        sb.append(this.$startOffset);
        sb.append("), count=");
        return kj1.a(sb, this.$count, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
