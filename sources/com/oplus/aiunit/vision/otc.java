package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.explorepage.R$id;
import com.oplus.gallery.explorepage.R$layout;
import com.oplus.gallery.explorepage.memories.MemoriesDetailsFragment;
import com.oplus.gallery.explorepage.memories.MemoriesHeaderView;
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
import kotlin.jvm.functions.Function0;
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

/* compiled from: MemoriesDetailViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nMemoriesDetailViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesDetailViewDataBinding.kt\ncom/oplus/gallery/explorepage/memories/MemoriesDetailViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
/* loaded from: classes8.dex */
public final class otc extends ch0<uln> {
    public static final /* synthetic */ int p = 0;
    public AlbumViewData g;
    public final Function0<Unit> h;
    public final Function1<? super View, Unit> i;
    public final CoroutineScope j;
    public MemoriesHeaderView k;
    public h6j l;
    public FrameLayout.LayoutParams m;
    public final Drawable n;
    public final Lazy o;

    /* compiled from: MemoriesDetailViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ WeakReference<View> $refContentView;
        final /* synthetic */ ax1 $thumbnailTask;
        final /* synthetic */ uln $viewData;
        final /* synthetic */ otc this$0;

        /* compiled from: MemoriesDetailViewDataBinding.kt */
        @DebugMetadata(c = "com.oplus.gallery.explorepage.memories.MemoriesDetailViewDataBinding$processThumbnailLoaded$1$1", f = "MemoriesDetailViewDataBinding.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.otc$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0377a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Drawable $drawable;
            final /* synthetic */ ax1 $thumbnailTask;
            final /* synthetic */ uln $viewData;
            int label;
            final /* synthetic */ otc this$0;

            /* compiled from: MemoriesDetailViewDataBinding.kt */
            @DebugMetadata(c = "com.oplus.gallery.explorepage.memories.MemoriesDetailViewDataBinding$processThumbnailLoaded$1$1$1", f = "MemoriesDetailViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.otc$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0378a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Drawable $drawable;
                final /* synthetic */ uln $viewData;
                int label;
                final /* synthetic */ otc this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0378a(otc otc, Drawable drawable, uln uln, Continuation<? super C0378a> continuation) {
                    super(2, continuation);
                    this.this$0 = otc;
                    this.$drawable = drawable;
                    this.$viewData = uln;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0378a(this.this$0, this.$drawable, this.$viewData, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        otc otc = this.this$0;
                        Drawable drawable = this.$drawable;
                        uln uln = this.$viewData;
                        otc.getClass();
                        Intrinsics.checkNotNullParameter(uln, "viewData");
                        otc.t(drawable);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0378a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0377a(otc otc, ax1 ax1, Drawable drawable, uln uln, Continuation<? super C0377a> continuation) {
                super(2, continuation);
                this.this$0 = otc;
                this.$thumbnailTask = ax1;
                this.$drawable = drawable;
                this.$viewData = uln;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0377a(this.this$0, this.$thumbnailTask, this.$drawable, this.$viewData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.r(this.$thumbnailTask.f);
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    C0378a aVar = new C0378a(this.this$0, this.$drawable, this.$viewData, null);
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
                return ((C0377a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uln uln, WeakReference<View> weakReference, otc otc, ax1 ax1) {
            super(1);
            this.$viewData = uln;
            this.$refContentView = weakReference;
            this.this$0 = otc;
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
                otc otc = this.this$0;
                int i = otc.p;
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(otc.i());
                if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, tfj.b(Dispatchers.INSTANCE), null, new C0377a(this.this$0, this.$thumbnailTask, drawable, this.$viewData, null), 2, null);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public otc(Context context, AlbumViewData albumViewData, ListViewModel listViewModel, MemoriesDetailsFragment.c cVar, MemoriesDetailsFragment.b bVar, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(context, listViewModel);
        Drawable drawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(albumViewData, "albumViewData");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "fragmentCoroutineScope");
        this.g = albumViewData;
        this.h = cVar;
        this.i = bVar;
        this.j = lifecycleCoroutineScope;
        if (listViewModel != null) {
            drawable = ggl.d(new ggl(listViewModel.getStyle(StyleType.TYPE_THUMB_STYLE)), new ColorDrawable(context.getColor(R$color.base_placeholder_color)), null, 6);
        } else {
            drawable = null;
        }
        this.n = drawable;
        this.o = LazyKt.lazy(new ntc(context));
        View inflate = LayoutInflater.from(context).inflate(R$layout.explore_memory_header_layout, (ViewGroup) null, false);
        this.k = (MemoriesHeaderView) inflate.findViewById(R$id.explore_memory_detail_header);
        t(null);
        if (bVar != null) {
            Intrinsics.checkNotNull(inflate);
            bVar.invoke((MemoriesDetailsFragment.b) inflate);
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
        boolean z;
        String str;
        Drawable drawable;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        View view = baseListViewHolder.f15517a;
        view.setTag(this.g);
        AlbumViewData albumViewData = this.g;
        String title = albumViewData.getTitle();
        boolean z2 = false;
        if (title == null || title.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (!z) {
            str = albumViewData.getTitle();
        } else {
            str = str2;
        }
        MemoriesHeaderView memoriesHeaderView = this.k;
        if (memoriesHeaderView != null) {
            memoriesHeaderView.setTitle(str);
        }
        String description = albumViewData.getDescription();
        if (description == null || description.length() == 0) {
            z2 = true;
        }
        if (!z2) {
            str2 = albumViewData.getDescription();
        }
        MemoriesHeaderView memoriesHeaderView2 = this.k;
        if (memoriesHeaderView2 != null) {
            memoriesHeaderView2.setSubTitle(str2);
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
        MemoriesHeaderView memoriesHeaderView;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        FrameLayout.LayoutParams layoutParams = this.m;
        if (!(layoutParams == null || (memoriesHeaderView = this.k) == null)) {
            memoriesHeaderView.setLayoutParams(layoutParams);
        }
        return i();
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void l() {
        ColorDrawable colorDrawable;
        i().setEnabled(false);
        MemoriesHeaderView memoriesHeaderView = this.k;
        Function0<Unit> function0 = null;
        if (memoriesHeaderView != null) {
            if (rmn.b(h())) {
                colorDrawable = (ColorDrawable) this.o.getValue();
            } else {
                colorDrawable = null;
            }
            memoriesHeaderView.setForeground(colorDrawable);
        }
        MemoriesHeaderView memoriesHeaderView2 = this.k;
        if (memoriesHeaderView2 != null) {
            if (!rmn.b(h())) {
                function0 = this.h;
            }
            memoriesHeaderView2.setClickCallback(function0);
        }
    }

    @Override // com.oplus.aiunit.vision.ch0
    public final void r(Bitmap bitmap) {
        int i;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, s72.b(this.f4837a).a(bitmap.copy(a42.f(bitmap), true), 10.0f));
            Bundle supportedAbilities = this.g.getSupportedAbilities();
            if (supportedAbilities != null) {
                i = supportedAbilities.getInt("thumbRotation");
            } else {
                i = 0;
            }
            this.l = e93.e(bitmapDrawable, null, (float) i, 0.0f, 0.0f, 0, null, 61);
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
        Drawable drawable2 = this.n;
        if (drawable == null) {
            drawable = drawable2;
        }
        MemoriesHeaderView memoriesHeaderView = this.k;
        if (memoriesHeaderView != null) {
            memoriesHeaderView.setCover(drawable);
        }
        h6j h6j = this.l;
        if (h6j != null) {
            drawable2 = h6j;
        }
        MemoriesHeaderView memoriesHeaderView2 = this.k;
        if (memoriesHeaderView2 != null) {
            memoriesHeaderView2.setBackgroundCover(drawable2);
        }
    }
}
