package com.oplus.gallery.photoeditor.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.aiunit.vision.a22;
import com.oplus.aiunit.vision.b22;
import com.oplus.aiunit.vision.c22;
import com.oplus.aiunit.vision.c4;
import com.oplus.aiunit.vision.d4;
import com.oplus.aiunit.vision.e4;
import com.oplus.aiunit.vision.el7;
import com.oplus.aiunit.vision.f22;
import com.oplus.aiunit.vision.fnj;
import com.oplus.aiunit.vision.g22;
import com.oplus.aiunit.vision.gn7;
import com.oplus.aiunit.vision.i22;
import com.oplus.aiunit.vision.j22;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m12;
import com.oplus.aiunit.vision.o12;
import com.oplus.aiunit.vision.q12;
import com.oplus.aiunit.vision.r12;
import com.oplus.aiunit.vision.s12;
import com.oplus.aiunit.vision.t12;
import com.oplus.aiunit.vision.u12;
import com.oplus.aiunit.vision.w12;
import com.oplus.aiunit.vision.x12;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.z12;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.codec.language.Soundex;

/* compiled from: BestTakeChoosePopView.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0003FGHJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u001a\u0010\f\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\nJ\u001a\u0010\r\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\nJ\b\u0010\u000f\u001a\u00020\u000eH\u0002R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u001b\u0010\u001e\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014R\u001b\u0010!\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014R\u001b\u0010$\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0014R\u001b\u0010'\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0014R\u001b\u0010*\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010\u0014R\u001b\u0010-\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b+\u0010\u0012\u001a\u0004\b,\u0010\u0014R\u001b\u00100\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b.\u0010\u0012\u001a\u0004\b/\u0010\u0014R\u001b\u00103\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b1\u0010\u0012\u001a\u0004\b2\u0010\u0014R\u001b\u00106\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b4\u0010\u0012\u001a\u0004\b5\u0010\u0014R\"\u00109\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R#\u0010B\u001a\n >*\u0004\u0018\u00010=0=8BX\u0002¢\u0006\f\n\u0004\b?\u0010\u0012\u001a\u0004\b@\u0010AR\u001b\u0010E\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\bC\u0010\u0012\u001a\u0004\bD\u0010:¨\u0006I"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView;", "Landroid/widget/LinearLayout;", "Lcom/oplus/aiunit/vision/gn7;", "getSelectedFaceContent", "faceContent", "", "setSelectedFaceContent", "Landroid/graphics/Bitmap;", "bitmap", "setSurfaceBitmap", "Lkotlin/Function1;", Constants.METHOD_CALLBACK, "setItemClickListener", "setReplaceFaceListener", "", "getIsRTLDirection", "", "j", "Lkotlin/Lazy;", "getGapLandscape", "()I", "gapLandscape", "k", "getGap", "gap", "l", "getShadowMarginLandscape", "shadowMarginLandscape", "m", "getShadowMargin", "shadowMargin", "n", "getPopviewHeightLandscape", "popviewHeightLandscape", "o", "getPopviewHeight", "popviewHeight", "p", "getFirstShadowOffsetY", "firstShadowOffsetY", "q", "getSecondShadowOffsetY", "secondShadowOffsetY", "r", "getEdgeDistance", "edgeDistance", "s", "getExpresionItemWidth", "expresionItemWidth", "t", "getViewSpace", "viewSpace", "u", "getPaddingDimension", "paddingDimension", "v", "Z", "isChoosePopViewShow", "()Z", "setChoosePopViewShow", "(Z)V", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "y", "getInflater", "()Landroid/view/LayoutInflater;", "inflater", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "getUseLessEffect", "useLessEffect", "ExpressionItemAdapter", "NonScrollableLinearLayoutManager", "RightMarginDecoration", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ClickableViewAccessibility"})
@SourceDebugExtension({"SMAP\nBestTakeChoosePopView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BestTakeChoosePopView.kt\ncom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1157:1\n1855#2,2:1158\n1855#2,2:1160\n1855#2,2:1162\n1864#2,3:1164\n1864#2,3:1167\n1774#2,4:1170\n281#3:1174\n260#3:1175\n*S KotlinDebug\n*F\n+ 1 BestTakeChoosePopView.kt\ncom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView\n*L\n167#1:1158,2\n280#1:1160,2\n293#1:1162,2\n333#1:1164,3\n349#1:1167,3\n556#1:1170,4\n884#1:1174\n899#1:1175\n*E\n"})
/* loaded from: classes10.dex */
public final class BestTakeChoosePopView extends LinearLayout {
    public static final /* synthetic */ int F = 0;
    public COUISpringAnimation A;
    public COUISpringAnimation B;
    public COUISpringAnimation C;
    public COUISpringAnimation D;
    public m12 E;

    /* renamed from: a  reason: collision with root package name */
    public final COUIRecyclerView f15143a;
    public final ExpressionItemAdapter c;
    public Function1<? super gn7, Unit> e;
    public final COUICardView f;
    public Function1<? super gn7, Unit> g;
    public boolean h;
    public Bitmap i;
    public boolean v;
    public int w;
    public int x;
    public final Lazy y;
    public final ArrayList<el7> d = new ArrayList<>();
    public final Lazy j = LazyKt.lazy(new u12(this));
    public final Lazy k = LazyKt.lazy(new t12(this));
    public final Lazy l = LazyKt.lazy(new g22(this));
    public final Lazy m = LazyKt.lazy(new f22(this));
    public final Lazy n = LazyKt.lazy(new b22(this));
    public final Lazy o = LazyKt.lazy(new a22(this));
    public final Lazy p = LazyKt.lazy(new s12(this));
    public final Lazy q = LazyKt.lazy(new c22(this));
    public final Lazy r = LazyKt.lazy(new q12(this));
    public final Lazy s = LazyKt.lazy(new r12(this));
    public final Lazy t = LazyKt.lazy(new j22(this));
    public final Lazy u = LazyKt.lazy(new z12(this));
    public final Lazy z = LazyKt.lazy(i22.INSTANCE);
    public final RelativeLayout b = (RelativeLayout) findViewById(R$id.choose_pop_layout);

    /* compiled from: BestTakeChoosePopView.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView$ExpressionItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView$ExpressionItemAdapter$ItemViewHolder;", "Lcom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView;", "ItemViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nBestTakeChoosePopView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BestTakeChoosePopView.kt\ncom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView$ExpressionItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1157:1\n1855#2,2:1158\n*S KotlinDebug\n*F\n+ 1 BestTakeChoosePopView.kt\ncom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView$ExpressionItemAdapter\n*L\n803#1:1158,2\n*E\n"})
    /* loaded from: classes10.dex */
    public final class ExpressionItemAdapter extends RecyclerView.Adapter<ItemViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public List<el7> f15144a = CollectionsKt.emptyList();
        public final Lazy b = LazyKt.lazy(a.INSTANCE);

        /* compiled from: BestTakeChoosePopView.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView$ExpressionItemAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
        /* loaded from: classes10.dex */
        public final class ItemViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: a  reason: collision with root package name */
            public final RelativeLayout f15145a;
            public final COUIRoundImageView b;
            public final ViewStub c;
            public LottieAnimationView d;
            public final View e;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public ItemViewHolder(View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                View findViewById = view.findViewById(R$id.imageview_container);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                this.f15145a = (RelativeLayout) findViewById;
                View findViewById2 = view.findViewById(R$id.expression_imageview);
                Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
                this.b = (COUIRoundImageView) findViewById2;
                View findViewById3 = view.findViewById(R$id.expression_loading_lottie);
                Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
                this.c = (ViewStub) findViewById3;
                View findViewById4 = view.findViewById(R$id.imageview_container_select_white_border);
                Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
                this.e = findViewById4;
            }
        }

        /* compiled from: BestTakeChoosePopView.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<e4> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final e4 invoke() {
                return new e4();
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public ExpressionItemAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f15144a.size();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(ItemViewHolder itemViewHolder, int i) {
            ViewGroup.LayoutParams layoutParams;
            Long l;
            Long l2;
            boolean z;
            boolean z2;
            boolean z3;
            gn7 gn7;
            LottieAnimationView lottieAnimationView;
            ItemViewHolder itemViewHolder2 = itemViewHolder;
            Intrinsics.checkNotNullParameter(itemViewHolder2, "holder");
            el7 el7 = this.f15144a.get(i);
            Long l3 = null;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(el7, this, itemViewHolder2, null), 2, null);
            boolean z4 = el7.f3741a.c;
            BestTakeChoosePopView bestTakeChoosePopView = BestTakeChoosePopView.this;
            if (z4 && el7.b) {
                View view = itemViewHolder2.e;
                if (itemViewHolder2.d == null) {
                    View inflate = itemViewHolder2.c.inflate();
                    if (inflate instanceof LottieAnimationView) {
                        lottieAnimationView = (LottieAnimationView) inflate;
                    } else {
                        lottieAnimationView = null;
                    }
                    itemViewHolder2.d = lottieAnimationView;
                }
                LottieAnimationView lottieAnimationView2 = itemViewHolder2.d;
                if (lottieAnimationView2 == null) {
                    lottieAnimationView2 = new LottieAnimationView(bestTakeChoosePopView.getContext());
                }
                BestTakeChoosePopView.d(bestTakeChoosePopView, view, lottieAnimationView2, el7.c);
            } else if (!z4 || el7.b) {
                BestTakeChoosePopView.f(bestTakeChoosePopView, itemViewHolder2.e, itemViewHolder2.d);
            } else {
                BestTakeChoosePopView.e(bestTakeChoosePopView, itemViewHolder2.e, itemViewHolder2.d);
            }
            LottieAnimationView lottieAnimationView3 = itemViewHolder2.d;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.e.c.addListener(new b(itemViewHolder2));
            }
            if (el7.b) {
                e4 e4Var = (e4) this.b.getValue();
                LottieAnimationView lottieAnimationView4 = itemViewHolder2.d;
                el7 el72 = e4Var.f3531a;
                if (el72 == null || (gn7 = el72.f3741a) == null) {
                    l = null;
                } else {
                    l = Long.valueOf(gn7.b);
                }
                gn7 gn72 = el7.f3741a;
                if (gn72 != null) {
                    l2 = Long.valueOf(gn72.b);
                } else {
                    l2 = null;
                }
                boolean areEqual = Intrinsics.areEqual(l, l2);
                boolean z5 = true;
                boolean z6 = !areEqual;
                Lazy lazy = e4Var.c;
                if (z6) {
                    kg8.c("AIBestTakeProgressBarManager", 3, new c4(e4Var));
                    ((Handler) lazy.getValue()).removeCallbacksAndMessages(null);
                    e4Var.d();
                    e4Var.f3531a = el7;
                    if (gn72 != null) {
                        l3 = Long.valueOf(gn72.b);
                    }
                    e4Var.f = String.valueOf(l3);
                }
                e4Var.b = lottieAnimationView4;
                kg8.c("AIBestTakeProgressBarManager", 3, new d4(e4Var));
                Function1<? super Boolean, Unit> function1 = e4Var.k;
                if (function1 != null) {
                    el7 el73 = e4Var.f3531a;
                    if (el73 != null) {
                        z3 = el73.c;
                    } else {
                        z3 = false;
                    }
                    function1.invoke(Boolean.valueOf(z3));
                }
                el7 el74 = e4Var.f3531a;
                if (el74 == null || !el74.b) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (e4Var.e == 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (el74 == null || !el74.c) {
                            z5 = false;
                        }
                        if (z5) {
                            e4Var.c(false);
                        } else if (i != 0) {
                            ((Handler) lazy.getValue()).postDelayed(new fnj(e4Var, 4), 50);
                        }
                    }
                }
            }
            boolean z7 = bestTakeChoosePopView.h;
            COUIRoundImageView cOUIRoundImageView = itemViewHolder2.b;
            if (z7) {
                int dimensionPixelSize = bestTakeChoosePopView.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_best_take_expression_image_size);
                Resources resources = bestTakeChoosePopView.getResources();
                int i2 = R$dimen.photo_editor_ai_best_take_expression_container_size;
                int dimensionPixelSize2 = resources.getDimensionPixelSize(i2);
                int dimensionPixelSize3 = bestTakeChoosePopView.getResources().getDimensionPixelSize(i2);
                ViewGroup.LayoutParams layoutParams2 = cOUIRoundImageView.getLayoutParams();
                int i3 = (int) (((double) dimensionPixelSize) * 0.8d);
                layoutParams2.height = i3;
                layoutParams2.width = i3;
                LottieAnimationView lottieAnimationView5 = itemViewHolder2.d;
                if (!(lottieAnimationView5 == null || (layoutParams = lottieAnimationView5.getLayoutParams()) == null)) {
                    int i4 = (int) (((double) dimensionPixelSize2) * 0.8d);
                    layoutParams.height = i4;
                    layoutParams.width = i4;
                }
                ViewGroup.LayoutParams layoutParams3 = itemViewHolder2.f15145a.getLayoutParams();
                int i5 = (int) (((double) dimensionPixelSize3) * 0.8d);
                layoutParams3.height = i5;
                layoutParams3.width = i5;
                ViewGroup.LayoutParams layoutParams4 = itemViewHolder2.e.getLayoutParams();
                layoutParams4.height = i5;
                layoutParams4.width = i5;
            }
            cOUIRoundImageView.setOnClickListener(new o12(el7, this, bestTakeChoosePopView, i));
        }

        /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final ItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View inflate = BestTakeChoosePopView.this.getInflater().inflate(R$layout.photo_editor_ai_best_take_expression_view, viewGroup, false);
            Intrinsics.checkNotNull(inflate);
            return new ItemViewHolder(inflate);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewRecycled(ItemViewHolder itemViewHolder) {
            ItemViewHolder itemViewHolder2 = itemViewHolder;
            Intrinsics.checkNotNullParameter(itemViewHolder2, "holder");
            super.onViewRecycled(itemViewHolder2);
            LottieAnimationView lottieAnimationView = itemViewHolder2.d;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(4);
                lottieAnimationView.setProgress(0.0f);
            }
        }
    }

    /* compiled from: BestTakeChoosePopView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView$NonScrollableLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class NonScrollableLinearLayoutManager extends LinearLayoutManager {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public NonScrollableLinearLayoutManager(BaseActivity baseActivity) {
            super(baseActivity, 0, false);
            Intrinsics.checkNotNullParameter(baseActivity, "context");
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollHorizontally() {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollVertically() {
            return false;
        }
    }

    /* compiled from: BestTakeChoosePopView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/BestTakeChoosePopView$RightMarginDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class RightMarginDecoration extends RecyclerView.ItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f15146a;
        public final boolean b;

        public RightMarginDecoration(boolean z, boolean z2) {
            this.f15146a = z;
            this.b = z2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i;
            Intrinsics.checkNotNullParameter(rect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(recyclerView, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(rect, view, recyclerView, state);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (childAdapterPosition != -1) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_best_take_expression_view_margin_right);
                if (this.f15146a && this.b) {
                    dimensionPixelSize = (int) (((double) dimensionPixelSize) * 0.8d);
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                boolean z = true;
                if (adapter != null) {
                    i = adapter.getItemCount() - 1;
                } else {
                    i = 0;
                }
                if (childAdapterPosition != i) {
                    z = false;
                }
                if (!z) {
                    rect.right = dimensionPixelSize;
                }
            }
        }
    }

    /* compiled from: BestTakeChoosePopView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15147a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PopViewVerticalPosition.values().length];
            try {
                iArr[PopViewVerticalPosition.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PopViewVerticalPosition.TOP_BASED_PREVIEW_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PopViewVerticalPosition.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15147a = iArr;
            int[] iArr2 = new int[PopViewHorizontalPosition.values().length];
            try {
                iArr2[PopViewHorizontalPosition.CENTER_BASED_FOCUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PopViewHorizontalPosition.CENTER_BASED_PREVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PopViewHorizontalPosition.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PopViewHorizontalPosition.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    /* compiled from: BestTakeChoosePopView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ gn7 $faceContent;
        final /* synthetic */ gn7 $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gn7 gn7, gn7 gn72) {
            super(0);
            this.$this_run = gn7;
            this.$faceContent = gn72;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setSelectedFaceContent[" + this.$this_run.c + "]  mainID:" + this.$this_run.f4667a + Soundex.SILENT_MARKER + this.$faceContent.f4667a + " , faceID:" + this.$this_run.b + Soundex.SILENT_MARKER + this.$faceContent.b;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BestTakeChoosePopView(BaseActivity baseActivity, boolean z, boolean z2) {
        super(baseActivity, null, 0, 0);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.y = LazyKt.lazy(new w12(baseActivity));
        getInflater().inflate(R$layout.photo_editor_ai_best_take_choose_pop_view, (ViewGroup) this, true);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) findViewById(R$id.choose_pop_recycerview);
        this.f15143a = cOUIRecyclerView;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setLayoutManager(new NonScrollableLinearLayoutManager(baseActivity));
        }
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.addItemDecoration(new RightMarginDecoration(z, z2));
        }
        this.f = (COUICardView) findViewById(R$id.choose_pop_cardview);
        ExpressionItemAdapter expressionItemAdapter = new ExpressionItemAdapter();
        this.c = expressionItemAdapter;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setAdapter(expressionItemAdapter);
        }
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setItemAnimator(null);
        }
    }

    public static final void d(BestTakeChoosePopView bestTakeChoosePopView, View view, LottieAnimationView lottieAnimationView, boolean z) {
        boolean z2;
        bestTakeChoosePopView.getClass();
        kg8.c("BestTakeChoosePopView", 3, new x12(z, lottieAnimationView));
        if (!z) {
            view.setVisibility(4);
            if (bestTakeChoosePopView.getUseLessEffect()) {
                lottieAnimationView.setVisibility(0);
            } else {
                i(lottieAnimationView);
            }
            kg8.e("BestTakeChoosePopView", "loadingExpressionItem", null);
        } else if (!lottieAnimationView.isAnimating()) {
            if (lottieAnimationView.getProgress() == 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (bestTakeChoosePopView.getUseLessEffect()) {
                    view.setVisibility(0);
                } else {
                    i(view);
                }
                lottieAnimationView.setVisibility(4);
            }
        }
    }

    public static final void e(BestTakeChoosePopView bestTakeChoosePopView, View view, LottieAnimationView lottieAnimationView) {
        boolean z;
        bestTakeChoosePopView.getClass();
        if (view.getVisibility() == 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(4);
            }
            if (bestTakeChoosePopView.getUseLessEffect()) {
                view.setVisibility(0);
            } else {
                i(view);
            }
        }
    }

    public static final void f(BestTakeChoosePopView bestTakeChoosePopView, View view, LottieAnimationView lottieAnimationView) {
        boolean z;
        bestTakeChoosePopView.getClass();
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(4);
        }
        if (view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return;
        }
        if (bestTakeChoosePopView.getUseLessEffect()) {
            view.setVisibility(4);
            return;
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA);
        COUISpringForce finalPosition = new COUISpringForce().setBounce(0.0f).setResponse(0.25f).setFinalPosition(0.0f);
        cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(view) { // from class: com.oplus.aiunit.vision.n12

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ View f7404a;

            {
                this.f7404a = r1;
            }

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                int i = BestTakeChoosePopView.F;
                View view2 = this.f7404a;
                Intrinsics.checkNotNullParameter(view2, "$view");
                view2.setVisibility(4);
            }
        });
        cOUISpringAnimation.setSpring(finalPosition);
        cOUISpringAnimation.start();
    }

    private final int getEdgeDistance() {
        return ((Number) this.r.getValue()).intValue();
    }

    private final int getExpresionItemWidth() {
        return ((Number) this.s.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public final int getFirstShadowOffsetY() {
        return ((Number) this.p.getValue()).intValue();
    }

    private final int getGap() {
        return ((Number) this.k.getValue()).intValue();
    }

    private final int getGapLandscape() {
        return ((Number) this.j.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public final LayoutInflater getInflater() {
        return (LayoutInflater) this.y.getValue();
    }

    private final boolean getIsRTLDirection() {
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private final int getPaddingDimension() {
        return ((Number) this.u.getValue()).intValue();
    }

    private final int getPopviewHeight() {
        return ((Number) this.o.getValue()).intValue();
    }

    private final int getPopviewHeightLandscape() {
        return ((Number) this.n.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public final int getSecondShadowOffsetY() {
        return ((Number) this.q.getValue()).intValue();
    }

    private final int getShadowMargin() {
        return ((Number) this.m.getValue()).intValue();
    }

    private final int getShadowMarginLandscape() {
        return ((Number) this.l.getValue()).intValue();
    }

    private final boolean getUseLessEffect() {
        return ((Boolean) this.z.getValue()).booleanValue();
    }

    private final int getViewSpace() {
        return ((Number) this.t.getValue()).intValue();
    }

    public static void i(View view) {
        view.setVisibility(0);
        view.setAlpha(0.0f);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA);
        cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.3f).setFinalPosition(1.0f));
        cOUISpringAnimation.start();
    }

    public final void g() {
        COUISpringAnimation cOUISpringAnimation;
        m12 m12 = this.E;
        if (!(m12 == null || (cOUISpringAnimation = this.A) == null)) {
            cOUISpringAnimation.removeEndListener(m12);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.A;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        COUISpringAnimation cOUISpringAnimation3 = this.B;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.cancel();
        }
        COUISpringAnimation cOUISpringAnimation4 = this.C;
        if (cOUISpringAnimation4 != null) {
            cOUISpringAnimation4.cancel();
        }
        COUISpringAnimation cOUISpringAnimation5 = this.D;
        if (cOUISpringAnimation5 != null) {
            cOUISpringAnimation5.cancel();
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final gn7 getSelectedFaceContent() {
        for (el7 el7 : this.d) {
            gn7 gn7 = el7.f3741a;
            if (gn7.c) {
                return gn7;
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0376, code lost:
        if (kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(com.oplus.aiunit.vision.y41.f12395a, kotlinx.coroutines.Dispatchers.getIO(), null, new com.oplus.aiunit.vision.d22(r1, r10, r24, r12, r7, r15, r26, null), 2, null) == null) goto L_0x0378;
     */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0311  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0320  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0335  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x033c  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x0343  */
    @android.annotation.SuppressLint({"NotifyDataSetChanged"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(com.oplus.aiunit.vision.eb3 r25, com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection.r r26) {
        /*
        // Method dump skipped, instructions count: 916
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView.h(com.oplus.aiunit.vision.eb3, com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$r):void");
    }

    public final void setChoosePopViewShow(boolean z) {
        this.v = z;
    }

    public final void setItemClickListener(Function1<? super gn7, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.e = function1;
    }

    public final void setReplaceFaceListener(Function1<? super gn7, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.g = function1;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setSelectedFaceContent(gn7 gn7) {
        boolean z;
        Intrinsics.checkNotNullParameter(gn7, "faceContent");
        for (el7 el7 : this.d) {
            gn7 gn72 = el7.f3741a;
            if (gn72.f4667a == gn7.f4667a && gn72.b == gn7.b) {
                z = true;
            } else {
                z = false;
            }
            gn72.c = z;
            el7.b = false;
            kg8.c("BestTakeChoosePopView", 3, new b(gn72, gn7));
        }
        ExpressionItemAdapter expressionItemAdapter = this.c;
        if (expressionItemAdapter != null) {
            expressionItemAdapter.notifyDataSetChanged();
        }
    }

    public final void setSurfaceBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.i = bitmap;
    }
}
