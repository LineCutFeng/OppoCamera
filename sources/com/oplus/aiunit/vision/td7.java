package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ExifInterfaceExt.kt */
/* loaded from: classes8.dex */
public final class td7 extends Lambda implements Function0<String> {
    final /* synthetic */ long $oldTagFlags;
    final /* synthetic */ Ref.LongRef $tagFlags;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public td7(long j, Ref.LongRef longRef) {
        super(0);
        this.$oldTagFlags = j;
        this.$tagFlags = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.$oldTagFlags;
        long j2 = this.$tagFlags.element;
        StringBuilder a2 = gq.a("[updateExifTagFlags], oldTagFlags= ", j, " -> newTagFlags=");
        a2.append(j2);
        return a2.toString();
    }
}
