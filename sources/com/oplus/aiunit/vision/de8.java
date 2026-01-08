package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.cloudsyncpage.gcloud.GCloudSettingsActivity;
import com.oplus.gallery.foundation.ui.ImageButtonTopTipsPreference;
import com.oplus.gallery.standard_lib.ui.prompt.ActionTopTipView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class de8 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3228a;
    public final /* synthetic */ Object b;

    public /* synthetic */ de8(Object obj, int i) {
        this.f3228a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f3228a;
        Object obj = this.b;
        switch (i) {
            case 0:
                GCloudSettingsActivity.GCloudSettingFragment gCloudSettingFragment = (GCloudSettingsActivity.GCloudSettingFragment) obj;
                int i2 = GCloudSettingsActivity.GCloudSettingFragment.r;
                Intrinsics.checkNotNullParameter(gCloudSettingFragment, "this$0");
                gCloudSettingFragment.q = true;
                ImageButtonTopTipsPreference imageButtonTopTipsPreference = gCloudSettingFragment.p;
                if (imageButtonTopTipsPreference != null) {
                    imageButtonTopTipsPreference.setVisible(false);
                    return;
                }
                return;
            default:
                int i3 = ActionTopTipView.b;
                ((View.OnClickListener) obj).onClick(view);
                return;
        }
    }
}
