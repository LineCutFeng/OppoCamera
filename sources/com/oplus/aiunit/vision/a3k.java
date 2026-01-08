package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.api.ICloudSyncDM;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class a3k implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f1775a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ICloudSyncDM c;
    public final /* synthetic */ Activity d;

    public /* synthetic */ a3k(SettingsActivity.SettingFragment settingFragment, boolean z, ICloudSyncProxyDM iCloudSyncProxyDM, FragmentActivity fragmentActivity) {
        this.f1775a = settingFragment;
        this.b = z;
        this.c = iCloudSyncProxyDM;
        this.d = fragmentActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        int i = SettingsActivity.SettingFragment.R;
        SettingsActivity.SettingFragment settingFragment = this.f1775a;
        settingFragment.getClass();
        boolean z = this.b;
        ICloudSyncDM iCloudSyncDM = this.c;
        if (z) {
            ynm.c(kom.b, "2006003001", "2006003", null, false, new n2k(true, true, iCloudSyncDM.u()), 12);
        }
        iCloudSyncDM.V0(this.d, z, new rij(2), new kf3(settingFragment, 1));
        return null;
    }
}
