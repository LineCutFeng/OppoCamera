package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class kf3 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6281a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kf3(Object obj, int i) {
        this.f6281a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f6281a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return "handleMessage message.what = " + ((Message) obj).what;
            default:
                SettingsActivity.SettingFragment settingFragment = (SettingsActivity.SettingFragment) obj;
                int i2 = SettingsActivity.SettingFragment.R;
                settingFragment.getClass();
                BuildersKt.launch(y41.f12395a, Dispatchers.getMain(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.t2k
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        CoroutineScope coroutineScope = (CoroutineScope) obj2;
                        Continuation continuation = (Continuation) obj3;
                        int i3 = SettingsActivity.SettingFragment.R;
                        SettingsActivity.SettingFragment settingFragment2 = SettingsActivity.SettingFragment.this;
                        FragmentActivity activity = settingFragment2.getActivity();
                        if (activity != null) {
                            er4.a aVar = new er4.a(activity);
                            int i4 = R$string.common_close;
                            nqm nqm = new nqm(settingFragment2, 2);
                            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                            cOUIAlertDialogBuilder.setPositiveButton(i4, (DialogInterface.OnClickListener) nqm);
                            cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) null);
                            aVar.i(com.oplus.gallery.settingpage.R$string.setting_tip_share_album_close);
                            aVar.e(false);
                            aVar.a().k();
                        }
                        return null;
                    }
                });
                return Boolean.FALSE;
        }
    }
}
