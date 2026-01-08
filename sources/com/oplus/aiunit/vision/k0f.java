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
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetDetailAlbumHeaderView;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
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

/* compiled from: PersonPetDetailAlbumViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nPersonPetDetailAlbumViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetDetailAlbumViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/personpet/PersonPetDetailAlbumViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
/* loaded from: classes8.dex */
public final class k0f extends ch0<uln> {
    public static final /* synthetic */ int n = 0;
    public AlbumViewData g;
    public final CoroutineScope h;
    public final Function0<Unit> i;
    public final Function1<View, Unit> j;
    public PersonPetDetailAlbumHeaderView k;
    public FrameLayout.LayoutParams l;
    public final Lazy m;

    /* compiled from: PersonPetDetailAlbumViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ WeakReference<View> $refContentView;
        final /* synthetic */ ax1 $thumbnailTask;
        final /* synthetic */ uln $viewData;
        final /* synthetic */ k0f this$0;

        /* compiled from: PersonPetDetailAlbumViewDataBinding.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.PersonPetDetailAlbumViewDataBinding$processThumbnailLoaded$1$1", f = "PersonPetDetailAlbumViewDataBinding.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.k0f$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0280a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Drawable $drawable;
            final /* synthetic */ ax1 $thumbnailTask;
            final /* synthetic */ uln $viewData;
            int label;
            final /* synthetic */ k0f this$0;

            /* compiled from: PersonPetDetailAlbumViewDataBinding.kt */
            @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.PersonPetDetailAlbumViewDataBinding$processThumbnailLoaded$1$1$1", f = "PersonPetDetailAlbumViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.k0f$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0281a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Drawable $drawable;
                final /* synthetic */ uln $viewData;
                int label;
                final /* synthetic */ k0f this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0281a(k0f k0f, Drawable drawable, uln uln, Continuation<? super C0281a> continuation) {
                    super(2, continuation);
                    this.this$0 = k0f;
                    this.$drawable = drawable;
                    this.$viewData = uln;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0281a(this.this$0, this.$drawable, this.$viewData, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        k0f k0f = this.this$0;
                        Drawable drawable = this.$drawable;
                        uln uln = this.$viewData;
                        k0f.getClass();
                        Intrinsics.checkNotNullParameter(uln, "viewData");
                        k0f.t(drawable);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0281a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0280a(k0f k0f, ax1 ax1, Drawable drawable, uln uln, Continuation<? super C0280a> continuation) {
                super(2, continuation);
                this.this$0 = k0f;
                this.$thumbnailTask = ax1;
                this.$drawable = drawable;
                this.$viewData = uln;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0280a(this.this$0, this.$thumbnailTask, this.$drawable, this.$viewData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    k0f k0f = this.this$0;
                    Bitmap bitmap = this.$thumbnailTask.f;
                    k0f.getClass();
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    C0281a aVar = new C0281a(this.this$0, this.$drawable, this.$viewData, null);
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
                return ((C0280a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uln uln, WeakReference<View> weakReference, k0f k0f, ax1 ax1) {
            super(1);
            this.$viewData = uln;
            this.$refContentView = weakReference;
            this.this$0 = k0f;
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
                k0f k0f = this.this$0;
                int i = k0f.n;
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(k0f.i());
                if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, tfj.b(Dispatchers.INSTANCE), null, new C0280a(this.this$0, this.$thumbnailTask, drawable, this.$viewData, null), 2, null);
                }
            }
        }
    }

    /* compiled from: PersonPetDetailAlbumViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ k0f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(k0f k0f) {
            super(1);
            this.this$0 = k0f;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            k0f k0f = this.this$0;
            int i = k0f.n;
            Job unused = BuildersKt__Builders_commonKt.launch$default(k0f.h, tfj.b(Dispatchers.INSTANCE), null, new l0f(k0f, drawable, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k0f(Context context, AlbumViewData albumViewData, ListViewModel listViewModel, PersonPetDetailAlbumFragment.f.a aVar, PersonPetDetailAlbumFragment.e eVar, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(context, listViewModel);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(albumViewData, "albumViewData");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.g = albumViewData;
        this.h = lifecycleCoroutineScope;
        this.i = aVar;
        this.j = eVar;
        this.m = LazyKt.lazy(new j0f(context));
        View inflate = LayoutInflater.from(context).inflate(R$layout.album_view_person_pet_detail_header_layout, (ViewGroup) null, false);
        this.k = (PersonPetDetailAlbumHeaderView) inflate.findViewById(R$id.person_pet_detail_header);
        if (eVar != null) {
            Intrinsics.checkNotNull(inflate);
            eVar.invoke((PersonPetDetailAlbumFragment.e) inflate);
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

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
        if (r0 == null) goto L_0x002f;
     */
    @Override // com.oplus.aiunit.vision.gy1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder r8, int r9, com.oplus.aiunit.vision.uln r10) {
        /*
            r7 = this;
            com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder r8 = (com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder) r8
            java.lang.String r9 = "itemViewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r9)
            android.view.View r8 = r8.f15517a
            com.oplus.gallery.basebiz.uikit.AlbumViewData r9 = r7.g
            r8.setTag(r9)
            com.oplus.gallery.basebiz.uikit.AlbumViewData r9 = r7.g
            java.lang.String r10 = r9.getTitle()
            if (r10 == 0) goto L_0x001f
            boolean r10 = kotlin.text.StringsKt.isBlank(r10)
            if (r10 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r10 = 0
            goto L_0x0020
        L_0x001f:
            r10 = 1
        L_0x0020:
            java.lang.String r0 = r9.getTitle()
            r1 = 0
            if (r0 == 0) goto L_0x002f
            r2 = r10 ^ 1
            if (r2 == 0) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r0 = r1
        L_0x002d:
            if (r0 != 0) goto L_0x003e
        L_0x002f:
            android.content.Context r0 = r8.getContext()
            int r2 = com.oplus.gallery.basebiz.R$string.base_back_title_with_no_name
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
        L_0x003e:
            com.oplus.gallery.albumsetpage.personpet.view.PersonPetDetailAlbumHeaderView r2 = r7.k
            if (r2 == 0) goto L_0x0045
            r2.b(r0, r10)
        L_0x0045:
            com.oplus.aiunit.vision.ina r10 = r7.f
            java.lang.String r0 = "null cannot be cast to non-null type com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r0)
            r2 = r10
            com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel r2 = (com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel) r2
            androidx.lifecycle.MutableLiveData r3 = r2.v
            java.lang.Object r3 = r3.getValue()
            com.oplus.gallery.basebiz.uikit.AlbumViewData r3 = (com.oplus.gallery.basebiz.uikit.AlbumViewData) r3
            if (r3 != 0) goto L_0x005c
            com.oplus.gallery.basebiz.uikit.AlbumViewData r3 = r7.g
        L_0x005c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            android.content.Context r4 = r8.getContext()
            android.content.res.Resources r4 = r4.getResources()
            if (r4 == 0) goto L_0x0080
            int r5 = com.oplus.gallery.basebiz.R$plurals.common_item_count
            int r6 = r3.getTotalCount()
            int r3 = r3.getTotalCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r3 = r4.getQuantityString(r5, r6, r3)
            goto L_0x0081
        L_0x0080:
            r3 = r1
        L_0x0081:
            com.oplus.gallery.albumsetpage.personpet.view.PersonPetDetailAlbumHeaderView r4 = r7.k
            if (r4 == 0) goto L_0x0088
            r4.setAlbumCount(r3)
        L_0x0088:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r0)
            java.lang.String r10 = r2.V()
            com.oplus.gallery.albumsetpage.personpet.view.PersonPetDetailAlbumHeaderView r0 = r7.k
            if (r0 == 0) goto L_0x0096
            r0.setAlbumRelation(r10)
        L_0x0096:
            com.oplus.aiunit.vision.ax1 r10 = r9.getThumbnail()
            if (r10 == 0) goto L_0x00a3
            r7.s(r10, r9, r8)
            android.graphics.drawable.Drawable r1 = r10.d()
        L_0x00a3:
            r7.t(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k0f.e(com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder, int, com.oplus.aiunit.vision.uln):void");
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        FrameLayout.LayoutParams layoutParams = this.l;
        if (!(layoutParams == null || (personPetDetailAlbumHeaderView = this.k) == null)) {
            personPetDetailAlbumHeaderView.setLayoutParams(layoutParams);
        }
        return i();
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void l() {
        ColorDrawable colorDrawable;
        i().setEnabled(false);
        PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView = this.k;
        Function0<Unit> function0 = null;
        if (personPetDetailAlbumHeaderView != null) {
            if (rmn.b(h())) {
                colorDrawable = (ColorDrawable) this.m.getValue();
            } else {
                colorDrawable = null;
            }
            personPetDetailAlbumHeaderView.setForeground(colorDrawable);
        }
        PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView2 = this.k;
        if (personPetDetailAlbumHeaderView2 != null) {
            if (!rmn.b(h())) {
                function0 = this.i;
            }
            personPetDetailAlbumHeaderView2.setRenameClickCallback(function0);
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
        PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView;
        if (drawable != null && (personPetDetailAlbumHeaderView = this.k) != null) {
            personPetDetailAlbumHeaderView.setAlbumCover(drawable);
        }
    }

    public final void v() {
        ina ina = this.f;
        Intrinsics.checkNotNull(ina, "null cannot be cast to non-null type com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel");
        PersonPetDetailAlbumViewModel personPetDetailAlbumViewModel = (PersonPetDetailAlbumViewModel) ina;
        ax1 thumbnail = this.g.getThumbnail();
        if (thumbnail != null) {
            personPetDetailAlbumViewModel.getThumbnailDispatcher().g(thumbnail);
            Drawable d = thumbnail.d();
            if (d != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.h, tfj.b(Dispatchers.INSTANCE), null, new l0f(this, d, null), 2, null);
            }
            thumbnail.e = new b(this);
        }
    }
}
