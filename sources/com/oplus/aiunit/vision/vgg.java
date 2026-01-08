package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.R$raw;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class vgg extends Lambda implements Function1<Pair<? extends Boolean, ? extends String>, Unit> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vgg(PhotoOliveSection photoOliveSection) {
        super(1);
        this.this$0 = photoOliveSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends String> pair) {
        invoke((Pair<Boolean, String>) pair);
        return Unit.INSTANCE;
    }

    public final void invoke(Pair<Boolean, String> pair) {
        Integer value;
        String str;
        Resources resources;
        String string;
        Resources resources2;
        String string2;
        PhotoOliveSection photoOliveSection = this.this$0;
        boolean booleanValue = pair.getFirst().booleanValue();
        String second = pair.getSecond();
        cla<PageArch, PageViewModel> cla = photoOliveSection.f13946a;
        PhotoInputArgumentsViewModel.c value2 = ((PhotoViewModel) cla.B0()).J().n.getValue();
        if ((value2 != null && value2.D == 0) && !photoOliveSection.y && booleanValue && cla.d().getCurrentState() == Lifecycle.State.RESUMED && (value = ((PhotoViewModel) cla.B0()).S().v.getValue()) != null && value.intValue() == 0) {
            PhotoItemViewData f = e7j.f(((PhotoViewModel) cla.B0()).H());
            if (Intrinsics.areEqual(f != null ? f.c : null, second)) {
                InvokeFrom value3 = ((PhotoViewModel) cla.B0()).J().e.getValue();
                if (!Intrinsics.areEqual(value3 != null ? value3.b : null, "recent_delete_page")) {
                    boolean e = bq4.e("feature_olive_slow_motion_recommend_popup_shown", false, 4);
                    T value4 = photoOliveSection.D().T().w.getValue();
                    Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean booleanValue2 = ((Boolean) value4).booleanValue();
                    if (!e && !booleanValue2 && !Intrinsics.areEqual(((PhotoViewModel) cla.B0()).L().w.getValue(), Boolean.TRUE)) {
                        Context P = photoOliveSection.f13946a.P();
                        BaseActivity baseActivity = P instanceof BaseActivity ? (BaseActivity) P : null;
                        if (baseActivity != null) {
                            int i = R$raw.olive_slow_motion_recommend;
                            Context B = photoOliveSection.B();
                            String str2 = (B == null || (resources2 = B.getResources()) == null || (string2 = resources2.getString(R$string.photopage_olive_slow_motion)) == null) ? "" : string2;
                            Context B2 = photoOliveSection.B();
                            if (B2 == null || (resources = B2.getResources()) == null || (string = resources.getString(R$string.photopage_olive_slow_motion_recommend_desc)) == null) {
                                str = "";
                            } else {
                                str = string;
                            }
                            OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog = new OliveSlowMotionRecommendDialog(baseActivity, i, str2, str, new ufg(photoOliveSection), new vfg(photoOliveSection));
                            photoOliveSection.z = oliveSlowMotionRecommendDialog;
                            wfg wfg = new wfg(photoOliveSection, second, baseActivity);
                            Lifecycle lifecycle = photoOliveSection.b;
                            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                            Intrinsics.checkNotNullParameter(wfg, "onFinish");
                            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), null, null, new h3e(oliveSlowMotionRecommendDialog, wfg, null), 3, null);
                        }
                    }
                }
            }
        }
    }
}
