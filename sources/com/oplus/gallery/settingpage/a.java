package com.oplus.gallery.settingpage;

import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.settingpage.FunctionManageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FunctionManageActivity.kt */
/* loaded from: classes10.dex */
public final class a implements OnCloudSwitchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f15402a;
    public final /* synthetic */ ICloudSyncProxyDM b;
    public final /* synthetic */ FunctionManageActivity.FunctionSettingFragment c;

    public a(b bVar, ICloudSyncProxyDM iCloudSyncProxyDM, FunctionManageActivity.FunctionSettingFragment functionSettingFragment) {
        this.f15402a = bVar;
        this.b = iCloudSyncProxyDM;
        this.c = functionSettingFragment;
    }

    @Override // com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener
    public final void a(OnCloudSwitchListener.SwitchType switchType, boolean z) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        if (switchType == OnCloudSwitchListener.SwitchType.ALBUM_SYNC && !z) {
            this.f15402a.invoke();
            this.b.E(this);
            this.c.h = null;
        }
    }
}
