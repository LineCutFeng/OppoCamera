package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.buj;
import com.oplus.aiunit.vision.ch0;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.ew7;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.ntj;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qtj;
import com.oplus.aiunit.vision.rtj;
import com.oplus.aiunit.vision.stj;
import com.oplus.aiunit.vision.ttj;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.utj;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vtj;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.ytj;
import com.oplus.aiunit.vision.z63;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.ztj;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.ItemGapDecoration;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionPreviewBottomFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewBottomFragment;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/BaseSelectionPreviewPartFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"NotifyDataSetChanged"})
@w6j
@SourceDebugExtension({"SMAP\nSelectionPreviewBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewBottomFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewBottomFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,554:1\n1#2:555\n315#3:556\n329#3,4:557\n316#3:561\n*S KotlinDebug\n*F\n+ 1 SelectionPreviewBottomFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewBottomFragment\n*L\n347#1:556\n347#1:557,4\n347#1:561\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionPreviewBottomFragment extends BaseSelectionPreviewPartFragment implements View.OnClickListener {
    public static final /* synthetic */ int w0 = 0;
    public boolean m0;
    public int o0;
    public CheckBox q0;
    public ViewGroup r0;
    public COUITextView s0;
    public COUIButton t0;
    public ViewGroup u0;
    public String v0;
    public final Lazy n0 = LazyKt.lazy(new b(this));
    public final String p0 = "SelectionPreviewBottomFragment";

    /* compiled from: SelectionPreviewBottomFragment.kt */
    @SourceDebugExtension({"SMAP\nSelectionPreviewBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewBottomFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewBottomFragment$PreviewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,554:1\n147#2,8:555\n1#3:563\n*S KotlinDebug\n*F\n+ 1 SelectionPreviewBottomFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewBottomFragment$PreviewDataBinding\n*L\n402#1:555,8\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends ch0<vbb> {
        public final SelectionPreviewRecyclerView g;
        public final int h;
        public ImageView i;
        public ImageView j;
        public EffectiveAnimationView k;
        public final C0632a l = new C0632a();
        public boolean m;
        public final Drawable n;
        public final rtj o;
        public final String p;
        public final String q;
        public final String r;

        /* compiled from: SelectionPreviewBottomFragment.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0632a extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            public Function0<Unit> f13391a = C0633a.INSTANCE;

            /* compiled from: SelectionPreviewBottomFragment.kt */
            /* renamed from: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0633a extends Lambda implements Function0<Unit> {
                public static final C0633a INSTANCE = new C0633a();

                public C0633a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                this.f13391a.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                this.f13391a.invoke();
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView r3, com.oplus.aiunit.vision.ina r4, int r5) {
            /*
                r2 = this;
                java.lang.String r0 = "rv"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                android.content.Context r0 = r3.getContext()
                java.lang.String r1 = "getContext(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                r2.<init>(r0, r4)
                r2.g = r3
                r2.h = r5
                com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment$a$a r3 = new com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment$a$a
                r3.<init>()
                r2.l = r3
                r3 = 0
                if (r4 == 0) goto L_0x003d
                com.oplus.aiunit.vision.ggl r5 = new com.oplus.aiunit.vision.ggl
                com.oplus.gallery.business_lib.viewmodel.style.StyleType r0 = com.oplus.gallery.business_lib.viewmodel.style.StyleType.TYPE_RECT_THUMB_STYLE
                com.oplus.gallery.standard_lib.graphics.StyleData r4 = r4.getStyle(r0)
                r5.<init>(r4)
                android.graphics.drawable.ColorDrawable r4 = new android.graphics.drawable.ColorDrawable
                android.content.Context r0 = r2.f4837a
                int r1 = com.oplus.gallery.basebiz.R$color.base_placeholder_color
                int r0 = r0.getColor(r1)
                r4.<init>(r0)
                r0 = 6
                android.graphics.drawable.Drawable r3 = com.oplus.aiunit.vision.ggl.d(r5, r4, r3, r0)
            L_0x003d:
                r2.n = r3
                com.oplus.aiunit.vision.rtj r3 = new com.oplus.aiunit.vision.rtj
                r3.<init>(r2)
                r2.o = r3
                android.content.Context r3 = r2.f4837a
                android.content.res.Resources r3 = r3.getResources()
                int r4 = com.oplus.gallery.basebiz.R$string.base_media_type_image
                java.lang.String r3 = r3.getString(r4)
                java.lang.String r4 = "getString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                r2.p = r3
                android.content.Context r3 = r2.f4837a
                android.content.res.Resources r3 = r3.getResources()
                int r5 = com.oplus.gallery.basebiz.R$string.model_title_mediatype_video
                java.lang.String r3 = r3.getString(r5)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                r2.q = r3
                android.content.Context r3 = r2.f4837a
                android.content.res.Resources r3 = r3.getResources()
                int r5 = com.oplus.gallery.basebiz.R$string.talkback_voice_checkbox
                java.lang.String r3 = r3.getString(r5)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                r2.r = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment.a.<init>(com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView, com.oplus.aiunit.vision.ina, int):void");
        }

        @Override // com.oplus.aiunit.vision.gy1
        public final gy1 c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new a(this.g, this.f, this.h);
        }

        @Override // com.oplus.aiunit.vision.gy1
        public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
            Drawable drawable;
            BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
            vbb vbb = (vbb) uln;
            Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
            View view = baseListViewHolder.f15517a;
            view.setTag(vbb);
            view.setElevation(-((float) i));
            if (vbb != null) {
                zln.m(view, ew7.d(vbb));
                v(ew7.c(vbb), false);
                ax1 ax1 = vbb.d;
                if (ax1 != null) {
                    s(ax1, vbb, view);
                    drawable = ax1.d();
                    view.addOnLayoutChangeListener(this.o);
                    t(drawable);
                    ViewCompat.setAccessibilityDelegate(view, new SelectionPreviewBottomFragment$PreviewDataBinding$onBindViewHolder$1$1(vbb, this, i, view));
                }
            }
            drawable = null;
            view.addOnLayoutChangeListener(this.o);
            t(drawable);
            ViewCompat.setAccessibilityDelegate(view, new SelectionPreviewBottomFragment$PreviewDataBinding$onBindViewHolder$1$1(vbb, this, i, view));
        }

        @Override // com.oplus.aiunit.vision.bob
        public final View j(ViewGroup viewGroup, int i) {
            View inflate = z63.a(viewGroup, "parent").inflate(this.h, viewGroup, false);
            View findViewById = inflate.findViewById(R$id.iv_image);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.i = (ImageView) findViewById;
            View findViewById2 = inflate.findViewById(R$id.iv_indicator_item_bg);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.j = (ImageView) findViewById2;
            View findViewById3 = inflate.findViewById(R$id.ev_indicator_item_animation_view);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.k = (EffectiveAnimationView) findViewById3;
            inflate.setForceDarkAllowed(false);
            t(null);
            Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
            return inflate;
        }

        @Override // com.oplus.aiunit.vision.bob
        public final void m(boolean z, boolean z2) {
            v(z, true);
        }

        @Override // com.oplus.aiunit.vision.ch0
        public final void t(Drawable drawable) {
            if (drawable == null) {
                drawable = this.n;
            }
            ImageView imageView = this.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                imageView = null;
            }
            imageView.setImageDrawable(drawable);
        }

        public final void v(boolean z, boolean z2) {
            int i;
            if (this.m != z) {
                this.m = z;
                EffectiveAnimationView effectiveAnimationView = null;
                if (z2) {
                    EffectiveAnimationView effectiveAnimationView2 = this.k;
                    if (effectiveAnimationView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                        effectiveAnimationView2 = null;
                    }
                    effectiveAnimationView2.cancelAnimation();
                    C0632a aVar = this.l;
                    if (z) {
                        ImageView imageView = this.j;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("selectionBgView");
                            imageView = null;
                        }
                        imageView.setSelected(true);
                        EffectiveAnimationView effectiveAnimationView3 = this.k;
                        if (effectiveAnimationView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                            effectiveAnimationView3 = null;
                        }
                        effectiveAnimationView3.setVisibility(0);
                        a aVar2 = a.INSTANCE;
                        aVar.getClass();
                        Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
                        aVar.f13391a = aVar2;
                    } else {
                        b bVar = new b(this);
                        aVar.getClass();
                        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
                        aVar.f13391a = bVar;
                        EffectiveAnimationView effectiveAnimationView4 = this.k;
                        if (effectiveAnimationView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                            effectiveAnimationView4 = null;
                        }
                        effectiveAnimationView4.addAnimatorListener(aVar);
                    }
                    EffectiveAnimationView effectiveAnimationView5 = this.k;
                    if (effectiveAnimationView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                        effectiveAnimationView5 = null;
                    }
                    effectiveAnimationView5.setMinProgress(0.0f);
                    EffectiveAnimationView effectiveAnimationView6 = this.k;
                    if (effectiveAnimationView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                    } else {
                        effectiveAnimationView = effectiveAnimationView6;
                    }
                    effectiveAnimationView.playAnimation();
                    return;
                }
                ImageView imageView2 = this.j;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectionBgView");
                    imageView2 = null;
                }
                imageView2.setSelected(z);
                if (z) {
                    EffectiveAnimationView effectiveAnimationView7 = this.k;
                    if (effectiveAnimationView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                        effectiveAnimationView7 = null;
                    }
                    effectiveAnimationView7.setVisibility(0);
                    i = R$raw.base_indicator_item_to_selected;
                } else {
                    EffectiveAnimationView effectiveAnimationView8 = this.k;
                    if (effectiveAnimationView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                        effectiveAnimationView8 = null;
                    }
                    effectiveAnimationView8.setVisibility(4);
                    i = R$raw.base_indicator_item_to_unselected;
                }
                EffectiveAnimationView effectiveAnimationView9 = this.k;
                if (effectiveAnimationView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                    effectiveAnimationView9 = null;
                }
                effectiveAnimationView9.setAnimation(i);
                EffectiveAnimationView effectiveAnimationView10 = this.k;
                if (effectiveAnimationView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                    effectiveAnimationView10 = null;
                }
                effectiveAnimationView10.setMinProgress(1.0f);
                EffectiveAnimationView effectiveAnimationView11 = this.k;
                if (effectiveAnimationView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
                } else {
                    effectiveAnimationView = effectiveAnimationView11;
                }
                effectiveAnimationView.playAnimation();
            }
        }

        public final void w(int i, int i2, int i3) {
            SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.g;
            int width = ((selectionPreviewRecyclerView.getWidth() - Math.abs(i3 - i2)) - (selectionPreviewRecyclerView.getResources().getDimensionPixelSize(R$dimen.main_selection_preview_little_gap_half) * 2)) / 2;
            int width2 = selectionPreviewRecyclerView.getWidth() / 2;
            if (width != i && width <= width2) {
                selectionPreviewRecyclerView.setPaddingRelative(width, selectionPreviewRecyclerView.getPaddingTop(), width, selectionPreviewRecyclerView.getPaddingBottom());
                selectionPreviewRecyclerView.addOnLayoutChangeListener(new buj(selectionPreviewRecyclerView));
            }
        }
    }

    /* compiled from: SelectionPreviewBottomFragment.kt */
    @SourceDebugExtension({"SMAP\nSelectionPreviewBottomFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewBottomFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewBottomFragment$isRTL$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,554:1\n1#2:555\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionPreviewBottomFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionPreviewBottomFragment selectionPreviewBottomFragment) {
            super(0);
            this.this$0 = selectionPreviewBottomFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Context context = this.this$0.getContext();
            return Boolean.valueOf(context != null ? ResourceUtils.e(context) : false);
        }
    }

    /* compiled from: SelectionPreviewBottomFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13393a;

        public c(vtj vtj) {
            Intrinsics.checkNotNullParameter(vtj, "function");
            this.f13393a = vtj;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13393a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13393a;
        }

        public final int hashCode() {
            return this.f13393a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13393a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment
    public final String B3() {
        return this.p0;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment
    public final void D3(SelectionPreviewRecyclerView selectionPreviewRecyclerView) {
        Intrinsics.checkNotNullParameter(selectionPreviewRecyclerView, "rv");
        selectionPreviewRecyclerView.addOnLayoutChangeListener(new qtj(this, 0));
        Context context = selectionPreviewRecyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        selectionPreviewRecyclerView.setLayoutManager(new GalleryLinearLayoutManager(context, 0, false));
        selectionPreviewRecyclerView.setIsUseNativeOverScroll(true);
        selectionPreviewRecyclerView.setClipToPadding(false);
        selectionPreviewRecyclerView.setHorizontalItemAlign(2);
        selectionPreviewRecyclerView.setItemClickableWhileSlowScrolling(false);
        selectionPreviewRecyclerView.setHasFixedSize(true);
        Resources resources = getResources();
        int i = R$dimen.main_selection_preview_little_gap_half;
        selectionPreviewRecyclerView.addItemDecoration(new ItemGapDecoration(resources.getDimensionPixelSize(i), getResources().getDimensionPixelSize(i)));
        BaseListAdapter<vbb> baseListAdapter = new BaseListAdapter<>(new jlb(), new stj(this));
        baseListAdapter.c = new ttj(this);
        baseListAdapter.s = new utj(this);
        baseListAdapter.n = this;
        selectionPreviewRecyclerView.setAdapter(baseListAdapter);
        this.f0 = baseListAdapter;
        G3(0, false);
        selectionPreviewRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(selectionPreviewRecyclerView) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment$addScrollListener$1
            public final /* synthetic */ SelectionPreviewRecyclerView b;

            {
                this.b = r2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "view");
                SelectionPreviewBottomFragment selectionPreviewBottomFragment = SelectionPreviewBottomFragment.this;
                boolean z = true;
                if (i2 != 0) {
                    if (i2 == 1) {
                        selectionPreviewBottomFragment.m0 = true;
                    }
                } else if (selectionPreviewBottomFragment.m0) {
                    selectionPreviewBottomFragment.m0 = false;
                    View findChildViewUnder = recyclerView.findChildViewUnder(((float) recyclerView.getWidth()) / 2.0f, ((float) recyclerView.getHeight()) / 2.0f);
                    if (findChildViewUnder != null) {
                        Integer valueOf = Integer.valueOf(recyclerView.getChildAdapterPosition(findChildViewUnder));
                        if (valueOf.intValue() < 0) {
                            z = false;
                        }
                        if (!z) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            int intValue = valueOf.intValue();
                            this.b.setCurrentPosition(intValue);
                            selectionPreviewBottomFragment.C3().W(intValue);
                            SelectionPreviewFragment.a aVar = selectionPreviewBottomFragment.d0;
                            if (aVar != null) {
                                aVar.b(intValue);
                            }
                        }
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                View b2;
                boolean z;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                SelectionPreviewBottomFragment selectionPreviewBottomFragment = SelectionPreviewBottomFragment.this;
                if (selectionPreviewBottomFragment.m0 && (b2 = this.b.b(((float) recyclerView.getWidth()) / 2.0f, ((float) recyclerView.getHeight()) / 2.0f)) != null) {
                    Integer valueOf = Integer.valueOf(recyclerView.getChildViewHolder(b2).getBindingAdapterPosition());
                    if (valueOf.intValue() >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        int intValue = valueOf.intValue();
                        SelectionPreviewFragment.a aVar = selectionPreviewBottomFragment.d0;
                        if (aVar != null) {
                            aVar.b(intValue);
                        }
                    }
                }
            }
        });
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment
    /* renamed from: E3 */
    public final void o(int i, vbb vbb, int i2, View view) {
        SelectionPreviewRecyclerView selectionPreviewRecyclerView;
        if (vbb != null && (selectionPreviewRecyclerView = this.e0) != null && selectionPreviewRecyclerView.getCurrentPosition() != i) {
            G3(i, true);
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment
    public final void F3(ListViewModel<qlc, vbb> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(0)));
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            styleData.put(StyleData.KEY_THUMB_SCALE_TYPE, DrawType.CENTER_INSIDE);
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), context)));
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            listViewModel.addStyle(StyleType.TYPE_RECT_THUMB_STYLE, styleData);
        }
    }

    public final void G3(int i, boolean z) {
        SelectionPreviewRecyclerView selectionPreviewRecyclerView;
        if ((!this.m0 || z) && (selectionPreviewRecyclerView = this.e0) != null && selectionPreviewRecyclerView.getCurrentPosition() != i) {
            selectionPreviewRecyclerView.setCurrentPosition(i);
            C3().W(i);
            if (z) {
                this.m0 = true;
            }
            selectionPreviewRecyclerView.smoothScrollToPosition(i);
        }
    }

    public final void H3() {
        boolean z;
        boolean z2;
        ViewGroup viewGroup = this.u0;
        if (viewGroup != null) {
            AppUiResponder.b k = k();
            boolean z3 = true;
            if (k.e.f14056a.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (k.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z || !z2) {
                z3 = false;
            }
            if (!z3) {
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!ogj.l(context)) {
                    int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(R$dimen.base_selection_preview_bottom_bar_padding_top_bottom_offset) + viewGroup.getResources().getDimensionPixelSize(R$dimen.base_selection_preview_bottom_bar_padding_top_bottom);
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), dimensionPixelSize, viewGroup.getPaddingRight(), dimensionPixelSize);
                    viewGroup.requestLayout();
                }
            }
            int dimensionPixelSize2 = viewGroup.getResources().getDimensionPixelSize(R$dimen.base_selection_preview_bottom_bar_padding_top_bottom);
            viewGroup.setPadding(viewGroup.getPaddingLeft(), dimensionPixelSize2, viewGroup.getPaddingRight(), dimensionPixelSize2);
            viewGroup.requestLayout();
        }
    }

    public final void I3(boolean z, boolean z2) {
        int i;
        CheckBox checkBox;
        if (this.e0 != null) {
            CheckBox checkBox2 = this.q0;
            if (checkBox2 != null) {
                checkBox2.setChecked(z);
            }
            if (!z2 && (checkBox = this.q0) != null) {
                checkBox.jumpDrawablesToCurrentState();
            }
            COUITextView cOUITextView = this.s0;
            if (cOUITextView != null) {
                Resources resources = getResources();
                if (z) {
                    i = R$string.base_selected_text;
                } else {
                    i = R$string.base_unselected_text;
                }
                cOUITextView.setText(resources.getString(i));
            }
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.r0 = (ViewGroup) view.findViewById(R$id.region_checkbox_layout);
        this.q0 = (CheckBox) view.findViewById(R$id.cb_checkbox_outside);
        this.u0 = (ViewGroup) view.findViewById(R$id.preview_selected_bottom_layout);
        this.s0 = (COUITextView) view.findViewById(R$id.tv_checkbox_tip);
        this.t0 = (COUIButton) view.findViewById(R$id.btn_save);
        ViewGroup viewGroup = this.r0;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        COUIButton cOUIButton = this.t0;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(this);
        }
        C3().w.observe(this, new c(new vtj(this)));
        H3();
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_preview_bottom;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        BaseListAdapter<vbb> baseListAdapter;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.e0;
        if (selectionPreviewRecyclerView != null) {
            ViewGroup.LayoutParams layoutParams = selectionPreviewRecyclerView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = getResources().getDimensionPixelSize(com.oplus.gallery.albumsetpage.R$dimen.album_item_selection_little_cover_size);
                selectionPreviewRecyclerView.setLayoutParams(layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        AppUiResponder.c<Integer> cVar = bVar.j;
        if (cVar.b()) {
            C3().releaseViewDataAndRange();
        }
        AppUiResponder.c<Integer> cVar2 = bVar.f14055a;
        boolean b2 = cVar2.b();
        AppUiResponder.c<Integer> cVar3 = bVar.b;
        if ((b2 || cVar3.b() || bVar.g.b() || cVar.b()) && (baseListAdapter = this.f0) != null) {
            vei vei = baseListAdapter.h;
            vei.f11210a = -1;
            vei.b = -1;
            baseListAdapter.N();
        }
        if (cVar2.b() || cVar3.b()) {
            H3();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        Fragment fragment;
        SelectionPreviewPanelDialog selectionPreviewPanelDialog;
        FragmentActivity activity;
        SelectInputData selectInputData;
        Fragment parentFragment;
        if (!e8k.g()) {
            SelectionActivity selectionActivity = null;
            if (view != null) {
                num = Integer.valueOf(view.getId());
            } else {
                num = null;
            }
            int i = R$id.region_checkbox_layout;
            if (num != null && num.intValue() == i) {
                SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.e0;
                if (selectionPreviewRecyclerView != null) {
                    C3().toggleItemSelection(selectionPreviewRecyclerView.getCurrentPosition());
                    return;
                }
                return;
            }
            int i2 = R$id.btn_save;
            if (num != null && num.intValue() == i2) {
                Fragment parentFragment2 = getParentFragment();
                if (parentFragment2 == null || (parentFragment = parentFragment2.getParentFragment()) == null) {
                    fragment = null;
                } else {
                    fragment = parentFragment.getParentFragment();
                }
                if (fragment instanceof SelectionPreviewPanelDialog) {
                    selectionPreviewPanelDialog = (SelectionPreviewPanelDialog) fragment;
                } else {
                    selectionPreviewPanelDialog = null;
                }
                if (Intrinsics.areEqual(this.v0, "from_external")) {
                    if (selectionPreviewPanelDialog != null) {
                        selectionPreviewPanelDialog.dismiss();
                    }
                    FragmentActivity activity2 = getActivity();
                    if (activity2 instanceof SelectionActivity) {
                        selectionActivity = (SelectionActivity) activity2;
                    }
                    if (selectionActivity != null) {
                        selectionActivity.u0();
                    }
                } else if (selectionPreviewPanelDialog != null && (activity = selectionPreviewPanelDialog.getActivity()) != null) {
                    Lifecycle lifecycle = selectionPreviewPanelDialog.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    Bundle arguments = selectionPreviewPanelDialog.getArguments();
                    Resources resources = selectionPreviewPanelDialog.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    SelectInputData selectInputData2 = selectionPreviewPanelDialog.r;
                    if (selectInputData2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                        selectInputData = null;
                    } else {
                        selectInputData = selectInputData2;
                    }
                    selectionPreviewPanelDialog.v.b(new ntj.a(activity, lifecycle, arguments, resources, selectInputData, selectionPreviewPanelDialog.s), ytj.INSTANCE, new ztj(selectionPreviewPanelDialog));
                }
            }
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("selectionFromWhere.key");
        } else {
            str = null;
        }
        this.v0 = str;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment, com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
        boolean z2;
        super.onSelectItemChange(i, z);
        boolean z3 = true;
        I3(z, true);
        COUITextView cOUITextView = this.s0;
        if (cOUITextView != null) {
            if (C3().getSelectedItemCount() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            cOUITextView.setEnabled(z2);
        }
        COUIButton cOUIButton = this.t0;
        if (cOUIButton != null) {
            if (C3().getSelectedItemCount() <= 0) {
                z3 = false;
            }
            cOUIButton.setEnabled(z3);
        }
    }
}
