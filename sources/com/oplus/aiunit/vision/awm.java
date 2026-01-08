package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.travel.TravelHeaderView;
import com.oplus.gallery.albumsetpage.travel.ui.TravelAlbumDetailsFragment;
import com.oplus.gallery.albumsetpage.travel.viewmodel.TravelAlbumDetailsViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TravelAlbumHeaderViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nTravelAlbumHeaderViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumHeaderViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/travel/viewdata/TravelAlbumHeaderViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
/* loaded from: classes8.dex */
public final class awm extends ch0<uln> {
    public static final /* synthetic */ int n = 0;
    public AlbumViewData g;
    public final Function1<? super View, Unit> h;
    public final CoroutineScope i;
    public TravelHeaderView j;
    public FrameLayout.LayoutParams k;
    public final Drawable l;
    public final Lazy m;

    /* compiled from: TravelAlbumHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ WeakReference<View> $refContentView;
        final /* synthetic */ ax1 $thumbnailTask;
        final /* synthetic */ uln $viewData;
        final /* synthetic */ awm this$0;

        /* compiled from: TravelAlbumHeaderViewDataBinding.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.viewdata.TravelAlbumHeaderViewDataBinding$processThumbnailLoaded$1$1", f = "TravelAlbumHeaderViewDataBinding.kt", i = {}, l = {VibrateUtils.TYPE_STEPABLE_EDGE}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.awm$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0098a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Drawable $drawable;
            final /* synthetic */ ax1 $thumbnailTask;
            final /* synthetic */ uln $viewData;
            int label;
            final /* synthetic */ awm this$0;

            /* compiled from: TravelAlbumHeaderViewDataBinding.kt */
            @DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.viewdata.TravelAlbumHeaderViewDataBinding$processThumbnailLoaded$1$1$1", f = "TravelAlbumHeaderViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.awm$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0099a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Drawable $drawable;
                final /* synthetic */ uln $viewData;
                int label;
                final /* synthetic */ awm this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0099a(awm awm, Drawable drawable, uln uln, Continuation<? super C0099a> continuation) {
                    super(2, continuation);
                    this.this$0 = awm;
                    this.$drawable = drawable;
                    this.$viewData = uln;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0099a(this.this$0, this.$drawable, this.$viewData, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        awm awm = this.this$0;
                        Drawable drawable = this.$drawable;
                        uln uln = this.$viewData;
                        awm.getClass();
                        Intrinsics.checkNotNullParameter(uln, "viewData");
                        awm.t(drawable);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0099a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0098a(awm awm, ax1 ax1, Drawable drawable, uln uln, Continuation<? super C0098a> continuation) {
                super(2, continuation);
                this.this$0 = awm;
                this.$thumbnailTask = ax1;
                this.$drawable = drawable;
                this.$viewData = uln;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0098a(this.this$0, this.$thumbnailTask, this.$drawable, this.$viewData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    awm awm = this.this$0;
                    Bitmap bitmap = this.$thumbnailTask.f;
                    awm.getClass();
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    C0099a aVar = new C0099a(this.this$0, this.$drawable, this.$viewData, null);
                    this.label = 1;
                    if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0098a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uln uln, WeakReference<View> weakReference, awm awm, ax1 ax1) {
            super(1);
            this.$viewData = uln;
            this.$refContentView = weakReference;
            this.this$0 = awm;
            this.$thumbnailTask = ax1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            LifecycleCoroutineScope lifecycleScope;
            String id = this.$viewData.getId();
            View view = this.$refContentView.get();
            String str = null;
            Object tag = view != null ? view.getTag() : null;
            uln uln = tag instanceof uln ? (uln) tag : null;
            if (uln != null) {
                str = uln.getId();
            }
            if (Intrinsics.areEqual(id, str)) {
                awm awm = this.this$0;
                int i = awm.n;
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(awm.i());
                if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, tfj.b(Dispatchers.INSTANCE), null, new C0098a(this.this$0, this.$thumbnailTask, drawable, this.$viewData, null), 2, null);
                }
            }
        }
    }

    /* compiled from: TravelAlbumHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ awm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(awm awm) {
            super(1);
            this.this$0 = awm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            awm awm = this.this$0;
            int i = awm.n;
            Job unused = BuildersKt__Builders_commonKt.launch$default(awm.i, tfj.b(Dispatchers.INSTANCE), null, new bwm(awm, drawable, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public awm(Context context, AlbumViewData albumViewData, TravelAlbumDetailsFragment.c cVar, ListViewModel listViewModel, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(context, listViewModel);
        Drawable drawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(albumViewData, "albumViewData");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "fragmentCoroutineScope");
        this.g = albumViewData;
        this.h = cVar;
        this.i = lifecycleCoroutineScope;
        if (listViewModel != null) {
            drawable = ggl.d(new ggl(listViewModel.getStyle(StyleType.TYPE_THUMB_STYLE)), new ColorDrawable(context.getColor(R$color.base_placeholder_color)), null, 6);
        } else {
            drawable = null;
        }
        this.l = drawable;
        this.m = LazyKt.lazy(new zvm(context));
        View inflate = LayoutInflater.from(context).inflate(R$layout.albumsetpage_travel_header_layout, (ViewGroup) null, false);
        this.j = (TravelHeaderView) inflate.findViewById(R$id.travel_detail_header);
        t(null);
        if (cVar != null) {
            Intrinsics.checkNotNull(inflate);
            cVar.invoke((TravelAlbumDetailsFragment.c) inflate);
        }
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        Intrinsics.checkNotNullParameter(inflate, "<set-?>");
        this.c = inflate;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        Drawable drawable;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        View view = baseListViewHolder.f15517a;
        view.setTag(this.g);
        AlbumViewData albumViewData = this.g;
        String title = albumViewData.getTitle();
        String str = "";
        if (title == null) {
            title = str;
        }
        Intrinsics.checkNotNullParameter(title, "title");
        TravelHeaderView travelHeaderView = this.j;
        if (travelHeaderView != null) {
            travelHeaderView.setTitle(title);
        }
        TravelHeaderView travelHeaderView2 = this.j;
        if (travelHeaderView2 != null) {
            String description = albumViewData.getDescription();
            if (description != null) {
                str = description;
            }
            travelHeaderView2.setSubTitleDate(str);
        }
        ax1 thumbnail = albumViewData.getThumbnail();
        if (thumbnail != null) {
            s(thumbnail, albumViewData, view);
            drawable = thumbnail.d();
        } else {
            drawable = null;
        }
        t(drawable);
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        TravelHeaderView travelHeaderView;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        FrameLayout.LayoutParams layoutParams = this.k;
        if (!(layoutParams == null || (travelHeaderView = this.j) == null)) {
            travelHeaderView.setLayoutParams(layoutParams);
        }
        return i();
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void l() {
        ColorDrawable colorDrawable;
        i().setEnabled(false);
        TravelHeaderView travelHeaderView = this.j;
        if (travelHeaderView != null) {
            if (rmn.b(h())) {
                colorDrawable = (ColorDrawable) this.m.getValue();
            } else {
                colorDrawable = null;
            }
            travelHeaderView.setForeground(colorDrawable);
        }
    }

    @Override // com.oplus.aiunit.vision.ch0
    public final void s(ax1 ax1, uln uln, View view) {
        Intrinsics.checkNotNullParameter(ax1, "thumbnailTask");
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(view, "contentView");
        ax1.e = new a(uln, new WeakReference(view), this, ax1);
    }

    @Override // com.oplus.aiunit.vision.ch0
    public final void t(Drawable drawable) {
        if (drawable == null) {
            drawable = this.l;
        }
        TravelHeaderView travelHeaderView = this.j;
        if (travelHeaderView != null) {
            travelHeaderView.setCover(drawable);
        }
    }

    public final void v() {
        Drawable d;
        ax1 thumbnail = this.g.getThumbnail();
        if (!(thumbnail == null || (d = thumbnail.d()) == null)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.i, tfj.b(Dispatchers.INSTANCE), null, new bwm(this, d, null), 2, null);
        }
        ax1 thumbnail2 = this.g.getThumbnail();
        if (thumbnail2 != null) {
            thumbnail2.e = new b(this);
        }
        ax1 thumbnail3 = this.g.getThumbnail();
        if (thumbnail3 != null) {
            ina ina = this.f;
            Intrinsics.checkNotNull(ina, "null cannot be cast to non-null type com.oplus.gallery.albumsetpage.travel.viewmodel.TravelAlbumDetailsViewModel");
            ((TravelAlbumDetailsViewModel) ina).getThumbnailDispatcher().g(thumbnail3);
        }
    }
}
