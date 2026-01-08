package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class abk extends Lambda implements Function0<String> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public abk(ShareViewBinding shareViewBinding) {
        super(0);
        this.this$0 = shareViewBinding;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "not add SendOShareFragment, OShareShowType = " + ((ShareUtils.OShareShowType) this.this$0.o.getValue());
    }
}
