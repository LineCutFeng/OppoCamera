package com.oplus.gallery.sharepage.viewmodel;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.DiffUtil;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.bpj;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.co7;
import com.oplus.aiunit.vision.cpj;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.i7k;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jce;
import com.oplus.aiunit.vision.jsj;
import com.oplus.aiunit.vision.k6k;
import com.oplus.aiunit.vision.k9k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.l26;
import com.oplus.aiunit.vision.l9k;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.mp1;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.pi;
import com.oplus.aiunit.vision.q6k;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qqm;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rpj;
import com.oplus.aiunit.vision.s7k;
import com.oplus.aiunit.vision.spj;
import com.oplus.aiunit.vision.swi;
import com.oplus.aiunit.vision.t7k;
import com.oplus.aiunit.vision.tcd;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tj5;
import com.oplus.aiunit.vision.tpj;
import com.oplus.aiunit.vision.twi;
import com.oplus.aiunit.vision.u7k;
import com.oplus.aiunit.vision.ukk;
import com.oplus.aiunit.vision.uue;
import com.oplus.aiunit.vision.uwi;
import com.oplus.aiunit.vision.v7k;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vh0;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.w7k;
import com.oplus.aiunit.vision.wv7;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.y18;
import com.oplus.aiunit.vision.y3b;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.ypc;
import com.oplus.aiunit.vision.yv7;
import com.oplus.aiunit.vision.z7k;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.local.set.d;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.gallery.sharepage.GalleryShareInnerActivity;
import com.oplus.gallery.sharepage.R$plurals;
import com.oplus.gallery.sharepage.R$string;
import com.oplus.shortcuts.chooser.SelectableTargetInfo;
import com.oplus.shortcuts.chooser.TargetInfo;
import com.oplus.wrapper.os.UserHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import org.apache.commons.io.IOUtils;

/* compiled from: ShareInnerViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0007B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Lcom/oplus/aiunit/vision/ypc$a;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", com.baidu.mapauto.auth.net.a.b, "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareInnerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1262:1\n1#2:1263\n1855#3,2:1264\n1855#3,2:1266\n1855#3:1268\n1864#3,3:1269\n1856#3:1272\n*S KotlinDebug\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel\n*L\n431#1:1264,2\n773#1:1266,2\n1222#1:1268\n1225#1:1269,3\n1222#1:1272\n*E\n"})
/* loaded from: classes10.dex */
public final class ShareInnerViewModel extends AlbumViewModel implements ypc.a {
    public static final /* synthetic */ int h0 = 0;
    public Function1<? super Set<fue>, Unit> E;
    public fue F;
    public boolean H;
    public Intent O;
    public TrackCallerEntry P;
    public ResolveInfo Q;
    public TargetInfo R;
    public boolean V;
    public final MutableLiveData<Pair<Intent, Bundle>> W;
    public final MutableLiveData X;
    public boolean Y;
    public final String u = "Share";
    public fu1<qlc, vbb> v = new fu1<>(new vbb[16], new obb[32], -1, -1, 4, 8, 2, new vei(-1, -1), new vei(-1, -1), new vei(-1, -1), -1);
    public final MutableLiveData<Boolean> w = new MutableLiveData<>();
    public final MutableLiveData<Boolean> x = new MutableLiveData<>();
    public final MutableLiveData<Boolean> y = new MutableLiveData<>();
    public final Lazy z = LazyKt.lazy(new u(this));
    public final Lazy A = LazyKt.lazy(new c(this));
    public final MutableLiveData<jsj> B = new MutableLiveData<>();
    public final MutableLiveData<lsj<fue>> C = new MutableLiveData<>();
    public final MutableLiveData<Integer> D = new MutableLiveData<>();
    public int G = -1;
    public final rpj S = new rpj(this, getSession());
    public final jce T = new jce(this, getSession());
    public final MutableLiveData<ukk> U = new MutableLiveData<>();
    public final ArrayList Z = new ArrayList();
    public final LinkedHashMap<String, l26> a0 = new LinkedHashMap<>();
    public final ArrayList b0 = new ArrayList();
    public final ArrayList c0 = new ArrayList();
    public final ArrayList d0 = new ArrayList();
    public final ArrayList e0 = new ArrayList();
    public final MutableLiveData<i7k> f0 = new MutableLiveData<>();
    public boolean g0 = true;

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static abstract class a extends vh0 {
        public static final obb<qlc> t = new obb<>(0);

        /* compiled from: ShareInnerViewModel.kt */
        /* renamed from: com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C1010a extends BaseReloadTask.DiffCallback<qlc> {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1010a(ArrayList arrayList, ArrayList arrayList2) {
                super(arrayList, arrayList2);
                Intrinsics.checkNotNullParameter(arrayList, "oldList");
                Intrinsics.checkNotNullParameter(arrayList2, "newList");
            }

            @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask.DiffCallback, com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                if (((obb) this.f13730a.get(i)).b == 0 || super.areItemsTheSame(i, i2)) {
                    return true;
                }
                return false;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, fu1<qlc, vbb> fu1, boolean z, BaseReloadTask.a<qlc, vbb> aVar2, int i) {
            super(aVar, fu1, z, aVar2, i);
            Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
            Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
            Intrinsics.checkNotNullParameter(aVar2, "reloadCallback");
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
        public final DiffUtil.Callback v(ArrayList arrayList, ArrayList arrayList2) {
            Intrinsics.checkNotNullParameter(arrayList, "oldList");
            Intrinsics.checkNotNullParameter(arrayList2, "newList");
            return new C1010a(arrayList, arrayList2);
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
        public final obb w() {
            return t;
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends a {
        public final String u;
        public final ShareInnerViewModel v;
        public final String w;
        public final /* synthetic */ ShareInnerViewModel x;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ShareInnerViewModel shareInnerViewModel, com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, String str, fu1<qlc, vbb> fu1, boolean z, int i) {
            super(aVar, fu1, z, shareInnerViewModel, i);
            this.x = shareInnerViewModel;
            this.u = shareInnerViewModel.getTaskConfigStrategy().e(aVar.getModelType());
            this.v = shareInnerViewModel;
            this.w = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.w;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.v;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.u;
        }

        @Override // com.oplus.aiunit.vision.vh0
        public final vbb x(int i, qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return this.x.D(i, qlc);
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<tj5> {
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ShareInnerViewModel shareInnerViewModel) {
            super(0);
            this.this$0 = shareInnerViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final tj5 invoke() {
            return new tj5(this.this$0);
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadOriginalPhoto] SelectedItems is no data , return!";
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class e implements y18 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Activity f15490a;
        public final /* synthetic */ ShareInnerViewModel b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ Function1<Set<fue>, Unit> d;
        public final /* synthetic */ Set<fue> e;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Set<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Activity activity, ShareInnerViewModel shareInnerViewModel, boolean z, Function1<? super Set<fue>, Unit> function1, Set<fue> set) {
            this.f15490a = activity;
            this.b = shareInnerViewModel;
            this.c = z;
            this.d = function1;
            this.e = set;
        }

        @Override // com.oplus.aiunit.vision.y18
        public final void a(int i, String str, boolean z) {
            boolean z2;
            kg8.c("ShareInnerViewModel", 3, new a(z, i, str));
            if (z) {
                Activity activity = this.f15490a;
                if (((BaseActivity) activity).isFinishing() || ((BaseActivity) activity).isDestroyed()) {
                    kg8.H("ShareInnerViewModel", 3, b.INSTANCE);
                    return;
                }
                int i2 = ShareInnerViewModel.h0;
                ShareInnerViewModel shareInnerViewModel = this.b;
                qqm qqm = new qqm(activity, shareInnerViewModel.getSession(), TransformMode.APP_CACHE);
                qqm.c(TransformType.HEIF);
                qqm.c(TransformType.HDR_VIDEO);
                qqm.c(TransformType.OLIVE);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new bpj(null), 2, null);
                boolean z3 = true;
                if (i == 200) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != 304 || !this.c) {
                    z3 = false;
                }
                Function1<Set<fue>, Unit> function1 = this.d;
                if (z2 || z3) {
                    shareInnerViewModel.E = function1;
                    shareInnerViewModel.Y().a(z3);
                    return;
                }
                fw4.b(ViewModelKt.getViewModelScope(shareInnerViewModel), new c(function1, this.e));
            }
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Activity $localActivity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Activity activity) {
            super(0);
            this.$localActivity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadOriginalPhoto] canceled : lifecycle.currentState = " + ((BaseActivity) this.$localActivity).getLifecycle().getCurrentState();
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Activity $localActivity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Activity activity) {
            super(0);
            this.$localActivity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadOriginalPhoto] execute : lifecycle.currentState = " + ((BaseActivity) this.$localActivity).getLifecycle().getCurrentState();
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ ActivityInfo $activityInfo;
        final /* synthetic */ boolean $canShareToZoomWindow;
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ActivityInfo activityInfo, boolean z, ShareInnerViewModel shareInnerViewModel) {
            super(0);
            this.$activityInfo = activityInfo;
            this.$canShareToZoomWindow = z;
            this.this$0 = shareInnerViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[handleShareAction]: activityInfo = ");
            sb.append(this.$activityInfo);
            sb.append(", canShareToZoomWindow = ");
            sb.append(this.$canShareToZoomWindow);
            sb.append(", intent = ");
            sb.append(this.this$0.O);
            sb.append(", intent.extras = ");
            Intent intent = this.this$0.O;
            sb.append(intent != null ? intent.getExtras() : null);
            return sb.toString();
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canShareToZoomWindow;
        final /* synthetic */ String $packageName;
        final /* synthetic */ Intent $targetIntent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z, Intent intent) {
            super(0);
            this.$packageName = str;
            this.$canShareToZoomWindow = z;
            this.$targetIntent = intent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[handleShareActionDirectShare]: packageName = ");
            sb.append(this.$packageName);
            sb.append(", canShareToZoomWindow = ");
            sb.append(this.$canShareToZoomWindow);
            sb.append(", intent = ");
            sb.append(this.$targetIntent);
            sb.append(", intent.extras = ");
            Intent intent = this.$targetIntent;
            sb.append(intent != null ? intent.getExtras() : null);
            return sb.toString();
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initData] albumModel is null";
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initData] selectionData is null";
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[onHandleShare]: position= "), this.$position, " is out index");
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ Set<fue> $selectedItems;
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Set<fue> set, ShareInnerViewModel shareInnerViewModel) {
            super(0);
            this.$selectedItems = set;
            this.this$0 = shareInnerViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onHandleShare]: selectedItems ");
            Set<fue> set = this.$selectedItems;
            Bundle bundle = null;
            sb.append(set != null ? Integer.valueOf(set.size()) : null);
            sb.append(", intentextras :");
            Intent intent = this.this$0.O;
            if (intent != null) {
                bundle = intent.getExtras();
            }
            sb.append(bundle);
            return sb.toString();
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ Set<fue> $selectedItems;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Set<fue> set, String str) {
            super(0);
            this.$selectedItems = set;
            this.$packageName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onHandleShare]: selectedItems ");
            Set<fue> set = this.$selectedItems;
            sb.append(set != null ? Integer.valueOf(set.size()) : null);
            sb.append(",resolvePackageName:");
            sb.append(this.$packageName);
            return sb.toString();
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$onHandleShare$5", f = "ShareInnerViewModel.kt", i = {}, l = {614}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ int $position;
        final /* synthetic */ ResolveInfo $resolveInfo;
        final /* synthetic */ Set<fue> $selectedItems;
        int label;
        final /* synthetic */ ShareInnerViewModel this$0;

        /* compiled from: ShareInnerViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onHandleShare] handle intercept";
            }
        }

        /* compiled from: ShareInnerViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$onHandleShare$5$2", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ BaseActivity $activity;
            final /* synthetic */ int $position;
            final /* synthetic */ ResolveInfo $resolveInfo;
            final /* synthetic */ Set<fue> $selectedItems;
            int label;
            final /* synthetic */ ShareInnerViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ShareInnerViewModel shareInnerViewModel, BaseActivity baseActivity, int i, ResolveInfo resolveInfo, Set<fue> set, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = shareInnerViewModel;
                this.$activity = baseActivity;
                this.$position = i;
                this.$resolveInfo = resolveInfo;
                this.$selectedItems = set;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$activity, this.$position, this.$resolveInfo, this.$selectedItems, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShareInnerViewModel shareInnerViewModel = this.this$0;
                    BaseActivity baseActivity = this.$activity;
                    int i = this.$position;
                    ResolveInfo resolveInfo = this.$resolveInfo;
                    Set<fue> set = this.$selectedItems;
                    int i2 = ShareInnerViewModel.h0;
                    shareInnerViewModel.f0(baseActivity, i, resolveInfo, set);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(ShareInnerViewModel shareInnerViewModel, ResolveInfo resolveInfo, BaseActivity baseActivity, int i, Set<fue> set, Continuation<? super o> continuation) {
            super(2, continuation);
            this.this$0 = shareInnerViewModel;
            this.$resolveInfo = resolveInfo;
            this.$activity = baseActivity;
            this.$position = i;
            this.$selectedItems = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.this$0, this.$resolveInfo, this.$activity, this.$position, this.$selectedItems, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShareInnerViewModel shareInnerViewModel = this.this$0;
                ResolveInfo resolveInfo = this.$resolveInfo;
                int i2 = ShareInnerViewModel.h0;
                shareInnerViewModel.getClass();
                if (resolveInfo != null) {
                    ArrayList arrayList = new ArrayList();
                    for (fue fue : shareInnerViewModel.getSelectedItems()) {
                        MediaObject g = j45.g(fue);
                        if (g instanceof qlc) {
                            String w = ((qlc) g).w();
                            if (!TextUtils.isEmpty(w)) {
                                arrayList.add(w);
                            }
                        }
                    }
                    z = e01.l().l(resolveInfo, arrayList);
                } else {
                    z = false;
                }
                if (z) {
                    kg8.H("ShareInnerViewModel", 3, a.INSTANCE);
                    return Unit.INSTANCE;
                }
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                b bVar = new b(this.this$0, this.$activity, this.$position, this.$resolveInfo, this.$selectedItems, null);
                this.label = 1;
                if (BuildersKt.withContext(immediate, bVar, this) == coroutine_suspended) {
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
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onHandleShare:no share album:";
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ ResolveInfo $resolveInfo;
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(ShareInnerViewModel shareInnerViewModel, BaseActivity baseActivity, ResolveInfo resolveInfo) {
            super(1);
            this.this$0 = shareInnerViewModel;
            this.$activity = baseActivity;
            this.$resolveInfo = resolveInfo;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.a0(this.$activity, this.$resolveInfo);
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(ShareInnerViewModel shareInnerViewModel) {
            super(0);
            this.this$0 = shareInnerViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onHandleShareOther:isEraseAnyPrivacyInfo:" + this.this$0.O;
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onHandleShareOther:isConvertAnyFormat";
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(ShareInnerViewModel shareInnerViewModel) {
            super(0);
            this.this$0 = shareInnerViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onHandleShareOther:other::" + this.this$0.O;
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<swi> {
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(ShareInnerViewModel shareInnerViewModel) {
            super(0);
            this.this$0 = shareInnerViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final swi invoke() {
            return new swi(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ShareInnerViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Pair<Intent, Bundle>> mutableLiveData = new MutableLiveData<>();
        this.W = mutableLiveData;
        this.X = mutableLiveData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    public final vbb D(int i2, qlc qlc) {
        co7 co7;
        qwb l0;
        fue fue;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        vbb D = super.D(i2, qlc);
        if (qlc instanceof co7) {
            co7 = (co7) qlc;
        } else {
            co7 = null;
        }
        if (!(co7 == null || (l0 = co7.l0()) == null || (fue = l0.b) == null)) {
            Intrinsics.checkNotNull(fue);
            String fue2 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            D.setId(fue2);
            D.e.put("isSelected", Boolean.valueOf(this.m.i(fue)));
        }
        return D;
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final void M0() {
        this.w.postValue(Boolean.TRUE);
    }

    public final void W() {
        this.d0.clear();
        this.e0.clear();
        this.b0.clear();
        this.c0.clear();
        this.a0.clear();
        this.Z.clear();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final void X(Activity activity, Function1<? super Set<fue>, Unit> function1) {
        qwb qwb;
        boolean z;
        boolean z2;
        if (activity instanceof BaseActivity) {
            Set<fue> selectedItems = getSelectedItems();
            if (selectedItems.isEmpty()) {
                kg8.H("ShareInnerViewModel", 3, d.INSTANCE);
                return;
            }
            Iterator<T> it = selectedItems.iterator();
            while (true) {
                qwb = null;
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                MediaObject f2 = ((fue) next).f();
                if (f2 instanceof qwb) {
                    qwb = (qwb) f2;
                }
                if (qwb == null || qwb.F() != 0) {
                    z2 = false;
                    continue;
                } else {
                    z2 = true;
                    continue;
                }
                if (z2) {
                    qwb = next;
                    break;
                }
            }
            if (qwb != null) {
                z = true;
            }
            yv7 yv7 = new yv7(activity, new ArrayList(selectedItems), new e(activity, this, z, function1, selectedItems), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_SHARE);
            yv7.a();
            yv7.g = new y3b(activity);
            mp1 b2 = yv7.b();
            if (b2 != null) {
                wv7.c(b2);
                Lifecycle lifecycle = ((BaseActivity) activity).getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                Intrinsics.checkNotNullParameter(b2, "<this>");
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b2));
                kg8.c("ShareInnerViewModel", 3, new g(activity));
            }
        }
    }

    public final swi Y() {
        return (swi) this.z.getValue();
    }

    public final Intent Z() {
        return this.O;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v25, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v30, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a2  */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r13, android.content.pm.ResolveInfo r14) {
        /*
        // Method dump skipped, instructions count: 327
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel.a0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, android.content.pm.ResolveInfo):void");
    }

    @MainThread
    public final void b0(BaseActivity baseActivity, TargetInfo targetInfo) {
        String packageName;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        if (targetInfo != null) {
            g0(getSelectedItems());
            ComponentName chooserTargetComponentName = targetInfo.getChooserTargetComponentName();
            if (chooserTargetComponentName != null && (packageName = chooserTargetComponentName.getPackageName()) != null) {
                Intent targetIntent = targetInfo.getTargetIntent();
                boolean b2 = ShareUtils.b(baseActivity, packageName);
                kg8.c("ShareInnerViewModel", 3, new i(packageName, b2, targetIntent));
                j0(baseActivity, targetInfo, b2);
                if (this.V) {
                    int i2 = GalleryShareDialog.B;
                    GalleryShareDialog.a.a(getContext());
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new w7k(this, packageName, null), 3, null);
            }
        }
    }

    @MainThread
    public final void c0(BaseActivity baseActivity) {
        boolean z;
        boolean z2;
        fue fue;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Bundle extras = baseActivity.getIntent().getExtras();
        if (extras != null) {
            String string = extras.getString("model_type");
            if (string == null || string.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            MutableLiveData<Boolean> mutableLiveData = this.w;
            if (z) {
                kg8.H("ShareInnerViewModel", 3, j.INSTANCE);
                mutableLiveData.setValue(Boolean.TRUE);
                return;
            }
            int i2 = -1;
            lsj<fue> b2 = uue.c.b(extras.getInt("key_selection_data_id", -1));
            if (b2 == null) {
                kg8.H("ShareInnerViewModel", 3, k.INSTANCE);
                mutableLiveData.setValue(Boolean.TRUE);
                return;
            }
            String string2 = extras.getString("view_data_id");
            String string3 = extras.getString("key-media-path");
            if (string3 == null || string3.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!Boolean.valueOf(!z2).booleanValue()) {
                string3 = null;
            }
            if (string3 != null) {
                fue = fue.b(string3);
            } else {
                fue = null;
            }
            this.F = fue;
            if (extras.containsKey("key-focus")) {
                i2 = extras.getInt("key-focus");
            }
            this.G = i2;
            String[] stringArray = extras.getStringArray("key_uri_array");
            Bundle a2 = yn.a("path_str", string2);
            if (stringArray != null) {
                a2.putStringArray("key_uri_array", stringArray);
            }
            if (Intrinsics.areEqual("/Local/CShotAlbum", string)) {
                int i3 = com.oplus.gallery.business_lib.model.data.local.set.d.F;
                a2.putIntegerArrayList("bucketIdList", CollectionsKt.arrayListOf(Integer.valueOf(d.b.a("/.AllCShotSet"))));
                a2.putString("bucketName", "");
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new s7k(baseActivity, this, null), 2, null);
            MutableLiveData<Boolean> mutableLiveData2 = this.y;
            mutableLiveData2.setValue(Boolean.valueOf(extras.getBoolean("order_revert", false)));
            this.P = (TrackCallerEntry) extras.getParcelable("track_caller_entry");
            this.Y = extras.getBoolean("is_show_share_delete", false);
            this.H = extras.getBoolean("from_photo_page", false);
            this.V = extras.getBoolean("is_from_external", false);
            com.oplus.gallery.framework.abilities.data.model.a<?> c2 = y45.c(a2, string);
            StringBuilder a3 = xdo.a("[initData]  viewDataId ", string2, ", modeType ", string, ", itemPath ");
            a3.append(this.F);
            a3.append(", bundle ");
            a3.append(a2);
            a3.append(", focusFromExt ");
            a3.append(this.G);
            a3.append(",  albumModel ");
            a3.append(c2);
            a3.append(", order ");
            a3.append(mutableLiveData2.getValue());
            kg8.b("ShareInnerViewModel", 3, a3.toString());
            if (this.V) {
                c2.forceDirty();
            }
            this.m.m(c2);
            enterSelectionMode(b2.f6904a);
            this.C.setValue(b2);
            setDataModel(c2);
            rpj rpj = this.S;
            rpj.getClass();
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            iwh iwh = rpj.b;
            ShareInnerViewModel shareInnerViewModel = rpj.f9568a;
            rpj.o = new cpj(baseActivity, iwh, shareInnerViewModel);
            rpj.n = new q6k(baseActivity, iwh, shareInnerViewModel.getSelectedItems(), new spj(baseActivity, rpj));
            CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(shareInnerViewModel);
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(viewModelScope, tfj.f(dispatchers), null, new tpj(rpj, null), 2, null);
            Y().a(false);
            swi Y = Y();
            Job unused3 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(Y.f10119a), tfj.f(dispatchers), null, new twi(Y, null), 2, null);
            tj5.h((tj5) this.A.getValue());
            Job unused4 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), tfj.b(dispatchers), null, new t7k(this, null), 2, null);
            if (this.Y) {
                Job unused5 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), tfj.f(dispatchers), null, new z7k(this, null), 2, null);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final BaseReloadTask<qlc, vbb> createReloadTask(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, fu1<qlc, vbb> fu1, boolean z, String str) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        b bVar = new b(this, aVar, str, fu1, z, getSpanCount());
        bVar.b = getTaskConfigStrategy().d(this, null);
        return bVar;
    }

    public final void d0(GalleryShareInnerActivity galleryShareInnerActivity, int i2, TargetInfo targetInfo, Set set) {
        String str;
        Intrinsics.checkNotNullParameter(galleryShareInnerActivity, "activity");
        if (i2 < 0) {
            kg8.H("ShareInnerViewModel", 3, new u7k(i2));
            return;
        }
        ShareUtils.n(set);
        ComponentName chooserTargetComponentName = targetInfo.getChooserTargetComponentName();
        if (chooserTargetComponentName != null) {
            str = chooserTargetComponentName.getPackageName();
        } else {
            str = null;
        }
        this.R = targetInfo;
        if (targetInfo instanceof SelectableTargetInfo) {
            SelectableTargetInfo selectableTargetInfo = (SelectableTargetInfo) targetInfo;
            Intent targetIntent = selectableTargetInfo.getTargetIntent();
            if (targetIntent != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(galleryShareInnerActivity), Dispatchers.getIO(), null, new v7k(targetIntent, set, this, i2, str, galleryShareInnerActivity, targetInfo, selectableTargetInfo.getChooserTargetIntentExtras(), null), 2, null);
                return;
            }
            return;
        }
        kg8.l("ShareInnerViewModel", 3, "onHandleDirectShare error, input targetInfo not SelectableTargetInfo " + targetInfo, null);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0095, code lost:
        if (r10 != false) goto L_0x00b8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00ba A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r16, int r17, android.content.pm.ResolveInfo r18, java.util.Set<com.oplus.aiunit.vision.fue> r19) {
        /*
        // Method dump skipped, instructions count: 260
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel.e0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, int, android.content.pm.ResolveInfo, java.util.Set):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0098 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:23:0x0063, B:25:0x0067, B:28:0x0070, B:30:0x0078, B:32:0x007c, B:34:0x0084, B:42:0x0098, B:44:0x00a6, B:47:0x00ac, B:52:0x00b7, B:54:0x00bd, B:62:0x00cf, B:64:0x00d9, B:65:0x00f4, B:67:0x00f8), top: B:76:0x0063 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00cf A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:23:0x0063, B:25:0x0067, B:28:0x0070, B:30:0x0078, B:32:0x007c, B:34:0x0084, B:42:0x0098, B:44:0x00a6, B:47:0x00ac, B:52:0x00b7, B:54:0x00bd, B:62:0x00cf, B:64:0x00d9, B:65:0x00f4, B:67:0x00f8), top: B:76:0x0063 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x010e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r17, int r18, android.content.pm.ResolveInfo r19, java.util.Set<com.oplus.aiunit.vision.fue> r20) {
        /*
        // Method dump skipped, instructions count: 293
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel.f0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, int, android.content.pm.ResolveInfo, java.util.Set):void");
    }

    public final void g0(Set<fue> set) {
        Intrinsics.checkNotNullParameter(set, "shareItems");
        if (this.Y && bq4.e("allow_share_delete", false, 4)) {
            String[] strArr = ShareUtils.f13714a;
            Intrinsics.checkNotNullParameter(set, "shareItem");
            kg8.c("ShareUtils", 3, new k9k(set));
            StringBuilder sb = new StringBuilder();
            synchronized (ShareUtils.b) {
                for (fue fue : set) {
                    ArrayList<fue> arrayList = ShareUtils.b;
                    if (!arrayList.contains(fue)) {
                        arrayList.add(fue);
                        sb.append(fue);
                        sb.append("|");
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new l9k(sb, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.u;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final fu1<qlc, vbb> getReloadInfo() {
        return this.v;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "ShareInnerViewModel";
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        kwi value = Y().b.getValue();
        if (value != null) {
            List mutableList = CollectionsKt.toMutableList((Collection) value.b);
            List<ResolveInfo> list = value.c;
            if (list != null) {
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (list != null) {
                    kg8.b("ShareInnerViewModel", 3, "resortAppData:aiDataList:" + list.size());
                    arrayList2.addAll(list);
                    ArrayList arrayList3 = k6k.f6179a;
                    Intrinsics.checkNotNull(arrayList3);
                    if (!arrayList3.isEmpty()) {
                        for (ResolveInfo resolveInfo : list) {
                            ActivityInfo activityInfo = resolveInfo.activityInfo;
                            String str = activityInfo.packageName + IOUtils.DIR_SEPARATOR_UNIX + activityInfo.name;
                            Iterator it = arrayList3.iterator();
                            int i2 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                if (Intrinsics.areEqual(str, (String) next)) {
                                    kg8.b("ShareInnerViewModel", 3, "resortAppData:packageName:" + str + ",index:" + i2);
                                    mutableList.add(i2, resolveInfo);
                                    arrayList2.remove(resolveInfo);
                                }
                                i2 = i3;
                            }
                        }
                    }
                    mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.plus((Collection) mutableList, (Iterable) arrayList2));
                }
            }
            arrayList.addAll(mutableList);
        }
        return arrayList;
    }

    public final boolean i0(Context context, int i2, int i3) {
        if (i2 > i3) {
            kim.h(context.getResources().getQuantityString(R$plurals.share_count_limit_message, i3, Integer.valueOf(i3)));
            return true;
        }
        jsj value = this.B.getValue();
        if (value == null || value.b <= 0 || value.c <= 0) {
            return false;
        }
        kim.h(context.getString(R$string.share_format_limit_message));
        return true;
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final boolean isActive() {
        return this.isActive;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final boolean isLimitFirstLoadRange() {
        return this.g0;
    }

    public final void j0(BaseActivity baseActivity, TargetInfo targetInfo, boolean z) {
        if (targetInfo instanceof SelectableTargetInfo) {
            SelectableTargetInfo selectableTargetInfo = (SelectableTargetInfo) targetInfo;
            Intent targetIntent = selectableTargetInfo.getTargetIntent();
            if (targetIntent == null) {
                kg8.K("ShareInnerViewModel", "startAppDirectShare targetInfo targetIntent is null, return false", null);
                return;
            }
            targetIntent.setComponent(selectableTargetInfo.getChooserTargetComponentName());
            targetIntent.putExtras(selectableTargetInfo.getChooserTargetIntentExtras());
            targetIntent.addFlags(268435456);
            TargetInfo.prepareIntentForCrossProfileLaunch(baseActivity, targetIntent, UserHandle.myUserId());
            kg8.e("ShareInnerViewModel", "startAppDirectShare targetInfo: " + targetInfo + ", inZoomWindow: " + z + ", chooserTargetIntentExtras " + selectableTargetInfo.getChooserTargetIntentExtras() + ", intent extras " + targetIntent.getExtras(), null);
            MutableLiveData<Pair<Intent, Bundle>> mutableLiveData = this.W;
            if (z) {
                Bundle bundle = new Bundle();
                bundle.putInt("android.activity.windowingMode", bq4.l());
                mutableLiveData.postValue(new Pair<>(targetIntent, bundle));
                return;
            }
            mutableLiveData.postValue(new Pair<>(targetIntent, null));
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        swi Y = Y();
        et4.b(Y.e, Y.g);
        Y.c.getClass();
        if (pi.b()) {
            pi.f();
        }
        ((tj5) this.A.getValue()).c.getClass();
        if (pi.b()) {
            pi.f();
        }
        rpj rpj = this.S;
        Context context = rpj.f9568a.getContext();
        String[] strArr = tcd.f10289a;
        et4.b(context, rpj.p);
        et4.b(context, rpj.q);
        r8j.f(context, "pref_component").unregisterOnSharedPreferenceChangeListener(rpj);
        W();
        k6k.b.clear();
        k6k.f6179a.clear();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onCreate() {
        super.onCreate();
        swi Y = Y();
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(Y.f10119a), tfj.f(Dispatchers.INSTANCE), null, new uwi(Y, null), 2, null);
        ((tj5) this.A.getValue()).getClass();
        ypc.c().d(this);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        super.onDestroy();
        ypc.c().e(this);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i2, boolean z) {
        Bundle bundle;
        StringBuilder sb = new StringBuilder("onSelectItemChange start shareIntent extras: ");
        Intent intent = this.O;
        if (intent != null) {
            bundle = intent.getExtras();
        } else {
            bundle = null;
        }
        sb.append(bundle);
        kg8.b("ShareInnerViewModel", 3, sb.toString());
        super.onSelectItemChange(i2, z);
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), tfj.b(Dispatchers.INSTANCE), null, new t7k(this, null), 2, null);
        rpj.h(this.S);
        jce jce = this.T;
        Set<fue> selectedItems = jce.f5837a.getSelectedItems();
        OneTouchShareController oneTouchShareController = jce.c;
        if (oneTouchShareController != null) {
            oneTouchShareController.j(selectedItems);
        }
        Y().a(false);
        tj5.h((tj5) this.A.getValue());
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setReloadInfo(fu1<qlc, vbb> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "<set-?>");
        this.v = fu1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void onSetDataModel() {
    }
}
