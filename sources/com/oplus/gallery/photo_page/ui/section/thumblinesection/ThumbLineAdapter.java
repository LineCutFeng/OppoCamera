package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.d1m;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.f1m;
import com.oplus.aiunit.vision.gq0;
import com.oplus.aiunit.vision.pbe;
import com.oplus.aiunit.vision.rdh;
import com.oplus.aiunit.vision.v2h;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: ThumbLineAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0005\u0003\u0004\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter$BaseVH;", "BaseVH", "b", "ThumbLineImageVH", "c", "ThumbLineVideoVH", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nThumbLineAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineAdapter.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,418:1\n1855#2,2:419\n1747#2,3:421\n*S KotlinDebug\n*F\n+ 1 ThumbLineAdapter.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter\n*L\n185#1:419,2\n189#1:421,3\n*E\n"})
/* loaded from: classes9.dex */
public final class ThumbLineAdapter extends RecyclerView.Adapter<BaseVH> {
    public static final Lazy<COUILinearInterpolator> m = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f14510a;
    public final j0 b;
    public final rdh c;
    public final Lazy e;
    public final Lazy f;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public int l;
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public final Lazy g = LazyKt.lazy(g.INSTANCE);
    public final Lazy k = LazyKt.lazy(new e(this));

    /* compiled from: ThumbLineAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00060\u0001R\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter$ThumbLineImageVH;", "Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter$BaseVH;", "Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter;", "Lcom/oplus/aiunit/vision/pbe;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nThumbLineAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineAdapter.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter$ThumbLineImageVH\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,418:1\n1#2:419\n*E\n"})
    /* loaded from: classes9.dex */
    public final class ThumbLineImageVH extends BaseVH implements pbe {

        /* renamed from: a  reason: collision with root package name */
        public final AppCompatImageView f14511a;
        public Job b;
        public final /* synthetic */ ThumbLineAdapter c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ThumbLineImageVH(ThumbLineAdapter thumbLineAdapter, AppCompatImageView appCompatImageView) {
            super(appCompatImageView);
            Intrinsics.checkNotNullParameter(appCompatImageView, "imgView");
            this.c = thumbLineAdapter;
            this.f14511a = appCompatImageView;
            appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            appCompatImageView.setClipToOutline(true);
            appCompatImageView.setBackgroundResource(((Number) thumbLineAdapter.g.getValue()).intValue());
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.BaseVH
        public final void D(int i, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
            this.c.b.o(this.f14511a, i, this, this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.BaseVH
        public final void E(int i) {
            AppCompatImageView appCompatImageView = this.f14511a;
            appCompatImageView.setImageDrawable(null);
            this.c.b.o(appCompatImageView, i, this, this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.BaseVH
        public final void F(int i) {
            PhotoItemViewData a2;
            v2h i2 = e7j.i(this.c.f14510a.H());
            if (i2 != null && (a2 = i2.a(i)) != null) {
                g(a2);
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.BaseVH
        public final void G() {
            j0 j0Var = this.c.b;
            AppCompatImageView appCompatImageView = this.f14511a;
            j0Var.v(appCompatImageView, this, this);
            appCompatImageView.setImageDrawable(null);
            Job job = this.b;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.b = null;
            this.itemView.setContentDescription(null);
        }

        @Override // com.oplus.aiunit.vision.pbe
        public final void g(PhotoItemViewData photoItemViewData) {
            Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
            ThumbLineAdapter thumbLineAdapter = this.c;
            if (((Boolean) thumbLineAdapter.k.getValue()).booleanValue()) {
                Job job = this.b;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.b = BuildersKt__Builders_commonKt.launch$default(thumbLineAdapter.f14510a, null, null, new f1m(this, photoItemViewData, null), 3, null);
            }
        }

        @Override // com.oplus.aiunit.vision.pbe
        public final void r(Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "content");
            AppCompatImageView appCompatImageView = this.f14511a;
            drawable.setCallback(appCompatImageView);
            appCompatImageView.setImageDrawable(e93.e(drawable, null, 0.0f, ((Number) this.c.h.getValue()).floatValue(), 0.0f, 0, null, 59));
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00060\u0001R\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter$ThumbLineVideoVH;", "Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter$BaseVH;", "Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter;", "Lcom/oplus/aiunit/vision/pbe;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nThumbLineAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineAdapter.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter$ThumbLineVideoVH\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,418:1\n1#2:419\n*E\n"})
    /* loaded from: classes9.dex */
    public final class ThumbLineVideoVH extends BaseVH implements pbe {

        /* renamed from: a  reason: collision with root package name */
        public final ThumbnailSeekBar f14512a;
        public final gq0 b;
        public Job c;
        public final /* synthetic */ ThumbLineAdapter d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ThumbLineVideoVH(ThumbLineAdapter thumbLineAdapter, ThumbnailSeekBar thumbnailSeekBar) {
            super(thumbnailSeekBar);
            Intrinsics.checkNotNullParameter(thumbnailSeekBar, "thumbnailSeekBar");
            this.d = thumbLineAdapter;
            this.f14512a = thumbnailSeekBar;
            gq0 gq0 = new gq0(new BitmapDrawable(thumbnailSeekBar.getContext().getResources(), (Bitmap) thumbLineAdapter.f.getValue()));
            this.b = gq0;
            thumbnailSeekBar.setSeekable(false);
            thumbnailSeekBar.setUserInputEnabled(true);
            thumbnailSeekBar.setSeamlessAnimationEnabled(true);
            thumbnailSeekBar.setForceDarkAllowed(false);
            thumbnailSeekBar.setForeground(gq0);
            thumbnailSeekBar.setForegroundGravity(8388691);
            Object value = thumbLineAdapter.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            thumbnailSeekBar.setThumbContent((Bitmap) value);
            Lazy lazy = thumbLineAdapter.i;
            thumbnailSeekBar.setThumbTopOffset(((Number) lazy.getValue()).intValue());
            thumbnailSeekBar.setThumbBottomOffset(((Number) lazy.getValue()).intValue());
            thumbnailSeekBar.setMeasureMode(ThumbnailSeekBar.MeasureMode.SLICE_SIZE);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.BaseVH
        public final void D(int i, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
            this.d.b.o(this.f14512a, i, this, this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.BaseVH
        public final void E(int i) {
            PhotoItemViewData photoItemViewData;
            H();
            ThumbLineAdapter thumbLineAdapter = this.d;
            int i2 = thumbLineAdapter.b.d.b;
            ThumbnailSeekBar thumbnailSeekBar = this.f14512a;
            if (i == i2) {
                thumbnailSeekBar.setThumbVisible(true);
            }
            v2h i3 = e7j.i(thumbLineAdapter.f14510a.H());
            if (i3 != null) {
                photoItemViewData = i3.a(i);
            } else {
                photoItemViewData = null;
            }
            thumbnailSeekBar.setSliceRetrieverInterpolator(new c(thumbnailSeekBar, thumbLineAdapter.c.b(photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType.Detail, false)));
            thumbnailSeekBar.setBackgroundResource(((Number) thumbLineAdapter.g.getValue()).intValue());
            thumbLineAdapter.b.o(thumbnailSeekBar, i, this, this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.BaseVH
        public final void F(int i) {
            PhotoItemViewData a2;
            v2h i2 = e7j.i(this.d.f14510a.H());
            if (i2 != null && (a2 = i2.a(i)) != null) {
                g(a2);
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter.BaseVH
        public final void G() {
            H();
            this.d.b.v(this.f14512a, this, this);
            Job job = this.c;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.c = null;
            this.itemView.setContentDescription(null);
        }

        public final void H() {
            gq0 gq0 = this.b;
            COUISpringAnimation cOUISpringAnimation = gq0.f4697a;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
            gq0.f4697a = null;
            gq0.setAlpha(255);
            ThumbnailSeekBar thumbnailSeekBar = this.f14512a;
            Intrinsics.checkNotNullParameter(thumbnailSeekBar, "<this>");
            thumbnailSeekBar.setProgress(0, false);
            thumbnailSeekBar.setSliceWidth(0);
            thumbnailSeekBar.setSliceHeight(0);
            thumbnailSeekBar.setSliceMaxCount(0);
            thumbnailSeekBar.setThumbVisible(false);
            thumbnailSeekBar.setBackground(null);
            thumbnailSeekBar.setSliceRetrieverFactory(null);
            thumbnailSeekBar.setSliceRetrieverInterpolator(ThumbLineAdapter.m.getValue());
        }

        @Override // com.oplus.aiunit.vision.pbe
        public final void g(PhotoItemViewData photoItemViewData) {
            Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
            ThumbLineAdapter thumbLineAdapter = this.d;
            if (((Boolean) thumbLineAdapter.k.getValue()).booleanValue()) {
                Job job = this.c;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.c = BuildersKt__Builders_commonKt.launch$default(thumbLineAdapter.f14510a, null, null, new f1m(this, photoItemViewData, null), 3, null);
            }
        }

        @Override // com.oplus.aiunit.vision.pbe
        public final void r(Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "content");
            this.f14512a.setBackground(e93.e(drawable, null, 0.0f, ((Number) this.d.h.getValue()).floatValue(), 0.0f, 0, null, 59));
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<COUILinearInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUILinearInterpolator invoke() {
            return new COUILinearInterpolator();
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void e(int i);

        void f(int i, MotionEvent motionEvent);
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class c extends LinearInterpolator {

        /* renamed from: a  reason: collision with root package name */
        public final ThumbnailSeekBar f14513a;
        public final int b;

        public c(ThumbnailSeekBar thumbnailSeekBar, int i) {
            Intrinsics.checkNotNullParameter(thumbnailSeekBar, "thumbnailSeekBar");
            this.f14513a = thumbnailSeekBar;
            this.b = i;
        }

        @Override // android.view.animation.LinearInterpolator, android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            int sliceMaxCount = this.f14513a.getSliceMaxCount();
            int i = this.b;
            if (sliceMaxCount == i) {
                return super.getInterpolation(f);
            }
            return RangesKt.coerceIn((((float) sliceMaxCount) * f) / ((float) i), 0.0f, 1.0f);
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<AccessibilityManager> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AccessibilityManager invoke() {
            Object systemService = this.$context.getSystemService("accessibility");
            if (systemService instanceof AccessibilityManager) {
                return (AccessibilityManager) systemService;
            }
            return null;
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ThumbLineAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ThumbLineAdapter thumbLineAdapter) {
            super(0);
            this.this$0 = thumbLineAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.this$0.j.getValue();
            return Boolean.valueOf(accessibilityManager != null ? accessibilityManager.isTouchExplorationEnabled() : false);
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.photopage_thumbline_item_drawable_radius));
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(R$drawable.photo_thumbline_item_placeholder_bg_shape);
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            Drawable drawable = this.$context.getResources().getDrawable(R$drawable.photo_thumbline_playback_icon_video, this.$context.getTheme());
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            return DrawableKt.toBitmap$default(drawable, 0, 0, null, 7, null);
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            return BitmapFactory.decodeResource(this.$context.getResources(), R$drawable.foundation_thumbnail_seekbar_indicator);
        }
    }

    /* compiled from: ThumbLineAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.photopage_thumbline_item_playback_thumb_vertical_offset));
        }
    }

    public ThumbLineAdapter(Context context, PhotoViewModel photoViewModel, j0 j0Var, rdh rdh) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(j0Var, "thumbLineWindowLoadingStrategy");
        Intrinsics.checkNotNullParameter(rdh, "playbackSizeSpecCalculator");
        this.f14510a = photoViewModel;
        this.b = j0Var;
        this.c = rdh;
        this.e = LazyKt.lazy(new i(context));
        this.f = LazyKt.lazy(new h(context));
        this.h = LazyKt.lazy(new f(context));
        this.i = LazyKt.lazy(new j(context));
        this.j = LazyKt.lazy(new d(context));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int j2 = e7j.j(this.f14510a.H());
        if (this.l != j2) {
            this.l = j2;
        }
        return j2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i2) {
        PhotoItemViewData photoItemViewData;
        boolean z;
        boolean z2;
        v2h i3 = e7j.i(this.f14510a.H());
        if (i3 != null) {
            photoItemViewData = i3.a(i2);
        } else {
            photoItemViewData = null;
        }
        if (photoItemViewData == null || !photoItemViewData.k()) {
            z = false;
        } else {
            z = true;
        }
        if (photoItemViewData == null || !photoItemViewData.n()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && z2) {
            return 1;
        }
        return 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(BaseVH baseVH, int i2) {
        BaseVH baseVH2 = baseVH;
        Intrinsics.checkNotNullParameter(baseVH2, "holder");
        baseVH2.E(i2);
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final BaseVH onCreateViewHolder(ViewGroup viewGroup, int i2) {
        BaseVH baseVH;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i2 == 0) {
            baseVH = new ThumbLineImageVH(this, new AppCompatImageView(viewGroup.getContext()));
        } else if (i2 != 1) {
            baseVH = new ThumbLineImageVH(this, new AppCompatImageView(viewGroup.getContext()));
        } else {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            baseVH = new ThumbLineVideoVH(this, new ThumbnailSeekBar(context, null, 0, 14));
        }
        baseVH.itemView.setClickable(true);
        baseVH.itemView.setLayoutDirection(viewGroup.getLayoutDirection());
        baseVH.itemView.setOnClickListener(new d1m(this, baseVH, 0));
        baseVH.itemView.setOnTouchListener(new View.OnTouchListener(baseVH) { // from class: com.oplus.aiunit.vision.e1m
            public final /* synthetic */ ThumbLineAdapter.BaseVH b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Lazy<COUILinearInterpolator> lazy = ThumbLineAdapter.m;
                ThumbLineAdapter thumbLineAdapter = ThumbLineAdapter.this;
                Intrinsics.checkNotNullParameter(thumbLineAdapter, "this$0");
                ThumbLineAdapter.BaseVH baseVH2 = this.b;
                Intrinsics.checkNotNullParameter(baseVH2, "$this_apply");
                int layoutPosition = baseVH2.getLayoutPosition();
                Intrinsics.checkNotNull(motionEvent);
                CopyOnWriteArrayList copyOnWriteArrayList = thumbLineAdapter.d;
                if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
                    return false;
                }
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((ThumbLineAdapter.b) it.next()).f(layoutPosition, motionEvent);
                }
                return false;
            }
        });
        return baseVH;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(BaseVH baseVH) {
        BaseVH baseVH2 = baseVH;
        Intrinsics.checkNotNullParameter(baseVH2, "holder");
        baseVH2.G();
    }

    /* compiled from: ThumbLineAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b¦\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineAdapter$BaseVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes9.dex */
    public abstract class BaseVH extends RecyclerView.ViewHolder {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public BaseVH(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "root");
        }

        public void G() {
        }

        public void E(int i) {
        }

        public void F(int i) {
        }

        public void D(int i, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
        }
    }
}
