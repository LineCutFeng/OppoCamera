package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.a5g;
import com.oplus.aiunit.vision.a6g;
import com.oplus.aiunit.vision.axc;
import com.oplus.aiunit.vision.b6g;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bg2;
import com.oplus.aiunit.vision.bim;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c6g;
import com.oplus.aiunit.vision.cde;
import com.oplus.aiunit.vision.d4l;
import com.oplus.aiunit.vision.d5g;
import com.oplus.aiunit.vision.d6g;
import com.oplus.aiunit.vision.e6g;
import com.oplus.aiunit.vision.ebg;
import com.oplus.aiunit.vision.ede;
import com.oplus.aiunit.vision.f6g;
import com.oplus.aiunit.vision.fde;
import com.oplus.aiunit.vision.g6g;
import com.oplus.aiunit.vision.gbg;
import com.oplus.aiunit.vision.h6g;
import com.oplus.aiunit.vision.hqf;
import com.oplus.aiunit.vision.j3g;
import com.oplus.aiunit.vision.j6g;
import com.oplus.aiunit.vision.jlg;
import com.oplus.aiunit.vision.k6g;
import com.oplus.aiunit.vision.k9g;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l6g;
import com.oplus.aiunit.vision.lba;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.m6g;
import com.oplus.aiunit.vision.mc9;
import com.oplus.aiunit.vision.pda;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qxc;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.s5g;
import com.oplus.aiunit.vision.t3g;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.u5g;
import com.oplus.aiunit.vision.uwc;
import com.oplus.aiunit.vision.v4g;
import com.oplus.aiunit.vision.voe;
import com.oplus.aiunit.vision.w4g;
import com.oplus.aiunit.vision.x5g;
import com.oplus.aiunit.vision.xeg;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y5g;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.yrf;
import com.oplus.aiunit.vision.ywc;
import com.oplus.aiunit.vision.z4g;
import com.oplus.aiunit.vision.z5g;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PhotoMenuControlViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuControlViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuControlViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuControlViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 9 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2570:1\n21#2:2571\n23#2:2575\n50#3:2572\n55#3:2574\n107#4:2573\n1855#5,2:2576\n1855#5,2:2581\n1#6:2578\n13330#7,2:2579\n29#8:2583\n29#8:2585\n29#8:2587\n81#9:2584\n81#9:2586\n81#9:2588\n*S KotlinDebug\n*F\n+ 1 PhotoMenuControlViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuControlViewModel\n*L\n462#1:2571\n462#1:2575\n462#1:2572\n462#1:2574\n462#1:2573\n712#1:2576,2\n1363#1:2581,2\n1237#1:2579,2\n2318#1:2583\n2329#1:2585\n2340#1:2587\n2318#1:2584\n2329#1:2586\n2340#1:2588\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoMenuControlViewModel extends lyg {
    public String A;
    public boolean O;
    public final MutableStateFlow<uwc> P;
    public final PhotoMenuControlViewModel$special$$inlined$filter$1 Q;
    public rc8 U;
    public final PhotoViewModel c;
    public AVController.LoadingState d;
    public yla e;
    public pda f;
    public lba g;
    public k9g j;
    public Job l;
    public boolean o;
    public boolean p;
    public final Lazy h = LazyKt.lazy(e.INSTANCE);
    public final LinkedHashSet i = new LinkedHashSet();
    public h k = h.a.f;
    public final Lazy m = LazyKt.lazy(q.INSTANCE);
    public final Lazy n = LazyKt.lazy(f.INSTANCE);
    public final Lazy q = LazyKt.lazy(h.INSTANCE);
    public final MutableStateFlow<qxc> r = StateFlowKt.MutableStateFlow(new qxc(0, 0, false, null, 63));
    public final Lazy s = LazyKt.lazy(new Function0<Flow<? extends qxc>>(this) { // from class: com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$diffedMenuStateWhenIdle$2
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        {
            this.this$0 = r1;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.qxc>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends qxc> invoke() {
            return FlowKt.distinctUntilChanged(FlowKt.combineTransform(this.this$0.p(), this.this$0.c.S().w, new PhotoMenuControlViewModel$diffedMenuStateWhenIdle$2$invoke$$inlined$activeWhen$1(null)));
        }
    });
    public final MutableLiveData<bg2> t = new MutableLiveData<>();
    public final MutableStateFlow<xeg> u = StateFlowKt.MutableStateFlow(new xeg(ywc.b.f12747a, "", "", ""));
    public final MutableLiveData<Integer> v = new MutableLiveData<>();
    public final MutableLiveData<Boolean> w = new MutableLiveData<>();
    public final MutableLiveData<Boolean> x = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<Integer> y = new MutableLiveData<>();
    public final MutableLiveData<Boolean> z = new MutableLiveData<>();
    public final Lazy B = LazyKt.lazy(p.INSTANCE);
    public final Lazy C = LazyKt.lazy(m.INSTANCE);
    public final Lazy D = LazyKt.lazy(n.INSTANCE);
    public final Lazy E = LazyKt.lazy(new o(this));
    public final MutableLiveData<Boolean> F = new MutableLiveData<>();
    public final Lazy G = LazyKt.lazy(new a(this));
    public final Lazy H = LazyKt.lazy(c.INSTANCE);
    public final MutableStateFlow<bim> R = StateFlowKt.MutableStateFlow(new bim(0));
    public final MutableLiveData<Integer> S = new MutableLiveData<>();
    public final MutableLiveData<Integer> T = new MutableLiveData<>();
    public final MutableLiveData<Boolean> V = new MutableLiveData<>();
    public final MutableLiveData<Boolean> W = new MutableLiveData<>();
    public final Lazy X = LazyKt.lazy(s.INSTANCE);
    public final ConcurrentHashMap<Integer, Boolean> Y = new ConcurrentHashMap<>();
    public final t3g Z = new t3g(this);
    public final Lazy a0 = LazyKt.lazy(new d(this));

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<MutableStateFlow<Pair<? extends twc, ? extends twc>>> {
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoMenuControlViewModel photoMenuControlViewModel) {
            super(0);
            this.this$0 = photoMenuControlViewModel;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.MutableStateFlow<kotlin.Pair<com.oplus.aiunit.vision.twc, com.oplus.aiunit.vision.twc>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final MutableStateFlow<Pair<? extends twc, ? extends twc>> invoke() {
            twc twc = this.this$0.c.S().f.b.getValue().c;
            return StateFlowKt.MutableStateFlow(new Pair(twc, twc));
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$it = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] configListener, config=" + this.$it;
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_enable_menu_inflate_postpone", false, 6));
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Observer<d4l>> {
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        /* compiled from: PhotoMenuControlViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ d4l $isSupportSelfSplitting;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(d4l d4l) {
                super(0);
                this.$isSupportSelfSplitting = d4l;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[subscribeStatesFromViewModel] isSupportSelfSplitting changed: " + this.$isSupportSelfSplitting;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoMenuControlViewModel photoMenuControlViewModel) {
            super(0);
            this.this$0 = photoMenuControlViewModel;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(PhotoMenuControlViewModel photoMenuControlViewModel, d4l d4l) {
            Boolean bool;
            Intrinsics.checkNotNullParameter(photoMenuControlViewModel, "this$0");
            kg8.c("PhotoMenuControlViewModel", 3, new a(d4l));
            MutableStateFlow<uwc> mutableStateFlow = photoMenuControlViewModel.P;
            uwc value = mutableStateFlow.getValue();
            if (d4l != null) {
                bool = Boolean.valueOf(d4l.b);
            } else {
                bool = null;
            }
            mutableStateFlow.tryEmit(uwc.b(value, null, null, null, null, null, null, null, null, null, null, bool, null, null, null, null, null, 0, 130047));
        }

        @Override // kotlin.jvm.functions.Function0
        public final Observer<d4l> invoke() {
            return new hqf(this.this$0, 1);
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<gbg> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gbg invoke() {
            return new gbg();
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<int[]> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            return new int[]{R$id.action_image_quality_enhance, R$id.action_ai_repair_deblur, R$id.action_ai_repair_dereflection, R$id.action_google_pass_scan, R$id.action_ai_best_take, R$id.action_ai_lighting};
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$onResume$1", f = "PhotoMenuControlViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PhotoMenuControlViewModel photoMenuControlViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = photoMenuControlViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean bool;
            boolean booleanValue;
            Boolean bool2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                fde.f4089a.getClass();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Lazy lazy = y11.f.y;
                boolean z = false;
                if (voe.h(context, (String) lazy.getValue())) {
                    try {
                        Result.Companion companion = Result.Companion;
                        Bundle c = voe.c((String) lazy.getValue());
                        if (c != null) {
                            z = c.getBoolean("com.heytap.yoli.album");
                        }
                        bool = Result.m99constructorimpl(Boolean.valueOf(z));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        bool = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m102exceptionOrNullimpl(bool) != null) {
                        kg8.H("OpenInSystemPlayerHelper", 3, ede.INSTANCE);
                    }
                    Boolean bool3 = Boolean.FALSE;
                    if (Result.m105isFailureimpl(bool)) {
                        bool = bool3;
                    }
                    booleanValue = ((Boolean) bool).booleanValue();
                } else {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        Bundle c2 = voe.c((String) y11.f.z.getValue());
                        if (c2 != null) {
                            z = c2.getBoolean("com.coloros.video.album");
                        }
                        bool2 = Result.m99constructorimpl(Boolean.valueOf(z));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        bool2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m102exceptionOrNullimpl(bool2) != null) {
                        kg8.H("OpenInSystemPlayerHelper", 3, cde.INSTANCE);
                    }
                    Boolean bool4 = Boolean.FALSE;
                    if (Result.m105isFailureimpl(bool2)) {
                        bool2 = bool4;
                    }
                    booleanValue = ((Boolean) bool2).booleanValue();
                }
                PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
                if (booleanValue != photoMenuControlViewModel.p) {
                    photoMenuControlViewModel.p = booleanValue;
                    MutableStateFlow<uwc> mutableStateFlow = photoMenuControlViewModel.P;
                    mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, null, null, Boxing.boxBoolean(booleanValue), null, null, null, null, null, null, null, null, null, null, null, null, 0, 131063));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<yrf> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final yrf invoke() {
            return new yrf();
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMenuFlow] focusSlot is not valid";
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function1<Bundle, Bundle> {
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(PhotoMenuControlViewModel photoMenuControlViewModel) {
            super(1);
            this.this$0 = photoMenuControlViewModel;
        }

        /* JADX WARNING: Removed duplicated region for block: B:129:0x019b A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final android.os.Bundle invoke(android.os.Bundle r19) {
            /*
            // Method dump skipped, instructions count: 864
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel.j.invoke(android.os.Bundle):android.os.Bundle");
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[registerModuleCallbacks] callback <PHOTO_STATE_AND_CALLBACK_FUNCTION> has registered.";
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14620a;

        public l(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14620a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14620a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14620a;
        }

        public final int hashCode() {
            return this.f14620a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14620a.invoke(obj);
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bq4.e("is_support_dolby_decode", false, 6) && bq4.e("is_support_dolby_encode", false, 6)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<Boolean> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_gif_synthesis", false, 6));
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(PhotoMenuControlViewModel photoMenuControlViewModel) {
            super(0);
            this.this$0 = photoMenuControlViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            lba n = this.this$0.n();
            return Boolean.valueOf(n != null ? n.T6() : false);
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<Boolean> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_support_hlg_encode", false, 6));
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<int[]> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            return new int[]{R$id.action_group_photo, R$id.action_olive_photo, R$id.action_portrait_blur, R$id.action_aiidphoto, R$id.action_cshot, R$id.action_enhancetext, R$id.action_getvideoframe};
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSuppress;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z) {
            super(0);
            this.$isSuppress = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[suppressMenuIconShow] isSuppress = " + this.$isSuppress;
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<int[]> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            return new int[]{R$id.action_details};
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMenuControlViewModel(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.c = photoViewModel;
        MutableStateFlow<uwc> MutableStateFlow = StateFlowKt.MutableStateFlow(new uwc(0));
        this.P = MutableStateFlow;
        this.Q = new PhotoMenuControlViewModel$special$$inlined$filter$1(MutableStateFlow);
    }

    public static final a h(PhotoMenuControlViewModel photoMenuControlViewModel, int i2) {
        photoMenuControlViewModel.getClass();
        return new a(i2, true, true, false, false, photoMenuControlViewModel.x(i2, null, null, null), e.b.f14623a, new Rect(), false);
    }

    public static final a i(PhotoMenuControlViewModel photoMenuControlViewModel, int i2) {
        return new a(i2, photoMenuControlViewModel.k.c.contains(Integer.valueOf(i2)), photoMenuControlViewModel.w(i2, null), false, false, photoMenuControlViewModel.x(i2, null, null, null), e.b.f14623a, new Rect(), false);
    }

    public static /* synthetic */ void v(PhotoMenuControlViewModel photoMenuControlViewModel, int i2, boolean z, Bundle bundle, int i3) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            bundle = null;
        }
        photoMenuControlViewModel.u(i2, bundle, z);
    }

    public final void A(LinkedHashMap linkedHashMap) {
        if (this.o) {
            for (int i2 : (int[]) this.m.getValue()) {
                linkedHashMap.remove(Integer.valueOf(i2));
            }
        }
    }

    public final void B(boolean z) {
        this.o = z;
        kg8.c("PhotoMenuControlViewModel", 3, new r(z));
        MutableStateFlow<uwc> mutableStateFlow = this.P;
        mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(this.o), null, null, null, null, 0, 129023));
    }

    public final void j(boolean z) {
        bd2.f(this.W, Boolean.valueOf(z));
    }

    public final void m(boolean z) {
        bd2.f(this.V, Boolean.valueOf(z));
    }

    public final lba n() {
        GalleryApplication galleryApplication;
        if (this.g == null) {
            Context applicationContext = this.c.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(lba.class);
            }
            lba lba = (lba) autoCloseable;
            if (lba == null) {
                kg8.x("PhotoMenuControlViewModel", 3, z4g.INSTANCE);
            }
            this.g = lba;
        }
        return this.g;
    }

    public final pda o() {
        GalleryApplication galleryApplication;
        if (this.f == null) {
            Context applicationContext = this.c.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pda.class);
            }
            pda pda = (pda) autoCloseable;
            if (pda == null) {
                kg8.x("PhotoMenuControlViewModel", 3, a5g.INSTANCE);
            }
            this.f = pda;
        }
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new s5g(this, null), 3, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, null, null, new u5g(this, null), 3, null);
        Job unused3 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new x5g(this, null), 2, null);
        PhotoViewModel photoViewModel = this.c;
        photoViewModel.J().f.observeForever(new l(e6g.INSTANCE));
        photoViewModel.J().i.observeForever(new l(new f6g(this)));
        photoViewModel.D().g.observeForever(new l(new g6g(this)));
        photoViewModel.V().d.observeForever(new l(new h6g(this)));
        Job unused4 = BuildersKt__Builders_commonKt.launch$default(this, tfj.b(Dispatchers.INSTANCE), null, new j6g(this, null), 2, null);
        photoViewModel.J().h.observeForever(new l(new k6g(this)));
        photoViewModel.P().h().e.observeForever(new l(new l6g(this)));
        photoViewModel.P().i().c.observeForever(new l(new m6g(this)));
        photoViewModel.P().h().d.observeForever(new l(new y5g(this)));
        photoViewModel.M().j.observeForever(new l(new z5g(this)));
        ((jlg) photoViewModel.S().i0.getValue()).f5947a.observeForever((Observer) this.a0.getValue());
        photoViewModel.S().T.observeForever(new l(new a6g(this)));
        photoViewModel.U().h.observeForever(new l(new b6g(this)));
        photoViewModel.T().n.observeForever(new l(new c6g(this)));
        photoViewModel.I().l.observeForever(new l(new d6g(this)));
        t3g t3g = this.Z;
        bq4.j("ai_eliminate_has_used", t3g);
        bq4.j("first_using_restrict_watermark_tag", t3g);
        LinkedHashSet<Number> linkedHashSet = this.i;
        if (!linkedHashSet.isEmpty()) {
            for (Number number : linkedHashSet) {
                int intValue = number.intValue();
                kg8.G(3, "PhotoMenuControlViewModel", "execute rule action = " + intValue);
            }
            linkedHashSet.clear();
        }
        k9g k9g = this.j;
        if (k9g != null) {
            kg8.e("PhotoMenuExecutor", "[onCreate]", null);
            for (j3g j3g : k9g.c) {
                j3g.getClass();
            }
        }
        z();
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        k9g k9g = this.j;
        if (k9g != null) {
            kg8.e("PhotoMenuExecutor", "[onDestroy]", null);
            for (j3g j3g : k9g.c) {
                j3g.l();
            }
        }
        this.j = null;
        mc9.g.e = null;
        t3g t3g = this.Z;
        bq4.k("ai_eliminate_has_used", t3g);
        bq4.k("first_using_restrict_watermark_tag", t3g);
        ((jlg) this.c.S().i0.getValue()).f5947a.removeObserver((Observer) this.a0.getValue());
        yla yla = this.e;
        if (yla != null) {
            yla.close();
        }
        pda pda = this.f;
        if (pda != null) {
            pda.close();
        }
        lba lba = this.g;
        if (lba != null) {
            lba.close();
        }
        this.e = null;
        this.f = null;
        this.g = null;
        ConcurrentHashMap<Integer, Boolean> concurrentHashMap = this.Y;
        int size = concurrentHashMap.size();
        concurrentHashMap.clear();
        kg8.c("PhotoMenuControlViewModel", 3, new v4g(size));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onResume() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new g(this, null), 3, null);
        z();
        String str = this.A;
        if (str != null) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, null, null, new d5g(str, this, null), 3, null);
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStart() {
        k9g k9g = this.j;
        if (k9g != null) {
            kg8.e("PhotoMenuExecutor", "[onStart]", null);
            for (j3g j3g : k9g.c) {
                j3g.getClass();
            }
        }
        mc9.g.e = new w4g(this);
        pda o2 = o();
        if (o2 != null) {
            o2.k2("PHOTO_STATE_AND_CALLBACK_FUNCTION");
        }
        z();
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStop() {
        k9g k9g = this.j;
        if (k9g != null) {
            kg8.e("PhotoMenuExecutor", "[onStop]", null);
            for (j3g j3g : k9g.c) {
                j3g.n();
            }
        }
        pda o2 = o();
        if (o2 != null) {
            o2.k2("PHOTO_STATE_AND_CALLBACK_FUNCTION");
        }
        ConcurrentHashMap<Integer, Boolean> concurrentHashMap = this.Y;
        int size = concurrentHashMap.size();
        concurrentHashMap.clear();
        kg8.c("PhotoMenuControlViewModel", 3, new v4g(size));
    }

    public final StateFlow<qxc> p() {
        return FlowKt.asStateFlow(this.r);
    }

    public final MutableStateFlow<Pair<twc, twc>> q() {
        return (MutableStateFlow) this.G.getValue();
    }

    public final Boolean r() {
        return (Boolean) ((LiveData) this.c.S().l.getValue()).getValue();
    }

    public final boolean t() {
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value != null) {
            return value.w;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:65:0x015e, code lost:
        if (r8.getBoolean("key_menu_unlock_screen") == true) goto L_0x0160;
     */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x017f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(int r28, android.os.Bundle r29, boolean r30) {
        /*
        // Method dump skipped, instructions count: 459
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel.u(int, android.os.Bundle, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004e, code lost:
        if (r4 == false) goto L_0x00c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009d, code lost:
        if (r0.U().p() == false) goto L_0x00c2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean w(int r5, com.oplus.aiunit.vision.qlc r6) {
        /*
            r4 = this;
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r4.c
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r1 = r0.S()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.pagemanagement.a> r1 = r1.T
            java.lang.Object r1 = r1.getValue()
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.a r1 = (com.oplus.gallery.photo_page.viewmodel.pagemanagement.a) r1
            r2 = 0
            if (r1 == 0) goto L_0x0018
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.a$g r3 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.a.g.b
            boolean r1 = r1.a(r3)
            goto L_0x0019
        L_0x0018:
            r1 = r2
        L_0x0019:
            if (r1 != 0) goto L_0x00c8
            java.util.LinkedHashSet r4 = r4.i
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            boolean r4 = r4.contains(r1)
            if (r4 != 0) goto L_0x00c8
            int r4 = com.oplus.gallery.photo_page.R$id.action_edit
            r1 = 1
            if (r5 != r4) goto L_0x002d
            goto L_0x0031
        L_0x002d:
            int r4 = com.oplus.gallery.photo_page.R$id.action_more
            if (r5 != r4) goto L_0x0033
        L_0x0031:
            r4 = r1
            goto L_0x0034
        L_0x0033:
            r4 = r2
        L_0x0034:
            if (r4 == 0) goto L_0x0052
            com.oplus.aiunit.vision.nig r4 = r0.P()
            com.oplus.aiunit.vision.sig r4 = r4.h()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r4 = r4.f
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 != 0) goto L_0x004a
            r4 = r2
            goto L_0x004e
        L_0x004a:
            boolean r4 = r4.booleanValue()
        L_0x004e:
            if (r4 != 0) goto L_0x00c2
            goto L_0x00c4
        L_0x0052:
            int r4 = com.oplus.gallery.photo_page.R$id.action_getvideoframe
            if (r5 != r4) goto L_0x00a0
            com.oplus.aiunit.vision.nig r4 = r0.P()
            com.oplus.aiunit.vision.sig r4 = r4.h()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r4 = r4.f
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 != 0) goto L_0x006a
            r4 = r2
            goto L_0x006e
        L_0x006a:
            boolean r4 = r4.booleanValue()
        L_0x006e:
            if (r4 != 0) goto L_0x00c2
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r4 = r0.S()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.pagemanagement.a> r4 = r4.T
            java.lang.Object r4 = r4.getValue()
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.a r4 = (com.oplus.gallery.photo_page.viewmodel.pagemanagement.a) r4
            if (r4 == 0) goto L_0x0085
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.a$k r5 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.a.k.b
            boolean r4 = r4.a(r5)
            goto L_0x0086
        L_0x0085:
            r4 = r2
        L_0x0086:
            if (r4 != 0) goto L_0x00c2
            if (r6 == 0) goto L_0x0092
            boolean r4 = com.oplus.aiunit.vision.vlc.s(r6)
            if (r4 != r1) goto L_0x0092
            r4 = r1
            goto L_0x0093
        L_0x0092:
            r4 = r2
        L_0x0093:
            if (r4 == 0) goto L_0x00c4
            com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel r4 = r0.U()
            boolean r4 = r4.p()
            if (r4 == 0) goto L_0x00c2
            goto L_0x00c4
        L_0x00a0:
            int r4 = com.oplus.gallery.photo_page.R$id.action_group_photo
            if (r5 != r4) goto L_0x00ab
            com.oplus.aiunit.vision.mc9 r4 = com.oplus.aiunit.vision.mc9.g
            boolean r4 = r4.f
            if (r4 != 0) goto L_0x00c2
            goto L_0x00c4
        L_0x00ab:
            int r4 = com.oplus.gallery.photo_page.R$id.action_olive_photo
            if (r5 != r4) goto L_0x00c4
            com.oplus.aiunit.vision.brf r4 = r0.I()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r4 = r4.l
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L_0x00c2
            goto L_0x00c4
        L_0x00c2:
            r4 = r2
            goto L_0x00c5
        L_0x00c4:
            r4 = r1
        L_0x00c5:
            if (r4 == 0) goto L_0x00c8
            r2 = r1
        L_0x00c8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel.w(int, com.oplus.aiunit.vision.qlc):boolean");
    }

    public final ywc x(int i2, Long l2, qlc qlc, axc axc) {
        ywc ywc;
        Object[] objArr;
        ywc ywc2;
        if (i2 == R$id.action_gallery) {
            return new ywc.c(R$drawable.photopage_ic_menu_gallery_selector, R$drawable.photopage_ic_menu_gallery_selector_light);
        }
        if (i2 == R$id.action_screencast) {
            return new ywc.c(R$drawable.photopage_ic_menu_screencast_selector, R$drawable.photopage_ic_menu_screencast_selector_light);
        }
        if (qlc != null) {
            boolean z = false;
            if (l2 == null || l2.longValue() != 8192) {
                PhotoViewModel photoViewModel = this.c;
                if (l2 != null && l2.longValue() == 281474976710656L) {
                    if (photoViewModel.V().m(qlc)) {
                        return ebg.a(i2, 1);
                    }
                    return ebg.a(i2, 0);
                } else if (l2 != null && l2.longValue() == 1024) {
                    boolean areEqual = Intrinsics.areEqual(photoViewModel.I().l.getValue(), Boolean.TRUE);
                    Intrinsics.checkNotNullExpressionValue(qlc.b.toString(), "toString(...)");
                    rc8 rc8 = this.U;
                    if (rc8 == null) {
                        kg8.b("PhotoMenuControlViewModel", 3, "[isHasRecommended], funcDetectInfo isNull");
                    } else {
                        List<FuncItem> list = rc8.c;
                        if (list.isEmpty()) {
                            kg8.b("PhotoMenuControlViewModel", 3, "[isHasRecommended], funcItems isEmpty");
                        } else {
                            Intrinsics.checkNotNullParameter(list, "funcItems");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                FuncItem funcItem = (FuncItem) obj;
                                if ((funcItem instanceof FuncItem.i) || (funcItem instanceof FuncItem.m) || (funcItem instanceof FuncItem.e)) {
                                    objArr = null;
                                } else {
                                    objArr = 1;
                                }
                                if (objArr != null) {
                                    arrayList.add(obj);
                                }
                            }
                            z = !arrayList.isEmpty();
                        }
                    }
                    if (z) {
                        boolean z2 = areEqual ? 1 : 0;
                        char c2 = areEqual ? 1 : 0;
                        areEqual = z2 | true;
                    }
                    int i3 = areEqual ? 1 : 0;
                    int i4 = areEqual ? 1 : 0;
                    int i5 = areEqual ? 1 : 0;
                    return ebg.a(i2, i3);
                } else if (axc == null || (ywc = axc.f) == null) {
                    return ywc.b.f12747a;
                } else {
                    return ywc;
                }
            } else if (((yrf) this.q.getValue()).a(qlc)) {
                return ebg.a(i2, 1);
            } else {
                return ebg.a(i2, 0);
            }
        } else if (axc == null || (ywc2 = axc.f) == null) {
            return ywc.b.f12747a;
        } else {
            return ywc2;
        }
    }

    public final ywc y(int i2) {
        axc axc = (axc) ((gbg) this.h.getValue()).f4509a.get(Integer.valueOf(i2));
        if (axc != null) {
            return axc.f;
        }
        return null;
    }

    public final void z() {
        pda o2 = o();
        if (o2 != null) {
            pda.a.b(o2, "PHOTO_STATE_AND_CALLBACK_FUNCTION", false, false, new j(this), 6);
            kg8.c("PhotoMenuControlViewModel", 3, k.INSTANCE);
        }
    }
}
