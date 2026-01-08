package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.manager.AppModule;
import com.google.android.material.search.SearchView;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.basebiz.widget.filter.PersonalFilterPanelView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewContentClipMode;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection$ratioMenuDataAdapter$1;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.GPOptimizationOption;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class q31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8794a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q31(Object obj, int i) {
        this.f8794a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        int i = this.f8794a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppModule appModule = (AppModule) obj;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                appModule.getClass();
                bq4.e("feature_is_support_side_pane", false, 6);
                return;
            case 1:
                ((SearchView) obj).lambda$requestFocusAndShowKeyboard$8();
                return;
            case 2:
                PersonalFilterPanelView.a((PersonalFilterPanelView) obj);
                return;
            case 3:
                kd5 kd5 = (kd5) obj;
                Intrinsics.checkNotNullParameter(kd5, "this$0");
                if (kd5.j == 1) {
                    j79.b();
                }
                int i2 = kd5.j;
                if (i2 == 1) {
                    gxc.m(kd5, "result_success", MapsKt.mapOf(new Pair("result", Integer.valueOf(i2))), new gxc.c("success", null), false, 8);
                    return;
                } else {
                    gxc.m(kd5, "result_error_no_data", MapsKt.mapOf(new Pair("result", Integer.valueOf(i2))), new gxc.c("failed_unknown", null), false, 8);
                    return;
                }
            case 4:
                Function0 function0 = (Function0) obj;
                int i3 = AiCompositionCapsuleView.y;
                Intrinsics.checkNotNullParameter(function0, "$tmp0");
                function0.invoke();
                return;
            case 5:
                TransformSection transformSection = (TransformSection) obj;
                doj doj = TransformSection.g0;
                Intrinsics.checkNotNullParameter(transformSection, "this$0");
                han.e(transformSection.j, "PreviewVM/ContentClipMode", PreviewContentClipMode.ONCE_ANIMATION);
                transformSection.L0(c.a.f14984a);
                TransformSection$ratioMenuDataAdapter$1 transformSection$ratioMenuDataAdapter$1 = transformSection.H;
                int F = transformSection$ratioMenuDataAdapter$1.F();
                ArrayList arrayList = TransformSection.h0;
                if (F < 0 || F >= arrayList.size()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    float clipRatio = transformSection.D0().getClipRatio();
                    if (Float.compare(clipRatio, 0.0f) != 0 && Float.compare(clipRatio, 1.0f) != 0) {
                        float f = 1.0f / clipRatio;
                        Iterator it = arrayList.iterator();
                        int i4 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                if (((Number) it.next()).floatValue() == f) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    i4++;
                                }
                            } else {
                                i4 = -1;
                            }
                        }
                        transformSection$ratioMenuDataAdapter$1.L(i4);
                        transformSection.O0(f, true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                bj6 bj6 = (bj6) obj;
                bj6.getClass();
                bj6.T0(GPOptimizationOption.OPTION_EXPRESSION, new Function1<Boolean, Unit>(bj6) { // from class: com.oplus.aiunit.vision.yj6
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z3) {
                        bj6.D0((bj6) this.receiver, z3);
                    }
                });
                return;
            default:
                TimelineTabFragment timelineTabFragment = (TimelineTabFragment) obj;
                int i5 = TimelineTabFragment.W1;
                Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                timelineTabFragment.V4();
                return;
        }
    }
}
