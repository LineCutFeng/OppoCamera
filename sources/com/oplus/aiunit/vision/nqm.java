package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.DialogInterface;
import com.oplus.aiunit.vision.qqm;
import com.oplus.gallery.settingpage.SettingsActivity;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class nqm implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7725a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nqm(Object obj, int i) {
        this.f7725a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f7725a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                qqm qqm = (qqm) obj;
                Intrinsics.checkNotNullParameter(qqm, "this$0");
                Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
                if (e8k.g()) {
                    kg8.K("TransformManager", "createTransformDialog.onClick() isFastDoubleClick", null);
                }
                if ((dialogInterface instanceof Dialog) && ((Dialog) dialogInterface).isShowing()) {
                    kg8.e("TransformManager", "createTransformDialog onClick cancel", null);
                    dialogInterface.dismiss();
                    Iterator it = qqm.d.iterator();
                    while (it.hasNext()) {
                        uoa uoa = ((qqm.b) it.next()).f9116a;
                        if (uoa != null) {
                            uoa.cancel();
                        }
                    }
                    return;
                }
                return;
            case 1:
                Function0 function0 = (Function0) obj;
                kg8.i("ChooseSaveSizeDialog", cb3.INSTANCE, 2);
                if (function0 != null) {
                    function0.invoke();
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                    return;
                }
                return;
            default:
                ((SettingsActivity.SettingFragment) obj).p.setChecked(false);
                BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new u2k());
                return;
        }
    }
}
