package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.zz7;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterAdapter;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionSection.kt */
/* loaded from: classes10.dex */
public final class iz extends Lambda implements Function1<List<? extends zz7.b>, Unit> {
    final /* synthetic */ View $container;
    final /* synthetic */ AiCompositionMaskView $maskView;
    final /* synthetic */ AiCompositionSection this$0;

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initFilterSelector. filterList is empty.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iz(AiCompositionSection aiCompositionSection, View view, AiCompositionMaskView aiCompositionMaskView) {
        super(1);
        this.this$0 = aiCompositionSection;
        this.$container = view;
        this.$maskView = aiCompositionMaskView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends zz7.b> list) {
        invoke((List<zz7.b>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<zz7.b> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        AiCompositionSection aiCompositionSection = this.this$0;
        doj doj = AiCompositionSection.Q;
        List<zz7.b> list2 = (List) han.b(aiCompositionSection.j, "AiCompositionVM/CompositionRecommendFilterList");
        if (list2 != null) {
            AiCompositionSection aiCompositionSection2 = this.this$0;
            View view = this.$container;
            AiCompositionMaskView aiCompositionMaskView = this.$maskView;
            int i = 4;
            if (list2.isEmpty()) {
                kg8.s("AiCompositionSection", 3, null, a.INSTANCE, 4);
                return;
            }
            FilterSelector filterSelector = aiCompositionSection2.D;
            filterSelector.getClass();
            Intrinsics.checkNotNullParameter(view, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(list2, "viewDataList");
            ala<EditingFragment, EditingVM> ala = filterSelector.f14715a;
            AppUiResponder.b k = ala.Y().k();
            filterSelector.n(view, k);
            FilterAdapter filterAdapter = filterSelector.m;
            if (filterAdapter != null) {
                int intValue = Integer.valueOf(filterAdapter.F()).intValue();
                ViewGroup viewGroup = filterSelector.c;
                if (viewGroup != null) {
                    i = viewGroup.getVisibility();
                }
                if (i == 0) {
                    filterSelector.m(intValue);
                }
            }
            if (aiCompositionMaskView != null) {
                aiCompositionMaskView.setOnSlideListener(filterSelector);
            }
            EditorLinearListView editorLinearListView = filterSelector.i;
            if (editorLinearListView != null) {
                String string = editorLinearListView.getContext().getString(R$string.picture3d_editor_text_ai_composition_filter_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ArrayList arrayList = filterSelector.n;
                arrayList.clear();
                arrayList.add(new t18(string, 0, R$drawable.none_filter_icon));
                if (((Boolean) filterSelector.b.getValue()).booleanValue()) {
                    String string2 = editorLinearListView.getContext().getString(R$string.picture3d_editor_text_ai_composition_auto_adjust_title);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(new t18(string2, 0, R$drawable.picture3d_ai_composition_auto_adjust));
                }
                for (zz7.b bVar : list2) {
                    zz7.a aVar = bVar.f13197a;
                    arrayList.add(new t18(aVar.f13196a, aVar.b, aVar.c));
                }
                FilterAdapter filterAdapter2 = new FilterAdapter(editorLinearListView.getContext(), arrayList);
                filterAdapter2.p = filterSelector.j(k);
                editorLinearListView.setKeepFocusItemPosition(0);
                filterAdapter2.L(0);
                filterAdapter2.o = filterSelector;
                filterSelector.m = filterAdapter2;
                editorLinearListView.setAdapter(filterAdapter2);
                filterSelector.m(0);
            }
            Intrinsics.checkNotNullParameter("", "<set-?>");
            epc.c = "";
            String string3 = ala.e().getResources().getString(R$string.track_ai_composition_filter_name_no_filter);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Intrinsics.checkNotNullParameter(string3, "<set-?>");
            epc.d = string3;
            gmd<Unit> gmd = aiCompositionSection2.s;
            if (gmd != null) {
                gmd.a(0);
            }
        }
    }
}
