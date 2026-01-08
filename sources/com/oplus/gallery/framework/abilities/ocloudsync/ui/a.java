package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.pkh;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSettingsActivity.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function0<Unit> {
    final /* synthetic */ FragmentActivity $it;
    final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

    /* compiled from: CloudSettingsActivity.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0822a extends Lambda implements Function0<Unit> {
        final /* synthetic */ FragmentActivity $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0822a(FragmentActivity fragmentActivity) {
            super(0);
            this.$it = fragmentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            new a7l.a((Object) this.$it, (Bundle) null, new pkh("router://cloud/sync_open_devices"), (Integer) null, (Bundle) null, false, false, (Function1) null, 506).a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, FragmentActivity fragmentActivity) {
        super(0);
        this.this$0 = cloudSettingFragment;
        this.$it = fragmentActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        CloudSettingsActivity.CloudSettingFragment cloudSettingFragment = this.this$0;
        C0822a aVar = new C0822a(this.$it);
        int i = CloudSettingsActivity.CloudSettingFragment.w;
        cloudSettingFragment.O1(aVar);
    }
}
