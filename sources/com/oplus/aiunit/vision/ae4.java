package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.PointF;
import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.md4;
import com.oplus.aiunit.vision.nd4;
import com.oplus.aiunit.vision.pa4;
import com.oplus.aiunit.vision.tii;
import com.oplus.gallery.collagepage.R$string;
import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.popout.PopoutResultState;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.config.SensitiveFuncBanItem;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollagePopoutViewModel.kt */
@SourceDebugExtension({"SMAP\nCollagePopoutViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePopoutViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/CollagePopoutViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1077:1\n1#2:1078\n1#2:1116\n1549#3:1079\n1620#3,3:1080\n1549#3:1083\n1620#3,3:1084\n2634#3:1115\n766#3:1117\n857#3,2:1118\n1855#3,2:1120\n766#3:1122\n857#3,2:1123\n766#3:1125\n857#3,2:1126\n1855#3,2:1128\n1549#3:1130\n1620#3,3:1131\n1747#3,3:1134\n314#4,11:1087\n314#4,11:1098\n29#5:1109\n81#6:1110\n11095#7:1111\n11430#7,3:1112\n*S KotlinDebug\n*F\n+ 1 CollagePopoutViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/CollagePopoutViewModel\n*L\n953#1:1116\n264#1:1079\n264#1:1080,3\n502#1:1083\n502#1:1084,3\n953#1:1115\n968#1:1117\n968#1:1118,2\n971#1:1120,2\n977#1:1122\n977#1:1123,2\n978#1:1125\n978#1:1126,2\n981#1:1128,2\n1017#1:1130\n1017#1:1131,3\n992#1:1134,3\n658#1:1087,11\n677#1:1098,11\n754#1:1109\n754#1:1110\n952#1:1111\n952#1:1112,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ae4 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f1884a;
    public final Function3<TemporaryFileCategory, String, String, File> b;
    public final Function2<TemporaryFileCategory, File, Unit> c;
    public final Function1<Integer, b71> d;
    public final Function1<Integer, CollageViewModel.e> e;
    public final Function1<Integer, u74> f;
    public final Function1<Integer, u74> g;
    public final Function1<Runnable, Unit> h;
    public final Function0<ku4> i;
    public final Function1<Integer, Boolean> j;
    public final Application k;
    public Job n;
    public Job o;
    public Job p;
    public final Lazy l = LazyKt.lazy(new ue4(this));
    public final LinkedHashMap m = new LinkedHashMap();
    public final MutableStateFlow<Set<vhh>> q = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    public final cwc<vhh> r = new cwc<>(5);
    public final Channel<NotificationAction> s = ChannelKt.Channel$default(-2, null, null, 6, null);
    public final Channel<pa4> t = ChannelKt.Channel$default(-2, null, null, 6, null);
    public final MutableStateFlow<a> u = StateFlowKt.MutableStateFlow(new a.b(-1));
    public final Lazy v = LazyKt.lazy(mf4.INSTANCE);
    public final MutableStateFlow<Integer> w = StateFlowKt.MutableStateFlow(0);

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public interface a {

        /* compiled from: CollagePopoutViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.ae4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0089a implements a {

            /* renamed from: a  reason: collision with root package name */
            public final int f1885a;

            public C0089a(int i) {
                this.f1885a = i;
            }

            @Override // com.oplus.aiunit.vision.ae4.a
            public final int a() {
                return this.f1885a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0089a) && this.f1885a == ((C0089a) obj).f1885a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f1885a);
            }

            public final String toString() {
                return kj1.a(new StringBuilder("Fail(layoutSlot="), this.f1885a, ')');
            }
        }

        /* compiled from: CollagePopoutViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b implements a {

            /* renamed from: a  reason: collision with root package name */
            public final int f1886a;

            public b() {
                this(-1);
            }

            @Override // com.oplus.aiunit.vision.ae4.a
            public final int a() {
                return this.f1886a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof b) && this.f1886a == ((b) obj).f1886a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f1886a);
            }

            public final String toString() {
                return kj1.a(new StringBuilder("Idle(layoutSlot="), this.f1886a, ')');
            }

            public b(int i) {
                this.f1886a = i;
            }
        }

        /* compiled from: CollagePopoutViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class c implements a {

            /* renamed from: a  reason: collision with root package name */
            public final int f1887a;
            public final float b;

            public c(int i, float f) {
                this.f1887a = i;
                this.b = f;
            }

            @Override // com.oplus.aiunit.vision.ae4.a
            public final int a() {
                return this.f1887a;
            }

            public final boolean equals(Object obj) {
                c cVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && this.f1887a == (cVar = (c) obj).f1887a && Float.compare(this.b, cVar.b) == 0) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Float.hashCode(this.b) + (Integer.hashCode(this.f1887a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Popouting(layoutSlot=");
                sb.append(this.f1887a);
                sb.append(", progress=");
                return tue.b(sb, this.b, ')');
            }
        }

        int a();
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b<T> {

        /* renamed from: a  reason: collision with root package name */
        public final T f1888a;
        public final CollagePrebuildArtifact.a.b b;

        public b(T t, CollagePrebuildArtifact.a.b bVar) {
            this.f1888a = t;
            this.b = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f1888a, bVar.f1888a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            T t = this.f1888a;
            if (t == null) {
                i = 0;
            } else {
                i = t.hashCode();
            }
            int i3 = i * 31;
            CollagePrebuildArtifact.a.b bVar = this.b;
            if (bVar != null) {
                i2 = bVar.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "PrebuildResult(content=" + this.f1888a + ", prebuildStateError=" + this.b + ')';
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1889a;

        static {
            int[] iArr = new int[PopoutResultState.values().length];
            try {
                iArr[PopoutResultState.NetworkError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PopoutResultState.NetworkDisconnected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PopoutResultState.SensitiveContentError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PopoutResultState.BusyError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PopoutResultState.DailyRequestLimitError.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PopoutResultState.LabelNotSupportError.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PopoutResultState.Success.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PopoutResultState.ServiceRequestTimeoutError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PopoutResultState.PopoutTimeoutError.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f1889a = iArr;
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $assetSlot;
        final /* synthetic */ int $layoutSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2) {
            super(0);
            this.$assetSlot = i;
            this.$layoutSlot = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyCancelPopout: assetSlot = " + this.$assetSlot + " , layoutSlot =" + this.$layoutSlot;
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $layoutSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i) {
            super(0);
            this.$layoutSlot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyCancelPopout] match layoutSlot = " + this.$layoutSlot;
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ajh<?> $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ajh<?> ajh) {
            super(0);
            this.$this_apply = ajh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyCancelPopout] isCancelled = " + this.$this_apply.isCancelled() + " , isRequestedCancel = " + this.$this_apply.b();
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyCancelPopout: find no popouting job.";
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $layoutSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$layoutSlot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[notifyCancelPopout] layoutSlot: "), this.$layoutSlot, ", can not found dataSource");
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[releaseArtifact]: uri is still using, cannot be release.";
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.popout.CollagePopoutViewModel$releaseArtifact$release$3$1", f = "CollagePopoutViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $file;
        int label;
        final /* synthetic */ ae4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(ae4 ae4, File file, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = ae4;
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, this.$file, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.c.invoke(TemporaryFileCategory.Popout, this.$file);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ae4(CollageViewModel collageViewModel, CollageViewModel.c0.a aVar, CollageViewModel.c0.b bVar, CollageViewModel.c0.c cVar, CollageViewModel.c0.g gVar, CollageViewModel.c0.d dVar, CollageViewModel.c0.e eVar, CollageViewModel.c0.f fVar, CollageViewModel.c0.i iVar, CollageViewModel.c0.h hVar) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        Intrinsics.checkNotNullParameter(aVar, "onCreateTemporaryFile");
        Intrinsics.checkNotNullParameter(bVar, "onReleaseTemporaryFile");
        Intrinsics.checkNotNullParameter(cVar, "getAssetByLayoutSlot");
        Intrinsics.checkNotNullParameter(gVar, "getAssetStateByLayoutSlot");
        Intrinsics.checkNotNullParameter(dVar, "getCollageDataSourceByLayoutSlot");
        Intrinsics.checkNotNullParameter(eVar, "getCollageDataSource");
        Intrinsics.checkNotNullParameter(fVar, "doOnNextFrameFinished");
        Intrinsics.checkNotNullParameter(iVar, "coordinateMappingManager");
        Intrinsics.checkNotNullParameter(hVar, "isMotionPhoto");
        this.f1884a = collageViewModel;
        this.b = aVar;
        this.c = bVar;
        this.d = cVar;
        this.e = gVar;
        this.f = dVar;
        this.g = eVar;
        this.h = fVar;
        this.i = iVar;
        this.j = hVar;
        this.k = collageViewModel.getApplication();
    }

    /* JADX INFO: finally extract failed */
    public static final void a(ae4 ae4, PopoutResultState popoutResultState) {
        NotificationAction.ToastAction toastAction;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Unit unit;
        ae4.getClass();
        kg8.c("CollagePopoutViewModel", 3, new fe4(popoutResultState));
        int i2 = c.f1889a[popoutResultState.ordinal()];
        Channel<pa4> channel = ae4.t;
        switch (i2) {
            case 1:
                channel.mo1583trySendJP2dKIU(new pa4.b());
                toastAction = new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_text_network_error), null, null, 6);
                break;
            case 2:
                channel.mo1583trySendJP2dKIU(new pa4.b());
                toastAction = new NotificationAction.ToastAction(Integer.valueOf(com.oplus.gallery.basebiz.R$string.picture3d_editor_text_network_cancel), null, null, 6);
                break;
            case 3:
                Context applicationContext = ae4.k.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(yla.class);
                } else {
                    autoCloseable = null;
                }
                yla yla = (yla) autoCloseable;
                if (yla != null) {
                    try {
                        yla.s7(SensitiveFuncBanItem.COLLAGE_POPOUT);
                        Unit unit2 = Unit.INSTANCE;
                        AutoCloseableKt.closeFinally(yla, null);
                        unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th) {
                        }
                    }
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.s("CollagePopoutViewModel", 3, null, de4.INSTANCE, 4);
                }
                toastAction = new NotificationAction.ToastAction(Integer.valueOf(R$string.collage_not_support_asset_bounds_breaking_for_photo_contains_risk), null, null, 6);
                break;
            case 4:
                toastAction = new NotificationAction.ToastAction(Integer.valueOf(com.oplus.gallery.basebiz.R$string.picture3d_editor_text_function_is_too_many_people_using), null, null, 6);
                break;
            case 5:
                toastAction = new NotificationAction.ToastAction(Integer.valueOf(com.oplus.gallery.basebiz.R$string.picture3d_editor_text_function_use_frequently_tips), null, null, 6);
                break;
            case 6:
                toastAction = new NotificationAction.ToastAction(Integer.valueOf(R$string.collage_not_support_asset_bounds_breaking_for_not_contains_person_or_pets), null, null, 6);
                break;
            default:
                channel.mo1583trySendJP2dKIU(new pa4.b());
                toastAction = new NotificationAction.ToastAction(Integer.valueOf(R$string.collage_break_asset_bounds_fail_and_try_later), null, null, 6);
                break;
        }
        ae4.s.mo1583trySendJP2dKIU(toastAction);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, android.net.Uri] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(com.oplus.aiunit.vision.ae4 r24, int r25, android.net.Uri r26, kotlin.coroutines.Continuation r27) {
        /*
        // Method dump skipped, instructions count: 228
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ae4.b(com.oplus.aiunit.vision.ae4, int, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, android.net.Uri] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object c(com.oplus.aiunit.vision.ae4 r26, int r27, android.net.Uri r28, kotlin.coroutines.Continuation r29) {
        /*
        // Method dump skipped, instructions count: 275
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ae4.c(com.oplus.aiunit.vision.ae4, int, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void d(ae4 ae4, int i2, dih dih, Uri uri, Function1 function1) {
        dih.e(new xe4(ae4, i2));
        dih.d(new ye4(ae4, i2, dih, uri, function1));
        dih.c(new ze4(dih, uri, ae4, i2, function1));
        ae4.m.put(uri, dih);
    }

    public static final md4 e(ae4 ae4, PopoutResultState popoutResultState) {
        ae4.getClass();
        switch (c.f1889a[popoutResultState.ordinal()]) {
            case 1:
                return new md4.e();
            case 2:
                return new md4.d();
            case 3:
                return new md4.f();
            case 4:
                return new md4.a();
            case 5:
                return new md4.b();
            case 6:
                return new md4.c();
            case 7:
                return null;
            case 8:
                return new md4.g();
            case 9:
                return new md4.h();
            default:
                return new md4.i();
        }
    }

    public static tii h(float f2, float f3, float f4, float f5, Function1 function1) {
        PointF pointF = new PointF(f2, f3);
        PointF pointF2 = new PointF(f4, f3);
        PointF pointF3 = new PointF(f4, f5);
        PointF pointF4 = new PointF(f2, f5);
        function1.invoke(pointF);
        function1.invoke(pointF2);
        function1.invoke(pointF3);
        function1.invoke(pointF4);
        LinkedList linkedList = tii.d;
        return tii.b.d((int) ComparisonsKt.minOf(pointF.x, pointF2.x, pointF3.x, pointF4.x), (int) ComparisonsKt.minOf(pointF.y, pointF2.y, pointF3.y, pointF4.y), (int) ComparisonsKt.maxOf(pointF.x, pointF2.x, pointF3.x, pointF4.x), (int) ComparisonsKt.maxOf(pointF.y, pointF2.y, pointF3.y, pointF4.y));
    }

    public static final void j(ae4 ae4, Uri uri, vhh vhh) {
        boolean z;
        if (!Intrinsics.areEqual(uri, vhh.a())) {
            Set<vhh> value = ae4.q.getValue();
            boolean z2 = false;
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    vhh vhh2 = (vhh) it.next();
                    if (Intrinsics.areEqual(uri, vhh2.d().b().f7777a) || Intrinsics.areEqual(uri, vhh2.d().a().f6760a)) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        z2 = true;
                        break;
                    }
                }
            }
            if (!z2) {
                File c2 = m81.c(uri);
                if (c2 != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(ae4.f1884a), Dispatchers.getIO(), null, new j(ae4, c2, null), 2, null);
                    return;
                }
                return;
            }
        }
        kg8.c("CollagePopoutViewModel", 3, i.INSTANCE);
    }

    public final void f() {
        Job job = this.n;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.n = null;
        Job job2 = this.o;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.o = null;
        Job job3 = this.p;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.p = null;
    }

    public final vhh g(int i2, Uri uri) {
        Object obj;
        vhh vhh;
        Object obj2;
        boolean z;
        MutableStateFlow<Set<vhh>> mutableStateFlow = this.q;
        Iterator<T> it = mutableStateFlow.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            vhh vhh2 = (vhh) obj;
            if (!Intrinsics.areEqual(vhh2.a(), uri) || vhh2.e() != i2) {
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
        vhh vhh3 = (vhh) obj;
        if (vhh3 == null) {
            Iterator<T> it2 = mutableStateFlow.getValue().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (Intrinsics.areEqual(((vhh) obj2).a(), uri)) {
                    break;
                }
            }
            vhh3 = (vhh) obj2;
            if (vhh3 == null) {
                return null;
            }
        }
        if (!vhh3.b()) {
            return vhh3;
        }
        Intrinsics.checkNotNullParameter(vhh3, "<this>");
        if (vhh3 instanceof eih) {
            vhh = eih.f((eih) vhh3, false, 0, false, 47);
        } else if (vhh3 instanceof gih) {
            vhh = gih.f((gih) vhh3, false, 0, false, Downloads.Impl.STATUS_HTTP_DATA_ERROR);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        String uri2 = vhh3.a().toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        cwc<vhh> cwc = this.r;
        cwc.getClass();
        Intrinsics.checkNotNullParameter(uri2, "key");
        cwc.f3021a.remove(uri2);
        return vhh;
    }

    public final void i(int i2, boolean z) {
        Uri uri;
        boolean z2;
        u74 invoke = this.f.invoke(Integer.valueOf(i2));
        Object obj = null;
        if (invoke == null) {
            kg8.s("CollagePopoutViewModel", 3, null, new h(i2), 4);
            return;
        }
        int i3 = invoke.b;
        kg8.c("CollagePopoutViewModel", 3, new d(i3, i2));
        MutableStateFlow<Set<vhh>> mutableStateFlow = this.q;
        Iterator<T> it = mutableStateFlow.getValue().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            uri = invoke.f10686a;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            vhh vhh = (vhh) next;
            if (!Intrinsics.areEqual(vhh.a(), uri) || vhh.e() != i3 || !vhh.c()) {
                z2 = false;
                continue;
            } else {
                z2 = true;
                continue;
            }
            if (z2) {
                obj = next;
                break;
            }
        }
        vhh vhh2 = (vhh) obj;
        CollageViewModel collageViewModel = this.f1884a;
        if (vhh2 != null) {
            kg8.c("CollagePopoutViewModel", 3, new e(i2));
            Set<vhh> value = mutableStateFlow.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (vhh vhh3 : value) {
                if (vhh3 == vhh2) {
                    vhh3 = t28.b(vhh3);
                }
                arrayList.add(vhh3);
            }
            mutableStateFlow.setValue(CollectionsKt.toSet(arrayList));
            if (z) {
                collageViewModel.F().b(new nd4.a.h(vhh2 instanceof gih ? 1 : 0));
            }
            Unit unit = Unit.INSTANCE;
        } else {
            ajh ajh = (ajh) this.m.get(uri);
            if (ajh != null) {
                kg8.c("CollagePopoutViewModel", 3, new f(ajh));
                if (!ajh.b()) {
                    f();
                    ajh.cancel();
                }
            } else {
                f();
                kg8.H("CollagePopoutViewModel", 3, g.INSTANCE);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        if (z) {
            collageViewModel.F().b(new nd4.a.C0351a(0));
        }
        this.u.setValue(new a.b(-1));
    }
}
