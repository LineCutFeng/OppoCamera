package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.dd8;
import com.oplus.aiunit.vision.jq5;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.b;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorEnhanceTextUIController.java */
/* loaded from: classes10.dex */
public final class rh6 extends ie6 {
    public a F;
    public ArrayList G;

    /* compiled from: EditorEnhanceTextUIController.java */
    /* loaded from: classes10.dex */
    public class a extends EditorMenuAdapter {
        public final int q = this.d.getColor(R$color.base_editor_menu_item_mask);

        public a(Context context, List list) {
            super(context, list);
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final BaseRecycleViewHolder C(int i, View view) {
            BaseRecycleViewHolder C = super.C(i, view);
            ((zia) C).f(new qh6(this, (EditorAnimViewHolder) C));
            return C;
        }
    }

    @Override // com.oplus.aiunit.vision.ie6
    @Nullable
    public final View A0() {
        RecyclerView.ViewHolder findViewHolderForLayoutPosition;
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView == null || editorLinearListView.getChildCount() <= 0 || (findViewHolderForLayoutPosition = this.o.findViewHolderForLayoutPosition(this.o.getChildCount() - 1)) == null) {
            return null;
        }
        return findViewHolderForLayoutPosition.itemView;
    }

    public final void C0(int i) {
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            tyl tyl = (tyl) it.next();
            if (tyl != null && tyl.getViewId() == i) {
                it.remove();
                return;
            }
        }
    }

    public final void D0() {
        boolean z;
        h7a h7a = (h7a) ((GalleryApplication) zt4.f13129a).a(h7a.class);
        boolean z2 = false;
        if (h7a != null) {
            Boolean l6 = h7a.l6("feature_is_support_super_text_v1_ocr", false);
            if (l6 == null || !l6.booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            Boolean l62 = h7a.l6("feature_is_support_super_text_v1_convert_doc", false);
            if (l62 == null || !l62.booleanValue()) {
                z2 = true;
            }
        } else {
            z = false;
        }
        if (z2) {
            C0(R$id.picture3d_editor_id_text_convert_doc);
        }
        if (z) {
            C0(R$id.picture3d_editor_id_text_ocr);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        this.l.setVisible(false);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        super.b0(baseActivity, i, pd6);
        b.a(pd6.f8441a, new Function1() { // from class: com.oplus.aiunit.vision.ph6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Integer num = (Integer) obj;
                rh6 rh6 = rh6.this;
                mq5 mq5 = rh6.E;
                if (mq5 == null) {
                    return null;
                }
                View A0 = rh6.A0();
                kq5 kq5 = mq5.c;
                if (kq5 == null) {
                    return null;
                }
                kq5.g = A0;
                vnb vnb = ((jq5.a) kq5.h.getValue()).f5998a;
                if (vnb == null) {
                    return null;
                }
                an1.n(vnb);
                return null;
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.preview_horizontal_list);
        this.o = editorLinearListView;
        ViewGroup.LayoutParams layoutParams = editorLinearListView.getLayoutParams();
        layoutParams.height = R$dimen.picture3d_editor_menu_list_item_height;
        layoutParams.width = -2;
        this.o.setLayoutParams(layoutParams);
        int i = R$array.picture3d_editor_array_enhance_text_state_id_array;
        int i2 = R$array.picture3d_editor_array_enhance_text_state_icon_array;
        int i3 = R$array.picture3d_editor_array_enhance_text_state_text_array;
        Context context = this.c;
        this.G = kw6.p(context, i, i2, i3, 0);
        ArrayList arrayList = hd8.f5027a;
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
        ArrayList arrayList2 = hd8.f5027a;
        arrayList2.clear();
        if (defaultSharedPreferences.getBoolean("pref_doc_enable", true)) {
            dd8.a aVar = new dd8.a();
            aVar.e("doc");
            arrayList2.add(aVar);
        }
        if (defaultSharedPreferences.getBoolean("pref_ppt_enable", true)) {
            dd8.a aVar2 = new dd8.a();
            aVar2.e("ppt");
            arrayList2.add(aVar2);
        }
        if (defaultSharedPreferences.getBoolean("pref_word_enable", true)) {
            dd8.a aVar3 = new dd8.a();
            aVar3.e("word");
            arrayList2.add(aVar3);
        }
        if (defaultSharedPreferences.getBoolean("pref_excel_enable", true)) {
            dd8.a aVar4 = new dd8.a();
            aVar4.e("excel");
            arrayList2.add(aVar4);
        }
        if (defaultSharedPreferences.getBoolean("pref_ai_repair_enable", false)) {
            dd8.a aVar5 = new dd8.a();
            aVar5.e("airepair_2.0");
            arrayList2.add(aVar5);
        }
        D0();
        a aVar6 = new a(context, this.G);
        this.F = aVar6;
        aVar6.f = this;
        this.o.setOverScrollEnable(false);
        this.o.setAdapter(this.F);
        this.o.setOnForbiddenTouchListener(this);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void f0(boolean z) {
        super.f0(z);
        D0();
        this.F.notifyDataSetChanged();
    }

    @Override // com.oplus.aiunit.vision.zm6
    public final EditorLinearListView z0() {
        return this.o;
    }
}
