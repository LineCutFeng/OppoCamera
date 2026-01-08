package com.oplus.gallery.settingpage.dev;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.oplus.aiunit.vision.h46;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.settingpage.R$id;
import com.oplus.gallery.settingpage.R$layout;
import kotlin.Metadata;

/* compiled from: DevActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/dev/DevActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class DevActivity extends BaseActivity {
    public static final /* synthetic */ int B = 0;
    public boolean A;

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_dev);
        TextView textView = (TextView) findViewById(R$id.capture_text);
        Button button = (Button) findViewById(R$id.btn_jump_file);
        Button button2 = (Button) findViewById(R$id.btn_capture);
        if (button2 != null) {
            button2.setOnClickListener(new h46(1, this, textView, button));
        }
    }
}
