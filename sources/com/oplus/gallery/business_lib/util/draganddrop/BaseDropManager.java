package com.oplus.gallery.business_lib.util.draganddrop;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.as7;
import com.oplus.aiunit.vision.avj;
import com.oplus.aiunit.vision.ay5;
import com.oplus.aiunit.vision.cz2;
import com.oplus.aiunit.vision.db1;
import com.oplus.aiunit.vision.e1f;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.fnj;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.or7;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.sw5;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.to1;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.zj1;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
import com.oplus.gallery.business_lib.util.draganddrop.DropPresenter;
import com.oplus.gallery.business_lib.util.draganddrop.listener.DropEventProxy;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseDropManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/util/draganddrop/BaseDropManager;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseDropManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDropManager.kt\ncom/oplus/gallery/business_lib/util/draganddrop/BaseDropManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,256:1\n1549#2:257\n1620#2,3:258\n1549#2:261\n1620#2,3:262\n1747#2,3:265\n1747#2,3:268\n*S KotlinDebug\n*F\n+ 1 BaseDropManager.kt\ncom/oplus/gallery/business_lib/util/draganddrop/BaseDropManager\n*L\n97#1:257\n97#1:258,3\n205#1:261\n205#1:262,3\n206#1:265,3\n207#1:268,3\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseDropManager implements DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f13715a;
    public ay5 b;
    public sw5 d;
    public final DropPresenter c = new DropPresenter();
    public final to1 e = new to1(this);

    /* compiled from: BaseDropManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$dropBatchFile$1", f = "BaseDropManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<Pair<String, Uri>> $clipDataList;
        final /* synthetic */ boolean $isFavorite;
        final /* synthetic */ boolean $isFromTmp;
        final /* synthetic */ Function4<Context, DropPresenter.DropCode, DropEventProxy.DropSupportType, ArrayList<String>, Unit> $onCompleted;
        final /* synthetic */ DropEventProxy.DropSupportType $supportType;
        final /* synthetic */ String $targetAlbumPath;
        int label;
        final /* synthetic */ BaseDropManager this$0;

        /* compiled from: BaseDropManager.kt */
        /* renamed from: com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0694a extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ BaseDropManager this$0;

            /* compiled from: BaseDropManager.kt */
            @DebugMetadata(c = "com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$dropBatchFile$1$1$1", f = "BaseDropManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0695a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Integer $progress;
                int label;
                final /* synthetic */ BaseDropManager this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0695a(BaseDropManager baseDropManager, Integer num, Continuation<? super C0695a> continuation) {
                    super(2, continuation);
                    this.this$0 = baseDropManager;
                    this.$progress = num;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0695a(this.this$0, this.$progress, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (BaseDropManager.c(this.this$0.f13715a)) {
                            return Unit.INSTANCE;
                        }
                        yn.c(new StringBuilder("dropBatchFile-progress="), this.$progress, "BaseDropManager", null);
                        ay5 ay5 = this.this$0.b;
                        if (ay5 != null) {
                            Integer num = this.$progress;
                            if (num != null) {
                                i = num.intValue();
                            } else {
                                i = 0;
                            }
                            h6i h6i = ay5.f;
                            if (h6i != null) {
                                h6i.o(i);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0695a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0694a(BaseDropManager baseDropManager) {
                super(1);
                this.this$0 = baseDropManager;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num);
                return Unit.INSTANCE;
            }

            public final void invoke(Integer num) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0.f13715a), tfj.i(Dispatchers.INSTANCE), null, new C0695a(this.this$0, num, null), 2, null);
            }
        }

        /* compiled from: BaseDropManager.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function2<DropPresenter.DropCode, ArrayList<String>, Unit> {
            final /* synthetic */ boolean $isFavorite;
            final /* synthetic */ boolean $isFromTmp;
            final /* synthetic */ Function4<Context, DropPresenter.DropCode, DropEventProxy.DropSupportType, ArrayList<String>, Unit> $onCompleted;
            final /* synthetic */ DropEventProxy.DropSupportType $supportType;
            final /* synthetic */ BaseDropManager this$0;

            /* compiled from: BaseDropManager.kt */
            @DebugMetadata(c = "com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$dropBatchFile$1$2$1", f = "BaseDropManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0696a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ DropPresenter.DropCode $dropCode;
                final /* synthetic */ Function4<Context, DropPresenter.DropCode, DropEventProxy.DropSupportType, ArrayList<String>, Unit> $onCompleted;
                final /* synthetic */ ArrayList<String> $resultList;
                final /* synthetic */ DropEventProxy.DropSupportType $supportType;
                int label;
                final /* synthetic */ BaseDropManager this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function4<? super android.content.Context, ? super com.oplus.gallery.business_lib.util.draganddrop.DropPresenter$DropCode, ? super com.oplus.gallery.business_lib.util.draganddrop.listener.DropEventProxy$DropSupportType, ? super java.util.ArrayList<java.lang.String>, kotlin.Unit> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0696a(BaseDropManager baseDropManager, Function4<? super Context, ? super DropPresenter.DropCode, ? super DropEventProxy.DropSupportType, ? super ArrayList<String>, Unit> function4, DropPresenter.DropCode dropCode, DropEventProxy.DropSupportType dropSupportType, ArrayList<String> arrayList, Continuation<? super C0696a> continuation) {
                    super(2, continuation);
                    this.this$0 = baseDropManager;
                    this.$onCompleted = function4;
                    this.$dropCode = dropCode;
                    this.$supportType = dropSupportType;
                    this.$resultList = arrayList;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0696a(this.this$0, this.$onCompleted, this.$dropCode, this.$supportType, this.$resultList, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (BaseDropManager.c(this.this$0.f13715a)) {
                            return Unit.INSTANCE;
                        }
                        ay5 ay5 = this.this$0.b;
                        if (ay5 != null) {
                            kg8.F("DropProgressDialogController", "hideProcessDialogInternal, end");
                            Handler handler = ay5.e;
                            handler.removeCallbacks(ay5.h);
                            fnj fnj = ay5.i;
                            handler.removeCallbacks(fnj);
                            handler.postDelayed(fnj, 5);
                        }
                        FragmentActivity activity = this.this$0.f13715a.getActivity();
                        if (activity != null) {
                            Function4<Context, DropPresenter.DropCode, DropEventProxy.DropSupportType, ArrayList<String>, Unit> function4 = this.$onCompleted;
                            DropPresenter.DropCode dropCode = this.$dropCode;
                            DropEventProxy.DropSupportType dropSupportType = this.$supportType;
                            ArrayList<String> arrayList = this.$resultList;
                            if (function4 != null) {
                                function4.invoke(activity, dropCode, dropSupportType, arrayList);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0696a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function4<? super android.content.Context, ? super com.oplus.gallery.business_lib.util.draganddrop.DropPresenter$DropCode, ? super com.oplus.gallery.business_lib.util.draganddrop.listener.DropEventProxy$DropSupportType, ? super java.util.ArrayList<java.lang.String>, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(BaseDropManager baseDropManager, boolean z, boolean z2, Function4<? super Context, ? super DropPresenter.DropCode, ? super DropEventProxy.DropSupportType, ? super ArrayList<String>, Unit> function4, DropEventProxy.DropSupportType dropSupportType) {
                super(2);
                this.this$0 = baseDropManager;
                this.$isFavorite = z;
                this.$isFromTmp = z2;
                this.$onCompleted = function4;
                this.$supportType = dropSupportType;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DropPresenter.DropCode dropCode, ArrayList<String> arrayList) {
                invoke(dropCode, arrayList);
                return Unit.INSTANCE;
            }

            public final void invoke(DropPresenter.DropCode dropCode, ArrayList<String> arrayList) {
                Intrinsics.checkNotNullParameter(dropCode, "dropCode");
                Intrinsics.checkNotNullParameter(arrayList, "resultList");
                if (dropCode == DropPresenter.DropCode.CODE_SUCCESS || dropCode == DropPresenter.DropCode.CODE_PART_FAIL) {
                    BaseDropManager baseDropManager = this.this$0;
                    boolean z = this.$isFavorite;
                    baseDropManager.getClass();
                    if (z) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<String> it = arrayList.iterator();
                        while (it.hasNext()) {
                            as7.a aVar = new as7.a();
                            aVar.f2057a = it.next();
                            arrayList2.add(aVar);
                        }
                        or7.a().getClass();
                        db1.a("dropBatchFile favoriteCount=", as7.g(arrayList2), "BaseDropManager", null);
                    }
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0.f13715a), tfj.i(Dispatchers.INSTANCE), null, new C0696a(this.this$0, this.$onCompleted, dropCode, this.$supportType, arrayList, null), 2, null);
                if (this.$isFromTmp) {
                    this.this$0.c.b();
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function4<? super android.content.Context, ? super com.oplus.gallery.business_lib.util.draganddrop.DropPresenter$DropCode, ? super com.oplus.gallery.business_lib.util.draganddrop.listener.DropEventProxy$DropSupportType, ? super java.util.ArrayList<java.lang.String>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, BaseDropManager baseDropManager, ArrayList<Pair<String, Uri>> arrayList, String str, boolean z2, Function4<? super Context, ? super DropPresenter.DropCode, ? super DropEventProxy.DropSupportType, ? super ArrayList<String>, Unit> function4, DropEventProxy.DropSupportType dropSupportType, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$isFromTmp = z;
            this.this$0 = baseDropManager;
            this.$clipDataList = arrayList;
            this.$targetAlbumPath = str;
            this.$isFavorite = z2;
            this.$onCompleted = function4;
            this.$supportType = dropSupportType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$isFromTmp, this.this$0, this.$clipDataList, this.$targetAlbumPath, this.$isFavorite, this.$onCompleted, this.$supportType, continuation);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:130:0x031f, code lost:
            if (r11.size() != 0) goto L_0x032c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:131:0x0321, code lost:
            r2.invoke((com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager.a.b) com.oplus.gallery.business_lib.util.draganddrop.DropPresenter.DropCode.CODE_ALL_FAIL, (com.oplus.gallery.business_lib.util.draganddrop.DropPresenter.DropCode) new java.util.ArrayList());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:132:0x032c, code lost:
            r0 = com.oplus.aiunit.vision.e01.f().p((java.lang.String[]) r11.toArray(new java.lang.String[0]));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:133:0x033d, code lost:
            if (r0 == null) goto L_0x0348;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:134:0x033f, code lost:
            r13 = java.lang.Integer.valueOf(r0.size());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:135:0x0348, code lost:
            r13 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:136:0x0349, code lost:
            com.oplus.aiunit.vision.kg8.c("DropPresenter", 3, new com.oplus.aiunit.vision.rx5(r13));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:137:0x035a, code lost:
            if (r1.size() != r11.size()) goto L_0x0362;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:138:0x035c, code lost:
            r2.invoke((com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager.a.b) com.oplus.gallery.business_lib.util.draganddrop.DropPresenter.DropCode.CODE_SUCCESS, (com.oplus.gallery.business_lib.util.draganddrop.DropPresenter.DropCode) r11);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:139:0x0362, code lost:
            r2.invoke((com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager.a.b) com.oplus.gallery.business_lib.util.draganddrop.DropPresenter.DropCode.CODE_PART_FAIL, (com.oplus.gallery.business_lib.util.draganddrop.DropPresenter.DropCode) r11);
         */
        /* JADX WARNING: Removed duplicated region for block: B:127:0x02f2  */
        /* JADX WARNING: Removed duplicated region for block: B:160:0x02f5 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:95:0x020a  */
        /* JADX WARNING: Removed duplicated region for block: B:96:0x0216  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
            // Method dump skipped, instructions count: 882
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseDropManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseDropManager this$0;

        /* compiled from: BaseDropManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "dropPanelDialog dismiss.";
            }
        }

        /* compiled from: BaseDropManager.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$startDropPannel$1$1$2", f = "BaseDropManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0697b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BaseDropManager this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0697b(BaseDropManager baseDropManager, Continuation<? super C0697b> continuation) {
                super(2, continuation);
                this.this$0 = baseDropManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0697b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.c.b();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0697b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseDropManager baseDropManager) {
            super(0);
            this.this$0 = baseDropManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("BaseDropManager", 3, a.INSTANCE);
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0.f13715a), tfj.g(Dispatchers.INSTANCE), null, new C0697b(this.this$0, null), 2, null);
        }
    }

    /* compiled from: BaseDropManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager$startDropPannel$2", f = "BaseDropManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<Pair<String, Uri>> $clipDataList;
        int label;
        final /* synthetic */ BaseDropManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseDropManager baseDropManager, ArrayList<Pair<String, Uri>> arrayList, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = baseDropManager;
            this.$clipDataList = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$clipDataList, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
        /* JADX WARNING: Removed duplicated region for block: B:71:0x0114 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:74:0x0051 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
            // Method dump skipped, instructions count: 334
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.util.draganddrop.BaseDropManager.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseDropManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function3<fue, String, String, Unit> {
        final /* synthetic */ ArrayList<Pair<String, Uri>> $clipDataList;
        final /* synthetic */ boolean $isFavorite;
        final /* synthetic */ Function4<Context, DropPresenter.DropCode, DropEventProxy.DropSupportType, ArrayList<String>, Unit> $onCompleted;
        final /* synthetic */ DropEventProxy.DropSupportType $supportType;
        final /* synthetic */ BaseDropManager this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function4<? super android.content.Context, ? super com.oplus.gallery.business_lib.util.draganddrop.DropPresenter$DropCode, ? super com.oplus.gallery.business_lib.util.draganddrop.listener.DropEventProxy$DropSupportType, ? super java.util.ArrayList<java.lang.String>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseDropManager baseDropManager, DropEventProxy.DropSupportType dropSupportType, ArrayList<Pair<String, Uri>> arrayList, boolean z, Function4<? super Context, ? super DropPresenter.DropCode, ? super DropEventProxy.DropSupportType, ? super ArrayList<String>, Unit> function4) {
            super(3);
            this.this$0 = baseDropManager;
            this.$supportType = dropSupportType;
            this.$clipDataList = arrayList;
            this.$isFavorite = z;
            this.$onCompleted = function4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(fue fue, String str, String str2) {
            invoke(fue, str, str2);
            return Unit.INSTANCE;
        }

        public final void invoke(fue fue, String str, String str2) {
            String str3;
            String g;
            String str4 = null;
            kg8.e("BaseDropManager", "DropAlbumSelectionManager targetAlbumName=" + str2 + ",targetAlbumPath=" + fue, null);
            if (!BaseDropManager.c(this.this$0.f13715a)) {
                if (fue != null) {
                    this.this$0.getClass();
                    if (Intrinsics.areEqual(t1l.T0, fue)) {
                        str4 = oj5.i.e();
                    } else if (str2 == null || ((g = OplusEnvironment.g()) != null && (str4 = avj.e(null, g, str2)) == null)) {
                        str4 = zj1.d(fue);
                    }
                    if (str4 != null) {
                        str3 = str4;
                        this.this$0.b(this.$supportType, this.$clipDataList, str3, this.$isFavorite, true, this.$onCompleted);
                    }
                }
                str3 = str;
                this.this$0.b(this.$supportType, this.$clipDataList, str3, this.$isFavorite, true, this.$onCompleted);
            }
        }
    }

    public BaseDropManager(BaseFragment baseFragment) {
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.f13715a = baseFragment;
    }

    public static boolean c(Fragment fragment) {
        boolean z;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isDetached()) {
            return true;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || activity.isDestroyed()) {
            z = false;
        } else {
            z = true;
        }
        if (!z || activity.isFinishing()) {
            return true;
        }
        return false;
    }

    public static void d(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        er4.a aVar = new er4.a(context);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setMessage(i);
        cOUIAlertDialogBuilder.setNegativeButton(R$string.common_ok, (DialogInterface.OnClickListener) null);
        aVar.f(true);
        aVar.i(R$string.drop_dialog_fail_tilte);
        aVar.a().k();
    }

    public final void b(DropEventProxy.DropSupportType dropSupportType, ArrayList<Pair<String, Uri>> arrayList, String str, boolean z, boolean z2, Function4<? super Context, ? super DropPresenter.DropCode, ? super DropEventProxy.DropSupportType, ? super ArrayList<String>, Unit> function4) {
        Intrinsics.checkNotNullParameter(dropSupportType, "supportType");
        Intrinsics.checkNotNullParameter(arrayList, "clipDataList");
        ay5 ay5 = this.b;
        if (ay5 != null) {
            int size = arrayList.size();
            ay5.g = size;
            h6i h6i = ay5.f;
            if (h6i != null) {
                h6i.n(size);
            }
        }
        ay5 ay52 = this.b;
        if (ay52 != null && !ay52.f2141a.isDetached()) {
            Handler handler = ay52.e;
            cz2 cz2 = ay52.h;
            handler.removeCallbacks(cz2);
            handler.postDelayed(cz2, 5);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f13715a), tfj.g(Dispatchers.INSTANCE), null, new a(z2, this, arrayList, str, z, function4, dropSupportType, null), 2, null);
    }

    public final void e(DropEventProxy.DropSupportType dropSupportType, ArrayList<Pair<String, Uri>> arrayList, boolean z, Function4<? super Context, ? super DropPresenter.DropCode, ? super DropEventProxy.DropSupportType, ? super ArrayList<String>, Unit> function4) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        String str;
        Intrinsics.checkNotNullParameter(dropSupportType, "supportType");
        Intrinsics.checkNotNullParameter(arrayList, "clipDataList");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((Uri) ((Pair) it.next()).getSecond());
        }
        Intrinsics.checkNotNullParameter(arrayList, "clipDataList");
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((String) ((Pair) it2.next()).getFirst());
        }
        int i2 = 0;
        if (!arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                if (t0d.j((String) it3.next())) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (!arrayList3.isEmpty()) {
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                if (t0d.n((String) it4.next())) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        if (z2 && z3) {
            i = 3;
        } else if (z2) {
            i = 1;
        } else if (z3) {
            i = 2;
        } else {
            i = 0;
        }
        sw5 sw5 = this.d;
        Fragment fragment = this.f13715a;
        if (sw5 == null) {
            sw5 sw52 = new sw5(fragment);
            this.d = sw52;
            sw52.b = new b(this);
            Unit unit = Unit.INSTANCE;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragment), tfj.g(Dispatchers.INSTANCE), null, new c(this, arrayList, null), 2, null);
        sw5 sw53 = this.d;
        if (sw53 != null) {
            d dVar = new d(this, dropSupportType, arrayList, z, function4);
            Intrinsics.checkNotNullParameter(arrayList2, "dropDatas");
            Intrinsics.checkNotNullParameter(dVar, "onCompleted");
            Fragment fragment2 = sw53.f10114a;
            if (!fragment2.isDetached()) {
                FragmentActivity activity = fragment2.getActivity();
                if (activity == null || activity.isDestroyed()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4 && !activity.isFinishing()) {
                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                    FragmentActivity activity2 = fragment2.getActivity();
                    if (activity2 != null) {
                        str = activity2.getString(R$string.base_move_to_album);
                    } else {
                        str = null;
                    }
                    int size = arrayList2.size();
                    Bundle bundle = new Bundle();
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    bundle.putString("model_name", context.getString(R$string.common_set_label_local_albums));
                    bundle.putInt(RequestParamConstant.RSP_KEY_MODE, 392);
                    Bundle createBundle = new SelectAlbumInputData(str, 0, null, "", size, i, "/Local/AllSelectableSet", bundle, false, 262, null).createBundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        Object next = it5.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Uri uri = (Uri) next;
                        if (i2 < 3) {
                            arrayList4.add(uri);
                        }
                        i2 = i3;
                    }
                    createBundle.putParcelableArrayList("uri_list", arrayList4);
                    createBundle.putString("request_key", "DropPanelDialogController.requestKey");
                    PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_album_panel_dialog"), 8);
                    if (panelDialog != null) {
                        panelDialog.R1("DropPanelDialogController.requestKey", new e1f(1, sw53, dVar));
                        panelDialog.f = new PanelDialog.f(dVar) { // from class: com.oplus.aiunit.vision.rw5
                            public final /* synthetic */ Function3 b;

                            {
                                this.b = r2;
                            }

                            @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.f
                            public final void onDismiss() {
                                sw5 sw54 = sw5.this;
                                Intrinsics.checkNotNullParameter(sw54, "this$0");
                                Function3<? super fue, ? super String, ? super String, Unit> function3 = this.b;
                                Intrinsics.checkNotNullParameter(function3, "$onCompleted");
                                kg8.e("DropPanelDialogController", "setOnDismissListener: callbackBundle is null", null);
                                Function0<Unit> function0 = sw54.b;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                sw54.a(BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, 0)), function3);
                            }
                        };
                    }
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        super.onCreate(lifecycleOwner);
        String str = null;
        kg8.e("BaseDropManager", "onCreate", null);
        Fragment fragment = this.f13715a;
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            str = activity.getString(R$string.drop_loading_dialog_tilte);
        }
        this.b = new ay5(fragment, str, this.e);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        super.onDestroy(lifecycleOwner);
        kg8.e("BaseDropManager", "onDestroy", null);
        ay5 ay5 = this.b;
        if (ay5 != null) {
            Handler handler = ay5.e;
            handler.removeCallbacks(ay5.h);
            handler.removeCallbacks(ay5.i);
            if (!ay5.f2141a.isDetached()) {
                h6i h6i = ay5.f;
                if (h6i != null) {
                    h6i.b();
                }
                ay5.f = null;
            }
        }
        this.b = null;
        sw5 sw5 = this.d;
        if (sw5 != null) {
            sw5.b = null;
        }
        this.d = null;
    }
}
