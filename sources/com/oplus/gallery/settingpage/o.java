package com.oplus.gallery.settingpage;

import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.e3k;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yc3;
import com.oplus.gallery.settingpage.SettingsActivity;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class o extends SettingsActivity.PreferenceChangeListener<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f15405a;

    public o(SettingsActivity.SettingFragment settingFragment) {
        this.f15405a = settingFragment;
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        Boolean bool = (Boolean) obj;
        SettingsActivity.SettingFragment settingFragment = this.f15405a;
        FragmentActivity activity = settingFragment.getActivity();
        if (activity == null || activity.isFinishing() || e8k.g()) {
            return false;
        }
        if (bool.booleanValue()) {
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new e3k());
            int i = SettingsActivity.SettingFragment.R;
            settingFragment.T1(true);
            return false;
        }
        int i2 = SettingsActivity.SettingFragment.R;
        yc3 yc3 = new yc3();
        String string = settingFragment.getString(R$string.setting_card_case_dialog_title);
        Intrinsics.checkNotNullParameter(string, "title");
        yc3.e = string;
        Intrinsics.checkNotNullParameter(settingFragment, "fragment");
        yc3.d = new WeakReference<>(settingFragment);
        yc3.d(settingFragment.getLifecycle());
        jxc.e(32, yc3.a(), new Function2() { // from class: com.oplus.aiunit.vision.d3k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                Map map = (Map) obj3;
                int i3 = SettingsActivity.SettingFragment.R;
                SettingsActivity.SettingFragment settingFragment2 = SettingsActivity.SettingFragment.this;
                settingFragment2.getClass();
                if (!"result_success".equals((String) obj2)) {
                    return null;
                }
                settingFragment2.T1(false);
                return null;
            }
        }, null);
        return false;
    }
}
