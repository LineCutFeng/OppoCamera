package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.questionnaire.QuestionnaireActivity;
import com.oplus.gallery.questionnaire.R$string;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiData;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.widget.ratioselector.RatioAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zbi implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12923a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zbi(int i, Object obj, Object obj2, Object obj3) {
        this.f12923a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f12923a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                Activity activity = (Activity) obj3;
                QuestionnaireUiData questionnaireUiData = (QuestionnaireUiData) obj2;
                QuestionnaireUiDataWithServiceId questionnaireUiDataWithServiceId = (QuestionnaireUiDataWithServiceId) obj;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                Intrinsics.checkNotNullParameter(questionnaireUiData, "$uiData");
                Intrinsics.checkNotNullParameter(questionnaireUiDataWithServiceId, "$questionnaireUiData");
                lzb.d("QuestionnaireCardLazyLoader", "updateCardLayoutByUiData -> click DoAction");
                if (NetworkMonitor.c()) {
                    Intent intent = new Intent(activity, QuestionnaireActivity.class);
                    String linkUrl = questionnaireUiData.getAttributes().getLinkUrl();
                    if (linkUrl == null) {
                        linkUrl = "";
                    }
                    intent.putExtra(MapBundleKey.MapObjKey.OBJ_URL, linkUrl);
                    intent.putExtra("id", questionnaireUiDataWithServiceId.getServiceId());
                    activity.startActivity(intent);
                    return;
                }
                Toast.makeText(activity, activity.getResources().getText(R$string.no_internet_connection), 0).show();
                return;
            default:
                RatioAdapter ratioAdapter = (RatioAdapter) obj3;
                RatioAdapter.RatioViewHolder ratioViewHolder = (RatioAdapter.RatioViewHolder) obj2;
                dfi dfi = (dfi) obj;
                int i2 = RatioAdapter.RatioViewHolder.f;
                Intrinsics.checkNotNullParameter(ratioAdapter, "this$0");
                Intrinsics.checkNotNullParameter(ratioViewHolder, "this$1");
                Intrinsics.checkNotNullParameter(dfi, "$option");
                if (ratioAdapter.e) {
                    ratioViewHolder.b.setSelected(true);
                    ratioViewHolder.itemView.setSelected(true);
                    ratioViewHolder.d.setSelected(true);
                    ratioAdapter.z(Integer.valueOf(dfi.f3248a));
                    ratioViewHolder.f15915a.invoke(dfi);
                    return;
                }
                return;
        }
    }
}
