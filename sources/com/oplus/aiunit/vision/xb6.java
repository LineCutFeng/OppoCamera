package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorAiIDPhotoBackgroundUIController.kt */
@SourceDebugExtension({"SMAP\nEditorAiIDPhotoBackgroundUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAiIDPhotoBackgroundUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/background/EditorAiIDPhotoBackgroundUIController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1855#2,2:164\n*S KotlinDebug\n*F\n+ 1 EditorAiIDPhotoBackgroundUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/background/EditorAiIDPhotoBackgroundUIController\n*L\n85#1:164,2\n*E\n"})
/* loaded from: classes10.dex */
public final class xb6 extends pe6 {
    public final ArrayList<p6f> A;
    public ImageMenuAdapter B;
    public a C;
    public int D;
    public int E;

    /* compiled from: EditorAiIDPhotoBackgroundUIController.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(p6f p6f);
    }

    /* compiled from: EditorAiIDPhotoBackgroundUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b implements BaseRecyclerAdapter.a<pya> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xb6 f12039a;

        public b(xb6 xb6) {
            this.f12039a = xb6;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, pya pya) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, pya pya) {
            xb6 xb6 = this.f12039a;
            p6f p6f = xb6.A.get(i);
            xb6.D = xb6.E;
            xb6.E = i;
            a aVar = xb6.C;
            if (aVar != null) {
                aVar.a(p6f);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, pya pya) {
            pya pya2 = pya;
            kge<Integer> kge = c9h.f2690a;
            Intrinsics.checkNotNull(pya2);
            c9h.i(MeicamBackgroundStoryboard.JSON_TYPE_NAME, c9h.b(pya2.getIconResId()));
        }
    }

    public xb6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ArrayList<p6f> arrayList = new ArrayList<>();
        int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_background_color_icon_array, context);
        Intrinsics.checkNotNull(b2);
        for (int i : b2) {
            arrayList.add(new p6f(i));
        }
        this.A = arrayList;
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.color_list)});
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_aiidphoto_background;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_background_toolbar_landscape;
        }
        return R$layout.picture3d_editor_background_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        yb6 yb6;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        zd6 zd6 = this.p;
        if (zd6 instanceof yb6) {
            yb6 = (yb6) zd6;
        } else {
            yb6 = null;
        }
        if (yb6 != null) {
            yb6.T();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.color_list);
        this.o = editorLinearListView;
        editorLinearListView.s = true;
        editorLinearListView.setEnableAdjustToSuitableSpacing(true);
        ArrayList arrayList = new ArrayList();
        Iterator<p6f> it = this.A.iterator();
        while (it.hasNext()) {
            arrayList.add(new pya(0, false, false, false, it.next().f8358a, 0, 46, null));
        }
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ImageMenuAdapter imageMenuAdapter = new ImageMenuAdapter(context, arrayList);
        this.B = imageMenuAdapter;
        this.o.setAdapter(imageMenuAdapter);
        ImageMenuAdapter imageMenuAdapter2 = this.B;
        ImageMenuAdapter imageMenuAdapter3 = null;
        if (imageMenuAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            imageMenuAdapter2 = null;
        }
        imageMenuAdapter2.L(0);
        ImageMenuAdapter imageMenuAdapter4 = this.B;
        if (imageMenuAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            imageMenuAdapter4 = null;
        }
        imageMenuAdapter4.l = false;
        ImageMenuAdapter imageMenuAdapter5 = this.B;
        if (imageMenuAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            imageMenuAdapter3 = imageMenuAdapter5;
        }
        imageMenuAdapter3.f = new b(this);
    }
}
