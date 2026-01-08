package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseTimeNodeFragment.kt */
/* loaded from: classes8.dex */
public final class hx1 extends Lambda implements Function0<Map<String, ? extends String>> {
    final /* synthetic */ int $menuItemId;
    final /* synthetic */ BaseTimeNodeFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hx1(BaseTimeNodeFragment baseTimeNodeFragment, int i) {
        super(0);
        this.this$0 = baseTimeNodeFragment;
        this.$menuItemId = i;
    }

    /* Return type fixed from 'java.util.Map<java.lang.String, java.lang.String>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Map<String, ? extends String> invoke() {
        return this.this$0.S3(this.$menuItemId);
    }
}
