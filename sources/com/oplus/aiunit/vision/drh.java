package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.presentation.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationSwitchProcessor.kt */
/* loaded from: classes8.dex */
public final class drh extends Lambda implements Function0<String> {
    final /* synthetic */ int $focusIndex;
    final /* synthetic */ bhh $pivot;
    final /* synthetic */ String $presentationType;
    final /* synthetic */ boolean $switchSuccess;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public drh(int i, String str, boolean z, bhh bhh, b bVar) {
        super(0);
        this.$focusIndex = i;
        this.$presentationType = str;
        this.$switchSuccess = z;
        this.$pivot = bhh;
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "switchWithAnim. targetIndex=" + this.$focusIndex + ",presentationType=" + this.$presentationType + ", success=" + this.$switchSuccess + ", pivot=" + this.$pivot + "  focusIndexCache:" + this.this$0.g;
    }
}
