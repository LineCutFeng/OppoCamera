package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautySection;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautySection$initViews$3;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BeautySection.kt */
@SourceDebugExtension({"SMAP\nBeautySection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautySection.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautySection$initTopics$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,584:1\n350#2,7:585\n*S KotlinDebug\n*F\n+ 1 BeautySection.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautySection$initTopics$1$1\n*L\n191#1:585,7\n*E\n"})
/* loaded from: classes10.dex */
public final class d02 extends Lambda implements Function1<List<? extends sl6>, Unit> {
    final /* synthetic */ BeautySection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d02(BeautySection beautySection) {
        super(1);
        this.this$0 = beautySection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends sl6> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends sl6> list) {
        n4a n4a;
        Intrinsics.checkNotNullParameter(list, "it");
        BeautySection$initViews$3 beautySection$initViews$3 = this.this$0.s;
        if (beautySection$initViews$3 != null) {
            beautySection$initViews$3.O(list);
        }
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.c()) {
            Iterator<? extends sl6> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((sl6) it.next()).getViewId() == R$id.picture3d_editor_id_beauty_one_key_beauty) {
                    break;
                }
                i++;
            }
            ((sl6) list.get(i)).setDisableStyle(true);
        }
        BeautySection$initViews$3 beautySection$initViews$32 = this.this$0.s;
        if (beautySection$initViews$32 != null) {
            beautySection$initViews$32.L(0);
        }
        EditorLinearListView editorLinearListView = this.this$0.q;
        if (editorLinearListView != null) {
            editorLinearListView.setKeepFocusItemPosition(0);
        }
    }
}
