package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.sticker.StickerSelectionBeanId;
import com.oplus.gallery.photoeditor.editingvvm.sticker.StickerUiEventId;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: StickerVM.kt */
@SourceDebugExtension({"SMAP\nStickerVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1076:1\n766#2:1077\n857#2,2:1078\n1549#2:1080\n1620#2,3:1081\n766#2:1084\n857#2,2:1085\n766#2:1087\n857#2,2:1088\n1549#2:1090\n1620#2,3:1091\n766#2:1094\n857#2,2:1095\n1549#2:1097\n1620#2,3:1098\n766#2:1101\n857#2,2:1102\n819#2:1104\n847#2,2:1105\n2634#2:1107\n2634#2:1110\n2634#2:1113\n2634#2:1115\n2634#2:1118\n2634#2:1120\n2634#2:1122\n1#3:1108\n1#3:1109\n1#3:1111\n1#3:1112\n1#3:1114\n1#3:1116\n1#3:1117\n1#3:1119\n1#3:1121\n1#3:1123\n1#3:1124\n*S KotlinDebug\n*F\n+ 1 StickerVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerVM\n*L\n419#1:1077\n419#1:1078,2\n419#1:1080\n419#1:1081,3\n423#1:1084\n423#1:1085,2\n448#1:1087\n448#1:1088,2\n448#1:1090\n448#1:1091,3\n449#1:1094\n449#1:1095,2\n449#1:1097\n449#1:1098,3\n456#1:1101\n456#1:1102,2\n457#1:1104\n457#1:1105,2\n498#1:1107\n509#1:1110\n520#1:1113\n537#1:1115\n547#1:1118\n560#1:1120\n576#1:1122\n498#1:1108\n509#1:1111\n520#1:1114\n537#1:1116\n547#1:1119\n560#1:1121\n576#1:1123\n*E\n"})
/* loaded from: classes10.dex */
public final class ibl extends s96 {
    public final ual f;
    public boolean g;
    public j42 i;
    public List<StickerItem> k;
    public List<StickerItem> l;
    public StickerItem m;
    public k8i<hbl> o;
    public k8i<tal> p;
    public k8i<Boolean> q;
    public k8i<zal> r;
    public boolean s;
    public boolean t;
    public mbe u;
    public Job v;
    public Job w;
    public final sal h = new sal(0);
    public final int j = 1;
    public int n = 0;
    public final o x = new o(this);
    public final q y = new q(this);
    public final j z = new j(this);
    public final e A = new e(this);
    public final d B = new d(this);
    public final b C = new b(this);
    public final p D = new p(this);
    public final f E = new f(this);
    public final c F = new c(this);
    public final r G = new r(this);
    public final l H = new l(this);
    public final n O = new n(this);
    public final h P = new h();
    public final m Q = new m(this);
    public final k R = new k(this);

    /* compiled from: StickerVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$1", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ibl this$0;

        /* compiled from: StickerVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$1$2", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nStickerVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerVM$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1076:1\n1549#2:1077\n1620#2,3:1078\n*S KotlinDebug\n*F\n+ 1 StickerVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerVM$1$2\n*L\n737#1:1077\n737#1:1078,3\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.ibl$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0248a extends SuspendLambda implements Function2<List<? extends StickerItem>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ibl this$0;

            /* compiled from: StickerVM.kt */
            /* renamed from: com.oplus.aiunit.vision.ibl$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0249a extends Lambda implements Function0<String> {
                public static final C0249a INSTANCE = new C0249a();

                public C0249a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[init] recent sticker list no change.";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0248a(ibl ibl, Continuation<? super C0248a> continuation) {
                super(2, continuation);
                this.this$0 = ibl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0248a aVar = new C0248a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(List<? extends StickerItem> list, Continuation<? super Unit> continuation) {
                return invoke((List<StickerItem>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    if (list.size() > 15) {
                        List<StickerItem> takeLast = CollectionsKt.takeLast(list, list.size() - 15);
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(takeLast, 10));
                        for (StickerItem stickerItem : takeLast) {
                            arrayList.add(Boxing.boxInt(stickerItem.getId()));
                        }
                        ual ual = this.this$0.f;
                        ual.getClass();
                        Intrinsics.checkNotNullParameter(arrayList, "idList");
                        ual.f10725a.j(arrayList);
                    } else {
                        List<StickerItem> take = CollectionsKt.take(list, 15);
                        if (Intrinsics.areEqual(take, this.this$0.l)) {
                            kg8.c("StickerVM", 3, C0249a.INSTANCE);
                            return Unit.INSTANCE;
                        }
                        ibl ibl = this.this$0;
                        ibl.l = take;
                        ibl.p(ibl, 0);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(List<StickerItem> list, Continuation<? super Unit> continuation) {
                return ((C0248a) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: StickerVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$1$3", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<v9l, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ibl this$0;

            /* compiled from: StickerVM.kt */
            /* renamed from: com.oplus.aiunit.vision.ibl$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0250a extends Lambda implements Function0<String> {
                public static final C0250a INSTANCE = new C0250a();

                public C0250a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[init] custom sticker list no change.";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ibl ibl, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = ibl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.this$0, continuation);
                bVar.L$0 = obj;
                return bVar;
            }

            public final Object invoke(v9l v9l, Continuation<? super Unit> continuation) {
                return ((b) create(v9l, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<StickerItem> asReversedMutable = CollectionsKt.asReversedMutable(((v9l) this.L$0).b);
                    if (Intrinsics.areEqual(asReversedMutable, this.this$0.k)) {
                        kg8.c("StickerVM", 3, C0250a.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    ibl ibl = this.this$0;
                    ibl.k = asReversedMutable;
                    ibl.p(ibl, ibl.j);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ibl ibl, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = ibl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ibl ibl = this.this$0;
                StickerItem stickerItem = new StickerItem();
                stickerItem.setName("sticker-enter-custom");
                stickerItem.setPosition(0);
                stickerItem.setStickerCategoryId("custom");
                stickerItem.setThumbnailPath("ic_sticker_enter_custom");
                stickerItem.setBuildIn(2);
                ibl.m = stickerItem;
                ibl ibl2 = this.this$0;
                ibl2.v = FlowKt.launchIn(FlowKt.onEach(ibl2.f.f10725a.o(), new C0248a(this.this$0, null)), coroutineScope);
                ibl ibl3 = this.this$0;
                ibl3.w = FlowKt.launchIn(FlowKt.onEach(ibl3.f.b.n(ibl3.j), new b(this.this$0, null)), coroutineScope);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<lj1, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5422a;

        public b(ibl ibl) {
            this.f5422a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(lj1 lj1) {
            lj1 lj12 = lj1;
            Intrinsics.checkNotNullParameter(lj12, BusinessConstants.PARAM_ARG);
            if (!this.f5422a.q()) {
                lj12.a();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<Float, Float> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5423a;

        public c(ibl ibl) {
            this.f5423a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Float b(Float f) {
            mth mth;
            Pair pair;
            j42 j42;
            Drawable a2;
            j3a<RectF> j3a;
            RectF a3;
            float floatValue = f.floatValue();
            ibl ibl = this.f5423a;
            xpa xpa = ibl.c;
            if (xpa != null) {
                mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties");
            } else {
                mth = null;
            }
            if (mth == null || (j3a = mth.e) == null || (a3 = j3a.a()) == null) {
                pair = new Pair(0, 0);
            } else {
                pair = new Pair(Float.valueOf(a3.width()), Float.valueOf(a3.height()));
            }
            if (Intrinsics.areEqual(pair.getFirst(), (Object) 0) || Intrinsics.areEqual(pair.getSecond(), (Object) 0)) {
                kg8.o("StickerSection", "[calculateRealSize] bitmapWidthHeightPair size is wrong.", null);
            } else {
                float min = Math.min(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
                if (!(floatValue <= min || (j42 = ibl.i) == null || (a2 = j42.a()) == null)) {
                    floatValue = min - ((float) a2.getIntrinsicWidth());
                }
            }
            return Float.valueOf(floatValue);
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5424a;

        public d(ibl ibl) {
            this.f5424a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            if (!this.f5424a.q()) {
                ie72.a(false, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5425a;

        public e(ibl ibl) {
            this.f5425a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            boolean z;
            Bitmap bitmap;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            ibl ibl = this.f5425a;
            if (ibl.q()) {
                ie72.a(false, false);
            } else {
                mbe mbe = ibl.u;
                if (mbe != null) {
                    z = Intrinsics.areEqual(mbe.b(), Boolean.FALSE);
                } else {
                    z = false;
                }
                if (z) {
                    kg8.c("StickerVM", 3, xbl.INSTANCE);
                    ie72.a(false, true);
                } else {
                    mbe mbe2 = ibl.u;
                    if (mbe2 != null) {
                        bitmap = mbe2.c();
                    } else {
                        bitmap = null;
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ibl, Dispatchers.getIO(), null, new ybl(ibl, null), 2, null);
                    ibl.f9810a.B(new hc3(2, bitmap, ibl, ie72));
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends n67<j42> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5426a;

        public f(ibl ibl) {
            this.f5426a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final j42 b() {
            return this.f5426a.i;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[exitStickerManageState] exit sticker manage state.";
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends irk<GalleryLinearLayoutManager, Integer> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Integer b(GalleryLinearLayoutManager galleryLinearLayoutManager) {
            GalleryLinearLayoutManager galleryLinearLayoutManager2 = galleryLinearLayoutManager;
            return Integer.valueOf(galleryLinearLayoutManager2.findLastCompletelyVisibleItemPosition() - galleryLinearLayoutManager2.findFirstCompletelyVisibleItemPosition());
        }
    }

    /* compiled from: StickerVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$notifyCurrentPagerPos$stickerByPosition$4", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<Integer, ? extends List<StickerItem>>>, Object> {
        int label;
        final /* synthetic */ ibl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ibl ibl, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = ibl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ibl ibl = this.this$0;
                ual ual = ibl.f;
                return MapsKt.mapOf(new Pair(Boxing.boxInt(this.this$0.n), ual.b.f(ibl.n).b));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<Integer, ? extends List<StickerItem>>> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends irk<Bundle, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5427a;

        public j(ibl ibl) {
            this.f5427a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Bundle bundle) {
            hbl hbl;
            Bundle bundle2 = bundle;
            Intrinsics.checkNotNullParameter(bundle2, BusinessConstants.PARAM_ARG);
            ibl ibl = this.f5427a;
            ibl.getClass();
            if (bundle2.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                kg8.K("StickerVM", "onSelectionFinished: result code is not ok", null);
            } else {
                xpa xpa = ibl.c;
                if (xpa == null || (hbl = (hbl) han.b(xpa, "StickerVM/UiState")) == null) {
                    hbl = new hbl(null, 0, null, null, false, 511);
                }
                StickerUiEventId stickerUiEventId = StickerUiEventId.EXIT_CUSTOM_STICKER_BIN;
                Intrinsics.checkNotNullParameter(stickerUiEventId, "<set-?>");
                hbl.f5008a = stickerUiEventId;
                k8i<hbl> k8i = ibl.o;
                if (k8i != null) {
                    k8i.a(hbl);
                }
                if (bundle2.getInt("result_type") == 0) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ibl, Dispatchers.getIO(), null, new ubl(bundle2, ibl, null), 2, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class k implements kui<Rect> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5428a;

        public k(ibl ibl) {
            this.f5428a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Rect a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length < 2) {
                return null;
            }
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = objArr[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Rect");
            Rect rect = (Rect) obj2;
            if (booleanValue) {
                rect.bottom -= this.f5428a.d.getResources().getDimensionPixelOffset(R$dimen.picture3d_sticker_bottom_container_bar_height_landscape);
            }
            kg8.c("StickerVM", 3, new vbl(rect));
            return rect;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5429a;

        public l(ibl ibl) {
            this.f5429a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            ibl ibl = this.f5429a;
            if (!ibl.t) {
                ibl.t = true;
                k8i<Boolean> k8i = ibl.q;
                if (k8i != null) {
                    k8i.a(Boolean.TRUE);
                }
            } else {
                k8i<Boolean> k8i2 = ibl.q;
                if (k8i2 != null) {
                    k8i2.a(Boolean.FALSE);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends irk<zal, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5430a;

        /* compiled from: StickerVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f5431a;

            static {
                int[] iArr = new int[StickerSelectionBeanId.values().length];
                try {
                    iArr[StickerSelectionBeanId.RECENT_STICKER_ITEMS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StickerSelectionBeanId.CUSTOM_STICKER_ITEMS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StickerSelectionBeanId.DELETE_RECENT_STICKERS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StickerSelectionBeanId.DELETE_RECENT_STICKER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StickerSelectionBeanId.CLICK_RECENT_SELECT_ALL.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[StickerSelectionBeanId.CLEAR_RECENT_SELECT_STATE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[StickerSelectionBeanId.CLICK_RECENT_STICKER_SINGLE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[StickerSelectionBeanId.CLICK_CUSTOM_SELECT_ALL.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[StickerSelectionBeanId.CHANGE_SELECT_ITEM_VISIBLE.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[StickerSelectionBeanId.DELETE_CUSTOM_STICKERS.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[StickerSelectionBeanId.DELETE_CUSTOM_STICKER.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[StickerSelectionBeanId.CLEAR_CUSTOM_SELECT_STATE.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[StickerSelectionBeanId.CLICK_CUSTOM_STICKER_SINGLE.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                f5431a = iArr;
            }
        }

        public m(ibl ibl) {
            this.f5430a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00f7, code lost:
            if (kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r15, kotlinx.coroutines.Dispatchers.getIO(), null, new com.oplus.aiunit.vision.jbl(r15.d.getFilesDir().getPath() + org.apache.commons.io.IOUtils.DIR_SEPARATOR_UNIX + r0.getFilePath(), r15, r0, null), 2, null) == null) goto L_0x00fd;
         */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b(com.oplus.aiunit.vision.zal r19) {
            /*
            // Method dump skipped, instructions count: 1288
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ibl.m.b(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends irk<mbe, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5432a;

        public n(ibl ibl) {
            this.f5432a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(mbe mbe) {
            mbe mbe2 = mbe;
            Intrinsics.checkNotNullParameter(mbe2, BusinessConstants.PARAM_ARG);
            kg8.e("StickerVM", "[setStickerSaveListenerRep] set sticker save listener", null);
            this.f5432a.u = mbe2;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends irk<hbl, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5433a;

        /* compiled from: StickerVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f5434a;

            static {
                int[] iArr = new int[StickerUiEventId.values().length];
                try {
                    iArr[StickerUiEventId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StickerUiEventId.ENTER_ADD_STICKER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StickerUiEventId.CLICK_STICKER_ITEM.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StickerUiEventId.UPDATE_VIEWPAGER_CURRENT_POS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StickerUiEventId.CREATE_STICKER_FOCUS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[StickerUiEventId.UPDATE_STICKER_MANAGE_STATE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f5434a = iArr;
            }
        }

        public o(ibl ibl) {
            this.f5433a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(hbl hbl) {
            Integer num;
            hbl hbl2;
            hbl hbl3 = hbl;
            Intrinsics.checkNotNullParameter(hbl3, BusinessConstants.PARAM_ARG);
            kg8.c("StickerVM", 3, new acl(hbl3));
            int i = a.f5434a[hbl3.f5008a.ordinal()];
            ibl ibl = this.f5433a;
            switch (i) {
                case 1:
                    ibl.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ibl, Dispatchers.getIO(), null, new tbl(ibl, null), 2, null);
                    break;
                case 2:
                    List<StickerItem> list = ibl.k;
                    if (list != null) {
                        num = Integer.valueOf(list.size());
                    } else {
                        num = null;
                    }
                    Intrinsics.checkNotNull(num);
                    int intValue = num.intValue();
                    xpa xpa = ibl.c;
                    if (intValue >= 300) {
                        if (xpa != null) {
                            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(R$string.picture_editor_sticker_total_num_upper_limit_remind), null, null, 6));
                            break;
                        }
                    } else {
                        if (xpa == null || (hbl2 = (hbl) han.b(xpa, "StickerVM/UiState")) == null) {
                            hbl2 = new hbl(null, 0, null, null, false, 511);
                        }
                        StickerUiEventId stickerUiEventId = StickerUiEventId.ENTER_ADD_STICKER;
                        Intrinsics.checkNotNullParameter(stickerUiEventId, "<set-?>");
                        hbl2.f5008a = stickerUiEventId;
                        k8i<hbl> k8i = ibl.o;
                        if (k8i != null) {
                            k8i.a(hbl2);
                            break;
                        }
                    }
                    break;
                case 3:
                    xpa xpa2 = ibl.c;
                    if (xpa2 != null) {
                        han.e(xpa2, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(R$string.picture_editor_add_sticker_num_upper_limit_remind), null, null, 6));
                        break;
                    }
                    break;
                case 4:
                    ibl.r(hbl3);
                    break;
                case 5:
                    ibl.getClass();
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(ibl, tfj.b(Dispatchers.INSTANCE), null, new rbl(hbl3.f, ibl, null), 2, null);
                    break;
                case 6:
                    k8i<hbl> k8i2 = ibl.o;
                    if (k8i2 != null) {
                        k8i2.a(new hbl(StickerUiEventId.UPDATE_STICKER_MANAGE_STATE, 0, null, null, hbl3.i, 254));
                        break;
                    }
                    break;
                default:
                    StringBuilder sb = new StringBuilder("[stickerRep] do nothing. id: ");
                    sb.append(hbl3.f5008a);
                    kg8.K("StickerVM", sb.toString(), null);
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class p implements kui<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5435a;

        public p(ibl ibl) {
            this.f5435a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Unit a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length >= 2) {
                Object obj = objArr[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj).intValue();
                Object obj2 = objArr[1];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                ibl ibl = this.f5435a;
                Application application = ibl.d;
                int dimensionPixelSize = application.getResources().getDimensionPixelSize(R$dimen.picture3d_sticker_grid_view_spacing);
                sal sal = ibl.h;
                sal.f9827a = dimensionPixelSize;
                sal.b = application.getResources().getDimensionPixelSize(R$dimen.picture_sticker_grid_min_item_width);
                sal.c = application.getResources().getDimensionPixelSize(R$dimen.picture_sticker_grid_max_item_width);
                sal.d = application.getResources().getInteger(R$integer.picture_sticker_design_column);
                sal.e = intValue;
                k8i<tal> k8i = ibl.p;
                if (k8i != null) {
                    k8i.a(new tal(sal, booleanValue));
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends irk<StickerItem, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5436a;

        public q(ibl ibl) {
            this.f5436a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(StickerItem stickerItem) {
            StickerItem stickerItem2 = stickerItem;
            Intrinsics.checkNotNullParameter(stickerItem2, BusinessConstants.PARAM_ARG);
            ibl ibl = this.f5436a;
            ibl.getClass();
            Long requestTime = stickerItem2.getRequestTime();
            if (requestTime == null || requestTime.longValue() == 0) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(ibl, Dispatchers.getIO(), null, new bcl(stickerItem2, ibl, null), 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends irk<Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ibl f5437a;

        public r(ibl ibl) {
            this.f5437a = ibl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Boolean b(Integer num) {
            boolean z;
            int intValue = num.intValue();
            ibl ibl = this.f5437a;
            if (intValue == 0) {
                ibl.getClass();
            } else if (!ibl.s) {
                z = true;
                ibl.s = true;
                return Boolean.valueOf(z);
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ibl(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        StickerDatabase.Companion companion = StickerDatabase.f15028a;
        this.f = new ual(companion.a(this.d).d(), companion.a(this.d).c());
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.b(Dispatchers.INSTANCE), null, new a(this, null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object o(com.oplus.aiunit.vision.ibl r6, kotlin.coroutines.Continuation r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.oplus.aiunit.vision.nbl
            if (r0 == 0) goto L_0x0016
            r0 = r7
            com.oplus.aiunit.vision.nbl r0 = (com.oplus.aiunit.vision.nbl) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.aiunit.vision.nbl r0 = new com.oplus.aiunit.vision.nbl
            r0.<init>(r6, r7)
        L_0x001b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r6 = r0.L$0
            r1 = r6
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x0053
        L_0x0031:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0039:
            java.util.ArrayList r7 = com.oplus.aiunit.vision.tu4.a(r7)
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.oplus.aiunit.vision.obl r4 = new com.oplus.aiunit.vision.obl
            r5 = 0
            r4.<init>(r7, r6, r5)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r6 != r1) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r1 = r7
        L_0x0053:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ibl.o(com.oplus.aiunit.vision.ibl, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void p(ibl ibl, int i2) {
        hbl hbl;
        if (ibl.n != i2) {
            kg8.c("StickerVM", 3, new sbl(i2));
        } else if (ibl.g) {
            xpa xpa = ibl.c;
            if (xpa == null || (hbl = (hbl) han.b(xpa, "StickerVM/UiState")) == null) {
                hbl = new hbl(null, 0, null, null, false, 511);
            }
            hbl.d = i2;
            ibl.r(hbl);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        k8i<hbl> k8i;
        k8i<tal> k8i2;
        k8i<zal> k8i3;
        super.onCreate();
        k8i<Boolean> k8i4 = null;
        xpa xpa = this.c;
        if (xpa != null) {
            k8i = xpa.k("StickerVM/UiState", this.x);
        } else {
            k8i = null;
        }
        this.o = k8i;
        if (xpa != null) {
            k8i2 = xpa.k("StickerVM/UpdateRecycleViewConfig", this.D);
        } else {
            k8i2 = null;
        }
        this.p = k8i2;
        if (xpa != null) {
            k8i3 = xpa.k("Sticker/StickerSelectionUiState", this.Q);
        } else {
            k8i3 = null;
        }
        this.r = k8i3;
        if (xpa != null) {
            k8i4 = xpa.k("StickerVM/RemoveStickerView", this.H);
        }
        this.q = k8i4;
        if (xpa != null) {
            xpa.o("StickerVM/UpdateStickerRequestTime", this.y);
            xpa.o("StickerVM/OnSelectionFinished", this.z);
            xpa.o("StickerVM/CreateBitmapIconPack", this.E);
            xpa.o("StickerVM/CalculateRealSize", this.F);
            xpa.o("StickerVM/UpdateViewpagerState", this.G);
            xpa.o("StickerVM/SetStickerSaveListener", this.O);
            xpa.o("StickerVM/FindVisibleSize", this.P);
        }
        this.i = new j42(this.d.getApplicationContext());
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.v;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.w;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.u = null;
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "StickerVM/UiState", this.x, this.o);
        }
        if (xpa != null) {
            han.n(xpa, "StickerVM/UpdateRecycleViewConfig", this.D, this.p);
        }
        if (xpa != null) {
            han.n(xpa, "Sticker/StickerSelectionUiState", this.Q, this.r);
        }
        if (xpa != null) {
            han.n(xpa, "StickerVM/RemoveStickerView", this.H, this.q);
        }
        if (xpa != null) {
            xpa.b("StickerVM/UpdateStickerRequestTime", this.y);
            xpa.b("StickerVM/OnSelectionFinished", this.z);
            xpa.b("StickerVM/CreateBitmapIconPack", this.E);
            xpa.b("StickerVM/CalculateRealSize", this.F);
            xpa.b("StickerVM/UpdateViewpagerState", this.G);
            xpa.b("StickerVM/SetStickerSaveListener", this.O);
            xpa.b("StickerVM/FindVisibleSize", this.P);
        }
        j42 j42 = this.i;
        if (j42 != null) {
            j42.d();
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.A);
            xpa.b("OperatingAction/Cancel", this.B);
            xpa.b("OperatingAction/BackKey", this.C);
            xpa.b("PreviewVM/ChangePreviewSize", this.R);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.A);
            xpa.o("OperatingAction/Cancel", this.B);
            xpa.o("OperatingAction/BackKey", this.C);
            xpa.o("PreviewVM/ChangePreviewSize", this.R);
        }
    }

    public final boolean q() {
        hbl hbl;
        boolean z;
        xpa xpa = this.c;
        if (xpa != null) {
            hbl = (hbl) han.b(xpa, "StickerVM/UiState");
        } else {
            hbl = null;
        }
        if (hbl == null || !hbl.i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        kg8.c("StickerVM", 3, g.INSTANCE);
        k8i<hbl> k8i = this.o;
        if (k8i != null) {
            k8i.a(new hbl(StickerUiEventId.UPDATE_STICKER_MANAGE_STATE, 0, null, null, false, 254));
        }
        return true;
    }

    public final void r(hbl hbl) {
        boolean z;
        Map<Integer, ? extends List<StickerItem>> map;
        hbl hbl2;
        List take;
        int i2 = hbl.d;
        this.n = i2;
        boolean z2 = true;
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            List<StickerItem> list = this.l;
            if (!(list == null || (take = CollectionsKt.take(list, 15)) == null)) {
                arrayList.addAll(take);
            }
            map = MapsKt.mapOf(new Pair(0, arrayList));
        } else {
            int i3 = this.j;
            if (i2 != i3) {
                z2 = false;
            }
            if (z2) {
                ArrayList arrayList2 = new ArrayList();
                StickerItem stickerItem = this.m;
                if (stickerItem != null) {
                    arrayList2.add(stickerItem);
                }
                List<StickerItem> list2 = this.k;
                if (list2 != null) {
                    arrayList2.addAll(list2);
                }
                map = MapsKt.mapOf(new Pair(Integer.valueOf(i3), arrayList2));
            } else {
                map = (Map) BuildersKt.runBlocking(Dispatchers.getIO(), new i(this, null));
            }
        }
        xpa xpa = this.c;
        if (xpa == null || (hbl2 = (hbl) han.b(xpa, "StickerVM/UiState")) == null) {
            hbl2 = new hbl(null, 0, null, null, false, 511);
        }
        StickerUiEventId stickerUiEventId = StickerUiEventId.UPDATE_VIEWPAGER_CURRENT_POS;
        Intrinsics.checkNotNullParameter(stickerUiEventId, "<set-?>");
        hbl2.f5008a = stickerUiEventId;
        hbl2.e = map;
        k8i<hbl> k8i = this.o;
        if (k8i != null) {
            k8i.a(hbl2);
        }
    }
}
