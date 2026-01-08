package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class b4b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2216a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b4b(Object obj, int i) {
        this.f2216a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f2216a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) obj;
                Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                dialogInterface.dismiss();
                integratePermissionManager.h(true);
                return;
            case 1:
                cpj cpj = (cpj) obj;
                Intrinsics.checkNotNullParameter(cpj, "this$0");
                cpj.e();
                cpj.k = null;
                return;
            case 2:
                SettingsActivity.SettingFragment settingFragment = (SettingsActivity.SettingFragment) obj;
                int i3 = SettingsActivity.SettingFragment.R;
                settingFragment.getClass();
                vid.h(true);
                settingFragment.Y1(true);
                settingFragment.O1(true);
                dialogInterface.dismiss();
                return;
            default:
                Function0 function0 = (Function0) obj;
                int i4 = SharedAlbumTimelineFragment.y1;
                Intrinsics.checkNotNullParameter(function0, "$negativeButtonClick");
                function0.invoke();
                return;
        }
    }
}
