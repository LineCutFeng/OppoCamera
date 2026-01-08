package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.gallery.widgetpage.R$string;
import com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerFragment;
import com.support.appcompat.R$anim;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class urk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10951a;
    public final /* synthetic */ Object b;

    public /* synthetic */ urk(Object obj, int i) {
        this.f10951a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f10951a;
        Object obj = this.b;
        switch (i) {
            case 0:
                wrk wrk = (wrk) obj;
                Intrinsics.checkNotNullParameter(wrk, "this$0");
                wrk.a();
                return;
            case 1:
                OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog = (OliveSlowMotionRecommendDialog) obj;
                String str = OliveSlowMotionRecommendDialog.j;
                Intrinsics.checkNotNullParameter(oliveSlowMotionRecommendDialog, "this$0");
                AlertDialog alertDialog = oliveSlowMotionRecommendDialog.f;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                oliveSlowMotionRecommendDialog.c.invoke();
                return;
            case 2:
                COUICheckBox cOUICheckBox = (COUICheckBox) obj;
                cOUICheckBox.setChecked(!cOUICheckBox.isChecked());
                return;
            default:
                CustomPictureManagerFragment customPictureManagerFragment = (CustomPictureManagerFragment) obj;
                int i2 = CustomPictureManagerFragment.P;
                Intrinsics.checkNotNullParameter(customPictureManagerFragment, "this$0");
                if (!e8k.h(500)) {
                    if (customPictureManagerFragment.O > 0) {
                        Bundle bundle = new Bundle();
                        bundle.putString("widget_code", customPictureManagerFragment.D);
                        bundle.putInt("widget_mode", customPictureManagerFragment.F);
                        new a7l.a((Object) customPictureManagerFragment, bundle, new pkh("router://widget/display_list_activity"), (Integer) null, (Bundle) null, false, false, (Function1) h15.INSTANCE, 248).a();
                        FragmentActivity activity = customPictureManagerFragment.getActivity();
                        if (activity != null) {
                            activity.overridePendingTransition(R$anim.coui_push_up_enter_activitydialog, R$anim.coui_zoom_fade_enter);
                        }
                        PanelFragment panelFragment = customPictureManagerFragment.C;
                        if (panelFragment != null) {
                            panelFragment.dismiss();
                            return;
                        }
                        return;
                    }
                    lsj<fue> a2 = uue.c.a(-1);
                    FragmentActivity activity2 = customPictureManagerFragment.getActivity();
                    if (activity2 == null) {
                        kg8.e("WidgetModeSelectionFragment", "goToSelectPage: activity is null.", null);
                        return;
                    }
                    FragmentManager supportFragmentManager = activity2.getSupportFragmentManager();
                    Bundle createBundle = new SelectInputData(0, true, false, 4, 0, 50, 0, R$string.widget_custom_tip_num_limit, 0, 0, 0, 0, 0, null, a2.f6904a, null, null, null, null, null, null, null, false, 0, 0, false, false, 134201173, null).createBundle();
                    createBundle.putString("request_key", "widgetModeSelection.requestKey");
                    PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
                    if (panelDialog != null) {
                        panelDialog.R1("widgetModeSelection.requestKey", new FragmentResultListener() { // from class: com.oplus.aiunit.vision.g15
                            @Override // androidx.fragment.app.FragmentResultListener
                            public final void onFragmentResult(String str2, Bundle bundle2) {
                                boolean z;
                                int i3 = CustomPictureManagerFragment.P;
                                CustomPictureManagerFragment customPictureManagerFragment2 = CustomPictureManagerFragment.this;
                                Intrinsics.checkNotNullParameter(customPictureManagerFragment2, "this$0");
                                Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 0>");
                                Intrinsics.checkNotNullParameter(bundle2, "bundle");
                                customPictureManagerFragment2.getClass();
                                if (bundle2 != null) {
                                    if (bundle2.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                                        kg8.K("WidgetModeSelectionFragment", "onSelectionFinished: cancel select items.", null);
                                        return;
                                    }
                                    String[] stringArray = bundle2.getStringArray("result_data_list");
                                    boolean z2 = true;
                                    if (stringArray != null) {
                                        if (stringArray.length == 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (!z) {
                                            z2 = false;
                                        }
                                    }
                                    if (z2) {
                                        kg8.K("WidgetModeSelectionFragment", "onSelectionFinished: no selected items.", null);
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList(stringArray.length);
                                    for (String str3 : stringArray) {
                                        arrayList.add(fue.b(str3));
                                    }
                                    FragmentActivity activity3 = customPictureManagerFragment2.getActivity();
                                    if (activity3 != null) {
                                        yv7 yv7 = new yv7(activity3, arrayList, new j15(customPictureManagerFragment2, arrayList), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT);
                                        yv7.a();
                                        mp1 b = yv7.b();
                                        if (b != null) {
                                            wv7.c(b);
                                            Lifecycle lifecycle = customPictureManagerFragment2.getLifecycle();
                                            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                                            Intrinsics.checkNotNullParameter(b, "<this>");
                                            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                                            fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
                                        }
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
