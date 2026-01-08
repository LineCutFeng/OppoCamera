package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.MainThread;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.sig;
import com.oplus.aiunit.vision.x5a;
import com.oplus.gallery.cast_page.PresentationCustomContent;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.cast.CastType;
import com.oplus.gallery.framework.abilities.cast.action.CastSlideTo;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.d2;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPageCastingManager.kt */
/* loaded from: classes8.dex */
public final class sig implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f9938a;
    public final Function1<Integer, qlc> b;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public boolean l;
    public int q;
    public boolean r;
    public float s;
    public float t;
    public float u;
    public boolean c = true;
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<AVController> g = new MutableLiveData<>();
    public final Lazy h = LazyKt.lazy(new b(this));
    public final Lazy i = LazyKt.lazy(new c(this));
    public final Lazy j = LazyKt.lazy(new d(this));
    public final g k = new g(this);
    public final e m = new e(this);
    public final h n = new h(this);
    public final f o = new f(this);
    public int p = -1;
    public float v = 1.0f;
    public final i w = new i(this);

    /* compiled from: PhotoPageCastingManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.outputmanager.PhotoPageCastingManager$autoCast$1", f = "PhotoPageCastingManager.kt", i = {}, l = {707}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $immediate;
        int label;
        final /* synthetic */ sig this$0;

        /* compiled from: PhotoPageCastingManager.kt */
        /* renamed from: com.oplus.aiunit.vision.sig$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0454a extends Lambda implements Function0<String> {
            final /* synthetic */ sig this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0454a(sig sig) {
                super(0);
                this.this$0 = sig;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[autoCast] dataCount=" + this.this$0.q + " isCastingEnable=" + this.this$0.d.getValue();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, sig sig, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$immediate = z;
            this.this$0 = sig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$immediate, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$immediate) {
                    this.label = 1;
                    if (DelayKt.delay(300, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sig sig = this.this$0;
            if (sig.q <= 0 || !Intrinsics.areEqual(sig.d.getValue(), Boxing.boxBoolean(true))) {
                kg8.c("PhotoPageCastingManager", 3, new C0454a(this.this$0));
            } else {
                x5a j6 = this.this$0.j6();
                if (j6 != null) {
                    sig sig2 = this.this$0;
                    bd2.g(sig2.e, Boxing.boxBoolean(j6.L5()));
                    if (j6.L5()) {
                        x5a j62 = sig2.j6();
                        if (j62 != null) {
                            j62.C6(n73.b(CastSlideTo.SLIDE_TO_NONE, false, false, sig2.p, 16), null);
                        }
                    } else {
                        j6.j0();
                    }
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<s73> {
        final /* synthetic */ sig this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(sig sig) {
            super(0);
            this.this$0 = sig;
        }

        @Override // kotlin.jvm.functions.Function0
        public final s73 invoke() {
            return new s73(this.this$0.j6());
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    @SourceDebugExtension({"SMAP\nPhotoPageCastingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageCastingManager.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoPageCastingManager$castAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,914:1\n29#2:915\n81#3:916\n*S KotlinDebug\n*F\n+ 1 PhotoPageCastingManager.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoPageCastingManager$castAbility$2\n*L\n150#1:915\n150#1:916\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<q5a> {
        final /* synthetic */ sig this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(sig sig) {
            super(0);
            this.this$0 = sig;
        }

        @Override // kotlin.jvm.functions.Function0
        public final q5a invoke() {
            Context context = this.this$0.f9938a.getContext();
            AutoCloseable autoCloseable = null;
            Application application = context instanceof Application ? (Application) context : null;
            if (application == null) {
                return null;
            }
            Context applicationContext = application.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(q5a.class);
            }
            return (q5a) autoCloseable;
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<x5a> {
        final /* synthetic */ sig this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(sig sig) {
            super(0);
            this.this$0 = sig;
        }

        @Override // kotlin.jvm.functions.Function0
        public final x5a invoke() {
            q5a k = this.this$0.k();
            if (k != null) {
                return k.j6();
            }
            return null;
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ sig this$0;

        /* compiled from: PhotoPageCastingManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isConnected;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$isConnected = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "castConnectListener, isConnected=" + this.$isConnected;
            }
        }

        /* compiled from: PhotoPageCastingManager.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ sig this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(sig sig) {
                super(0);
                this.this$0 = sig;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "castConnectListener, error: ".concat(this.this$0.k() == null ? "ability is null" : "channel is null");
            }
        }

        /* compiled from: PhotoPageCastingManager.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ sig this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(sig sig) {
                super(0);
                this.this$0 = sig;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "castConnectListener, error: ".concat(this.this$0.k() == null ? "ability is null" : "channel is null");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(sig sig) {
            super(1);
            this.this$0 = sig;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            kg8.c("PhotoPageCastingManager", 3, new a(z));
            sig sig = this.this$0;
            sig.l = z;
            if (z) {
                x5a j6 = sig.j6();
                if (j6 != null) {
                    sig sig2 = this.this$0;
                    j6.v3(sig2.n);
                    j6.M(sig2.k);
                    j6.q6(sig2.o);
                    return;
                }
                kg8.c("PhotoPageCastingManager", 3, new b(this.this$0));
                return;
            }
            x5a j62 = sig.j6();
            if (j62 != null) {
                sig sig3 = this.this$0;
                j62.l5(sig3.n);
                j62.M(null);
                j62.w3(sig3.o);
                return;
            }
            kg8.c("PhotoPageCastingManager", 3, new c(this.this$0));
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    /* loaded from: classes8.dex */
    public static final class f implements w5a {

        /* renamed from: a  reason: collision with root package name */
        public int f9939a = -1;
        public final /* synthetic */ sig b;

        public f(sig sig) {
            this.b = sig;
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void a() {
            kg8.b("PhotoPageCastingManager", 3, "RemoteController-onPresentStop");
            int i = this.f9939a;
            sig sig = this.b;
            if (i != sig.p) {
                sig.c().b.c = 0;
                sig.c().b.d = 0;
                sig.c().b.a(AVController.LoadingState.INIT);
                sig.c().c = false;
            }
            sig.c().b.e = false;
            s73 c = sig.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.STOPPED;
            c.getClass();
            s73.e(playbackState);
            AVController.c cVar = sig.c().d;
            if (cVar != null) {
                cVar.c(sig.c(), -1, -1, "null");
            }
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void b() {
            boolean z;
            kg8.b("PhotoPageCastingManager", 3, "RemoteController-onPresentStart");
            sig sig = this.b;
            this.f9939a = sig.p;
            AVController.d dVar = sig.c().b;
            Boolean value = sig.f.getValue();
            if (value == null) {
                z = false;
            } else {
                z = value.booleanValue();
            }
            dVar.e = z;
            sig.c().b.c = 0;
            sig.c().b.d = 0;
            sig.c().b.a(AVController.LoadingState.INIT);
            s73 c = sig.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.INITIALIZED;
            c.getClass();
            s73.e(playbackState);
            sig.c().c = false;
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void c(long j, long j2, boolean z) {
            boolean z2;
            sig sig = this.b;
            boolean z3 = true;
            if (sig.c().b.c < j) {
                sig.c().b.c = j;
                z2 = true;
            } else {
                z2 = false;
            }
            if (sig.c().b.d != j2) {
                sig.c().b.d = j2;
                z2 = true;
            }
            if (sig.c().b.e != z) {
                sig.c().b.e = z;
            } else {
                z3 = z2;
            }
            if (z3) {
                StringBuilder a2 = gq.a("RemoteController-onPlaybackPositionUpdate duration=", j, " position=");
                a2.append(j2);
                a2.append(" isPlaying=");
                a2.append(z);
                kg8.E("PhotoPageCastingManager", a2.toString());
                AVController.c cVar = sig.c().d;
                if (cVar != null) {
                    cVar.c(sig.c(), -1, -1, "null");
                }
            }
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void d() {
            boolean z;
            kg8.b("PhotoPageCastingManager", 3, "RemoteController-onPlaybackResume");
            sig sig = this.b;
            AVController.d dVar = sig.c().b;
            Boolean value = sig.f.getValue();
            if (value == null) {
                z = false;
            } else {
                z = value.booleanValue();
            }
            dVar.e = z;
            s73 c = sig.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.STARTED;
            c.getClass();
            s73.e(playbackState);
            AVController.c cVar = sig.c().d;
            if (cVar != null) {
                cVar.c(sig.c(), -1, -1, "null");
            }
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void e() {
            boolean z;
            kg8.b("PhotoPageCastingManager", 3, "RemoteController-onPresentPrepared");
            sig sig = this.b;
            AVController.d dVar = sig.c().b;
            Boolean value = sig.f.getValue();
            if (value == null) {
                z = false;
            } else {
                z = value.booleanValue();
            }
            dVar.e = z;
            sig.c().b.c = 0;
            sig.c().b.d = 0;
            sig.c().b.a(AVController.LoadingState.LOADED);
            s73 c = sig.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.PREPARED;
            c.getClass();
            s73.e(playbackState);
            sig.c().c = false;
            AVController.c cVar = sig.c().d;
            if (cVar != null) {
                cVar.c(sig.c(), -1048568, -1, "null");
            }
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void f() {
            kg8.b("PhotoPageCastingManager", 3, "RemoteController-onPlaybackCompletion");
            sig sig = this.b;
            sig.c().b.d = 0;
            sig.c().b.e = false;
            sig.c().c = true;
            s73 c = sig.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.COMPLETED;
            c.getClass();
            s73.e(playbackState);
            AVController.c cVar = sig.c().d;
            if (cVar != null) {
                cVar.c(sig.c(), -16777212, -1, "null");
            }
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void g() {
            kg8.b("PhotoPageCastingManager", 3, "RemoteController-onPlaybackPause");
            sig sig = this.b;
            sig.c().b.e = false;
            s73 c = sig.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.PAUSED;
            c.getClass();
            s73.e(playbackState);
            AVController.c cVar = sig.c().d;
            if (cVar != null) {
                cVar.c(sig.c(), -1, -1, "null");
            }
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void onError(int i) {
            mq.b("RemoteController-onError errorCode=", i, "PhotoPageCastingManager", 3);
            sig sig = this.b;
            sig.c().b.e = false;
            sig.c().b.a(AVController.LoadingState.FAILED);
            s73 c = sig.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.ERROR;
            c.getClass();
            s73.e(playbackState);
            AVController.c cVar = sig.c().d;
            if (cVar != null) {
                cVar.a(sig.c(), -2097151, -1, "null");
            }
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void onLoading() {
            kg8.b("PhotoPageCastingManager", 3, "RemoteController-onLoading");
            sig sig = this.b;
            sig.c().b.a(AVController.LoadingState.LOADING);
            s73 c = sig.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.PREPARING;
            c.getClass();
            s73.e(playbackState);
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    @SourceDebugExtension({"SMAP\nPhotoPageCastingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageCastingManager.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoPageCastingManager$castSourceAdapter$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,914:1\n81#2:915\n*S KotlinDebug\n*F\n+ 1 PhotoPageCastingManager.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoPageCastingManager$castSourceAdapter$1\n*L\n172#1:915\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class g implements y5a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sig f9940a;

        /* compiled from: PhotoPageCastingManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f9941a;

            static {
                int[] iArr = new int[CastType.values().length];
                try {
                    iArr[CastType.PRESENTATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f9941a = iArr;
            }
        }

        public g(sig sig) {
            this.f9940a = sig;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final String a(int i) {
            String str;
            sig sig = this.f9940a;
            qlc invoke = sig.b.invoke(Integer.valueOf(sig.p + i));
            if (invoke != null) {
                str = invoke.H();
            } else {
                str = null;
            }
            kg8.b("PhotoPageCastingManager", 3, dl2.a("SourceAdapter-getMimeType offset=", i, " mimeType=", str));
            return str;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final Uri b(int i) {
            Uri uri;
            sig sig = this.f9940a;
            qlc invoke = sig.b.invoke(Integer.valueOf(sig.p + i));
            if (invoke != null) {
                uri = invoke.e();
            } else {
                uri = null;
            }
            kg8.b("PhotoPageCastingManager", 3, "SourceAdapter-getContentUri offset=" + i + " uri=" + uri);
            return uri;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final int c(int i) {
            sig sig = this.f9940a;
            qlc invoke = sig.b.invoke(Integer.valueOf(sig.p + i));
            if (invoke != null) {
                return invoke.y();
            }
            return -1;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final long d() {
            long j;
            qch value = this.f9940a.f9938a.U().h.getValue();
            if (value != null) {
                j = (long) (((double) value.i) * value.j);
            } else {
                j = 0;
            }
            vp1.d("SourceAdapter-getVideoStartPosition offset=0 position=", j, "PhotoPageCastingManager", 3);
            return j;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final void e(s5a s5a) {
            f2l b;
            f2l k = k();
            Unit unit = null;
            if (k != null) {
                if (!(s5a == null || (b = s5a.b()) == null)) {
                    if (!Intrinsics.areEqual(k.b, b.b) || !Intrinsics.areEqual(k.c, b.c)) {
                        kg8.b("PhotoPageCastingManager", 3, "SourceAdapter-notifySourceDataChanged, source from " + b + " to " + k);
                        s5a.a(k);
                    }
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.G(3, "PhotoPageCastingManager", "SourceAdapter-notifySourceDataChanged, customContent?.sourceData return null");
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.G(3, "PhotoPageCastingManager", "SourceAdapter-notifySourceDataChanged, createSourceData() return null");
            }
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final long f() {
            long j;
            sig sig = this.f9940a;
            qlc invoke = sig.b.invoke(Integer.valueOf(sig.p + 0));
            if (invoke != null) {
                j = invoke.q();
            } else {
                j = 1;
            }
            vp1.d("SourceAdapter-getModifiedDateInMs offset=0 ModifiedDateInMs=", j, "PhotoPageCastingManager", 3);
            return j;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final Bitmap g(int i) {
            GalleryApplication galleryApplication;
            dka dka;
            sxi b;
            pxa a2;
            mq.b("SourceAdapter-getScreenNailBitmap offset=", i, "PhotoPageCastingManager", 3);
            sig sig = this.f9940a;
            qlc invoke = sig.b.invoke(Integer.valueOf(sig.p + i));
            if (invoke == null) {
                return null;
            }
            Context context = sig.f9938a.getContext();
            if (context instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) context;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication == null || (dka = (dka) galleryApplication.a(dka.class)) == null || (b = txi.b(invoke)) == null || (a2 = dka.a.a(dka, b, new rxi(m6m.b(), 0, 0, null, null, null, 62), null, 12)) == null) {
                return null;
            }
            return (Bitmap) a2.f8733a;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final String getFilePath() {
            String str;
            sig sig = this.f9940a;
            qlc invoke = sig.b.invoke(Integer.valueOf(sig.p + 0));
            if (invoke != null) {
                str = invoke.w();
            } else {
                str = null;
            }
            w8k.a("SourceAdapter-getFilePath offset=0 filePath=", str, "PhotoPageCastingManager", 3);
            return str;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final String getName() {
            sig sig = this.f9940a;
            qlc invoke = sig.b.invoke(Integer.valueOf(sig.p + 0));
            if (invoke == null) {
                return null;
            }
            String z = com.oplus.gallery.standard_lib.file.utils.a.z(invoke.w());
            w8k.a("SourceAdapter-getName offset=0 name=", z, "PhotoPageCastingManager", 3);
            return z;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final boolean h(int i) {
            PhotoItemViewData photoItemViewData;
            ExtraMap extraMap;
            sig sig = this.f9940a;
            int i2 = sig.p + i;
            v2h i3 = e7j.i(sig.f9938a.H());
            if (i3 != null) {
                photoItemViewData = i3.a(i2);
            } else {
                photoItemViewData = null;
            }
            if (photoItemViewData == null || (extraMap = photoItemViewData.k) == null) {
                return false;
            }
            return ExtraMap.getBoolean$default(extraMap, "isSupportCasting", false, 2, null);
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final PresentationCustomContent i(CastType castType) {
            PresentationCustomContent presentationCustomContent;
            Intrinsics.checkNotNullParameter(castType, "castType");
            if (a.f9941a[castType.ordinal()] == 1) {
                presentationCustomContent = new PresentationCustomContent();
            } else {
                presentationCustomContent = null;
            }
            if (presentationCustomContent == null) {
                return null;
            }
            kg8.b("PhotoPageCastingManager", 3, "SourceAdapter-getCustomContent castType=" + castType + " castCustomContent=" + presentationCustomContent);
            presentationCustomContent.a(k());
            return presentationCustomContent;
        }

        @Override // com.oplus.aiunit.vision.y5a
        public final int j(int i) {
            sig sig = this.f9940a;
            qlc invoke = sig.b.invoke(Integer.valueOf(sig.p + i));
            if (invoke != null) {
                return invoke.R();
            }
            return -1;
        }

        public final f2l k() {
            String str;
            fue fue;
            sig sig = this.f9940a;
            PhotoInputArgumentsViewModel.DataSource value = sig.f9938a.J().f.getValue();
            if (value == null) {
                return null;
            }
            int i = sig.p;
            if (i == -1) {
                i = value.d;
            }
            String str2 = value.f14604a;
            String str3 = value.b;
            qlc invoke = sig.b.invoke(Integer.valueOf(i));
            if (invoke == null || (fue = invoke.b) == null || (str = fue.toString()) == null) {
                str = value.c;
            }
            Intrinsics.checkNotNull(str);
            return new f2l(i, value.j, str2, str3, str);
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    /* loaded from: classes8.dex */
    public static final class h implements z5a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sig f9942a;

        public h(sig sig) {
            this.f9942a = sig;
        }

        @Override // com.oplus.aiunit.vision.z5a
        public final void b(int i) {
            sig sig = this.f9942a;
            if (i == 2) {
                kg8.b("PhotoPageCastingManager", 3, "onCastStateChanged, cast begin");
                x5a j6 = sig.j6();
                if (j6 != null) {
                    int g = e7j.g(sig.f9938a.H());
                    qlc invoke = sig.b.invoke(Integer.valueOf(g));
                    if (invoke != null) {
                        sig.f.postValue(Boolean.valueOf(t0d.n(invoke.H())));
                    }
                    j6.C6(n73.b(CastSlideTo.SLIDE_TO_NONE, false, false, g, 16), null);
                    bd2.g(sig.e, Boolean.TRUE);
                    s73 c = sig.c();
                    AVController.PlaybackState playbackState = AVController.PlaybackState.INITIALIZED;
                    c.getClass();
                    s73.e(playbackState);
                }
            } else if (i != 3) {
                mq.b("onCastStateChanged, state=", i, "PhotoPageCastingManager", 3);
            } else {
                kg8.b("PhotoPageCastingManager", 3, "onCastStateChanged, cast end");
                MutableLiveData<Boolean> mutableLiveData = sig.f;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.postValue(bool);
                bd2.g(sig.e, bool);
                s73 c2 = sig.c();
                AVController.PlaybackState playbackState2 = AVController.PlaybackState.END;
                c2.getClass();
                s73.e(playbackState2);
            }
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    /* loaded from: classes8.dex */
    public static final class i<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sig f9943a;

        public i(sig sig) {
            this.f9943a = sig;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            jj5 jj5 = (jj5) obj;
            qi8.c(tig.INSTANCE, new uig(this.f9943a));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "PhotoPageCastingManager.diffedViewDataSet";
        }
    }

    /* compiled from: PhotoPageCastingManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ lj5 $diffedViewDataSet;
        final /* synthetic */ sig this$0;

        /* compiled from: PhotoPageCastingManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isAbilityCasting;
            final /* synthetic */ boolean $shouldCheckFocus;
            final /* synthetic */ sig this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, sig sig) {
                super(0);
                this.$isAbilityCasting = z;
                this.$shouldCheckFocus = z2;
                this.this$0 = sig;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "diffedViewDataSetObserver isAbilityCasting=" + this.$isAbilityCasting + " shouldCheckFocus=" + this.$shouldCheckFocus + " dataCount=" + this.this$0.q;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(sig sig, lj5 lj5) {
            super(0);
            this.this$0 = sig;
            this.$diffedViewDataSet = lj5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            x5a j6;
            sig sig = this.this$0;
            int i = this.$diffedViewDataSet.c.f11076a.b;
            sig.q = i;
            boolean z = true;
            if (i == 0) {
                kg8.b("PhotoPageCastingManager", 3, "diffedViewDataSetObserver stopCast when source invalid.");
                x5a j62 = this.this$0.j6();
                if (j62 != null) {
                    x5a.a.a(j62, false, true, 4);
                }
            } else if (sig.p == -1) {
                kg8.b("PhotoPageCastingManager", 3, "diffedViewDataSetObserver curIndex is invalid");
            } else {
                x5a j63 = sig.j6();
                boolean z2 = j63 != null && j63.L5();
                d2 d2Var = this.$diffedViewDataSet.b;
                if (d2Var != null && d2Var.c.isEmpty()) {
                    z = false;
                }
                kg8.c("PhotoPageCastingManager", 3, new a(z2, z, this.this$0));
                if (z2 && !z && (j6 = this.this$0.j6()) != null) {
                    j6.C6(n73.b(CastSlideTo.SLIDE_TO_NONE, false, false, this.this$0.p, 16), null);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    public sig(PhotoViewModel photoViewModel, Function1<? super Integer, ? extends qlc> function1) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(function1, "mediaItemGetter");
        this.f9938a = photoViewModel;
        this.b = function1;
        Boolean bool = Boolean.FALSE;
        this.e = new MutableLiveData<>(bool);
        this.f = new MutableLiveData<>(bool);
        rig rig = new Observer() { // from class: com.oplus.aiunit.vision.rig
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                lj5 lj5 = (lj5) obj;
                sig sig = sig.this;
                Intrinsics.checkNotNullParameter(sig, "this$0");
                if (lj5 != null) {
                    qi8.c(sig.j.INSTANCE, new sig.k(sig, lj5));
                }
            }
        };
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(photoViewModel), Dispatchers.getMain().getImmediate(), null, new xig(this, null), 2, null);
        photoViewModel.H().g.observeForever(rig);
    }

    @MainThread
    public final void a(boolean z) {
        if (this.p != -1 && this.r) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new a(z, this, null), 2, null);
        }
    }

    public final s73 c() {
        return (s73) this.h.getValue();
    }

    public final x5a j6() {
        return (x5a) this.j.getValue();
    }

    public final q5a k() {
        return (q5a) this.i.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0028, code lost:
        if (com.oplus.gallery.foundation.util.collections.ExtraMap.getBoolean$default(r0, "isSupportCasting", false, 2, null) == true) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m(int r6) {
        /*
            r5 = this;
            int r0 = r5.p
            r1 = -1
            r2 = 0
            if (r0 != r1) goto L_0x0007
            return r2
        L_0x0007:
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r5.f9938a
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            com.oplus.aiunit.vision.v2h r0 = com.oplus.aiunit.vision.e7j.i(r0)
            r1 = 0
            if (r0 == 0) goto L_0x0019
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = r0.a(r6)
            goto L_0x001a
        L_0x0019:
            r0 = r1
        L_0x001a:
            if (r0 == 0) goto L_0x002b
            com.oplus.gallery.foundation.util.collections.ExtraMap r0 = r0.k
            if (r0 == 0) goto L_0x002b
            r3 = 2
            java.lang.String r4 = "isSupportCasting"
            boolean r0 = com.oplus.gallery.foundation.util.collections.ExtraMap.getBoolean$default(r0, r4, r2, r3, r1)
            r1 = 1
            if (r0 != r1) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r1 = r2
        L_0x002c:
            if (r1 != 0) goto L_0x002f
            return r2
        L_0x002f:
            com.oplus.aiunit.vision.x5a r0 = r5.j6()
            if (r0 == 0) goto L_0x003c
            int r5 = r5.p
            int r6 = r6 - r5
            boolean r2 = r0.p(r6)
        L_0x003c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sig.m(int):boolean");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
