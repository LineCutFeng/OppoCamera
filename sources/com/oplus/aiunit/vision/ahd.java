package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.navigation.NavigationView;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.jle;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import com.oplus.gallery.settingpage.CloudStorageSpacePreference;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.bm.Rule;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ahd implements CanvasCompat.CanvasOperation, fel.a, haa, SettingsActivity.b, bkl, Rule.RPattern {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f1932a;

    public /* synthetic */ ahd(Object obj) {
        this.f1932a = obj;
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) this.f1932a;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        integratePermissionManager.l();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.g3.invoke$lambda$0((jle) this.f1932a);
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.b
    public final void d(FragmentActivity fragmentActivity) {
        CloudStorageSpacePreference.FunctionType functionType = (CloudStorageSpacePreference.FunctionType) this.f1932a;
        int i = SettingsActivity.SettingFragment.R;
        if (CloudStorageSpacePreference.FunctionType.STORAGE_SPACE_MANAGER == functionType) {
            e01.c().S0(fragmentActivity);
        } else {
            e01.c().A(fragmentActivity, CloudUpgradeDialogFromType.FROM_SETUP);
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return sn4.a("insert exception:", (Exception) this.f1932a);
    }

    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
    public final boolean isMatch(CharSequence charSequence) {
        return Rule.endsWith(charSequence, (String) this.f1932a);
    }

    @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
    public final void run(Canvas canvas) {
        NavigationView.a((NavigationView) this.f1932a, canvas);
    }
}
