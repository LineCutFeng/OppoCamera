package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class wak extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wak(ShareViewBinding shareViewBinding, BaseActivity baseActivity) {
        super(1);
        this.this$0 = shareViewBinding;
        this.$activity = baseActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            ShareViewBinding shareViewBinding = this.this$0;
            BaseActivity baseActivity = this.$activity;
            if (!shareViewBinding.d(baseActivity)) {
                new bce(baseActivity).a();
            }
        }
    }
}
