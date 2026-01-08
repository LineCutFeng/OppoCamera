package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import com.oplus.gallery.settingpage.SettingsAboutActivity;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustBeanId;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustmentMenuAdapter;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class tb6 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10272a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tb6(Object obj, int i) {
        this.f10272a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: com.oplus.aiunit.vision.jv */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Activity activity;
        int i = this.f10272a;
        boolean z = false;
        AiFilterMenuAdapter aiFilterMenuAdapter = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                ub6 ub6 = (ub6) obj;
                Intrinsics.checkNotNullParameter(ub6, "this$0");
                AiFilterMenuAdapter aiFilterMenuAdapter2 = ub6.D;
                if (aiFilterMenuAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                } else {
                    aiFilterMenuAdapter = aiFilterMenuAdapter2;
                }
                aiFilterMenuAdapter.X(true);
                return;
            case 1:
                TextView textView = (TextView) obj;
                int i2 = SettingsAboutActivity.B;
                Intrinsics.checkNotNullParameter(textView, "$this_apply");
                if (e01.b().a() != null) {
                    str = "https://beian.miit.gov.cn";
                } else {
                    str = null;
                }
                if (str == null || str.length() == 0) {
                    z = true;
                }
                if (z) {
                    kg8.e("SettingsAboutFragment", "filingInfoHost is invalid return", null);
                    return;
                }
                Context context = textView.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity == null) {
                    return;
                }
                if (activity.isFinishing() || activity.isDestroyed()) {
                    kg8.e("SettingsAboutFragment", "activity is not ready", null);
                    return;
                }
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                activity.startActivity(intent);
                return;
            default:
                EditorAdjustSubUIController editorAdjustSubUIController = (EditorAdjustSubUIController) obj;
                Intrinsics.checkNotNullParameter(editorAdjustSubUIController, "this$0");
                if (editorAdjustSubUIController.n0().h) {
                    kg8.c("EditorAdjustSubUIController", 3, EditorAdjustSubUIController.a.INSTANCE);
                    return;
                }
                kg8.c("EditorAdjustSubUIController", 3, EditorAdjustSubUIController.b.INSTANCE);
                AdjustVM n0 = editorAdjustSubUIController.n0();
                int i3 = 0;
                for (Object obj2 : n0.D()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    sl6 sl6 = (sl6) obj2;
                    if (i3 != 0) {
                        sl6.setDisableStyle(false);
                        sl6.setCenterText("");
                        sl6.setOldLoadProgress(sl6.getLoadProgress());
                        sl6.setLoadProgress(0.0f);
                    } else {
                        sl6.setDisableStyle(true);
                    }
                    i3 = i4;
                }
                MutableLiveData<jv> mutableLiveData = n0.f;
                jv value = mutableLiveData.getValue();
                fv fvVar = new fv();
                n0.g = fvVar;
                fvVar.s = 0;
                if (value != null) {
                    value.a(AdjustBeanId.UPDATE_ALL_VIEW);
                    value.c = 0;
                    ArrayList<sl6> D = n0.D();
                    Intrinsics.checkNotNullParameter(D, "<set-?>");
                    value.g = D;
                    value.b = n0.g;
                } else {
                    value = null;
                }
                mutableLiveData.setValue(value);
                jv value2 = mutableLiveData.getValue();
                if (value2 != 0) {
                    value2.a(AdjustBeanId.UPDATE_SEEK_BAR);
                    value2.c = 0;
                    value2.b = n0.g;
                    aiFilterMenuAdapter = value2;
                }
                mutableLiveData.setValue(aiFilterMenuAdapter);
                for (Map.Entry entry : n0.g.f4288a.entrySet()) {
                    int intValue = ((Number) entry.getKey()).intValue();
                    if (intValue != 0) {
                        n0.A(intValue, false);
                    }
                }
                EditorLinearListView editorLinearListView = editorAdjustSubUIController.E;
                if (editorLinearListView != null) {
                    editorLinearListView.scrollToPosition(0);
                }
                AdjustmentMenuAdapter adjustmentMenuAdapter = editorAdjustSubUIController.F;
                if (adjustmentMenuAdapter != null) {
                    adjustmentMenuAdapter.B();
                    return;
                }
                return;
        }
    }
}
