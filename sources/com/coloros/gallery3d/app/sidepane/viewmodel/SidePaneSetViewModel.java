package com.coloros.gallery3d.app.sidepane.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import com.coloros.gallery3d.C1084R$drawable;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneViewData;
import com.coloros.gallery3d.app.sidepane.viewmodel.SidePaneSetViewModel;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g7c;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jlk;
import com.oplus.aiunit.vision.jmk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ld7;
import com.oplus.aiunit.vision.mn4;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.abilities.data.sortablemodel.SidePaneSetModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SidePaneSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/viewmodel/SidePaneSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSidePaneSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneSetViewModel.kt\ncom/coloros/gallery3d/app/sidepane/viewmodel/SidePaneSetViewModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n13309#2,2:437\n1855#3,2:439\n1855#3,2:441\n1#4:443\n*S KotlinDebug\n*F\n+ 1 SidePaneSetViewModel.kt\ncom/coloros/gallery3d/app/sidepane/viewmodel/SidePaneSetViewModel\n*L\n203#1:437,2\n231#1:439,2\n235#1:441,2\n*E\n"})
/* loaded from: classes5.dex */
public final class SidePaneSetViewModel extends AlbumSetViewModel {
    public static final /* synthetic */ int r = 0;
    public SidePaneSetModel d;
    public com.oplus.gallery.framework.abilities.data.model.a<?> e;
    public final AlbumViewData f;
    public final jmk q;

    /* renamed from: a  reason: collision with root package name */
    public final String f1295a = "SidePanelSet";
    public final String b = "SidePaneSetLoad";
    public final Lazy c = LazyKt.lazy(new l(this));
    public fu1<wmc, AlbumViewData> g = new fu1<>(new AlbumViewData[48], new obb[512], 0, 0, 32, 64, 16, new vei(-1, -1), new vei(-1, -1), new vei(-1, -1), 0);
    public final Lazy h = LazyKt.lazy(c.INSTANCE);
    public final Lazy i = LazyKt.lazy(a.INSTANCE);
    public final Lazy j = LazyKt.lazy(e.INSTANCE);
    public final Lazy k = LazyKt.lazy(m.INSTANCE);
    public final Lazy l = LazyKt.lazy(b.INSTANCE);
    public final Lazy m = LazyKt.lazy(k.INSTANCE);
    public final Lazy n = LazyKt.lazy(d.INSTANCE);
    public final Lazy o = LazyKt.lazy(i.INSTANCE);
    public final Lazy p = LazyKt.lazy(f.INSTANCE);

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(C1084R$drawable.app_ic_all_picture, null);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<Drawable> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(C1084R$drawable.app_ic_camera, null);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<Drawable> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(R$drawable.common_ic_card_case, null);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<Drawable> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(C1084R$drawable.app_ic_delete, null);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class e extends Lambda implements Function0<Drawable> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(C1084R$drawable.app_ic_favorite, null);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class f extends Lambda implements Function0<Drawable> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(R$drawable.map_entrance, null);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.sidepane.viewmodel.SidePaneSetViewModel$onResume$1", f = "SidePaneSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSidePaneSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneSetViewModel.kt\ncom/coloros/gallery3d/app/sidepane/viewmodel/SidePaneSetViewModel$onResume$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n1#2:437\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SidePaneSetViewModel this$0;

        /* compiled from: SidePaneSetViewModel.kt */
        /* loaded from: classes5.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onResume notifySharedAlbumUri";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SidePaneSetViewModel sidePaneSetViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = sidePaneSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SidePaneSetModel sidePaneSetModel = this.this$0.d;
                if (sidePaneSetModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumSetModel");
                    sidePaneSetModel = null;
                }
                int cloudShareAlbumCount = sidePaneSetModel.getCloudShareAlbumCount();
                if (e01.c().k() && e01.l().b() && cloudShareAlbumCount <= 0) {
                    kg8.c("SidePaneSetViewModel", 3, a.INSTANCE);
                    Uri f = e01.l().f();
                    if (f != null) {
                        this.this$0.notifyUri(f);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.sidepane.viewmodel.SidePaneSetViewModel$onResume$2", f = "SidePaneSetViewModel.kt", i = {}, l = {347}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SidePaneSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SidePaneSetViewModel sidePaneSetViewModel, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = sidePaneSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.this$0.setDiffEnable(true);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class i extends Lambda implements Function0<Drawable> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(C1084R$drawable.app_ic_screenshot, null);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.sidepane.viewmodel.SidePaneSetViewModel$setViewData$1$1$1", f = "SidePaneSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> $model;
        int label;
        final /* synthetic */ SidePaneSetViewModel this$0;

        /* compiled from: SidePaneSetViewModel.kt */
        /* loaded from: classes5.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> $model;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.oplus.gallery.framework.abilities.data.model.a<?> aVar) {
                super(0);
                this.$model = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onCreateDataModel mtp count=" + this.$model.getCount();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, SidePaneSetViewModel sidePaneSetViewModel, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$model = aVar;
            this.this$0 = sidePaneSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.$model, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$model.reload();
                this.this$0.getClass();
                kg8.c("SidePaneSetViewModel", 3, new a(this.$model));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class k extends Lambda implements Function0<Drawable> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(C1084R$drawable.app_ic_shared, null);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class l extends Lambda implements Function0<a> {
        final /* synthetic */ SidePaneSetViewModel this$0;

        /* compiled from: SidePaneSetViewModel.kt */
        /* loaded from: classes5.dex */
        public static final class a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ SidePaneSetViewModel f1296a;

            public a(SidePaneSetViewModel sidePaneSetViewModel) {
                this.f1296a = sidePaneSetViewModel;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final ld7 a() {
                return new ld7(true, null, 6);
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return this.f1296a.b;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(SidePaneSetViewModel sidePaneSetViewModel) {
            super(0);
            this.this$0 = sidePaneSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: SidePaneSetViewModel.kt */
    /* loaded from: classes5.dex */
    public static final class m extends Lambda implements Function0<Drawable> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getDrawable(C1084R$drawable.app_ic_vedio, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SidePaneSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Bundle a2 = uic.a("isSelected", -1);
        Unit unit = Unit.INSTANCE;
        this.f = new AlbumViewData("", 0, "", true, 0, 0, "", null, null, null, null, a2, 0, 6016, null);
        fue b2 = fue.b("/TAB/Picture");
        Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
        this.q = new jmk(b2);
    }

    public final Drawable C(wmc wmc) {
        String str;
        if (wmc instanceof g7c) {
            Object value = this.p.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Drawable) value;
        }
        if (wmc instanceof jlk) {
            str = ((jlk) wmc).q;
        } else {
            y45.f12397a.getClass();
            str = y45.e(wmc);
        }
        switch (str.hashCode()) {
            case -1984624772:
                if (str.equals("/Local/CardCaseAlbum")) {
                    Object value2 = this.h.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    return (Drawable) value2;
                }
                break;
            case -1320802384:
                if (str.equals("/Local/AllPicture")) {
                    Object value3 = this.i.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    return (Drawable) value3;
                }
                break;
            case -891513581:
                if (str.equals("/Shared/SharedAlbumSet")) {
                    Object value4 = this.m.getValue();
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    return (Drawable) value4;
                }
                break;
            case 228103275:
                if (str.equals("/Local/FavoritesAlbum")) {
                    Object value5 = this.j.getValue();
                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                    return (Drawable) value5;
                }
                break;
            case 297326871:
                if (str.equals("/Local/CameraAlbum")) {
                    Object value6 = this.l.getValue();
                    Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                    return (Drawable) value6;
                }
                break;
            case 515023431:
                if (str.equals("/Local/VideoAlbum")) {
                    Object value7 = this.k.getValue();
                    Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                    return (Drawable) value7;
                }
                break;
            case 1637857903:
                if (str.equals("/Local/RecycleAlbum")) {
                    Object value8 = this.n.getValue();
                    Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                    return (Drawable) value8;
                }
                break;
        }
        if (!MediaSetUtils.e(wmc)) {
            return null;
        }
        Object value9 = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
        return (Drawable) value9;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object[], java.lang.Object, TViewData[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D(com.oplus.aiunit.vision.ju5 r11, com.oplus.aiunit.vision.ju5 r12) {
        /*
            r10 = this;
            java.lang.String r0 = "fromViewData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "toViewData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            int r0 = r11.f6050a
            int r1 = r12.f6050a
            r2 = 3
            java.lang.String r3 = "SidePaneSetViewModel"
            if (r0 < 0) goto L_0x00c4
            if (r1 < 0) goto L_0x00c4
            if (r0 != r1) goto L_0x001a
            goto L_0x00c4
        L_0x001a:
            com.oplus.aiunit.vision.mmk r4 = new com.oplus.aiunit.vision.mmk
            r4.<init>(r0, r1)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r4)
            com.oplus.aiunit.vision.fu1<com.oplus.aiunit.vision.wmc, com.oplus.gallery.basebiz.uikit.AlbumViewData> r2 = r10.g
            ViewData[] r2 = r2.b
            boolean r3 = r2 instanceof java.lang.Object[]
            r4 = 0
            if (r3 == 0) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r2 = r4
        L_0x002d:
            r3 = 0
            if (r2 == 0) goto L_0x007e
            r5 = 1
            if (r0 >= r1) goto L_0x0035
            r6 = r5
            goto L_0x0036
        L_0x0035:
            r6 = r3
        L_0x0036:
            int r7 = r2.length
            int r8 = r0 % r7
            r8 = r2[r8]
            if (r6 == 0) goto L_0x005b
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x0045:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x007b
            r6 = r0
            kotlin.collections.IntIterator r6 = (kotlin.collections.IntIterator) r6
            int r6 = r6.nextInt()
            int r9 = r6 % r7
            int r6 = r6 + r5
            int r6 = r6 % r7
            r6 = r2[r6]
            r2[r9] = r6
            goto L_0x0045
        L_0x005b:
            int r6 = r1 + 1
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.downTo(r0, r6)
            java.util.Iterator r0 = r0.iterator()
        L_0x0065:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x007b
            r6 = r0
            kotlin.collections.IntIterator r6 = (kotlin.collections.IntIterator) r6
            int r6 = r6.nextInt()
            int r9 = r6 % r7
            int r6 = r6 - r5
            int r6 = r6 % r7
            r6 = r2[r6]
            r2[r9] = r6
            goto L_0x0065
        L_0x007b:
            int r1 = r1 % r7
            r2[r1] = r8
        L_0x007e:
            androidx.lifecycle.MutableLiveData r0 = r10.getInternalActiveInfoLiveData()
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$a r0 = (com.oplus.gallery.business_lib.viewmodel.base.ListViewModel.a) r0
            if (r0 != 0) goto L_0x008b
            goto L_0x009c
        L_0x008b:
            com.oplus.aiunit.vision.fu1<com.oplus.aiunit.vision.wmc, com.oplus.gallery.basebiz.uikit.AlbumViewData> r1 = r10.g
            ViewData[] r1 = r1.b
            java.lang.Object r1 = r1.clone()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.String r2 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            r0.f13734a = r1
        L_0x009c:
            com.oplus.gallery.framework.abilities.data.sortablemodel.SidePaneSetModel r0 = r10.d
            if (r0 != 0) goto L_0x00a6
            java.lang.String r0 = "albumSetModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L_0x00a7
        L_0x00a6:
            r4 = r0
        L_0x00a7:
            r4.notifyUserOrderUpdated(r11, r12)
            com.oplus.aiunit.vision.fu1<com.oplus.aiunit.vision.wmc, com.oplus.gallery.basebiz.uikit.AlbumViewData> r11 = r10.g
            com.oplus.aiunit.vision.obb<Data>[] r11 = r11.c
            int r12 = r11.length
            r0 = r3
        L_0x00b0:
            if (r0 >= r12) goto L_0x00be
            r1 = r11[r0]
            if (r1 != 0) goto L_0x00b7
            goto L_0x00bb
        L_0x00b7:
            r4 = -1
            r1.d = r4
        L_0x00bb:
            int r0 = r0 + 1
            goto L_0x00b0
        L_0x00be:
            java.lang.String r11 = "notifySidePaneOrderUpdated"
            r10.refresh(r3, r11)
            return
        L_0x00c4:
            com.oplus.aiunit.vision.lmk r10 = new com.oplus.aiunit.vision.lmk
            r10.<init>(r0, r1)
            com.oplus.aiunit.vision.kg8.H(r3, r2, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.sidepane.viewmodel.SidePaneSetViewModel.D(com.oplus.aiunit.vision.ju5, com.oplus.aiunit.vision.ju5):void");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final String getAlbumsetTaskName() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.f1295a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final fu1<wmc, AlbumViewData> getReloadInfo() {
        return this.g;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.q;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "SidePaneSetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.c.getValue();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final AlbumViewData onCreateViewData(wmc wmc, int i2) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        AlbumViewData onCreateViewData = super.onCreateViewData(wmc, i2);
        if (wmc instanceof jlk) {
            onCreateViewData.setModelType(((jlk) wmc).q);
        } else if (wmc instanceof g7c) {
            onCreateViewData.setAlbumId(pr4.n());
        }
        Bundle supportedAbilities = onCreateViewData.getSupportedAbilities();
        if (supportedAbilities != null) {
            supportedAbilities.putBoolean("isSupportDelete", true);
        }
        return new SidePaneViewData(onCreateViewData);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final void onPrepareMediaSet(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        wmc.q();
        if (C(wmc) == null) {
            wmc.s();
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    @SuppressLint({"WrongConstant"})
    public final void onResume() {
        super.onResume();
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new g(this, null), 2, null);
        if (!getDiffEnable()) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, null, null, new h(this, null), 3, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i2, boolean z) {
        int i3;
        boolean z2;
        boolean c2 = this.g.j.c();
        AlbumViewData albumViewData = this.f;
        if (!c2) {
            Bundle supportedAbilities = albumViewData.getSupportedAbilities();
            if (supportedAbilities != null) {
                i3 = supportedAbilities.getInt("isSelected");
            } else {
                i3 = 0;
            }
            Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
            if (supportedAbilities2 != null) {
                supportedAbilities2.putInt("isSelected", i2);
            }
            vei vei = this.g.j;
            int i4 = vei.f11210a;
            int i5 = vei.b;
            if (i4 <= i5) {
                while (true) {
                    AlbumViewData albumViewData2 = this.g.b[i4 % 48];
                    if (albumViewData2 != null) {
                        Bundle supportedAbilities3 = albumViewData2.getSupportedAbilities();
                        if (supportedAbilities3 == null || !supportedAbilities3.getBoolean("isSelected", false)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            i3 = albumViewData2.getPosition();
                        }
                        Bundle supportedAbilities4 = albumViewData2.getSupportedAbilities();
                        if (supportedAbilities4 != null) {
                            fue b2 = fue.b(albumViewData2.getId());
                            Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
                            supportedAbilities4.putBoolean("isSelected", this.q.i(b2));
                        }
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4++;
                }
            }
            hbe<fue> onSelectionListener = getOnSelectionListener();
            if (onSelectionListener != null) {
                onSelectionListener.onSelectItemChange(i3, false);
            }
            hbe<fue> onSelectionListener2 = getOnSelectionListener();
            if (onSelectionListener2 != null) {
                onSelectionListener2.onSelectItemChange(i2, true);
            }
        } else if (i2 < 0) {
            Bundle supportedAbilities5 = albumViewData.getSupportedAbilities();
            if (supportedAbilities5 != null) {
                supportedAbilities5.putInt("isSelected", i2);
            }
            hbe<fue> onSelectionListener3 = getOnSelectionListener();
            if (onSelectionListener3 != null) {
                onSelectionListener3.onSelectItemChange(i2, true);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        super.onStart();
        y45.f12397a.getClass();
        if (!y45.c) {
            j45.n();
            y45.c = true;
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStop() {
        super.onStop();
        y45.f12397a.getClass();
        if (y45.c) {
            j45.k();
            y45.c = false;
        }
        this.isActive = true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItem(int i2, boolean z) {
        fue fue;
        if (i2 == -2) {
            fue = fue.b("/TAB/Album");
        } else if (i2 != -1) {
            wmc cacheData = getCacheData(i2);
            if (cacheData != null) {
                fue = cacheData.b;
            } else {
                fue = null;
            }
            if (fue == null) {
                return false;
            }
        } else {
            fue = fue.b("/TAB/Picture");
        }
        Intrinsics.checkNotNull(fue);
        this.q.n(i2, fue, z);
        return true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0038, code lost:
        if (r0.equals("/Local/VideoAlbum") == false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0041, code lost:
        if (r0.equals("/Local/CameraAlbum") == false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004a, code lost:
        if (r0.equals("/Local/FavoritesAlbum") == false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0066, code lost:
        if (r0.equals("/Local/AllPicture") == false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0069, code lost:
        r0 = r5.getSupportedAbilities();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006d, code lost:
        if (r0 == null) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006f, code lost:
        r0.putBoolean("isSupportDelete", false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002f, code lost:
        if (r0.equals("/Local/RecycleAlbum") == false) goto L_0x0073;
     */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setMoreSupportedAbilities(com.oplus.gallery.basebiz.uikit.AlbumViewData r5, com.oplus.aiunit.vision.wmc r6) {
        /*
            r4 = this;
            java.lang.String r0 = "viewData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "mediaSet"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.jlk
            if (r0 == 0) goto L_0x0015
            r0 = r6
            com.oplus.aiunit.vision.jlk r0 = (com.oplus.aiunit.vision.jlk) r0
            java.lang.String r0 = r0.q
            goto L_0x001e
        L_0x0015:
            com.oplus.aiunit.vision.y45 r0 = com.oplus.aiunit.vision.y45.f12397a
            r0.getClass()
            java.lang.String r0 = com.oplus.aiunit.vision.y45.e(r6)
        L_0x001e:
            int r1 = r0.hashCode()
            r2 = 0
            java.lang.String r3 = "isSupportDelete"
            switch(r1) {
                case -1320802384: goto L_0x0060;
                case -891513581: goto L_0x004d;
                case 228103275: goto L_0x0044;
                case 297326871: goto L_0x003b;
                case 515023431: goto L_0x0032;
                case 1637857903: goto L_0x0029;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x0073
        L_0x0029:
            java.lang.String r1 = "/Local/RecycleAlbum"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0069
            goto L_0x0073
        L_0x0032:
            java.lang.String r1 = "/Local/VideoAlbum"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0069
            goto L_0x0073
        L_0x003b:
            java.lang.String r1 = "/Local/CameraAlbum"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0069
            goto L_0x0073
        L_0x0044:
            java.lang.String r1 = "/Local/FavoritesAlbum"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0069
            goto L_0x0073
        L_0x004d:
            java.lang.String r1 = "/Shared/SharedAlbumSet"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0056
            goto L_0x0073
        L_0x0056:
            android.os.Bundle r0 = r5.getSupportedAbilities()
            if (r0 == 0) goto L_0x0082
            r0.putBoolean(r3, r2)
            goto L_0x0082
        L_0x0060:
            java.lang.String r1 = "/Local/AllPicture"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0069
            goto L_0x0073
        L_0x0069:
            android.os.Bundle r0 = r5.getSupportedAbilities()
            if (r0 == 0) goto L_0x0082
            r0.putBoolean(r3, r2)
            goto L_0x0082
        L_0x0073:
            boolean r0 = com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils.e(r6)
            if (r0 == 0) goto L_0x0082
            android.os.Bundle r0 = r5.getSupportedAbilities()
            if (r0 == 0) goto L_0x0082
            r0.putBoolean(r3, r2)
        L_0x0082:
            android.graphics.drawable.Drawable r0 = r4.C(r6)
            if (r0 != 0) goto L_0x008b
            super.setMoreSupportedAbilities(r5, r6)
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.sidepane.viewmodel.SidePaneSetViewModel.setMoreSupportedAbilities(com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.wmc):void");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setReloadInfo(fu1<wmc, AlbumViewData> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "<set-?>");
        this.g = fu1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        boolean isPositiveOrderFromSetting = isPositiveOrderFromSetting();
        com.oplus.gallery.framework.abilities.data.model.a<?> d2 = y45.d(new Bundle(), "/Mtp/MtpAlbumSet");
        d2.registerContentChangedListener(new o9e() { // from class: com.oplus.aiunit.vision.kmk
            @Override // com.oplus.aiunit.vision.o9e
            public final void onContentChanged(a aVar, Uri uri) {
                int i2 = SidePaneSetViewModel.r;
                SidePaneSetViewModel sidePaneSetViewModel = SidePaneSetViewModel.this;
                Intrinsics.checkNotNullParameter(sidePaneSetViewModel, "this$0");
                Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
                Job unused = BuildersKt__Builders_commonKt.launch$default(sidePaneSetViewModel, sidePaneSetViewModel.getReloadTask(Dispatchers.INSTANCE), null, new SidePaneSetViewModel.j(aVar, sidePaneSetViewModel, null), 2, null);
            }
        });
        this.e = d2;
        Unit unit = Unit.INSTANCE;
        Bundle bundle2 = new Bundle(bundle);
        bundle2.putString("model_name", getContext().getString(2132020444));
        bundle2.putBoolean("is_positive_order", isPositiveOrderFromSetting());
        com.oplus.gallery.framework.abilities.data.model.a d3 = y45.d(bundle2, "/Local/SidePaneSet");
        Intrinsics.checkNotNull(d3, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.sortablemodel.SidePaneSetModel");
        this.d = (SidePaneSetModel) d3;
        setDataModel(new mn4("SidePaneSetViewModel", isPositiveOrderFromSetting, new com.oplus.gallery.framework.abilities.data.model.a[]{d2, d3}));
        setDiffEnable(false);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        if (wmc == null) {
            return null;
        }
        Drawable C = C(wmc);
        if (C != null) {
            return AlbumSetViewModel.createDrawableThumbnailTask$default(this, C, null, 2, null);
        }
        List<qlc> s = wmc.s();
        if (s == null || s.isEmpty()) {
            return null;
        }
        return super.createThumbnailTask(wmc, albumViewData, styleData);
    }
}
