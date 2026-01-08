package com.oplus.gallery.widgetpage.ui.displaylist;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.jtk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.yn;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.widgetpage.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WidgetDisplayListActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/widgetpage/ui/displaylist/WidgetDisplayListActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class WidgetDisplayListActivity extends BasePermissionsActivity {
    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R$anim.base_fragment_enter_empty_anim, R$anim.oplus_rounded_corners_base_fragment_push_down);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f0();
        String g = p7b.g(getIntent(), "widget_code");
        if (TextUtils.isEmpty(g)) {
            kg8.o("WidgetDisplayListActivity", "onCreate widgetCode=" + g + " invalid!", null);
            finish();
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int i = R$id.base_fragment_container;
        pkh pkh = new pkh("router://widget/display_list_fragment");
        Bundle a2 = yn.a("widget_code", g);
        a2.putInt("widget_mode", p7b.d(0, getIntent(), "widget_mode"));
        a2.putString("media-path", t1l.L1.e(g).toString());
        a2.putString("model_type", "/Local/WidgetDisplayListAlbum");
        a2.putString("album_title", getString(R$string.widget_custom_title));
        a2.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, true);
        int[] iArr = jtk.j;
        Intrinsics.checkNotNull(supportFragmentManager);
        i58.e(supportFragmentManager, null, i, pkh, null, null, a2, this, true, iArr, 1, 25);
    }
}
