package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.dxc;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.oxn;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class i extends Lambda implements Function2<Integer, dxc, Unit> {
    final /* synthetic */ oxn $item;
    final /* synthetic */ int $position;
    final /* synthetic */ WatermarkPersonalizedEditSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, int i, oxn oxn) {
        super(2);
        this.this$0 = watermarkPersonalizedEditSection;
        this.$position = i;
        this.$item = oxn;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, dxc dxc) {
        invoke(num.intValue(), dxc);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, dxc dxc) {
        RecyclerView.Adapter adapter;
        List<T> list;
        oxn oxn;
        Map.Entry<Integer, Pair<String, String>> a2;
        Map.Entry<Integer, Pair<String, String>> a3;
        Map.Entry<Integer, Pair<String, String>> a4;
        Map.Entry<Integer, Pair<String, String>> a5;
        Map.Entry<Integer, Pair<String, String>> a6;
        Map.Entry<Integer, Pair<String, String>> a7;
        Intrinsics.checkNotNullParameter(dxc, "<anonymous parameter 1>");
        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.this$0;
        String N0 = watermarkPersonalizedEditSection.N0(watermarkPersonalizedEditSection.T0.get(i).intValue());
        if (N0 != null) {
            WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$1 = this.this$0.b0;
            if (!(watermarkPersonalizedEditSection$initTextEditLayout$1 == null || (list = watermarkPersonalizedEditSection$initTextEditLayout$1.c) == 0 || (oxn = (oxn) list.get(this.$position)) == null)) {
                WatermarkPersonalizedEditSection watermarkPersonalizedEditSection2 = this.this$0;
                int i2 = this.$position;
                oxn oxn2 = this.$item;
                int intValue = watermarkPersonalizedEditSection2.T0.get(i).intValue();
                int i3 = R$string.picture_editor_text_watermark_custom;
                if (intValue == i3) {
                    watermarkPersonalizedEditSection2.U0(i2, i, oxn2.getViewId());
                } else {
                    List<Integer> list2 = watermarkPersonalizedEditSection2.T0;
                    boolean z = true;
                    if (list2.get(i).intValue() == R$string.picture_editor_text_watermark_site) {
                        gmd<Map.Entry<Integer, Pair<String, String>>> gmd = watermarkPersonalizedEditSection2.v;
                        if (!(gmd == null || (a7 = gmd.a(N0)) == null)) {
                            if (a7.getValue().getSecond().length() != 0) {
                                z = false;
                            }
                            if (z) {
                                kim.g(R$string.picture_editor_toast_site_not_acquired);
                            } else {
                                Intrinsics.checkNotNullParameter(N0, "<set-?>");
                                oxn.b = N0;
                                oxn.a(a7.getValue().getSecond());
                                watermarkPersonalizedEditSection2.C0(oxn2.getViewId(), a7.getKey().intValue(), "");
                            }
                        }
                    } else if (list2.get(i).intValue() == R$string.picture_editor_text_watermark_time_and_site) {
                        gmd<Map.Entry<Integer, Pair<String, String>>> gmd2 = watermarkPersonalizedEditSection2.v;
                        if (!(gmd2 == null || (a6 = gmd2.a(N0)) == null)) {
                            if (a6.getValue().getSecond().length() != 0) {
                                z = false;
                            }
                            if (z) {
                                kim.g(R$string.picture_editor_toast_time_and_site_acquired);
                            } else {
                                Intrinsics.checkNotNullParameter(N0, "<set-?>");
                                oxn.b = N0;
                                oxn.a(a6.getValue().getSecond());
                                watermarkPersonalizedEditSection2.C0(oxn2.getViewId(), a6.getKey().intValue(), "");
                            }
                        }
                    } else if (list2.get(i).intValue() == R$string.picture_editor_text_watermark_time) {
                        gmd<Map.Entry<Integer, Pair<String, String>>> gmd3 = watermarkPersonalizedEditSection2.v;
                        if (!(gmd3 == null || (a5 = gmd3.a(N0)) == null)) {
                            if (a5.getValue().getSecond().length() != 0) {
                                z = false;
                            }
                            if (z) {
                                kim.g(R$string.picture_editor_toast_time_not_acquired);
                            } else {
                                Intrinsics.checkNotNullParameter(N0, "<set-?>");
                                oxn.b = N0;
                                oxn.a(a5.getValue().getSecond());
                                watermarkPersonalizedEditSection2.C0(oxn2.getViewId(), a5.getKey().intValue(), "");
                            }
                        }
                    } else if (list2.get(i).intValue() == R$string.picture_editor_text_watermark_model) {
                        gmd<Map.Entry<Integer, Pair<String, String>>> gmd4 = watermarkPersonalizedEditSection2.v;
                        if (!(gmd4 == null || (a4 = gmd4.a(N0)) == null)) {
                            if (a4.getValue().getSecond().length() != 0) {
                                z = false;
                            }
                            if (z) {
                                kim.g(R$string.picture_editor_toast_model_not_acquired);
                            } else {
                                Intrinsics.checkNotNullParameter(N0, "<set-?>");
                                oxn.b = N0;
                                oxn.a(a4.getValue().getSecond());
                                watermarkPersonalizedEditSection2.C0(oxn2.getViewId(), a4.getKey().intValue(), "");
                            }
                        }
                    } else if (list2.get(i).intValue() == R$string.picture_editor_text_watermark_image_parameters) {
                        gmd<Map.Entry<Integer, Pair<String, String>>> gmd5 = watermarkPersonalizedEditSection2.v;
                        if (!(gmd5 == null || (a3 = gmd5.a(N0)) == null)) {
                            if (a3.getValue().getSecond().length() != 0) {
                                z = false;
                            }
                            if (z) {
                                kim.g(R$string.picture_editor_toast_image_params_not_acquired);
                            } else {
                                Intrinsics.checkNotNullParameter(N0, "<set-?>");
                                oxn.b = N0;
                                oxn.a(a3.getValue().getSecond());
                                watermarkPersonalizedEditSection2.C0(oxn2.getViewId(), a3.getKey().intValue(), "");
                            }
                        }
                    } else {
                        int intValue2 = list2.get(i).intValue();
                        int i4 = g.v0;
                        if (intValue2 == g.b.a()) {
                            int viewId = oxn2.getViewId();
                            String str = oxn.c;
                            String str2 = oxn.b;
                            Context context = watermarkPersonalizedEditSection2.h;
                            watermarkPersonalizedEditSection2.B0(i2, str, i, viewId, Intrinsics.areEqual(str2, context != null ? context.getString(i3) : null));
                        } else {
                            gmd<Map.Entry<Integer, Pair<String, String>>> gmd6 = watermarkPersonalizedEditSection2.v;
                            if (!(gmd6 == null || (a2 = gmd6.a(N0)) == null)) {
                                Intrinsics.checkNotNullParameter(N0, "<set-?>");
                                oxn.b = N0;
                                oxn.a(a2.getValue().getSecond());
                                watermarkPersonalizedEditSection2.C0(oxn2.getViewId(), a2.getKey().intValue(), "");
                            }
                        }
                    }
                }
            }
            EditorLinearListView editorLinearListView = this.this$0.a0;
            if (editorLinearListView != null && (adapter = editorLinearListView.getAdapter()) != null) {
                adapter.notifyItemChanged(this.$position);
            }
        }
    }
}
