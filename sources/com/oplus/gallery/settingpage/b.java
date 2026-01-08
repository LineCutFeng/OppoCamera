package com.oplus.gallery.settingpage;

import androidx.preference.Preference;
import com.oplus.aiunit.vision.e01;
import com.oplus.gallery.business_lib.api.ISharedSyncDM;
import com.oplus.gallery.settingpage.FunctionManageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FunctionManageActivity.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ Preference $preference;
    final /* synthetic */ FunctionManageActivity.FunctionSettingFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(FunctionManageActivity.FunctionSettingFragment functionSettingFragment, Preference preference) {
        super(0);
        this.this$0 = functionSettingFragment;
        this.$preference = preference;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        FunctionManageActivity.FunctionSettingFragment functionSettingFragment = this.this$0;
        int i = FunctionManageActivity.FunctionSettingFragment.i;
        functionSettingFragment.getClass();
        ISharedSyncDM l = e01.l();
        if (l.b()) {
            l.c(false);
        }
        FunctionManageActivity.FunctionSettingFragment.O1(this.this$0, this.$preference, false);
    }
}
