package com.oplus.gallery.cast_page;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.oplus.aiunit.vision.aoh;
import com.oplus.aiunit.vision.aph;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.boh;
import com.oplus.aiunit.vision.c4o;
import com.oplus.aiunit.vision.coh;
import com.oplus.aiunit.vision.doh;
import com.oplus.aiunit.vision.eoh;
import com.oplus.aiunit.vision.epm;
import com.oplus.aiunit.vision.f2l;
import com.oplus.aiunit.vision.fbh;
import com.oplus.aiunit.vision.foh;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.goh;
import com.oplus.aiunit.vision.iqh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.loh;
import com.oplus.aiunit.vision.moh;
import com.oplus.aiunit.vision.mv3;
import com.oplus.aiunit.vision.nmb;
import com.oplus.aiunit.vision.noh;
import com.oplus.aiunit.vision.oph;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r5a;
import com.oplus.aiunit.vision.s5a;
import com.oplus.aiunit.vision.soh;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.toh;
import com.oplus.aiunit.vision.tqh;
import com.oplus.aiunit.vision.udh;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.wl4;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ynh;
import com.oplus.aiunit.vision.ype;
import com.oplus.aiunit.vision.z5n;
import com.oplus.aiunit.vision.znh;
import com.oplus.aiunit.vision.zoh;
import com.oplus.aiunit.vision.zpe;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.cast_page.viewmodel.PresentationOwner;
import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.framework.abilities.cast.PlayState;
import com.oplus.gallery.framework.abilities.cast.action.PlayerOperation;
import com.oplus.gallery.framework.abilities.cast.action.SnapbackFrom;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PresentationCustomContent.kt */
/* loaded from: classes8.dex */
public final class PresentationCustomContent implements s5a {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super fbh, Unit> f13737a;
    public Function1<? super PlayState, Unit> b;
    public f2l c;
    public boolean d;
    public final Lazy e = LazyKt.lazy(c.INSTANCE);
    public final Lazy f = LazyKt.lazy(new Function0<PresentationContentViewModel>(this) { // from class: com.oplus.gallery.cast_page.PresentationCustomContent$viewModel$2
        final /* synthetic */ PresentationCustomContent this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PresentationContentViewModel invoke() {
            this.this$0.e().getClass();
            ViewModelStore viewModelStore = new ViewModelStore();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return (PresentationContentViewModel) new ViewModelProvider(viewModelStore, new ViewModelProvider.AndroidViewModelFactory(this.this$0, context) { // from class: com.oplus.gallery.cast_page.PresentationCustomContent$viewModel$2.1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ PresentationCustomContent f13740a;

                {
                    this.f13740a = r1;
                    Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type android.app.Application");
                }

                @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> cls) {
                    Intrinsics.checkNotNullParameter(cls, "modelClass");
                    T t = (T) super.create(cls);
                    if (t instanceof LifecycleObserver) {
                        this.f13740a.e().f13751a.addObserver((LifecycleObserver) t);
                    }
                    return t;
                }
            }, null, 4, null).get(PresentationContentViewModel.class);
        }
    });
    public ynh g;

    /* compiled from: PresentationCustomContent.kt */
    @DebugMetadata(c = "com.oplus.gallery.cast_page.PresentationCustomContent$onCastActionHandle$1", f = "PresentationCustomContent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ r5a $action;
        int label;
        final /* synthetic */ PresentationCustomContent this$0;

        /* compiled from: PresentationCustomContent.kt */
        /* renamed from: com.oplus.gallery.cast_page.PresentationCustomContent$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0701a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f13738a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f13738a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(r5a r5a, PresentationCustomContent presentationCustomContent, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$action = r5a;
            this.this$0 = presentationCustomContent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$action, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ViewPager viewPager;
            View view;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int i = C0701a.f13738a[((nmb) this.$action).f7654a.ordinal()];
                ViewGroup viewGroup = null;
                if (i == 1) {
                    PresentationCustomContent presentationCustomContent = this.this$0;
                    presentationCustomContent.getClass();
                    kg8.e("PresentationCustomContent", "onCreate", null);
                    ynh ynh = presentationCustomContent.g;
                    if (ynh != null) {
                        int i2 = R$id.cast_presentation_photo_pager;
                        View view2 = ynh.c;
                        ynh.f = (PhotoPager) view2.findViewById(i2);
                        PresentationOwner presentationOwner = ynh.f12632a;
                        PresentationContentViewModel presentationContentViewModel = ynh.b;
                        oph oph = new oph(presentationOwner, presentationContentViewModel);
                        ynh.g = oph;
                        oph.d = new znh(ynh);
                        PhotoPager photoPager = ynh.f;
                        int i3 = 0;
                        if (photoPager != null) {
                            photoPager.setHostLifecycle(presentationOwner);
                            Context context = view2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            photoPager.setLoadingStrategy(new c4o(new tqh(context, presentationContentViewModel, new aoh(photoPager)), 0, 6));
                            photoPager.setAdapter(ynh.g);
                            photoPager.setVisibility(0);
                        }
                        PhotoPager photoPager2 = ynh.f;
                        if (photoPager2 != null) {
                            int childCount = photoPager2.getChildCount();
                            while (true) {
                                if (i3 >= childCount) {
                                    kg8.K("PresentationContentView", "findInternalViewByType did not find child type", null);
                                    view = null;
                                    break;
                                }
                                view = photoPager2.getChildAt(i3);
                                if (view != null) {
                                    Intrinsics.checkNotNull(view);
                                    if (view instanceof ViewPager) {
                                        break;
                                    }
                                }
                                i3++;
                            }
                            viewPager = (ViewPager) view;
                        } else {
                            viewPager = null;
                        }
                        ynh.h = viewPager;
                        view2.post(new mv3(ynh, 2));
                        presentationContentViewModel.u.observe(presentationOwner, new ynh.e(new boh(ynh)));
                        PresentationContentViewModel.b bVar = presentationContentViewModel.z;
                        bVar.c.observe(presentationOwner, new ynh.e(new coh(ynh)));
                        bVar.e.observe(presentationOwner, new ynh.e(new doh(ynh)));
                        presentationContentViewModel.Q.observe(presentationOwner, new ynh.e(new eoh(ynh)));
                        presentationContentViewModel.R.observe(presentationOwner, new ynh.e(new foh(ynh)));
                        presentationContentViewModel.S.observe(presentationOwner, new ynh.e(new goh(ynh)));
                        if (bi8.l()) {
                            if (view2 instanceof ViewGroup) {
                                viewGroup = (ViewGroup) view2;
                            }
                            if (viewGroup != null) {
                                TextView textView = new TextView(viewGroup.getContext());
                                ynh.d = textView;
                                textView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                                textView.setTextColor(-65536);
                                textView.setAlpha(0.5f);
                                viewGroup.addView(textView, -2, -2);
                            }
                        }
                        TextView textView2 = ynh.d;
                        if (textView2 != null) {
                            textView2.setText("Presentation Debug");
                        }
                    }
                    presentationCustomContent.g();
                    presentationCustomContent.f().T.observe(presentationCustomContent.e(), new d(new zoh(presentationCustomContent)));
                    presentationCustomContent.f().U.observe(presentationCustomContent.e(), new d(new aph(presentationCustomContent)));
                } else if (i == 2) {
                    PresentationCustomContent presentationCustomContent2 = this.this$0;
                    presentationCustomContent2.getClass();
                    kg8.e("PresentationCustomContent", "onStart", null);
                    presentationCustomContent2.g();
                } else if (i != 3) {
                    kg8.e("PresentationCustomContent", "onCastActionHandle no need to handle the event:" + ((nmb) this.$action).f7654a, null);
                } else {
                    PresentationCustomContent presentationCustomContent3 = this.this$0;
                    presentationCustomContent3.getClass();
                    kg8.e("PresentationCustomContent", "onDestroy", null);
                    presentationCustomContent3.g = null;
                    presentationCustomContent3.e().f13751a.removeObserver(presentationCustomContent3.f());
                    presentationCustomContent3.e().getClass();
                    new ViewModelStore().clear();
                }
                PresentationOwner e = this.this$0.e();
                Lifecycle.Event event = ((nmb) this.$action).f7654a;
                e.getClass();
                Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
                Lifecycle.State targetState = event.getTargetState();
                LifecycleRegistry lifecycleRegistry = e.f13751a;
                lifecycleRegistry.setCurrentState(targetState);
                lifecycleRegistry.handleLifecycleEvent(event);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PresentationCustomContent.kt */
    @DebugMetadata(c = "com.oplus.gallery.cast_page.PresentationCustomContent$onCastActionHandle$2", f = "PresentationCustomContent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ r5a $action;
        int label;
        final /* synthetic */ PresentationCustomContent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PresentationCustomContent presentationCustomContent, r5a r5a, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = presentationCustomContent;
            this.$action = r5a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ynh ynh = this.this$0.g;
                if (ynh != null) {
                    udh udh = (udh) this.$action;
                    PlayerOperation playerOperation = udh.f10767a;
                    long j = (long) udh.b;
                    long j2 = (long) udh.d;
                    Intrinsics.checkNotNullParameter(playerOperation, "operation");
                    int i = ynh.b.f12634a[playerOperation.ordinal()];
                    PresentationContentViewModel presentationContentViewModel = ynh.b;
                    if (i == 1) {
                        presentationContentViewModel.W().m.b.j(PlaybackState.PLAYING, PlaybackRequest.PLAY);
                    } else if (i == 2) {
                        presentationContentViewModel.W().m.b.j(PlaybackState.PAUSED, PlaybackRequest.PAUSE);
                    } else if (i == 3) {
                        iqh iqh = presentationContentViewModel.W().m;
                        iqh.b.a(RangesKt.coerceIn(j, 0L, iqh.b.getDuration()), null);
                    } else if (i != 4) {
                        kg8.e("PresentationContentView", "onPlayerOperationHandle no need to handle the op:" + playerOperation, null);
                    } else {
                        presentationContentViewModel.W().i = j2;
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PresentationCustomContent.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<PresentationOwner> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PresentationOwner invoke() {
            return new PresentationOwner();
        }
    }

    /* compiled from: PresentationCustomContent.kt */
    /* loaded from: classes8.dex */
    public static final class d implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13739a;

        public d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13739a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13739a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13739a;
        }

        public final int hashCode() {
            return this.f13739a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13739a.invoke(obj);
        }
    }

    @Override // com.oplus.aiunit.vision.s5a
    public final void a(f2l f2l) {
        this.d = false;
        this.c = f2l;
    }

    @Override // com.oplus.aiunit.vision.s5a
    public final f2l b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.s5a
    public final void c(r5a r5a, Function3<? super Integer, ? super r5a, ? super String, Unit> function3) {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(r5a, TrackHelper.KEY_ACTION_NAME);
        boolean z = r5a instanceof nmb;
        y41 y41 = y41.f12395a;
        Boolean bool = null;
        if (z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new a(r5a, this, null), 2, null);
            return;
        }
        boolean z2 = false;
        if (r5a instanceof udh) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new b(this, r5a, null), 2, null);
            if (function3 != null) {
                function3.invoke(0, r5a, null);
                return;
            }
            return;
        }
        boolean z3 = true;
        if (r5a instanceof z5n) {
            if (!this.d) {
                g();
                return;
            }
            ynh ynh = this.g;
            if (ynh != null) {
                int i = ((z5n) r5a).f;
                if (!ynh.e) {
                    kg8.i("PresentationContentView", new loh(i), 2);
                    return;
                }
                int i2 = PresentationContentViewModel.X;
                PresentationContentViewModel presentationContentViewModel = ynh.b;
                int c2 = PresentationContentViewModel.Companion.c(presentationContentViewModel.u);
                if (i >= 0 && i < PresentationContentViewModel.Companion.c(presentationContentViewModel.u)) {
                    z2 = true;
                }
                if (!z2) {
                    kg8.i("PresentationContentView", new moh(c2, i), 2);
                } else {
                    Job unused3 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new noh(i, ynh, null), 2, null);
                }
            }
        } else if (r5a instanceof epm) {
            PresentationContentViewModel f4 = f();
            epm epm = (epm) r5a;
            f4.getClass();
            Intrinsics.checkNotNullParameter(epm, TrackHelper.KEY_ACTION_NAME);
            float coerceAtLeast = RangesKt.coerceAtLeast(epm.c, 1.0f);
            boolean z4 = epm.h;
            float f5 = epm.d;
            if (z4) {
                f2 = epm.j;
            } else {
                f2 = f5 - f4.A;
            }
            f4.A = f5;
            boolean z5 = epm.i;
            float f6 = epm.e;
            if (z5) {
                f3 = epm.k;
            } else {
                f3 = f6 - f4.B;
            }
            f4.B = f6;
            bd2.f(f4.R, new PresentationContentViewModel.i(coerceAtLeast, epm.g, f2, f3));
            if (function3 != null) {
                function3.invoke(0, r5a, "");
            }
        } else if (r5a instanceof ype) {
            PresentationContentViewModel f7 = f();
            ype ype = (ype) r5a;
            int i3 = ype.f12660a;
            Integer value = f7.z.f13742a.getValue();
            if (value == null) {
                value = 0;
            }
            int intValue = value.intValue();
            float f8 = ype.b;
            if (i3 >= intValue) {
                f = f8;
            } else {
                f = f8 - 1.0f;
            }
            if (bi8.l()) {
                kg8.i("PresentationContentViewModel", new toh(i3, intValue, f8, f), 2);
            }
            bd2.f(f7.Q, new Pair(Integer.valueOf(i3), Integer.valueOf((int) (f * ((float) f7.O)))));
        } else if (r5a instanceof zpe) {
            ((zpe) r5a).getClass();
            if (SnapbackFrom.ROTATE == null) {
                PresentationContentViewModel f9 = f();
                PresentationContentViewModel.b bVar = f9.z;
                Integer value2 = bVar.f13742a.getValue();
                if (value2 != null && value2.intValue() == 0) {
                    bd2.f(f9.S, Boolean.TRUE);
                    return;
                }
                kg8.e("PresentationContentViewModel", "[snapback] no need to snapback since position=0 focusSlot=" + bVar.f13742a.getValue(), null);
            }
        } else if (r5a instanceof wl4) {
            wl4 wl4 = (wl4) r5a;
            if (Intrinsics.areEqual(wl4.f11737a, "key_can_refresh_data")) {
                PresentationContentViewModel f10 = f();
                V v = wl4.b;
                if (v instanceof Boolean) {
                    bool = (Boolean) v;
                }
                if (bool != null) {
                    z3 = bool.booleanValue();
                }
                f10.isActive = z3;
            }
        } else {
            kg8.e("PresentationCustomContent", "onCastActionHandle no need to handle the action:" + r5a, null);
        }
    }

    @Override // com.oplus.aiunit.vision.s5a
    public final View d(View view) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "rootView");
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            ynh ynh = this.g;
            if (ynh == null) {
                ynh = new ynh(e(), f(), viewGroup);
            }
            this.g = ynh;
            return ynh.c;
        }
        LinearLayout linearLayout = new LinearLayout(view.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(-65536);
        return linearLayout;
    }

    public final PresentationOwner e() {
        return (PresentationOwner) this.e.getValue();
    }

    public final PresentationContentViewModel f() {
        return (PresentationContentViewModel) this.f.getValue();
    }

    public final void g() {
        Unit unit;
        String str;
        String str2;
        if (this.d) {
            kg8.e("PresentationCustomContent", "reloadSourceData sourceDataChangedConsumed=true no need reload", null);
            return;
        }
        f2l f2l = this.c;
        if (f2l != null) {
            kg8.e("PresentationCustomContent", "reloadSourceData sourceData=" + f2l, null);
            PresentationContentViewModel f = f();
            f.getClass();
            Intrinsics.checkNotNullParameter(f2l, "sourceData");
            kg8.i("PresentationContentViewModel", new soh(f, f2l), 2);
            f2l f2l2 = f.P;
            if (f2l2 != null) {
                str = f2l2.b;
            } else {
                str = null;
            }
            if (f2l2 != null) {
                str2 = f2l2.c;
            } else {
                str2 = null;
            }
            f.P = f2l;
            String str3 = f2l.b;
            boolean areEqual = Intrinsics.areEqual(str, str3);
            PresentationContentViewModel.b bVar = f.z;
            if (!areEqual || Intrinsics.areEqual(str2, f2l.c)) {
                f.releaseViewDataAndRange();
                int i = PresentationContentViewModel.X;
                fu1<qlc, vbb> a2 = PresentationContentViewModel.Companion.a();
                Intrinsics.checkNotNullParameter(a2, "<set-?>");
                f.D = a2;
                f.E = null;
                bd2.f(f.u, null);
                f.setTotalSize(-1);
                uln uln = new uln(str3, f2l.d, f2l.f3942a);
                Bundle bundle = f2l.e;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                f.setViewData(uln, bundle);
                bVar.a();
                kg8.e("PresentationContentViewModel", "[resetSourceData] end", null);
            } else {
                bVar.a();
            }
            this.d = true;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.e("PresentationCustomContent", "reloadSourceData sourceData is null", null);
        }
    }
}
