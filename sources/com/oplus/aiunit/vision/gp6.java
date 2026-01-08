package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.PrivacyWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.support.appcompat.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorPrivacyWatermarkUIController.kt */
@SourceDebugExtension({"SMAP\nEditorPrivacyWatermarkUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorPrivacyWatermarkUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/privacywatermark/EditorPrivacyWatermarkUIController\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,239:1\n29#2:240\n81#3:241\n*S KotlinDebug\n*F\n+ 1 EditorPrivacyWatermarkUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/privacywatermark/EditorPrivacyWatermarkUIController\n*L\n208#1:240\n208#1:241\n*E\n"})
/* loaded from: classes10.dex */
public final class gp6 extends zm6 {
    public static final int G = R$id.picture_editor_privacy_watermark_custom;
    public static final int H = R$id.picture_editor_privacy_watermark_register;
    public EditorLinearListView C;
    public PrivacyWatermarkStyleAdapter D;
    public CustomInfoEditDialogHelper E;
    public RelativeLayout F;

    /* compiled from: EditorPrivacyWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public final class a implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            cp6 cp6;
            Intrinsics.checkNotNullParameter(view, "view");
            zd6 zd6 = gp6.this.p;
            if (zd6 instanceof cp6) {
                cp6 = (cp6) zd6;
            } else {
                cp6 = null;
            }
            if (cp6 != null) {
                cp6.X(i);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            gp6 gp6;
            Context context;
            int i2;
            boolean z;
            cp6 cp6;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
            if (view.getId() == gp6.G && (context = (gp6 = gp6.this).c) != null) {
                PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter = gp6.D;
                if (privacyWatermarkStyleAdapter != null) {
                    i2 = privacyWatermarkStyleAdapter.F();
                } else {
                    i2 = -1;
                }
                if (i2 == PrivacyWatermarkStyle.CUSTOM.ordinal()) {
                    z = true;
                } else {
                    z = false;
                }
                String str = "";
                String i3 = bq4.i("privacy_watermark_custom_info_key", str);
                if (i3 == null) {
                    i3 = str;
                }
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(R$string.picture_editor_privacy_watermark_diy_title);
                if (string == null) {
                    string = str;
                }
                String string2 = context.getResources().getString(R$string.picture_editor_privacy_watermark_for_certificate);
                if (string2 != null) {
                    str = string2;
                }
                hp6 hp6 = new hp6(gp6, z, i3, i2);
                ip6 ip6 = new ip6(gp6, context);
                CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(context, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
                customInfoEditDialogHelper.c = string;
                customInfoEditDialogHelper.d = i3;
                customInfoEditDialogHelper.e = str;
                customInfoEditDialogHelper.f = true;
                customInfoEditDialogHelper.g = 30;
                customInfoEditDialogHelper.h = true;
                customInfoEditDialogHelper.m = hp6;
                customInfoEditDialogHelper.n = ip6;
                customInfoEditDialogHelper.j = true;
                customInfoEditDialogHelper.i = true;
                customInfoEditDialogHelper.k = false;
                gp6.E = customInfoEditDialogHelper;
                customInfoEditDialogHelper.show();
                zd6 zd6 = gp6.p;
                if (zd6 instanceof cp6) {
                    cp6 = (cp6) zd6;
                } else {
                    cp6 = null;
                }
                if (cp6 != null) {
                    cp6.W(i3);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gp6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
    }

    public final void A0(boolean z) {
        int i;
        EditorLinearListView editorLinearListView;
        PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter;
        vrf.b bVar = vrf.l;
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        bVar.getClass();
        if (vrf.b.c(context)) {
            i = R$layout.picture3d_editor_privacy_watermark_toolbar_landscape;
        } else {
            i = R$layout.picture3d_editor_privacy_watermark_toolbar;
        }
        int i2 = 0;
        View inflate = this.e.inflate(i, this.f, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) inflate;
        this.F = relativeLayout;
        vrf.b.a(relativeLayout);
        x(this.F, true, false);
        RelativeLayout relativeLayout2 = this.F;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackgroundResource(R$color.picture3d_editor_watermark_title_bar_bg_color);
        }
        this.h.setBackgroundResource(R$color.picture3d_editor_watermark_title_bar_bg_color);
        RelativeLayout relativeLayout3 = this.F;
        if (relativeLayout3 != null) {
            editorLinearListView = (EditorLinearListView) relativeLayout3.findViewById(R$id.privacy_watermark_list);
        } else {
            editorLinearListView = null;
        }
        this.C = editorLinearListView;
        ArrayList<sl6> o = kw6.o(context, R$array.picture3d_editor_array_privacy_watermark_style_id_array, R$array.picture3d_editor_array_privacy_watermark_style_icon_array, R$array.picture3d_editor_array_privacy_watermark_style_text_array);
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter2 = new PrivacyWatermarkStyleAdapter(context, o);
        this.D = privacyWatermarkStyleAdapter2;
        privacyWatermarkStyleAdapter2.f = new a();
        EditorLinearListView editorLinearListView2 = this.C;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setAdapter(privacyWatermarkStyleAdapter2);
        }
        if (!z && (privacyWatermarkStyleAdapter = this.D) != null) {
            Iterator it = privacyWatermarkStyleAdapter.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int i3 = i2 + 1;
                if (((sl6) it.next()).getViewId() == H) {
                    privacyWatermarkStyleAdapter.L(i2);
                    break;
                }
                i2 = i3;
            }
        }
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.f();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        CustomInfoEditDialogHelper customInfoEditDialogHelper = this.E;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        i0(this.F, false);
        RelativeLayout relativeLayout = this.F;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundResource(17170445);
        }
        this.h.setBackgroundResource(17170445);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture_editor_privacy_watermark;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_gl_action_bar_menu_items_default_top_margin;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        cp6 cp6;
        d4i d4i;
        cp6 cp62;
        c4i c4i;
        PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter;
        jsn jsn;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        if (pd6.f8441a.e.b()) {
            i0(this.F, false);
            A0(true);
            zd6 zd6 = this.p;
            gp6 gp6 = null;
            if (zd6 instanceof cp6) {
                cp6 = (cp6) zd6;
            } else {
                cp6 = null;
            }
            if (cp6 != null) {
                ljk ljk = cp6.g;
                if (ljk instanceof d4i) {
                    d4i = (d4i) ljk;
                } else {
                    d4i = null;
                }
                if (d4i != null) {
                    zd6 zd62 = d4i.e;
                    if (zd62 instanceof cp6) {
                        cp62 = (cp6) zd62;
                    } else {
                        cp62 = null;
                    }
                    if (cp62 != null) {
                        isn b0 = d4i.b0();
                        if (b0 == null || (jsn = b0.e) == null) {
                            c4i = null;
                        } else {
                            c4i = jsn.f;
                        }
                        pe6 pe6 = cp62.h;
                        if (pe6 instanceof gp6) {
                            gp6 = (gp6) pe6;
                        }
                        if (gp6 != null && c4i != null && (privacyWatermarkStyleAdapter = gp6.D) != null) {
                            privacyWatermarkStyleAdapter.L(c4i.f2642a.ordinal());
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        A0(false);
    }

    @Override // com.oplus.aiunit.vision.zm6
    public final EditorLinearListView z0() {
        return this.o;
    }
}
