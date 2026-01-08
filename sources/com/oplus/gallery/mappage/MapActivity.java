package com.oplus.gallery.mappage;

import android.os.Bundle;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;

@w6j
/* loaded from: classes9.dex */
public class MapActivity extends BasePermissionsActivity {
    public static final int[] C = {R$anim.common_fade_in, R$anim.common_fade_out, 0, 0};

    @Override // android.app.Activity
    public final void finish() {
        setResult(-1);
        super.finish();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        kg8.e("MapActivity", "onCreate", null);
        super.onCreate(bundle);
        setContentView(R$layout.map_activity_layout);
        h0(R$id.base_fragment_container, "router://map/mapview_fragment", getIntent().getExtras(), this, C);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        kg8.b("MapActivity", 3, "onDestroy");
        super.onDestroy();
    }
}
