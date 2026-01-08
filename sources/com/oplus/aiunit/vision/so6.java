package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.oplus.aiunit.vision.pe6;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.gallery.pictureeditorpage.gl.widget.GLSplitMenu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* compiled from: EditorPreviewUIController.java */
/* loaded from: classes10.dex */
public final class so6 extends zm6 {
    public static final int Q = R$id.picture3d_editor_id_ai_repair;
    public static final int R = R$id.picture3d_editor_id_ai_filter;
    public static final int S = R$id.picture3d_editor_id_sticker;
    public static final int T = R$id.picture3d_editor_id_pm_sticker;
    public static final int U = R$id.picture3d_editor_id_eliminate_pen;
    public static final int V = R$id.picture3d_editor_id_blurring;
    public static final int W = R$id.picture3d_editor_id_hasselblad_watermark;
    public static final int X = R$id.picture3d_editor_id_watermark;
    public static final int Y = R$id.picture3d_editor_id_border;
    public static final int Z = R$id.picture3d_editor_id_olive;
    public ArrayList<sl6> F;
    public c G;
    public ArrayList<bxc> H;
    public boolean C = true;
    public boolean D = false;
    public boolean E = true;
    public final a O = new a();
    public b P = new b();

    /* compiled from: EditorPreviewUIController.java */
    /* loaded from: classes10.dex */
    public class a extends smb {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void h() {
            so6.this.C = false;
        }
    }

    /* compiled from: EditorPreviewUIController.java */
    /* loaded from: classes10.dex */
    public class b implements l7a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.l7a
        public final void a(@NonNull String str) {
            ArrayList<bxc> arrayList;
            so6 so6 = so6.this;
            ArrayList<sl6> arrayList2 = so6.F;
            if (arrayList2 == null) {
                kg8.K("EditorPreviewUIController", "onConfigChanged, mData is null,return", null);
                return;
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                sl6 sl6 = arrayList2.get(i);
                if (sl6 != null) {
                    if (str.equals("ai_eliminate_has_used") && sl6.getViewId() == so6.U) {
                        sl6.setCornerTipsShow(false);
                        so6.G.Q(i);
                    }
                    if (str.equals("first_using_border") && sl6.getViewId() == so6.Y) {
                        sl6.setCornerTipsShow(false);
                        so6.G.Q(i);
                    }
                }
            }
            if (str.equals("is_need_download_ai_eliminate") && (arrayList = so6.H) != null) {
                Iterator<bxc> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().d();
                }
            }
        }
    }

    /* compiled from: EditorPreviewUIController.java */
    /* loaded from: classes10.dex */
    public class c extends EditorMenuAdapter<sl6> {
        public final int q = this.d.getColor(R$color.base_editor_menu_item_mask);
        public final int r = this.d.getColor(R$color.base_editor_menu_out_border_color_blue);
        public final int s = this.d.getColor(R$color.base_editor_menu_item_downloading_color);
        public final float t;

        public c(so6 so6, Context context, ArrayList arrayList) {
            super(context, arrayList);
            this.t = so6.q.getFloat(R$dimen.base_editor_menu_state_disable_alpha);
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final BaseRecycleViewHolder C(int i, View view) {
            EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder = new EditorViewAlphaAnimViewHolder(view, new rw6(), new go6());
            V(editorViewAlphaAnimViewHolder);
            editorViewAlphaAnimViewHolder.i(editorViewAlphaAnimViewHolder);
            editorViewAlphaAnimViewHolder.m(this.t);
            return editorViewAlphaAnimViewHolder;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final int D(int i) {
            return R$layout.picture3d_editor_menu_item_preview_layout;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
        @SuppressLint({"StringFormatInvalid"})
        /* renamed from: R */
        public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
            int i2;
            int i3;
            super.z(baseRecycleViewHolder, i, sl6);
            COUIHintRedDot cOUIHintRedDot = (COUIHintRedDot) baseRecycleViewHolder.findViewById(R$id.item_red_dot);
            ImageView imageView = (ImageView) baseRecycleViewHolder.findViewById(R$id.item_corner_marker);
            if (imageView != null) {
                if (sl6.isIconTopTipsShow()) {
                    imageView.setVisibility(0);
                    cOUIHintRedDot.setVisibility(4);
                } else {
                    if (cOUIHintRedDot != null) {
                        if (sl6.isCornerTipsShow()) {
                            i3 = 0;
                        } else {
                            i3 = 4;
                        }
                        cOUIHintRedDot.setVisibility(i3);
                    }
                    imageView.setVisibility(4);
                }
            }
            EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(com.oplus.gallery.basebiz.R$id.base_editorMenuItem_item_icon);
            TextView textView = (TextView) baseRecycleViewHolder.findViewById(com.oplus.gallery.basebiz.R$id.base_editorMenuItem_item_name);
            if (editorMenuItemView == null || textView == null) {
                kg8.o("EditorPreviewUIController", "bindData view is null, menuItemView:" + editorMenuItemView + ", nameTextView:" + textView, null);
                return;
            }
            editorMenuItemView.setDrawBorder(false);
            ItemStatus status = sl6.getStatus();
            if (status == ItemStatus.LOADING) {
                editorMenuItemView.setNormalDrawFlag(137);
                textView.setText(this.d.getString(R$string.common_downloading_progress, Integer.valueOf((int) (sl6.getLoadProgress() * 100.0f))));
                editorMenuItemView.setItemBackgroundColor(this.s);
                editorMenuItemView.setProgress(sl6.getLoadProgress());
            } else {
                editorMenuItemView.setNormalDrawFlag(11);
                if (sl6.isSelected()) {
                    i2 = this.r;
                } else {
                    i2 = this.q;
                }
                editorMenuItemView.setItemBackgroundColor(i2);
                if (status == ItemStatus.INSTALLING) {
                    textView.setText(R$string.common_installing);
                } else if (status == ItemStatus.READY_LOAD) {
                    editorMenuItemView.setIconResource(sl6.getNonDefaultStatusIconResId());
                    editorMenuItemView.setDrawBorder(true);
                    editorMenuItemView.setBorderDashed(true);
                }
            }
            if (baseRecycleViewHolder instanceof zia) {
                ((zia) baseRecycleViewHolder).f(new to6(this, sl6, editorMenuItemView));
            }
            if (!sl6.isDisableStyle()) {
                zt1.b(baseRecycleViewHolder, 1);
            } else {
                zt1.b(baseRecycleViewHolder, 3);
            }
        }
    }

    public so6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        HashMap hashMap = new HashMap();
        hashMap.put(Integer.valueOf(Q), 1);
        hashMap.put(Integer.valueOf(R), 2);
    }

    public static boolean B0() {
        boolean d = bq4.d("feature_is_device_support_ai_eliminate", false, false);
        nl.f("[isDeviceSupportAiEliminate] isSupport：", d, "EditorPreviewUIController", null);
        return d;
    }

    public final void A0(ArrayList<sl6> arrayList) {
        boolean z;
        if (arrayList == null) {
            kg8.o("EditorPreviewUIController", "checkMenuData. data is null.", null);
            return;
        }
        Iterator<sl6> it = arrayList.iterator();
        while (it.hasNext()) {
            sl6 next = it.next();
            int viewId = next.getViewId();
            int i = W;
            if (viewId == i) {
                next.setEnable(false);
            }
            boolean d = bq4.d("first_using_border", true, false);
            int i2 = Y;
            if (d && next.getViewId() == i2) {
                next.setCornerTipsShow(true);
            }
            if (!fkl.a() || !hd8.b("pref_ai_repair_enable", false)) {
                z = false;
            } else {
                z = true;
            }
            if (!z && next.getViewId() == Q) {
                it.remove();
            } else if (next.getViewId() == R) {
                it.remove();
            } else if (ps7.o() && next.getViewId() == S) {
                it.remove();
            } else if (ps7.o() || next.getViewId() != T) {
                if (next.getViewId() == U) {
                    if (!bq4.d("feature_is_support_eliminate_pen", true, true) && !B0()) {
                        it.remove();
                    } else if (this.D) {
                        ArrayList<bxc> arrayList2 = new ArrayList<>();
                        this.H = arrayList2;
                        arrayList2.add(new xa(this.G));
                        next.setTextId(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_aigc);
                    } else {
                        next.setTextId(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate);
                    }
                }
                if (!bq4.d("feature_is_support_blurring", true, true) && next.getViewId() == V) {
                    it.remove();
                } else if ((!bq4.d("feature_is_support_hassel_watermark", false, false) || bq4.d("feature_is_support_photo_editor_watermark", false, false)) && next.getViewId() == i) {
                    it.remove();
                } else if (!bq4.d("feature_is_support_photo_editor_watermark", false, false) && next.getViewId() == X) {
                    it.remove();
                } else if (bq4.d("feature_is_support_border_caption", false, false) || next.getViewId() != i2) {
                    if (bq4.d("feature_is_support_olive", false, false)) {
                        boolean r = vlc.r((qlc) this.p.b.G.h());
                        nl.f("isOlivePhoto: ", r, "EditorPreviewUIController", null);
                        if (!r) {
                        }
                    }
                    if (next.getViewId() == Z) {
                        it.remove();
                    }
                } else {
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
    }

    public final void C0(Boolean bool, Boolean bool2) {
        ArrayList<sl6> arrayList = this.F;
        if (arrayList != null) {
            boolean z = true;
            List list = (List) arrayList.stream().filter(new w9i(1)).collect(Collectors.toList());
            if (!list.isEmpty()) {
                int indexOf = this.F.indexOf(list.get(0));
                sl6 sl6 = this.F.get(indexOf);
                sl6.setEnable(true);
                sl6.setSelectable(bool2.booleanValue());
                if (!bool.booleanValue() || !bool2.booleanValue()) {
                    z = false;
                }
                sl6.setSelected(z);
                this.G.Q(indexOf);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        nt ntVar = nt.f7752a;
        nt.d(this.O);
        this.l.setVisible(false);
        if (this.P != null) {
            h7a h7a = (h7a) ((GalleryApplication) this.c.getApplicationContext()).a(h7a.class);
            if (h7a == null) {
                kg8.K("EditorPreviewUIController", "registerConfigChangeListener, configAbility is null, return", null);
            } else {
                h7a.i8("first_using_border", this.P);
                h7a.i8("ai_eliminate_has_used", this.P);
                h7a.i8("is_need_download_ai_eliminate", this.P);
                this.P = null;
                h7a.close();
            }
        }
        ArrayList<bxc> arrayList = this.H;
        if (arrayList != null) {
            Iterator<bxc> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return com.oplus.gallery.photoeditor.R$dimen.picture3d_preview_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        q8h q8h;
        nt ntVar = nt.f7752a;
        nt.a(this.O);
        if (this.p.i && (q8h = this.d) != null) {
            oma F0 = q8h.F0();
            zaa V0 = q8h.V0();
            if (!(F0 == null || V0 == null)) {
                GLSplitMenu b2 = F0.b();
                com.oplus.gallery.pictureeditorpage.gl.widget.a e = V0.e();
                if (!(b2 == null || e == null)) {
                    b2.T();
                    e.e0();
                }
            }
        }
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.preview_horizontal_list);
        this.o = editorLinearListView;
        editorLinearListView.setHorizontalFlingFriction(4.0f);
        boolean B0 = B0();
        this.D = B0;
        Context context = this.c;
        if (B0) {
            this.F = kw6.p(context, R$array.picture3d_editor_array_preview_state_id_array_support_aieliminate, R$array.picture3d_editor_array_preview_state_icon_array_support_aieliminate, R$array.picture3d_editor_array_preview_state_text_array_support_aieliminate, R$array.picture3d_editor_array_preview_state_item_id_array_support_aieliminate);
        } else {
            this.F = kw6.p(context, R$array.picture3d_editor_array_preview_state_id_array, R$array.picture3d_editor_array_preview_state_icon_array, R$array.picture3d_editor_array_preview_state_text_array, R$array.picture3d_editor_array_preview_state_item_id_array);
        }
        this.G = new c(this, context, this.F);
        A0(this.F);
        c cVar = this.G;
        cVar.f = this;
        this.o.setAdapter(cVar);
        this.o.setOnForbiddenTouchListener(this);
        ArrayList<sl6> arrayList = this.F;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<sl6> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(String.valueOf(it.next().getItemId()));
            }
        }
        this.s = new xln(arrayList2);
        if (this.o != null) {
            this.r = new pe6.b();
            this.o.addOnScrollListener(new re6(this));
            pe6.b bVar = this.r;
            if (bVar != null) {
                if (bVar.hasMessages(11)) {
                    this.r.removeMessages(11);
                }
                this.r.sendEmptyMessageDelayed(11, 1000);
            }
        }
        if (this.P != null) {
            h7a h7a = (h7a) ((GalleryApplication) context.getApplicationContext()).a(h7a.class);
            if (h7a == null) {
                kg8.K("EditorPreviewUIController", "registerConfigChangeListener, configAbility is null, return", null);
            } else {
                h7a.Y7("first_using_border", this.P);
                h7a.Y7("ai_eliminate_has_used", this.P);
                h7a.Y7("is_need_download_ai_eliminate", this.P);
                h7a.close();
            }
        }
        ArrayList<bxc> arrayList3 = this.H;
        if (arrayList3 != null) {
            Iterator<bxc> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().d();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zm6, com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, Object obj) {
        if (this.F == null) {
            kg8.o("EditorPreviewUIController", "onItemClick. data is null.", null);
            return;
        }
        super.i(view, i, obj);
        sl6 sl6 = this.F.get(i);
        if (sl6 == null) {
            return;
        }
        if ((sl6.isCornerTipsShow() || sl6.isIconTopTipsShow()) && view.getId() == Y && bq4.d("first_using_border", true, false)) {
            yla yla = (yla) ((GalleryApplication) this.c.getApplicationContext()).a(yla.class);
            if (yla == null) {
                kg8.K("EditorPreviewUIController", "markBorderUsed, configAbility is null, return", null);
                return;
            }
            yla.H7();
            yla.close();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void m0(boolean z) {
        ObjectAnimator objectAnimator;
        super.m0(z);
        boolean t = kw6.t(L());
        Context context = this.c;
        if (t) {
            if (this.C) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(com.oplus.gallery.photoeditor.R$dimen.picture3d_editor_preview_toolbar_animation_transition);
                COUIEaseInterpolator cOUIEaseInterpolator = new COUIEaseInterpolator();
                ObjectAnimator b2 = ld6.b(this.g, true, 300, cOUIEaseInterpolator, 0);
                ControlledRelativeLayout controlledRelativeLayout = this.g;
                if (controlledRelativeLayout == null) {
                    objectAnimator = null;
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(controlledRelativeLayout, "translationX", (float) dimensionPixelSize, (float) 0);
                    objectAnimator.setDuration((long) 300);
                    objectAnimator.setInterpolator(cOUIEaseInterpolator);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(objectAnimator);
                arrayList.add(b2);
                ld6.e(arrayList, null);
            } else {
                this.C = true;
            }
        }
        v(((BaseActivity) context).k());
        if (x8n.a("need_update_filter_tips")) {
            this.o.getAdapter().notifyDataSetChanged();
            x8n.c("need_update_filter_tips", false);
        }
        if (this.E) {
            this.E = false;
        } else {
            this.D = B0();
        }
        A0(this.F);
    }

    @Override // com.oplus.aiunit.vision.zm6
    public final EditorLinearListView z0() {
        return this.o;
    }
}
