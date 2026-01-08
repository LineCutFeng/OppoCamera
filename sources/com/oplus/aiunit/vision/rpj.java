package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SecurityViewModel.kt */
/* loaded from: classes10.dex */
public final class rpj implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final ShareInnerViewModel f9568a;
    public final iwh b;
    public boolean g;
    public q6k n;
    public cpj o;
    public final Lazy c = LazyKt.lazy(d.INSTANCE);
    public final Lazy d = LazyKt.lazy(i.INSTANCE);
    public final Lazy e = LazyKt.lazy(c.INSTANCE);
    public final Lazy f = LazyKt.lazy(l.INSTANCE);
    public final MutableLiveData<opj> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();
    public final MutableLiveData<opj> k = new MutableLiveData<>();
    public final MutableLiveData<cn4> l = new MutableLiveData<>();
    public final MutableLiveData<cn4> m = new MutableLiveData<>();
    public final a p = new a(this, new Handler(Looper.getMainLooper()));
    public final b q = new b(this, new Handler(Looper.getMainLooper()));

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends dn9 {
        public final /* synthetic */ rpj b;

        /* compiled from: SecurityViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$convertImageObserver$1$onChange$1", f = "SecurityViewModel.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.rpj$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0438a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ rpj this$0;

            /* compiled from: SecurityViewModel.kt */
            @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$convertImageObserver$1$onChange$1$1", f = "SecurityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.rpj$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0439a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ boolean $enabled;
                int label;
                final /* synthetic */ rpj this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0439a(rpj rpj, boolean z, Continuation<? super C0439a> continuation) {
                    super(2, continuation);
                    this.this$0 = rpj;
                    this.$enabled = z;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0439a(this.this$0, this.$enabled, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.b().b = this.$enabled;
                        rpj rpj = this.this$0;
                        rpj.l.setValue(rpj.b().a());
                        this.this$0.i("SharedPreferenceChanged-ConvertImage");
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0439a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* compiled from: SecurityViewModel.kt */
            /* renamed from: com.oplus.aiunit.vision.rpj$a$a$b */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $this_apply;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(boolean z) {
                    super(0);
                    this.$this_apply = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "onChange, imageFormatStatus.isConvertFormatEnabled=" + this.$this_apply;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0438a(rpj rpj, Continuation<? super C0438a> continuation) {
                super(2, continuation);
                this.this$0 = rpj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0438a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean f = e01.j().f();
                    kg8.c("SecurityViewModel", 3, new b(f));
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    C0439a aVar = new C0439a(this.this$0, f, null);
                    this.label = 1;
                    if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
                return ((C0438a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rpj rpj, Handler handler) {
            super(handler);
            this.b = rpj;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            rpj rpj = this.b;
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(rpj.f9568a), tfj.f(Dispatchers.INSTANCE), null, new C0438a(rpj, null), 2, null);
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends dn9 {
        public final /* synthetic */ rpj b;

        /* compiled from: SecurityViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$convertVideoObserver$1$onChange$1", f = "SecurityViewModel.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ rpj this$0;

            /* compiled from: SecurityViewModel.kt */
            @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$convertVideoObserver$1$onChange$1$1", f = "SecurityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.rpj$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0440a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ boolean $enabled;
                int label;
                final /* synthetic */ rpj this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0440a(rpj rpj, boolean z, Continuation<? super C0440a> continuation) {
                    super(2, continuation);
                    this.this$0 = rpj;
                    this.$enabled = z;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0440a(this.this$0, this.$enabled, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.e().b = this.$enabled;
                        rpj rpj = this.this$0;
                        rpj.m.setValue(rpj.e().a());
                        this.this$0.i("SharedPreferenceChanged-ConvertVideo");
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0440a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* compiled from: SecurityViewModel.kt */
            /* renamed from: com.oplus.aiunit.vision.rpj$b$a$b  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0441b extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $this_apply;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0441b(boolean z) {
                    super(0);
                    this.$this_apply = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "onChange, videoFormatStatus.isConvertFormatEnabled=" + this.$this_apply;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rpj rpj, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = rpj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean a2 = e01.j().a();
                    kg8.c("SecurityViewModel", 3, new C0441b(a2));
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    C0440a aVar = new C0440a(this.this$0, a2, null);
                    this.label = 1;
                    if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(rpj rpj, Handler handler) {
            super(handler);
            this.b = rpj;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            rpj rpj = this.b;
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(rpj.f9568a), tfj.f(Dispatchers.INSTANCE), null, new a(rpj, null), 2, null);
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<cn4> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final cn4 invoke() {
            return new cn4();
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<dxh> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dxh invoke() {
            return new dxh();
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSharedPreferenceChanged: key is null";
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSharedPreferenceChanged: sp is null";
        }
    }

    /* compiled from: SecurityViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$onSharedPreferenceChanged$3", f = "SecurityViewModel.kt", i = {}, l = {330}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SharedPreferences $sp;
        int label;
        final /* synthetic */ rpj this$0;

        /* compiled from: SecurityViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$onSharedPreferenceChanged$3$1", f = "SecurityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $locationStatusEnabled;
            final /* synthetic */ boolean $shotInfoStatusEnabled;
            int label;
            final /* synthetic */ rpj this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rpj rpj, boolean z, boolean z2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = rpj;
                this.$locationStatusEnabled = z;
                this.$shotInfoStatusEnabled = z2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$locationStatusEnabled, this.$shotInfoStatusEnabled, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.c().b = this.$locationStatusEnabled;
                    this.this$0.d().b = this.$shotInfoStatusEnabled;
                    rpj rpj = this.this$0;
                    rpj.k.setValue(new opj(rpj.c().a(), this.this$0.d().a(), this.this$0.b().a(), this.this$0.e().a()));
                    this.this$0.g("SharedPreferenceChanged");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SharedPreferences sharedPreferences, rpj rpj, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$sp = sharedPreferences;
            this.this$0 = rpj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.$sp, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.$sp.getBoolean("pref_security_share_send_erase_location", false);
                boolean z2 = this.$sp.getBoolean("pref_security_share_send_erase_take_photo", false);
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                a aVar = new a(this.this$0, z, z2, null);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ rpj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(rpj rpj, String str) {
            super(0);
            this.this$0 = rpj;
            this.$key = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSharedPreferenceChanged: loc:" + this.this$0.c() + ",shot:" + this.this$0.d() + " k=" + this.$key;
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<dxh> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dxh invoke() {
            return new dxh();
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ String $caller;
        final /* synthetic */ boolean $isEraseLocationInfo;
        final /* synthetic */ boolean $isEraseShotInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, boolean z, boolean z2) {
            super(0);
            this.$caller = str;
            this.$isEraseLocationInfo = z;
            this.$isEraseShotInfo = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSecurityShareErasedStatus] caller = " + this.$caller + ", isEraseLocationInfo = " + this.$isEraseLocationInfo + ", isEraseShotInfo = " + this.$isEraseShotInfo;
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ String $caller;
        final /* synthetic */ boolean $isNeedConvertImage;
        final /* synthetic */ boolean $isNeedConvertVideo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z, boolean z2) {
            super(0);
            this.$caller = str;
            this.$isNeedConvertImage = z;
            this.$isNeedConvertVideo = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateShareConvertFormatStatus] caller = " + this.$caller + ", isNeedConvertImage = " + this.$isNeedConvertImage + ", isNeedConvertVideo = " + this.$isNeedConvertVideo;
        }
    }

    /* compiled from: SecurityViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<cn4> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final cn4 invoke() {
            return new cn4();
        }
    }

    public rpj(ShareInnerViewModel shareInnerViewModel, iwh iwh) {
        Intrinsics.checkNotNullParameter(shareInnerViewModel, "mainModel");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        this.f9568a = shareInnerViewModel;
        this.b = iwh;
    }

    public static void h(rpj rpj) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(rpj.f9568a), tfj.f(Dispatchers.INSTANCE), null, new wpj(true, rpj, null), 2, null);
    }

    public final void a(int i2, String str, boolean z) {
        Boolean bool;
        Boolean bool2;
        q6k q6k = this.n;
        if (q6k != null) {
            cpj cpj = this.o;
            if (cpj != null) {
                bool = Boolean.valueOf(cpj.g);
            } else {
                bool = null;
            }
            cpj cpj2 = this.o;
            if (cpj2 != null) {
                bool2 = Boolean.valueOf(cpj2.h);
            } else {
                bool2 = null;
            }
            q6k.a(i2, bool, bool2, str, z);
        }
    }

    public final cn4 b() {
        return (cn4) this.e.getValue();
    }

    public final dxh c() {
        return (dxh) this.c.getValue();
    }

    public final dxh d() {
        return (dxh) this.d.getValue();
    }

    public final cn4 e() {
        return (cn4) this.f.getValue();
    }

    public final boolean f() {
        if (c().f3469a || d().f3469a || b().f2906a || e().f2906a) {
            return true;
        }
        return false;
    }

    @MainThread
    public final void g(String str) {
        boolean z;
        dxh c2 = c();
        boolean z2 = true;
        if (!c2.f3469a || !c2.b) {
            z = false;
        } else {
            z = true;
        }
        dxh d2 = d();
        if (!d2.f3469a || !d2.b) {
            z2 = false;
        }
        kg8.c("SecurityViewModel", 3, new j(str, z, z2));
        cpj cpj = this.o;
        if (cpj != null) {
            cpj.e = z;
            cpj.f = z2;
        }
        OneTouchShareController oneTouchShareController = this.f9568a.T.c;
        if (oneTouchShareController != null) {
            oneTouchShareController.i(z, z2);
        }
    }

    @MainThread
    public final void i(String str) {
        boolean b2 = b().b();
        boolean b3 = e().b();
        kg8.c("SecurityViewModel", 3, new k(str, b2, b3));
        cpj cpj = this.o;
        if (cpj != null) {
            cpj.g = b().b();
            cpj.h = e().b();
        }
        OneTouchShareController oneTouchShareController = this.f9568a.T.c;
        if (oneTouchShareController != null) {
            oneTouchShareController.h(b2, b3);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            kg8.c("SecurityViewModel", 3, e.INSTANCE);
        } else if (sharedPreferences == null) {
            kg8.c("SecurityViewModel", 3, f.INSTANCE);
        } else if (Intrinsics.areEqual("pref_security_share_send_erase_location", str) || Intrinsics.areEqual("pref_security_share_send_erase_take_photo", str)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.f9568a), tfj.f(Dispatchers.INSTANCE), null, new g(sharedPreferences, this, null), 2, null);
            kg8.c("SecurityViewModel", 3, new h(this, str));
        }
    }
}
