package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.aim;
import com.oplus.aiunit.vision.ap0;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bp0;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cp0;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.efk;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gp0;
import com.oplus.aiunit.vision.hp0;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jp0;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ld7;
import com.oplus.aiunit.vision.mn4;
import com.oplus.aiunit.vision.ngb;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.t53;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.w63;
import com.oplus.aiunit.vision.wke;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.wo0;
import com.oplus.aiunit.vision.x8b;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.y53;
import com.oplus.aiunit.vision.ybf;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseBannerViewData;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.graphics.GridDrawableType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AllAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAllAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,812:1\n1#2:813\n1864#3,3:814\n1855#3,2:819\n1855#3,2:821\n1549#3:825\n1620#3,3:826\n13309#4,2:817\n3792#4:831\n4307#4,2:832\n29#5:823\n81#6:824\n215#7,2:829\n*S KotlinDebug\n*F\n+ 1 AllAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel\n*L\n281#1:814,3\n432#1:819,2\n436#1:821,2\n555#1:825\n555#1:826,3\n373#1:817,2\n606#1:831\n606#1:832,2\n501#1:823\n501#1:824\n572#1:829,2\n*E\n"})
/* loaded from: classes8.dex */
public class AllAlbumSetViewModel extends AlbumSetViewModel {
    public static final /* synthetic */ int S = 0;
    public t53 B;
    public final MutableLiveData<t53> C;
    public final MutableLiveData D;
    public int E;
    public int F;
    public boolean H;
    public Function1<? super Integer, Unit> g;
    public Function0<Unit> h;
    public final MutableLiveData<List<thc>> i;
    public final MutableLiveData<List<thc>> j;
    public thc k;
    public final MutableLiveData<Pair<thc, Boolean>> l;
    public final MutableLiveData m;
    public final MutableLiveData<Pair<thc, Boolean>> n;
    public final MutableLiveData o;
    public final MutableLiveData<Pair<thc, Boolean>> p;
    public final MutableLiveData q;
    public final MutableLiveData<Pair<Integer, Integer>> r;
    public final MutableLiveData<Pair<Integer, Integer>> s;
    public final MutableLiveData<Boolean> t;
    public final MutableLiveData u;
    public SortableAlbumSetModel v;
    public int w;
    public com.oplus.gallery.framework.abilities.data.model.a<?> x;
    public boolean y;
    public boolean z;

    /* renamed from: a  reason: collision with root package name */
    public final String f13337a = "AlbumSetTab";
    public final String b = "Tab";
    public final Lazy c = LazyKt.lazy(a.INSTANCE);
    public final Lazy d = LazyKt.lazy(d.INSTANCE);
    public final String e = "AlbumSetTabLoad";
    public final Lazy f = LazyKt.lazy(new n(this));
    public final ConcurrentHashMap<com.oplus.gallery.framework.abilities.data.model.a<?>, o9e> A = new ConcurrentHashMap<>();
    public int G = -1;
    public final m O = new m(this);
    public final Lazy P = LazyKt.lazy(b.INSTANCE);
    public List<thc> Q = CollectionsKt.emptyList();
    public final sue R = new sue();

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{"TimelineTab", "ExploreTab"});
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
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
            return context.getResources().getDrawable(R$drawable.common_ic_card_case, null);
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AlbumViewData albumViewData) {
            super(0);
            this.$viewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createThumbnailTask] " + this.$viewData.getId() + ", " + this.$viewData.getAlbumId() + ", " + this.$viewData.getPosition();
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Set<? extends String>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf("AlbumDetail");
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $toIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2) {
            super(0);
            this.$fromIndex = i;
            this.$toIndex = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyUserOrderUpdated. from=" + this.$fromIndex + " ==to=" + this.$toIndex;
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $toIndex;
        final /* synthetic */ AllAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2, AllAlbumSetViewModel allAlbumSetViewModel) {
            super(0);
            this.$fromIndex = i;
            this.$toIndex = i2;
            this.this$0 = allAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyUserOrderUpdated. from=" + this.$fromIndex + " to=" + this.$toIndex + " extraFixHeadListCount=" + this.this$0.w;
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$notifyUserOrderUpdated$4", f = "AllAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ju5 $from;
        final /* synthetic */ ju5 $to;
        int label;
        final /* synthetic */ AllAlbumSetViewModel this$0;

        /* compiled from: AllAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[notifyUserOrderUpdated] moveSet invalid!";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ju5 ju5, AllAlbumSetViewModel allAlbumSetViewModel, ju5 ju52, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$from = ju5;
            this.this$0 = allAlbumSetViewModel;
            this.$to = ju52;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.$from, this.this$0, this.$to, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$from.b;
                if (str == null || str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    fue b = fue.b(str);
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    if (j45.h(b) == null) {
                        kg8.c(this.this$0.getTag(), 3, a.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    ju5 ju5 = this.$from;
                    int i = ju5.f6050a;
                    AllAlbumSetViewModel allAlbumSetViewModel = this.this$0;
                    int i2 = allAlbumSetViewModel.w;
                    ju5.f6050a = i - i2;
                    this.$to.f6050a -= i2;
                    allAlbumSetViewModel.E().notifyUserOrderUpdated(this.$from, this.$to);
                    this.this$0.refresh(false, "notifyUserOrderUpdated");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$onResume$1", f = "AllAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAllAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel$onResume$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,812:1\n1#2:813\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AllAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AllAlbumSetViewModel allAlbumSetViewModel, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = allAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0049, code lost:
            if (r2 != false) goto L_0x004b;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                if (r0 != 0) goto L_0x009b
                kotlin.ResultKt.throwOnFailure(r6)
                boolean r6 = com.oplus.aiunit.vision.ps7.j()
                android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
                r1 = 0
                if (r0 == 0) goto L_0x0014
                goto L_0x001a
            L_0x0014:
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r0 = r1
            L_0x001a:
                java.lang.String r2 = "sp_name_card_case"
                java.lang.String r3 = "sp_key_card_case_banner_turn_off"
                r4 = 0
                boolean r0 = com.oplus.aiunit.vision.r8j.b(r0, r2, r3, r4)
                java.lang.String r2 = "isBannerTurnOff: isSupport = "
                java.lang.String r3 = " , isTurnOff = "
                java.lang.String r2 = com.oplus.aiunit.vision.x8b.a(r2, r6, r3, r0)
                java.lang.String r3 = "CardCaseBannerUtils"
                com.oplus.aiunit.vision.kg8.e(r3, r2, r1)
                r2 = 1
                if (r6 == 0) goto L_0x003a
                if (r0 == 0) goto L_0x0038
                goto L_0x003a
            L_0x0038:
                r6 = r4
                goto L_0x003b
            L_0x003a:
                r6 = r2
            L_0x003b:
                if (r6 == 0) goto L_0x004b
                com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel r6 = r5.this$0
                com.oplus.aiunit.vision.t53 r6 = r6.B
                if (r6 == 0) goto L_0x0048
                boolean r6 = r6.f4466a
                if (r6 != r2) goto L_0x0048
                goto L_0x0049
            L_0x0048:
                r2 = r4
            L_0x0049:
                if (r2 == 0) goto L_0x0050
            L_0x004b:
                com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel r6 = r5.this$0
                r6.H()
            L_0x0050:
                com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel r6 = r5.this$0
                int r0 = com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel.S
                r6.K(r1)
                com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel r6 = r5.this$0
                com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel r6 = r6.E()
                boolean r0 = r6 instanceof com.oplus.gallery.framework.abilities.data.sortablemodel.AllAlbumSetModel
                if (r0 == 0) goto L_0x0064
                r1 = r6
                com.oplus.gallery.framework.abilities.data.sortablemodel.AllAlbumSetModel r1 = (com.oplus.gallery.framework.abilities.data.sortablemodel.AllAlbumSetModel) r1
            L_0x0064:
                if (r1 == 0) goto L_0x006a
                int r4 = r1.getCloudShareAlbumCount()
            L_0x006a:
                com.oplus.gallery.business_lib.api.ICloudSyncProxyDM r6 = com.oplus.aiunit.vision.e01.c()
                boolean r6 = r6.k()
                if (r6 == 0) goto L_0x0098
                com.oplus.gallery.business_lib.api.ISharedSyncDM r6 = com.oplus.aiunit.vision.e01.l()
                boolean r6 = r6.b()
                if (r6 == 0) goto L_0x0098
                if (r4 > 0) goto L_0x0098
                java.lang.String r6 = "onResume notifyUri"
                java.lang.String r0 = "AllAlbumSetViewModel"
                r1 = 3
                com.oplus.aiunit.vision.kg8.b(r0, r1, r6)
                com.oplus.gallery.business_lib.api.ISharedSyncDM r6 = com.oplus.aiunit.vision.e01.l()
                android.net.Uri r6 = r6.f()
                if (r6 == 0) goto L_0x0098
                com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel r5 = r5.this$0
                r5.notifyUri(r6)
            L_0x0098:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L_0x009b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$onResume$2", f = "AllAlbumSetViewModel.kt", i = {}, l = {661}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AllAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(AllAlbumSetViewModel allAlbumSetViewModel, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = allAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000, this) == coroutine_suspended) {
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
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$onStart$1", f = "AllAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AllAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(AllAlbumSetViewModel allAlbumSetViewModel, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = allAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AllAlbumSetViewModel allAlbumSetViewModel = this.this$0;
                int i = AllAlbumSetViewModel.S;
                allAlbumSetViewModel.K(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $shouldShowGuide;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z) {
            super(0);
            this.$shouldShowGuide = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshCardCaseInfo: shouldShowGuide = " + this.$shouldShowGuide;
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "selectItem, item is disable to delete";
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends dn9 {
        public final /* synthetic */ AllAlbumSetViewModel b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(AllAlbumSetViewModel allAlbumSetViewModel) {
            super(null);
            this.b = allAlbumSetViewModel;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            Function0<Unit> function0 = this.b.h;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<a> {
        final /* synthetic */ AllAlbumSetViewModel this$0;

        /* compiled from: AllAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final boolean f13338a = true;
            public final /* synthetic */ AllAlbumSetViewModel b;

            public a(AllAlbumSetViewModel allAlbumSetViewModel) {
                this.b = allAlbumSetViewModel;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final ld7 a() {
                return new ld7(true, null, 6);
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return this.b.getAlbumsetTaskName();
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final boolean f() {
                return this.f13338a;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(AllAlbumSetViewModel allAlbumSetViewModel) {
            super(0);
            this.this$0 = allAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ t53 $info;
        final /* synthetic */ AllAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(t53 t53, AllAlbumSetViewModel allAlbumSetViewModel) {
            super(0);
            this.$info = t53;
            this.this$0 = allAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateMovableCardCaseInfo entry changed cur=" + this.$info + " before=" + this.this$0.B;
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ thc $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(thc thc) {
            super(0);
            this.$entry = thc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateSafeBoxEntryIfChanged postValue : " + this.$entry;
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $currentShowSafeBoxAlbum;
        final /* synthetic */ thc $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(thc thc, boolean z) {
            super(0);
            this.$entry = thc;
            this.$currentShowSafeBoxAlbum = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateSafeBoxEntryIfChanged postValue : " + this.$entry + ", currentShowSafeBoxAlbum : " + this.$currentShowSafeBoxAlbum;
        }
    }

    /* compiled from: AllAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends AbsLoadTask<Unit> {
        public final String j = "VirtualAlbumLoad";
        public final AllAlbumSetViewModel k;
        public final String l;
        public final String m;
        public final /* synthetic */ AllAlbumSetViewModel n;
        public final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> o;
        public final /* synthetic */ com.oplus.gallery.albumsetpage.allalbum.ui.g p;
        public final /* synthetic */ int q;

        public r(int i, com.oplus.gallery.albumsetpage.allalbum.ui.g gVar, AllAlbumSetViewModel allAlbumSetViewModel, com.oplus.gallery.framework.abilities.data.model.a aVar, String str) {
            this.n = allAlbumSetViewModel;
            this.o = aVar;
            this.p = gVar;
            this.q = i;
            this.k = allAlbumSetViewModel;
            this.l = str;
            this.m = "modelName:" + aVar.getName();
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.l;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String b() {
            return this.m;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.k;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final Unit h() {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            com.oplus.gallery.framework.abilities.data.model.a<?> aVar = this.o;
            aVar.reload();
            int count = aVar.getCount();
            AllAlbumSetViewModel allAlbumSetViewModel = this.n;
            kg8.c(allAlbumSetViewModel.getTag(), 3, new a(aVar, count));
            thc thc = com.oplus.gallery.albumsetpage.allalbum.ui.g.f;
            int i = this.q;
            boolean z5 = true;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                allAlbumSetViewModel.r.postValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(count)));
            } else {
                if (i == 10) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    allAlbumSetViewModel.K(Integer.valueOf(count));
                } else {
                    if (i == 11) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        allAlbumSetViewModel.J();
                    } else {
                        Pair pair = new Pair(Integer.valueOf(i), Integer.valueOf(count));
                        com.oplus.gallery.albumsetpage.allalbum.ui.g gVar = this.p;
                        gVar.getClass();
                        Intrinsics.checkNotNullParameter(pair, "typeIndexCount");
                        int intValue = ((Number) pair.getFirst()).intValue();
                        HashMap<Integer, thc> hashMap = gVar.e;
                        if (hashMap.containsKey(Integer.valueOf(intValue))) {
                            int intValue2 = ((Number) pair.getSecond()).intValue();
                            thc thc2 = hashMap.get(Integer.valueOf(intValue));
                            if (thc2 != null) {
                                thc2.f = intValue2;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Integer, thc> entry : hashMap.entrySet()) {
                                if (entry.getValue().f != 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            Collection values = MapsKt.b(linkedHashMap).values();
                            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                            List mutableList = CollectionsKt.toMutableList(values);
                            if (mutableList.size() == allAlbumSetViewModel.Q.size() && allAlbumSetViewModel.Q.containsAll(mutableList)) {
                                z5 = false;
                            }
                            if (z5) {
                                List<thc> list = mutableList;
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                for (thc thc3 : list) {
                                    arrayList.add(thc.a(thc3));
                                }
                                Job unused = BuildersKt__Builders_commonKt.launch$default(allAlbumSetViewModel, tfj.i(Dispatchers.INSTANCE), null, new jp0(allAlbumSetViewModel, arrayList, null), 2, null);
                                allAlbumSetViewModel.Q = arrayList;
                            }
                        } else {
                            throw new RuntimeException(bic.a("VirtualEntryBuilder updateAlbumSet key is not allowed: typeIndex=", intValue));
                        }
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AllAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<List<thc>> mutableLiveData = new MutableLiveData<>();
        this.i = mutableLiveData;
        this.j = mutableLiveData;
        MutableLiveData<Pair<thc, Boolean>> mutableLiveData2 = new MutableLiveData<>();
        this.l = mutableLiveData2;
        this.m = mutableLiveData2;
        MutableLiveData<Pair<thc, Boolean>> mutableLiveData3 = new MutableLiveData<>();
        this.n = mutableLiveData3;
        this.o = mutableLiveData3;
        MutableLiveData<Pair<thc, Boolean>> mutableLiveData4 = new MutableLiveData<>();
        this.p = mutableLiveData4;
        this.q = mutableLiveData4;
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData5 = new MutableLiveData<>();
        this.r = mutableLiveData5;
        this.s = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this.t = mutableLiveData6;
        this.u = mutableLiveData6;
        MutableLiveData<t53> mutableLiveData7 = new MutableLiveData<>();
        this.C = mutableLiveData7;
        this.D = mutableLiveData7;
    }

    public static final Unit C(AllAlbumSetViewModel allAlbumSetViewModel, com.oplus.gallery.albumsetpage.allalbum.ui.g gVar, int i2, com.oplus.gallery.framework.abilities.data.model.a aVar, String str) {
        aVar.setPositiveOrder(allAlbumSetViewModel.isPositiveOrderFromSetting());
        allAlbumSetViewModel.A.computeIfAbsent(aVar, new wo0(new gp0(aVar, allAlbumSetViewModel, gVar, i2), 0));
        allAlbumSetViewModel.L(aVar, gVar, i2, str);
        return Unit.INSTANCE;
    }

    public static String D(Context context, t53 t53) {
        int i2;
        int i3;
        int i4;
        String str;
        y53 y53;
        y53 y532;
        y53 y533;
        if (t53 == null || (y533 = t53.b) == null) {
            i2 = 0;
        } else {
            i2 = y533.f12409a;
        }
        if (t53 == null || (y532 = t53.b) == null) {
            i3 = 0;
        } else {
            i3 = y532.b;
        }
        if (t53 == null || (y53 = t53.b) == null) {
            i4 = 0;
        } else {
            i4 = y53.c;
        }
        int i5 = i2 + i3 + i4;
        if (i5 > 0) {
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayList<String> b2 = w63.b(context, i2, i3, i4, 0);
            int size = b2.size();
            if (size == 1) {
                String quantityString = context.getResources().getQuantityString(R$plurals.base_card_case_banner_one_type_tips, i5, b2.get(0));
                Intrinsics.checkNotNull(quantityString);
                return quantityString;
            } else if (size == 2) {
                String string = context.getResources().getString(R$string.base_card_case_banner_two_type_tips, b2.get(0), b2.get(1));
                Intrinsics.checkNotNull(string);
                return string;
            } else if (size != 3) {
                kg8.e("CardCaseUtils", "generateBannerGuideText, no movable card, return empty string here!", null);
                return "";
            } else {
                String string2 = context.getResources().getString(R$string.base_card_case_banner_three_type_tips, b2.get(0), b2.get(1), b2.get(2));
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        } else {
            if (ps7.h()) {
                str = context.getResources().getString(R$string.main_card_case_guide_default);
            } else {
                str = context.getResources().getString(R$string.main_card_case_guide_export);
            }
            Intrinsics.checkNotNull(str);
            return str;
        }
    }

    public final SortableAlbumSetModel E() {
        SortableAlbumSetModel sortableAlbumSetModel = this.v;
        if (sortableAlbumSetModel != null) {
            return sortableAlbumSetModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("albumSetModel");
        return null;
    }

    public com.oplus.gallery.albumsetpage.allalbum.ui.g F() {
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void H() {
        /*
            r10 = this;
            boolean r0 = com.oplus.aiunit.vision.ps7.j()
            r1 = 3
            r2 = 1
            r3 = 0
            java.lang.String r4 = "CardCaseBannerUtils"
            r5 = 0
            if (r0 != 0) goto L_0x0014
            java.lang.String r0 = "shouldShowBanner: Not supported."
            com.oplus.aiunit.vision.kg8.e(r4, r0, r5)
            goto L_0x0082
        L_0x0014:
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x0019
            goto L_0x001f
        L_0x0019:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r5
        L_0x001f:
            java.lang.String r6 = "sp_name_card_case"
            android.content.SharedPreferences r0 = com.oplus.aiunit.vision.r8j.f(r0, r6)
            java.lang.String r6 = "sp_key_card_case_banner_turn_off"
            boolean r6 = r0.getBoolean(r6, r3)
            if (r6 == 0) goto L_0x0036
            java.lang.String r0 = "shouldShowBanner: Turn off."
            com.oplus.aiunit.vision.kg8.e(r4, r0, r5)
            goto L_0x0082
        L_0x0036:
            java.lang.String r6 = "sp_key_card_case_banner_first_show"
            boolean r6 = r0.getBoolean(r6, r2)
            if (r6 == 0) goto L_0x0040
            goto L_0x0084
        L_0x0040:
            com.oplus.aiunit.vision.b63 r6 = com.oplus.aiunit.vision.b63.f2224a
            r6.getClass()
            boolean r6 = com.oplus.aiunit.vision.b63.h()
            if (r6 != 0) goto L_0x0052
            java.lang.String r0 = "shouldShowBanner: No new data scanned."
            com.oplus.aiunit.vision.kg8.e(r4, r0, r5)
            goto L_0x0082
        L_0x0052:
            java.lang.String r6 = "sp_key_card_case_banner_ignore_count"
            int r6 = r0.getInt(r6, r3)
            if (r6 < r1) goto L_0x0062
            java.lang.String r0 = "shouldShowBanner: Ignore over 3 times."
            com.oplus.aiunit.vision.kg8.e(r4, r0, r5)
            goto L_0x0082
        L_0x0062:
            java.lang.String r6 = "sp_key_card_case_banner_last_ignore_time"
            r7 = 0
            long r6 = r0.getLong(r6, r7)
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r6
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x0079
            r0 = r2
            goto L_0x007a
        L_0x0079:
            r0 = r3
        L_0x007a:
            if (r0 != 0) goto L_0x0084
            java.lang.String r0 = "shouldShowBanner: Ignore in last day."
            com.oplus.aiunit.vision.kg8.e(r4, r0, r5)
        L_0x0082:
            r0 = r3
            goto L_0x0085
        L_0x0084:
            r0 = r2
        L_0x0085:
            com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$k r4 = new com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$k
            r4.<init>(r0)
            java.lang.String r5 = "AllAlbumSetViewModel"
            com.oplus.aiunit.vision.kg8.c(r5, r1, r4)
            if (r0 == 0) goto L_0x00a9
            com.oplus.aiunit.vision.t53 r0 = new com.oplus.aiunit.vision.t53
            int r1 = r10.G
            com.oplus.aiunit.vision.b63 r3 = com.oplus.aiunit.vision.b63.f2224a
            r3.getClass()
            com.oplus.aiunit.vision.y53 r3 = com.oplus.aiunit.vision.b63.f()
            boolean r4 = r10.getDiffEnable()
            r0.<init>(r1, r2, r3, r4)
            r10.I(r0)
            goto L_0x00be
        L_0x00a9:
            com.oplus.aiunit.vision.t53 r0 = new com.oplus.aiunit.vision.t53
            int r1 = r10.G
            com.oplus.aiunit.vision.b63 r2 = com.oplus.aiunit.vision.b63.f2224a
            r2.getClass()
            com.oplus.aiunit.vision.y53 r2 = com.oplus.aiunit.vision.b63.b
            boolean r4 = r10.getDiffEnable()
            r0.<init>(r1, r3, r2, r4)
            r10.I(r0)
        L_0x00be:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel.H():void");
    }

    public final void I(t53 t53) {
        if (!Intrinsics.areEqual(t53, this.B)) {
            int i2 = t53.g;
            if (i2 >= 0) {
                AlbumViewData albumViewData = getReloadInfo().b[i2 % getReloadInfo().n];
                if (albumViewData instanceof CardCaseBannerViewData) {
                    CardCaseBannerViewData cardCaseBannerViewData = (CardCaseBannerViewData) albumViewData;
                    cardCaseBannerViewData.setBannerVisible(t53.f4466a);
                    cardCaseBannerViewData.setBannerDesc(D(getContext(), t53));
                }
            }
            kg8.c("AllAlbumSetViewModel", 3, new o(t53, this));
            this.B = t53;
            this.C.postValue(t53);
        }
    }

    public final void J() {
        if (F() != null) {
            ybf.f12484a.getClass();
            boolean b2 = ybf.b();
            thc thc = com.oplus.gallery.albumsetpage.allalbum.ui.g.f;
            this.p.postValue(new Pair<>(g.a.a(b2), Boolean.valueOf(ybf.c(getContext()))));
        }
    }

    public final void K(Integer num) {
        int i2;
        int i3;
        boolean z;
        com.oplus.gallery.albumsetpage.allalbum.ui.g F = F();
        if (F != null) {
            boolean z2 = false;
            if (num != null) {
                i2 = num.intValue();
            } else {
                com.oplus.gallery.framework.abilities.data.model.a aVar = (com.oplus.gallery.framework.abilities.data.model.a) ((Map) F.c.getValue()).get(10);
                if (aVar != null) {
                    aVar.reload();
                    i2 = aVar.getCount();
                } else {
                    i2 = 0;
                }
            }
            thc thc = com.oplus.gallery.albumsetpage.allalbum.ui.g.f;
            if (i2 > 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            thc e2 = g.a.e(i3);
            if (!Intrinsics.areEqual(this.k, e2)) {
                this.k = e2;
                kg8.c("AllAlbumSetViewModel", 3, new p(e2));
                this.l.postValue(new Pair<>(e2, Boolean.FALSE));
            }
            boolean d2 = bq4.d("show_safe_box_album", true, true);
            MutableLiveData<Pair<thc, Boolean>> mutableLiveData = this.n;
            Pair<thc, Boolean> value = mutableLiveData.getValue();
            if (value != null) {
                z = value.getSecond().booleanValue();
            } else {
                z = false;
            }
            if (d2 != z) {
                z2 = true;
            }
            if (z2) {
                kg8.c("AllAlbumSetViewModel", 3, new q(e2, d2));
                mutableLiveData.postValue(new Pair<>(e2, Boolean.valueOf(d2)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r8v11 */
    public final void L(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, com.oplus.gallery.albumsetpage.allalbum.ui.g gVar, int i2, String str) {
        GalleryApplication galleryApplication;
        Object obj;
        r rVar = new r(i2, gVar, this, aVar, str);
        Throwable th = null;
        rVar.b = getTaskConfigStrategy().d(this, th) + 1;
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(eoa.class);
        } else {
            obj = th;
        }
        eoa eoa = (eoa) obj;
        if (eoa != null) {
            try {
                submitTask(rVar);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th2);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        return (Set) this.c.getValue();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public String getAlbumsetTaskName() {
        return this.e;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public String getId() {
        return this.f13337a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return (Set) this.d.getValue();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public sla<fue> getSelectionModel() {
        return this.R;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return "AllAlbumSetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.f.getValue();
    }

    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object[], java.lang.Object, TViewData[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean notifyUserOrderUpdated(com.oplus.aiunit.vision.ju5 r13, com.oplus.aiunit.vision.ju5 r14) {
        /*
        // Method dump skipped, instructions count: 266
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel.notifyUserOrderUpdated(com.oplus.aiunit.vision.ju5, com.oplus.aiunit.vision.ju5):boolean");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        kg8.b(getTag(), 3, "onCleared");
        for (Map.Entry<com.oplus.gallery.framework.abilities.data.model.a<?>, o9e> entry : this.A.entrySet()) {
            entry.getKey().unregisterContentChangedListener(entry.getValue());
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public AlbumViewData onCreateViewData(wmc wmc, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        if (!(wmc instanceof aim)) {
            return super.onCreateViewData(wmc, i2);
        }
        this.G = i2;
        aim aim = (aim) wmc;
        String fue = aim.b.toString();
        long j2 = aim.f13572a;
        String string = getContext().getResources().getString(com.oplus.gallery.framework.datatmp.R$string.model_title_more_album);
        String str = aim.j;
        y45.f12397a.getClass();
        String e2 = y45.e(wmc);
        aim aim2 = (aim) wmc;
        Bundle bundle = new Bundle();
        sla<fue> selectionModel = getSelectionModel();
        fue fue2 = aim2.b;
        Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
        bundle.putBoolean("isSelected", selectionModel.i(fue2));
        bundle.putBoolean("isSupportDelete", MediaSetUtils.f(wmc));
        bundle.putBoolean("isSupportCreateMemory", false);
        bundle.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, false);
        bundle.putBoolean(AlbumViewData.SUPPORT_IS_VIRTUAL_ALBUM, aim2 instanceof ngb);
        bundle.putString("bucketPath", ((shc) wmc).k0());
        MutableLiveData<t53> mutableLiveData = this.C;
        t53 value = mutableLiveData.getValue();
        if (value == null || !value.f4466a) {
            z = false;
        } else {
            z = true;
        }
        String D = D(getContext(), mutableLiveData.getValue());
        int y = pr4.y();
        Intrinsics.checkNotNull(fue);
        return new CardCaseBannerViewData(fue, i2, e2, true, j2, 0, string, str, null, null, null, bundle, z, D, y, 1824, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        super.onDestroy();
        this.h = null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[], java.lang.Integer] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void onLoadingFinished(AlbumViewData[] albumViewDataArr, Integer num) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        String str;
        AlbumViewData[] albumViewDataArr2 = albumViewDataArr;
        super.onLoadingFinished(albumViewDataArr2, num);
        kg8.c(getTag(), 3, new hp0(num));
        if (num != null) {
            num.intValue();
            boolean z4 = true;
            if (!this.y && num.intValue() >= 0) {
                com.oplus.gallery.albumsetpage.allalbum.ui.g F = F();
                if (F != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new bp0(F, this, null), 2, null);
                }
                this.y = true;
            }
            if (!this.z && num.intValue() >= 0) {
                com.oplus.gallery.albumsetpage.allalbum.ui.g F2 = F();
                if (F2 != null) {
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new cp0(F2, this, null), 2, null);
                }
                this.z = true;
            }
            getSelectionModel().f();
            boolean j2 = ps7.j();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            int i2 = 0;
            boolean b2 = r8j.b(context, "sp_name_card_case", "sp_key_card_case_banner_turn_off", false);
            kg8.e("CardCaseBannerUtils", x8b.a("isBannerTurnOff: isSupport = ", j2, " , isTurnOff = ", b2), null);
            if (!j2 || b2) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int intValue = num.intValue();
                int i3 = this.E;
                if (albumViewDataArr2 != null) {
                    arrayList = new ArrayList();
                    for (AlbumViewData albumViewData : albumViewDataArr2) {
                        if (albumViewData != null) {
                            str = albumViewData.getId();
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str, t1l.i0.toString())) {
                            arrayList.add(albumViewData);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 || intValue <= 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    z4 = false;
                }
                if (!z4) {
                    AlbumViewData albumViewData2 = (AlbumViewData) arrayList.get(0);
                    if (albumViewData2 != null) {
                        i2 = albumViewData2.getTotalCount();
                    }
                } else {
                    i2 = i3;
                }
                int i4 = this.F;
                if ((intValue != i4 && (intValue == 0 || i4 == 0)) || i2 != this.E || z3) {
                    Job unused3 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new ap0(this, null), 2, null);
                    this.F = intValue;
                    this.E = i2;
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onPause() {
        super.onPause();
        this.H = true;
        try {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            et4.b(context, this.O);
        } catch (Exception e2) {
            kg8.l("AllAlbumSetViewModel", 3, "onPause unregisterContentObserver error", e2);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    @SuppressLint({"WrongConstant"})
    public final void onResume() {
        super.onResume();
        refresh(this.H, "onResume");
        this.y = false;
        this.z = false;
        Context context = null;
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new h(this, null), 2, null);
        if (!getDiffEnable()) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, null, null, new i(this, null), 3, null);
        }
        Uri f2 = e01.l().f();
        if (f2 != null) {
            try {
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                et4.a(context, f2, false, this.O);
            } catch (Exception e2) {
                kg8.l("AllAlbumSetViewModel", 3, "onResume registerContentObserver error", e2);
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
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new j(this, null), 2, null);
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
        this.H = false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItem(int i2, boolean z) {
        wmc cacheData = getCacheData(i2);
        if (cacheData == null || MediaSetUtils.f(cacheData)) {
            return super.selectItem(i2, z);
        }
        kg8.c(getTag(), 3, l.INSTANCE);
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x017f  */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setMoreSupportedAbilities(com.oplus.gallery.basebiz.uikit.AlbumViewData r17, com.oplus.aiunit.vision.wmc r18) {
        /*
        // Method dump skipped, instructions count: 465
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel.setMoreSupportedAbilities(com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.wmc):void");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        String tag = getTag();
        boolean isPositiveOrderFromSetting = isPositiveOrderFromSetting();
        com.oplus.gallery.framework.abilities.data.model.a<?> d2 = y45.d(new Bundle(), "/Mtp/MtpAlbumSet");
        d2.registerContentChangedListener(new o9e() { // from class: com.oplus.aiunit.vision.xo0
            @Override // com.oplus.aiunit.vision.o9e
            public final void onContentChanged(a aVar, Uri uri) {
                int i2 = AllAlbumSetViewModel.S;
                AllAlbumSetViewModel allAlbumSetViewModel = AllAlbumSetViewModel.this;
                Intrinsics.checkNotNullParameter(allAlbumSetViewModel, "this$0");
                Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
                allAlbumSetViewModel.getClass();
                ep0 ep0 = new ep0(allAlbumSetViewModel, aVar);
                ep0.b = allAlbumSetViewModel.getTaskConfigStrategy().d(allAlbumSetViewModel, null);
                allAlbumSetViewModel.submitTask(ep0);
            }
        });
        this.x = d2;
        Unit unit = Unit.INSTANCE;
        Bundle bundle2 = new Bundle(bundle);
        bundle2.putString("model_name", getContext().getString(R$string.common_set_label_local_albums));
        bundle2.putBoolean("is_positive_order", isPositiveOrderFromSetting());
        com.oplus.gallery.framework.abilities.data.model.a d3 = y45.d(bundle2, "/Local/AllSet");
        Intrinsics.checkNotNull(d3, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel");
        SortableAlbumSetModel sortableAlbumSetModel = (SortableAlbumSetModel) d3;
        Intrinsics.checkNotNullParameter(sortableAlbumSetModel, "<set-?>");
        this.v = sortableAlbumSetModel;
        setDataModel(new mn4(tag, isPositiveOrderFromSetting, new com.oplus.gallery.framework.abilities.data.model.a[]{d2, d3}));
        com.oplus.gallery.framework.abilities.data.model.a<wmc> model = getModel();
        if (model != null) {
            getSelectionModel().m(model);
        }
        setDiffEnable(false);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        if (wmc instanceof efk) {
            return AlbumSetViewModel.createGridThumbnailTask$default(this, wmc, getStyle(StyleType.TYPE_SHARE_ALBUM_THUMB_STYLE), null, 4, null);
        }
        boolean areEqual = Intrinsics.areEqual(wmc != null ? wmc.g() : null, com.oplus.gallery.business_lib.model.data.local.set.c.class.getName());
        Lazy lazy = this.P;
        if (areEqual) {
            Object value = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return AlbumSetViewModel.createDrawableThumbnailTask$default(this, (Drawable) value, null, 2, null);
        }
        List<qlc> s = wmc != null ? wmc.s() : null;
        if (s == null || s.isEmpty()) {
            kg8.H("AllAlbumSetViewModel", 5, new c(albumViewData));
            return null;
        } else if (!(wmc instanceof wke)) {
            return super.createThumbnailTask(wmc, albumViewData, styleData);
        } else {
            if (albumViewData.getSupportedAbilities() == null) {
                albumViewData.setSupportedAbilities(new Bundle());
                Unit unit = Unit.INSTANCE;
            }
            Bundle supportedAbilities = albumViewData.getSupportedAbilities();
            if (supportedAbilities != null) {
                supportedAbilities.putBoolean("isOtherAlbumSet", true);
            }
            wke wke = (wke) wmc;
            int coerceAtMost = RangesKt.coerceAtMost(wke.P(), GridDrawableType.FOUR_GRID.getThumbnailNum());
            List<wmc> O = wke.O(0, coerceAtMost);
            for (int i2 = 0; i2 < coerceAtMost; i2++) {
                if (Intrinsics.areEqual(O.get(i2).g(), com.oplus.gallery.business_lib.model.data.local.set.c.class.getName())) {
                    Integer valueOf = Integer.valueOf(i2);
                    Object value2 = lazy.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    return AlbumSetViewModel.createGridThumbnailTask$default(this, wmc, null, MapsKt.mapOf(TuplesKt.to(valueOf, (Drawable) value2)), 2, null);
                }
            }
            return AlbumSetViewModel.createGridThumbnailTask$default(this, wmc, null, null, 6, null);
        }
    }
}
