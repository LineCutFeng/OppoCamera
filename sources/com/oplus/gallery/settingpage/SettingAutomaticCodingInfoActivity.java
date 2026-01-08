package com.oplus.gallery.settingpage;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.r1k;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: SettingAutomaticCodingInfoActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingAutomaticCodingInfoActivity;", "Lcom/oplus/gallery/settingpage/BaseIntroductionActivity;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SettingAutomaticCodingInfoActivity extends BaseIntroductionActivity {
    public LinearLayout A;
    public ImageView B;

    @Override // com.oplus.gallery.settingpage.BaseIntroductionActivity
    public final void i0() {
        Pair pair;
        if (k().i.f14056a.booleanValue()) {
            if (getResources().getConfiguration().orientation == 2) {
                pair = new Pair(Integer.valueOf(getResources().getDimensionPixelSize(R$dimen.setting_introduction_multi_window_start_padding)), Integer.valueOf(getResources().getDimensionPixelSize(R$dimen.setting_introduction_multi_window_end_padding)));
            } else {
                Resources resources = getResources();
                int i = R$dimen.setting_introduction_start_padding;
                pair = new Pair(Integer.valueOf(resources.getDimensionPixelSize(i)), Integer.valueOf(getResources().getDimensionPixelSize(i)));
            }
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            LinearLayout linearLayout = this.A;
            if (linearLayout != null) {
                linearLayout.setPadding(intValue, getResources().getDimensionPixelSize(R$dimen.setting_introduction_top_padding), intValue2, 0);
            }
            LinearLayout linearLayout2 = this.A;
            if (linearLayout2 != null) {
                linearLayout2.postInvalidate();
            }
        }
    }

    @Override // com.oplus.gallery.settingpage.BaseIntroductionActivity
    public final void j0() {
        boolean z;
        int i;
        boolean z2 = false;
        boolean e = bq4.e("is_tablet", false, 6);
        if (k().g.f14056a == AppUiResponder.ScreenMode.SMALL) {
            z = true;
        } else {
            z = false;
        }
        if (k().g.f14056a == AppUiResponder.ScreenMode.LARGE) {
            z2 = true;
        }
        if (e) {
            i = R$drawable.setting_automatic_code;
        } else if (z2) {
            i = R$drawable.setting_automatic_code;
        } else if (z) {
            i = R$drawable.setting_automatic_code;
        } else {
            i = R$drawable.setting_automatic_code;
        }
        ImageView imageView = this.B;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    @Override // com.oplus.gallery.settingpage.BaseIntroductionActivity
    public final void k0(COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "toolbar");
        cOUIToolbar.setTitle(getResources().getString(R$string.setting_automatic_coding));
    }

    @Override // com.oplus.gallery.settingpage.BaseIntroductionActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        LinearLayout linearLayout;
        ViewTreeObserver viewTreeObserver;
        super.onCreate(bundle);
        this.B = (ImageView) findViewById(R$id.image_title);
        this.A = (LinearLayout) findViewById(R$id.container_content);
        TextView textView = (TextView) findViewById(R$id.instructions_two);
        textView.setVisibility(0);
        ((TextView) findViewById(R$id.introduction_content)).setText(getResources().getString(R$string.setting_introduce_automatic_coding_detail));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getResources().getString(R$string.setting_automatic_coding_instructions_one_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String format = String.format(string, Arrays.copyOf(new Object[]{getResources().getString(R$string.setting_automatic_coding_instructions_one_2)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        ((TextView) findViewById(R$id.instructions_one)).setText(Html.fromHtml(format, 0));
        String string2 = getResources().getString(R$string.setting_automatic_coding_instructions_two_1);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String format2 = String.format(string2, Arrays.copyOf(new Object[]{getResources().getString(R$string.setting_automatic_coding_instructions_two_2)}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        textView.setText(Html.fromHtml(format2, 0));
        j0();
        if (k().i.f14056a.booleanValue() && (linearLayout = this.A) != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new r1k(this));
        }
    }
}
