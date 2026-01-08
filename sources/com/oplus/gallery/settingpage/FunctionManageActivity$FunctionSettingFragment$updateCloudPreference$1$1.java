package com.oplus.gallery.settingpage;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.cd8;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.settingpage.FunctionManageActivity;
import com.oplus.gallery.settingpage.a;
import com.oplus.gallery.settingpage.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FunctionManageActivity.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/settingpage/FunctionManageActivity$FunctionSettingFragment$updateCloudPreference$1$1", "Landroidx/preference/Preference$OnPreferenceChangeListener;", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FunctionManageActivity$FunctionSettingFragment$updateCloudPreference$1$1 implements Preference.OnPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FunctionManageActivity.FunctionSettingFragment f15393a;

    public FunctionManageActivity$FunctionSettingFragment$updateCloudPreference$1$1(FunctionManageActivity.FunctionSettingFragment functionSettingFragment) {
        this.f15393a = functionSettingFragment;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        Boolean bool;
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            FunctionManageActivity.FunctionSettingFragment functionSettingFragment = this.f15393a;
            if (booleanValue) {
                FunctionManageActivity.FunctionSettingFragment.O1(functionSettingFragment, preference, booleanValue);
            } else if (e01.c().b1() || e01.l().b()) {
                int i = FunctionManageActivity.FunctionSettingFragment.i;
                Context context = functionSettingFragment.getContext();
                if (context != null) {
                    er4.a aVar = new er4.a(context);
                    aVar.q(LayoutInflater.from(context).inflate(R$layout.setting_disable_cloud_function_dialog, (ViewGroup) null));
                    int i2 = R$string.common_close;
                    cd8 cd8 = new DialogInterface.OnClickListener(preference) { // from class: com.oplus.aiunit.vision.cd8
                        public final /* synthetic */ Preference b;

                        {
                            this.b = r2;
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            int i4 = FunctionManageActivity.FunctionSettingFragment.i;
                            FunctionManageActivity.FunctionSettingFragment functionSettingFragment2 = FunctionManageActivity.FunctionSettingFragment.this;
                            Intrinsics.checkNotNullParameter(functionSettingFragment2, "this$0");
                            functionSettingFragment2.getClass();
                            b bVar = new b(functionSettingFragment2, this.b);
                            ICloudSyncProxyDM c = e01.c();
                            if (c.b1()) {
                                a aVar2 = new a(bVar, c, functionSettingFragment2);
                                c.T0(aVar2);
                                functionSettingFragment2.h = aVar2;
                                FragmentActivity activity = functionSettingFragment2.getActivity();
                                if (activity != null) {
                                    Intrinsics.checkNotNull(activity);
                                    c.n(activity, false, CloudSyncOpenEntrance.SETTING, false);
                                    return;
                                }
                                return;
                            }
                            bVar.invoke();
                        }
                    };
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                    cOUIAlertDialogBuilder.setNeutralButton(i2, (DialogInterface.OnClickListener) cd8);
                    cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) null);
                    aVar.i(R$string.setting_disable_cloud_service_dialog_title);
                    aVar.e(false);
                    aVar.a().k();
                }
            } else {
                FunctionManageActivity.FunctionSettingFragment.O1(functionSettingFragment, preference, booleanValue);
            }
        }
        return false;
    }
}
