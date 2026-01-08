package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.Status;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoFuncViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoFuncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$onFuncDetectInfoChanged$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,813:1\n1855#2:814\n288#2,2:815\n1856#2:817\n1855#2,2:818\n766#2:820\n857#2,2:821\n*S KotlinDebug\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$onFuncDetectInfoChanged$2\n*L\n617#1:814\n618#1:815,2\n617#1:817\n626#1:818,2\n633#1:820\n633#1:821,2\n*E\n"})
/* loaded from: classes8.dex */
public final class dtf extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<FuncItem> $appendFuncItems;
    final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.funcRecommend.c this$0;

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ rc8 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rc8 rc8) {
            super(0);
            this.$it = rc8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[onFuncDetectInfoChanged] mediaPath "), this.$it.b, " appendFuncItems is Empty");
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<FuncItem> $it;
        final /* synthetic */ qlc $mediaItem;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qlc qlc, List<? extends FuncItem> list) {
            super(0);
            this.$mediaItem = qlc;
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onFuncDetectInfoChanged] funcDetectInfo mediaItem " + this.$mediaItem + "  " + this.$it;
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.funcRecommend.c this$0;

        /* compiled from: PhotoFuncViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.PhotoFuncViewModel$onFuncDetectInfoChanged$2$6$1", f = "PhotoFuncViewModel.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nPhotoFuncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$onFuncDetectInfoChanged$2$6$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,813:1\n50#2:814\n29#2:815\n81#3:816\n*S KotlinDebug\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$onFuncDetectInfoChanged$2$6$1\n*L\n647#1:814\n647#1:815\n647#1:816\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ qlc $mediaItem;
            int label;
            final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.funcRecommend.c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar, qlc qlc, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
                this.$mediaItem = qlc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$mediaItem, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v11, types: [com.oplus.gallery.framework.app.GalleryApplication] */
            /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.AutoCloseable] */
            /* JADX WARN: Type inference failed for: r12v13 */
            /* JADX WARN: Type inference failed for: r12v15 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                GalleryApplication galleryApplication;
                AutoCloseable autoCloseable;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                boolean z = true;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar = this.this$0;
                    qlc qlc = this.$mediaItem;
                    this.label = 1;
                    obj = com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.h(cVar, qlc, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (!bq4.e("feature_olive_slow_motion_recommend_popup_shown", false, 4) && booleanValue) {
                    Context applicationContext = this.this$0.c.getContext().getApplicationContext();
                    Throwable th = null;
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = th;
                    }
                    try {
                        yla yla = (yla) autoCloseable;
                        if (yla != null) {
                            yla.d8(System.currentTimeMillis());
                        }
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar2 = this.this$0;
                qlc qlc2 = this.$mediaItem;
                cVar2.getClass();
                if (!t0d.h(qlc2.H()) && !t0d.n(qlc2.H()) && bq4.e("feature_is_support_ai_lighting_recommend_introduction", false, 4)) {
                    long g = bq4.g("feature_ai_lighting_recomend_popup_banned_time", 0);
                    if (System.currentTimeMillis() > uam.f(g)) {
                        z = false;
                    }
                    if (g == 0 || !z) {
                        cVar2.y.postValue(Boolean.TRUE);
                    } else {
                        kg8.c("PhotoFuncViewModel", 3, qsf.INSTANCE);
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar, qlc qlc) {
            super(0);
            this.this$0 = cVar;
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getIO(), null, new a(this.this$0, this.$mediaItem, null), 2, null);
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.funcRecommend.c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar) {
            super(0);
            this.this$0 = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFuncDetectInfoChanged mediaItem is null, " + e7j.g(this.this$0.c.H());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dtf(com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar, List<? extends FuncItem> list) {
        super(0);
        this.this$0 = cVar;
        this.$appendFuncItems = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object obj;
        boolean z;
        List<FuncItem> list;
        com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar = this.this$0;
        qlc invoke = cVar.d.invoke(Integer.valueOf(e7j.g(cVar.c.H())));
        if (invoke == null) {
            kg8.H("PhotoFuncViewModel", 3, new d(this.this$0));
        } else if (!(!this.$appendFuncItems.isEmpty()) || !com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.i(this.this$0, this.$appendFuncItems).isEmpty()) {
            ArrayList arrayList = this.this$0.A;
            Iterator<T> it = this.$appendFuncItems.iterator();
            while (true) {
                Object obj2 = null;
                if (!it.hasNext()) {
                    break;
                }
                FuncItem funcItem = (FuncItem) it.next();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((FuncItem) next).getClass(), funcItem.getClass())) {
                        obj2 = next;
                        break;
                    }
                }
                FuncItem funcItem2 = (FuncItem) obj2;
                if (funcItem2 != null) {
                    Intrinsics.checkNotNullParameter(funcItem, "other");
                    if (Intrinsics.areEqual(funcItem.getClass(), funcItem2.getClass())) {
                        funcItem2.a(funcItem);
                    }
                } else {
                    arrayList.add(funcItem);
                }
            }
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar2 = this.this$0;
            ArrayList i = com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.i(cVar2, cVar2.A);
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar3 = this.this$0;
            cVar3.getClass();
            Iterator it3 = i.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                FuncItem funcItem3 = (FuncItem) obj;
                if (!(funcItem3 instanceof FuncItem.f) || funcItem3.f14600a == FuncItem.State.UNDETECTED) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            FuncItem funcItem4 = (FuncItem) obj;
            if (funcItem4 != null) {
                kg8.c("PhotoFuncViewModel", 3, htf.INSTANCE);
                PhotoMenuControlViewModel L = cVar3.c.L();
                FuncItem.State state = funcItem4.f14600a;
                L.getClass();
                Intrinsics.checkNotNullParameter(state, "state");
                kg8.c("PhotoMenuControlViewModel", 3, new c5g(state));
                MutableStateFlow<uwc> mutableStateFlow = L.P;
                mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, state, 0, 98303));
            }
            c.b[] bVarArr = this.this$0.F;
            for (c.b bVar : bVarArr) {
                Iterator it4 = i.iterator();
                int i2 = 0;
                while (it4.hasNext()) {
                    if (ArraysKt.contains(bVar.b, Reflection.getOrCreateKotlinClass(((FuncItem) it4.next()).getClass())) && (i2 = i2 + 1) > bVar.f14601a) {
                        it4.remove();
                    }
                }
            }
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar4 = this.this$0;
            Iterator it5 = i.iterator();
            while (it5.hasNext()) {
                cVar4.getClass();
                if (((FuncItem) it5.next()) instanceof FuncItem.l) {
                    qlc invoke2 = cVar4.d.invoke(Integer.valueOf(e7j.g(cVar4.c.H())));
                    if (invoke2 != null) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new jtf(cVar4, invoke2, null), 2, null);
                    }
                }
            }
            this.this$0.getClass();
            boolean e = bq4.e("intelligent_editing_recommendation", false, 4);
            MutableLiveData<rc8> mutableLiveData = this.this$0.n;
            Status status = Status.END;
            String fue = invoke.b.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            ArrayList arrayList2 = new ArrayList();
            Iterator it6 = i.iterator();
            while (it6.hasNext()) {
                Object next2 = it6.next();
                if (((FuncItem) next2).b(invoke, e)) {
                    arrayList2.add(next2);
                }
            }
            kg8.c("PhotoFuncViewModel", 3, new b(invoke, arrayList2));
            Unit unit = Unit.INSTANCE;
            mutableLiveData.postValue(new rc8(status, fue, arrayList2));
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar5 = this.this$0;
            cVar5.D = i;
            cVar5.m(new c(cVar5, invoke));
        } else {
            MutableLiveData<rc8> mutableLiveData2 = this.this$0.n;
            Status status2 = Status.END;
            String fue2 = invoke.b.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            rc8 value = this.this$0.n.getValue();
            if (value == null || (list = value.c) == null) {
                list = CollectionsKt.emptyList();
            }
            rc8 rc8 = new rc8(status2, fue2, list);
            kg8.c("PhotoFuncViewModel", 3, new a(rc8));
            mutableLiveData2.postValue(rc8);
        }
    }
}
