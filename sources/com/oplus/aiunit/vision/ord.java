package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OPOldHiddenCollectionHelper.kt */
/* loaded from: classes8.dex */
public final class ord extends Lambda implements Function0<Job> {
    final /* synthetic */ zrd this$0;

    /* compiled from: OPOldHiddenCollectionHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.oldhidden.OPOldHiddenCollectionHelper$downloadJob$2$1", f = "OPOldHiddenCollectionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nOPOldHiddenCollectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper$downloadJob$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,953:1\n1#2:954\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ zrd this$0;

        /* compiled from: OPOldHiddenCollectionHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.ord$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0374a extends Lambda implements Function0<Unit> {
            final /* synthetic */ List<fue> $thumbnailPathList;
            final /* synthetic */ zrd this$0;

            /* compiled from: OPOldHiddenCollectionHelper.kt */
            /* renamed from: com.oplus.aiunit.vision.ord$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0375a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
                final /* synthetic */ zrd this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0375a(zrd zrd) {
                    super(2);
                    this.this$0 = zrd;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                    invoke(str, map);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, Map<String, ? extends Object> map) {
                    Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
                    kg8.o("OPOldHiddenCollectionHelper", "[downloadJob] onCompleted resultCode : " + str + ", resultMap : " + map, null);
                    zrd zrd = this.this$0;
                    String str2 = zrd.v;
                    zrd.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new hrd(false, zrd, null), 2, null);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0374a(zrd zrd, List<fue> list) {
                super(0);
                this.this$0 = zrd;
                this.$thumbnailPathList = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                zrd zrd = this.this$0;
                List<fue> list = this.$thumbnailPathList;
                C0375a aVar = new C0375a(zrd);
                String str = zrd.v;
                zrd.j(true, list, aVar);
                kg8.e("OPOldHiddenCollectionHelper", "[downloadJob] end. " + this.$thumbnailPathList.size() + " items were moved to safe box.", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zrd zrd, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = zrd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Unit unit;
            LifecycleOwner lifecycleOwner;
            Lifecycle lifecycle;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                kg8.e("OPOldHiddenCollectionHelper", "[downloadJob] start", null);
                zrd zrd = this.this$0;
                String str = zrd.v;
                zrd.getClass();
                List b = nl3.b(zrd.g());
                this.this$0.getClass();
                List h = zrd.h(b);
                if (!(!h.isEmpty())) {
                    h = null;
                }
                if (h != null) {
                    zrd zrd2 = this.this$0;
                    C0374a aVar = new C0374a(zrd2, h);
                    zrd2.getClass();
                    kg8.e("OPOldHiddenCollectionHelper", "[downloadOriginal] start. download size = " + h.size(), null);
                    ArrayList arrayList = new ArrayList(h);
                    prd prd = new prd(aVar);
                    FileProcessScene fileProcessScene = FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX_BY_OP_HIDDEN_COLLECTION;
                    Activity activity = zrd2.f13110a;
                    yv7 yv7 = new yv7(activity, arrayList, prd, fileProcessScene);
                    yv7.f = false;
                    yv7.a();
                    mp1 b2 = yv7.b();
                    if (b2 != null) {
                        wv7.c(b2);
                        if (activity instanceof LifecycleOwner) {
                            lifecycleOwner = (LifecycleOwner) activity;
                        } else {
                            lifecycleOwner = null;
                        }
                        if (!(lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null)) {
                            Intrinsics.checkNotNullParameter(b2, "<this>");
                            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                            fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b2));
                        }
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    zrd zrd3 = this.this$0;
                    zrd3.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new hrd(false, zrd3, null), 2, null);
                    kg8.o("OPOldHiddenCollectionHelper", "[downloadJob] end. There is no thumbnail.", null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ord(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Job invoke() {
        return BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this.this$0, null), 2, null);
    }
}
