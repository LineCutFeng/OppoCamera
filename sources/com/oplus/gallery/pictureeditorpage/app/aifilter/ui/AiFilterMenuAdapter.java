package com.oplus.gallery.pictureeditorpage.app.aifilter.ui;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.ry0;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.wo3;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiFilterMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aifilter/ui/AiFilterMenuAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", com.baidu.mapauto.auth.net.a.b, "b", "c", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAiFilterMenuAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiFilterMenuAdapter.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/ui/AiFilterMenuAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,354:1\n1#2:355\n*E\n"})
/* loaded from: classes10.dex */
public final class AiFilterMenuAdapter extends EditorMenuAdapter<sl6> {
    public final sl6 q;
    public a r;
    public b s;
    public c t;
    public boolean u;
    public final MutableLiveData<Boolean> v = new MutableLiveData<>(Boolean.FALSE);
    public final wo3 w = new wo3(this, 1);
    public final float x = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / ((float) 255);
    public final int y = this.d.getColor(R$color.base_editor_menu_item_mask);

    /* compiled from: AiFilterMenuAdapter.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void b();
    }

    /* compiled from: AiFilterMenuAdapter.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void a(int i, int i2, boolean z, CharSequence charSequence);
    }

    /* compiled from: AiFilterMenuAdapter.kt */
    /* loaded from: classes10.dex */
    public interface c {
        void a(boolean z);
    }

    /* compiled from: AiFilterMenuAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class d implements ry0 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AiFilterMenuAdapter f15249a;
        public final /* synthetic */ EditorMenuItemView b;

        public d(AiFilterMenuAdapter aiFilterMenuAdapter, EditorMenuItemView editorMenuItemView) {
            this.f15249a = aiFilterMenuAdapter;
            this.b = editorMenuItemView;
        }

        @Override // com.oplus.aiunit.vision.ry0
        public final void a(float f) {
            int i = this.f15249a.y;
            EditorMenuItemView editorMenuItemView = this.b;
            if (editorMenuItemView != null && i != 0) {
                editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
            }
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AiFilterMenuAdapter(android.content.Context r4, com.oplus.aiunit.vision.sl6 r5, java.util.ArrayList r6) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "addMenuData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 1
            com.oplus.aiunit.vision.sl6[] r1 = new com.oplus.aiunit.vision.sl6[r0]
            r2 = 0
            r1[r2] = r5
            java.util.List r1 = kotlin.collections.CollectionsKt.mutableListOf(r1)
            r1.addAll(r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r3.<init>(r4, r1)
            r3.q = r5
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.<init>(r5)
            r3.v = r4
            com.oplus.aiunit.vision.wo3 r4 = new com.oplus.aiunit.vision.wo3
            r4.<init>(r3, r0)
            r3.w = r4
            android.content.Context r4 = r3.d
            int r5 = com.oplus.gallery.basebiz.R$color.base_editor_menu_item_out_border_stroke_color
            int r4 = r4.getColor(r5)
            int r4 = android.graphics.Color.alpha(r4)
            float r4 = (float) r4
            r5 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 * r5
            r5 = 255(0xff, float:3.57E-43)
            float r5 = (float) r5
            float r4 = r4 / r5
            r3.x = r4
            android.content.Context r4 = r3.d
            int r5 = com.oplus.gallery.basebiz.R$color.base_editor_menu_item_mask
            int r4 = r4.getColor(r5)
            r3.y = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter.<init>(android.content.Context, com.oplus.aiunit.vision.sl6, java.util.ArrayList):void");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: K */
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        boolean z = false;
        View inflate = this.e.inflate(R$layout.picture3d_editor_ai_filter_menu_item_layout, viewGroup, false);
        if (this.u && !W()) {
            z = true;
        }
        inflate.setEnabled(z);
        if (i == 0) {
            Intrinsics.checkNotNull(inflate);
            EditorAnimViewHolder editorAnimViewHolder = new EditorAnimViewHolder(inflate, (mla) null, 6);
            V(editorAnimViewHolder);
            editorAnimViewHolder.f(new d(this, (EditorMenuItemView) editorAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_icon)));
            return editorAnimViewHolder;
        }
        Intrinsics.checkNotNull(inflate);
        EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(inflate, new rl6(), new go6());
        V(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.j(inflate.findViewById(com.oplus.gallery.photoeditor.R$id.base_editorMenuItem_item_container));
        editorMenuItemBorderAnimViewHolder.v(true);
        editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.m(0.0f);
        editorMenuItemBorderAnimViewHolder.C(0.0f);
        editorMenuItemBorderAnimViewHolder.s(this.x);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        if (editorMenuItemView == null) {
            return editorMenuItemBorderAnimViewHolder;
        }
        editorMenuItemView.setForceDrawOutBorder(true);
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void O(List<sl6> list) {
        Intrinsics.checkNotNullParameter(list, "data");
        this.u = true;
        List mutableListOf = CollectionsKt.mutableListOf(this.q);
        mutableListOf.addAll(list);
        super.O(mutableListOf);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        int i2;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(43);
        editorMenuItemView.setSelectedDrawFlag(107);
        boolean z = true;
        if (W() || !sl6.isSelected()) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        zt1.b(baseRecycleViewHolder, i2);
        int itemViewType = getItemViewType(i);
        int i3 = 8;
        if (itemViewType == 0) {
            Intrinsics.checkNotNull(editorMenuItemView);
            editorMenuItemView.setDrawBorder(false);
            View view = baseRecycleViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            if (!this.u || W()) {
                z = false;
            }
            view.setEnabled(z);
            int id = view.getId();
            TextView textView = (TextView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_name);
            if (this.n == 0) {
                i3 = 0;
            }
            textView.setVisibility(i3);
            view.setOnClickListener(new View.OnClickListener(id) { // from class: com.oplus.aiunit.vision.o30
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AiFilterMenuAdapter aiFilterMenuAdapter = AiFilterMenuAdapter.this;
                    Intrinsics.checkNotNullParameter(aiFilterMenuAdapter, "this$0");
                    int i4 = this.b;
                    if (!aiFilterMenuAdapter.A(i4)) {
                        aiFilterMenuAdapter.b = i4;
                        AiFilterMenuAdapter.a aVar = aiFilterMenuAdapter.r;
                        if (aVar != null) {
                            aVar.b();
                        }
                    }
                }
            });
        } else if (itemViewType == 1) {
            Intrinsics.checkNotNull(editorMenuItemView);
            editorMenuItemView.setDrawBorder(true);
            View view2 = baseRecycleViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            if (!this.u || W()) {
                z = false;
            }
            view2.setEnabled(z);
            int id2 = view2.getId();
            if (this.f != null) {
                view2.setOnClickListener(new View.OnClickListener(id2, i) { // from class: com.oplus.aiunit.vision.p30
                    public final /* synthetic */ int b;
                    public final /* synthetic */ int c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        AiFilterMenuAdapter aiFilterMenuAdapter = AiFilterMenuAdapter.this;
                        Intrinsics.checkNotNullParameter(aiFilterMenuAdapter, "this$0");
                        Intrinsics.checkNotNullParameter(view3, "view");
                        int i4 = this.b;
                        if (!aiFilterMenuAdapter.A(i4)) {
                            aiFilterMenuAdapter.b = i4;
                            int F = aiFilterMenuAdapter.F();
                            int i5 = this.c;
                            if (i5 != F) {
                                aiFilterMenuAdapter.I(i5, i4, view3);
                            }
                        }
                    }
                });
            }
        } else if (itemViewType == 2) {
            Intrinsics.checkNotNull(editorMenuItemView);
            editorMenuItemView.setDrawBorder(true);
            View view3 = baseRecycleViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            int id3 = view3.getId();
            if (this.f == null || W()) {
                view3.setOnClickListener(null);
                view3.setOnLongClickListener(null);
            } else {
                view3.setOnClickListener(new View.OnClickListener(id3, i) { // from class: com.oplus.aiunit.vision.q30
                    public final /* synthetic */ int b;
                    public final /* synthetic */ int c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        AiFilterMenuAdapter aiFilterMenuAdapter = AiFilterMenuAdapter.this;
                        Intrinsics.checkNotNullParameter(aiFilterMenuAdapter, "this$0");
                        Intrinsics.checkNotNullParameter(view4, "view");
                        int i4 = this.b;
                        if (!aiFilterMenuAdapter.A(i4)) {
                            aiFilterMenuAdapter.b = i4;
                            int id4 = view4.getId();
                            int F = aiFilterMenuAdapter.F();
                            int i5 = this.c;
                            if (i5 != F) {
                                aiFilterMenuAdapter.I(i5, id4, view4);
                            }
                        }
                    }
                });
                view3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.r30
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view4) {
                        AiFilterMenuAdapter aiFilterMenuAdapter = AiFilterMenuAdapter.this;
                        Intrinsics.checkNotNullParameter(aiFilterMenuAdapter, "this$0");
                        aiFilterMenuAdapter.X(true);
                        return true;
                    }
                });
            }
            View findViewById = baseRecycleViewHolder.findViewById(com.oplus.gallery.photoeditor.R$id.item_delete);
            if (findViewById != null) {
                if (!W()) {
                    findViewById.setVisibility(8);
                } else if (findViewById.getVisibility() != 0) {
                    findViewById.setVisibility(0);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(180);
                    alphaAnimation.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
                    findViewById.startAnimation(alphaAnimation);
                }
                findViewById.setOnClickListener(new View.OnClickListener(id3, i) { // from class: com.oplus.aiunit.vision.s30
                    public final /* synthetic */ int b;
                    public final /* synthetic */ int c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        boolean z2;
                        AiFilterMenuAdapter aiFilterMenuAdapter = AiFilterMenuAdapter.this;
                        Intrinsics.checkNotNullParameter(aiFilterMenuAdapter, "this$0");
                        int i4 = this.b;
                        if (!aiFilterMenuAdapter.A(i4)) {
                            aiFilterMenuAdapter.b = i4;
                            int i5 = this.c;
                            if (aiFilterMenuAdapter.getItemViewType(i5) != 2) {
                                bm9.a("[bindFilterItemView] remove failed! position:", i5, "AiFilterMenuAdapter", null);
                                return;
                            }
                            int i6 = (int) ((long) i5);
                            if (i6 >= aiFilterMenuAdapter.getItemCount() || i6 < 0) {
                                StringBuilder a2 = be8.a("[bindFilterItemView] remove failed! itemId:", i6, ", itemCount:");
                                a2.append(aiFilterMenuAdapter.getItemCount());
                                kg8.o("AiFilterMenuAdapter", a2.toString(), null);
                                return;
                            }
                            CharSequence text = ((sl6) aiFilterMenuAdapter.c.get(i6)).getText();
                            AiFilterMenuAdapter.b bVar = aiFilterMenuAdapter.s;
                            if (bVar != null) {
                                if (i5 == aiFilterMenuAdapter.F()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                bVar.a(i4, i5, z2, text);
                            }
                        }
                    }
                });
            }
        }
    }

    public final boolean W() {
        return Intrinsics.areEqual(this.v.getValue(), Boolean.TRUE);
    }

    public final void X(boolean z) {
        this.v.setValue(Boolean.valueOf(z));
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= getItemCount() || i < 0) {
            StringBuilder a2 = be8.a("[getItemViewType] failed! position:", i, ", itemCount:");
            a2.append(getItemCount());
            kg8.o("AiFilterMenuAdapter", a2.toString(), null);
            return 1;
        }
        int viewId = ((sl6) this.c.get(i)).getViewId();
        if (viewId == -1) {
            return 0;
        }
        if (viewId != 0) {
            return 2;
        }
        return 1;
    }
}
