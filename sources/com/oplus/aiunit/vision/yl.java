package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class yl extends Lambda implements Function0<String> {
    final /* synthetic */ gm.h $decodeOption;
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yl(gm.h hVar, Throwable th) {
        super(0);
        this.$decodeOption = hVar;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("decodeFromExifIfNeed filePath:");
        sb.append(hma.l(this.$decodeOption.f4641a));
        sb.append(" error:");
        return hb5.b(this.$it, sb);
    }
}
