package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.pkh;
import com.oplus.gallery.business_lib.cloudsync.FaqItem;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSettingsActivity.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ FaqItem $item;
    final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, FaqItem faqItem) {
        super(0);
        this.this$0 = cloudSettingFragment;
        this.$item = faqItem;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        FragmentActivity activity = this.this$0.getActivity();
        Bundle bundle = new Bundle();
        bundle.putString("key_url", this.$item.getTarget());
        new a7l.a((Object) activity, bundle, new pkh("router://base/common_web_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }
}
