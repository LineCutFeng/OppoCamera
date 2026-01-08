package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.language.Soundex;

/* compiled from: IAdapterConfigProvider.kt */
/* loaded from: classes10.dex */
public final class mk extends Lambda implements Function0<String> {
    final /* synthetic */ int $itemViewType;
    final /* synthetic */ lk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mk(int i, lk lkVar) {
        super(0);
        this.$itemViewType = i;
        this.this$0 = lkVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "itemType notFound,use first config,type:" + this.$itemViewType + Soundex.SILENT_MARKER + this.this$0.d().size() + ' ' + this.this$0.getClass().getSimpleName();
    }
}
