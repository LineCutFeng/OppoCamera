package com.oplus.gallery.business_lib.ui.activity;

import android.os.Bundle;
import android.view.KeyEvent;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AuthorizePermissionsActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/activity/AuthorizePermissionsActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AuthorizePermissionsActivity extends BasePermissionsActivity {
    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.permission.helper.CTAHelper.a
    public final void f(CTAHelper.CTAUserOp cTAUserOp, CTAHelper.CTARegion cTARegion, int i) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(cTARegion, "region");
        super.f(cTAUserOp, cTARegion, i);
        finish();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y(getColor(R$color.common_transparent));
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        if (!CTAHelper.j()) {
            finish();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        finish();
        return true;
    }
}
