package com.oplus.gallery.collagepage.ui.menu;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.aa4;
import com.oplus.aiunit.vision.nj1;
import com.oplus.aiunit.vision.oa4;
import com.oplus.aiunit.vision.pa4;
import com.oplus.aiunit.vision.qa4;
import com.oplus.aiunit.vision.v94;
import com.oplus.aiunit.vision.w94;
import com.oplus.aiunit.vision.x94;
import com.oplus.aiunit.vision.y94;
import com.oplus.aiunit.vision.z63;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.collagepage.R$color;
import com.oplus.gallery.collagepage.R$dimen;
import com.oplus.gallery.collagepage.R$drawable;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import com.oplus.gallery.collagepage.ui.menu.a;
import com.oplus.gallery.collagepage.ui.widget.CollageCircularProgressBar;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.view.ViewRootManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageFloatActionBarViewBinder.kt */
@SourceDebugExtension({"SMAP\nCollageFloatActionBarViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,373:1\n96#2,13:374\n350#2:387\n*S KotlinDebug\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder\n*L\n78#1:374,13\n196#1:387\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageFloatActionBarViewBinder {

    /* compiled from: CollageFloatActionBarViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class FloatActionBarAdapter extends RecyclerView.Adapter<FloatMenuViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public List<oa4> f13845a;
        public final Function1<oa4, Unit> b;

        /* compiled from: CollageFloatActionBarViewBinder.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder$FloatActionBarAdapter$FloatMenuViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
        /* loaded from: classes8.dex */
        public static abstract class FloatMenuViewHolder extends RecyclerView.ViewHolder {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public FloatMenuViewHolder(View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, MapController.ITEM_LAYER_TAG);
            }

            public abstract void D(oa4 oa4);
        }

        /* compiled from: CollageFloatActionBarViewBinder.kt */
        /* loaded from: classes8.dex */
        public static final class a extends FloatMenuViewHolder {

            /* renamed from: a  reason: collision with root package name */
            public final CollageCircularProgressBar f13846a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, MapController.ITEM_LAYER_TAG);
                this.f13846a = (CollageCircularProgressBar) view.findViewById(R$id.progress);
            }

            @Override // com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder.FloatActionBarAdapter.FloatMenuViewHolder
            public final void D(oa4 oa4) {
                Intrinsics.checkNotNullParameter(oa4, "floatActionBarItem");
                this.f13846a.setProgress(oa4.d.e.f8403a);
            }
        }

        /* compiled from: CollageFloatActionBarViewBinder.kt */
        /* loaded from: classes8.dex */
        public static final class b extends FloatMenuViewHolder {

            /* renamed from: a  reason: collision with root package name */
            public final TextView f13847a;
            public final ImageView b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, MapController.ITEM_LAYER_TAG);
                this.f13847a = (TextView) view.findViewById(R$id.title);
                this.b = (ImageView) view.findViewById(R$id.icon);
            }

            @Override // com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder.FloatActionBarAdapter.FloatMenuViewHolder
            public final void D(oa4 oa4) {
                Intrinsics.checkNotNullParameter(oa4, "floatActionBarItem");
                qa4 qa4 = oa4.d;
                boolean z = qa4.b;
                TextView textView = this.f13847a;
                textView.setEnabled(z);
                ImageView imageView = this.b;
                imageView.setEnabled(z);
                boolean z2 = qa4.c;
                textView.setSelected(z2);
                imageView.setSelected(z2);
                textView.setText(oa4.b);
                imageView.setImageResource(oa4.f7957a);
            }
        }

        public FloatActionBarAdapter(List list, y94 y94) {
            Intrinsics.checkNotNullParameter(list, "data");
            Intrinsics.checkNotNullParameter(y94, "onActionClick");
            this.f13845a = list;
            this.b = y94;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f13845a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            oa4 oa4 = (oa4) CollectionsKt.getOrNull(this.f13845a, i);
            if (oa4 == null) {
                return 0;
            }
            return oa4.d.e instanceof pa4.a ? 1 : 0;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(FloatMenuViewHolder floatMenuViewHolder, int i) {
            FloatMenuViewHolder floatMenuViewHolder2 = floatMenuViewHolder;
            Intrinsics.checkNotNullParameter(floatMenuViewHolder2, "holder");
            oa4 oa4 = (oa4) CollectionsKt.getOrNull(this.f13845a, i);
            if (oa4 != null) {
                floatMenuViewHolder2.D(oa4);
                floatMenuViewHolder2.itemView.setOnClickListener(new v94(this, oa4));
            }
        }

        /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final FloatMenuViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            LayoutInflater a2 = z63.a(viewGroup, "parent");
            if (i == 1) {
                View inflate = a2.inflate(R$layout.item_collage_float_action_bar_progress, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                return new a(inflate);
            }
            View inflate2 = a2.inflate(R$layout.item_collage_float_action_bar_view, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new b(inflate2);
        }
    }

    /* compiled from: CollageFloatActionBarViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends RecyclerView.ItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        public final int f13848a;
        public final boolean b;

        public a(int i, boolean z) {
            this.f13848a = i;
            this.b = z;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(rect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(recyclerView, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemCount = state.getItemCount();
            if (childAdapterPosition >= 0 && childAdapterPosition < itemCount - 1) {
                boolean z = this.b;
                int i = this.f13848a;
                if (z) {
                    rect.left = i;
                } else {
                    rect.right = i;
                }
            }
        }
    }

    /* compiled from: CollageFloatActionBarViewBinder.kt */
    @SourceDebugExtension({"SMAP\nCollageFloatActionBarViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder$ToolBarVisibilityAnimation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,373:1\n350#2,7:374\n1855#2,2:381\n*S KotlinDebug\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder$ToolBarVisibilityAnimation\n*L\n234#1:374,7\n237#1:381,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Function1<Float, Unit> f13849a;
        public final COUISpringAnimation b;
        public final ArrayList c = new ArrayList();

        /* compiled from: CollageFloatActionBarViewBinder.kt */
        /* loaded from: classes8.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public final boolean f13850a;
            public final Function0<Unit> b;

            public a(a.b bVar, boolean z) {
                Intrinsics.checkNotNullParameter(bVar, "doAction");
                this.f13850a = z;
                this.b = bVar;
            }

            public final boolean equals(Object obj) {
                a aVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && this.f13850a == (aVar = (a) obj).f13850a && Intrinsics.areEqual(this.b, aVar.b)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.b.hashCode() + (Boolean.hashCode(this.f13850a) * 31);
            }

            public final String toString() {
                return "ToolBarAction(isShow=" + this.f13850a + ", doAction=" + this.b + ')';
            }
        }

        public b(aa4 aa4) {
            Intrinsics.checkNotNullParameter(aa4, IndexProtocol.METHOD_UPDATE);
            this.f13849a = aa4;
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setBounce(0.2f);
            cOUISpringForce.setResponse(0.3f);
            cOUISpringAnimation.setMinimumVisibleChange(0.01f);
            cOUISpringAnimation.setSpring(cOUISpringForce);
            cOUISpringAnimation.setStartValue(0.0f);
            cOUISpringAnimation.addUpdateListener(new w94(this));
            cOUISpringAnimation.addEndListener(new x94(this));
            this.b = cOUISpringAnimation;
        }

        public final void a() {
            float f;
            a aVar = (a) CollectionsKt.removeFirstOrNull(this.c);
            if (aVar != null) {
                if (aVar.f13850a) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.b.animateToFinalPosition(f);
                aVar.b.invoke();
            }
        }
    }

    public static void a(RecyclerView recyclerView) {
        if (nj1.b()) {
            ViewRootManager viewRootManager = new ViewRootManager(recyclerView);
            OplusBlurParam oplusBlurParam = new OplusBlurParam();
            oplusBlurParam.setMaterialParams(2, UIUtil.colorToFloats(recyclerView.getResources().getColor(R$color.collage_menu_float_action_bar_blend_blur_color)), UIUtil.colorToFloats(recyclerView.getResources().getColor(R$color.collage_menu_float_action_bar_mix_blur_color)));
            viewRootManager.setCornerRadius(recyclerView.getResources().getDimension(R$dimen.collage_menu_float_action_bar_background_blur_corner_radius));
            viewRootManager.setBlurRadius(recyclerView.getResources().getDimensionPixelOffset(R$dimen.collage_menu_float_action_bar_background_blur_radius));
            viewRootManager.setBlurParams(oplusBlurParam);
            recyclerView.setBackground(viewRootManager.getBackgroundBlurDrawable());
        }
        if (recyclerView.getBackground() == null) {
            recyclerView.setBackgroundResource(R$drawable.collage_float_action_bar_bg);
        }
    }
}
