package com.oplus.gallery.albumsetpage.personpet.ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e1f;
import com.oplus.aiunit.vision.f1f;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.h1f;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ktk;
import com.oplus.aiunit.vision.l1f;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.prk;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.thj;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.albumsetpage.R$color;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.R$menu;
import com.oplus.gallery.albumsetpage.R$string;
import com.oplus.gallery.albumsetpage.personpet.PersonPetGroupViewData;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuCheckButton;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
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
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PersonPetGroupAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/ui/PersonPetGroupAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetGroupAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetGroupAlbumSetFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,696:1\n1#2:697\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetGroupAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int K0 = 0;
    public MenuItem G0;
    public MenuCheckButton H0;
    public prk I0;
    public final d J0 = new d(this);

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    @SourceDebugExtension({"SMAP\nPersonPetGroupAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetGroupAlbumSetFragment$doViewCreated$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,696:1\n1#2:697\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ PersonPetGroupAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment) {
            super(1);
            this.this$0 = personPetGroupAlbumSetFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            MenuItem menuItem = this.this$0.G0;
            if (menuItem != null) {
                Intrinsics.checkNotNull(num);
                menuItem.setEnabled(num.intValue() > 0);
            }
        }
    }

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PersonPetGroupAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment) {
            super(0);
            this.this$0 = personPetGroupAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = this.this$0;
            int i = PersonPetGroupAlbumSetFragment.K0;
            return Boolean.valueOf(personPetGroupAlbumSetFragment.B4());
        }
    }

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PersonPetGroupAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment) {
            super(0);
            this.this$0 = personPetGroupAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = this.this$0;
            int i = PersonPetGroupAlbumSetFragment.K0;
            return Boolean.valueOf(personPetGroupAlbumSetFragment.z4());
        }
    }

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d implements prk.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PersonPetGroupAlbumSetFragment f13366a;

        /* compiled from: PersonPetGroupAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment$mListener$1$onSaved$2", f = "PersonPetGroupAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $text;
            int label;
            final /* synthetic */ d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
                this.$text = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$text, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:22:0x0053  */
            /* JADX WARNING: Removed duplicated region for block: B:23:0x0055  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r6.label
                    if (r0 != 0) goto L_0x0063
                    kotlin.ResultKt.throwOnFailure(r7)
                    com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment$d r7 = r6.this$0
                    java.lang.String r2 = r6.$text
                    com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment r6 = r7.f13366a
                    com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r6 = r6.k0
                    boolean r7 = r6 instanceof com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel
                    r0 = 0
                    if (r7 == 0) goto L_0x001a
                    com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel r6 = (com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel) r6
                    goto L_0x001b
                L_0x001a:
                    r6 = r0
                L_0x001b:
                    if (r6 == 0) goto L_0x0048
                    java.util.Set r6 = r6.getSelectedItems()
                    java.util.List r6 = kotlin.collections.CollectionsKt.toList(r6)
                    r7 = r6
                    java.util.Collection r7 = (java.util.Collection) r7
                    boolean r7 = r7.isEmpty()
                    r7 = r7 ^ 1
                    if (r7 == 0) goto L_0x0031
                    goto L_0x0032
                L_0x0031:
                    r6 = r0
                L_0x0032:
                    if (r6 == 0) goto L_0x003c
                    r7 = 0
                    java.lang.Object r6 = r6.get(r7)
                    com.oplus.aiunit.vision.fue r6 = (com.oplus.aiunit.vision.fue) r6
                    goto L_0x003d
                L_0x003c:
                    r6 = r0
                L_0x003d:
                    if (r6 == 0) goto L_0x0048
                    java.lang.String r6 = r6.b
                    if (r6 == 0) goto L_0x0048
                    long r6 = java.lang.Long.parseLong(r6)
                    goto L_0x004a
                L_0x0048:
                    r6 = 0
                L_0x004a:
                    r3 = r6
                    com.oplus.gallery.business_lib.api.IScanDM r6 = com.oplus.aiunit.vision.e01.i()
                    android.content.Context r7 = com.oplus.aiunit.vision.zt4.f13129a
                    if (r7 == 0) goto L_0x0055
                    r1 = r7
                    goto L_0x005b
                L_0x0055:
                    java.lang.String r7 = "context"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
                    r1 = r0
                L_0x005b:
                    r5 = 2
                    r0 = r6
                    r0.l(r1, r2, r3, r5)
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                L_0x0063:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public d(PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment) {
            this.f13366a = personPetGroupAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = this.f13366a;
            prk prk = personPetGroupAlbumSetFragment.I0;
            if (prk != null) {
                prk.a();
            }
            personPetGroupAlbumSetFragment.I0 = null;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = this.f13366a;
            if (str == null) {
                int i = PersonPetGroupAlbumSetFragment.K0;
                kg8.G(3, personPetGroupAlbumSetFragment.d0, "onSaved, text is null");
                return;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, str, null), 2, null);
            prk prk = personPetGroupAlbumSetFragment.I0;
            if (prk != null) {
                prk.a();
            }
            personPetGroupAlbumSetFragment.I0 = null;
            fn0.h(null, null, null, null, "", null, 47);
            personPetGroupAlbumSetFragment.exitSelectionMode();
        }
    }

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    @SourceDebugExtension({"SMAP\nPersonPetGroupAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetGroupAlbumSetFragment$onAppUiStateChanged$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,696:1\n1#2:697\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ PersonPetGroupAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment) {
            super(1);
            this.this$0 = personPetGroupAlbumSetFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            prk prk = this.this$0.I0;
            if (prk != null) {
                prk.d();
            }
            Context context = this.this$0.getContext();
            if (context != null) {
                this.this$0.p4(context);
            }
        }
    }

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment$onBottomMenuBarItemClicked$2", f = "PersonPetGroupAlbumSetFragment.kt", i = {}, l = {656}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PersonPetGroupAlbumSetFragment this$0;

        /* compiled from: PersonPetGroupAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment$onBottomMenuBarItemClicked$2$1", f = "PersonPetGroupAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PersonPetGroupAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = personPetGroupAlbumSetFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel;
                ArrayList arrayList;
                boolean z;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AndroidViewModel androidViewModel = this.this$0.k0;
                    Context context = null;
                    if (androidViewModel instanceof PersonPetGroupAlbumSetViewModel) {
                        personPetGroupAlbumSetViewModel = (PersonPetGroupAlbumSetViewModel) androidViewModel;
                    } else {
                        personPetGroupAlbumSetViewModel = null;
                    }
                    if (personPetGroupAlbumSetViewModel != null) {
                        arrayList = personPetGroupAlbumSetViewModel.C();
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return Unit.INSTANCE;
                    }
                    PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = this.this$0;
                    int i = PersonPetGroupAlbumSetFragment.K0;
                    personPetGroupAlbumSetFragment.getClass();
                    IScanDM i2 = e01.i();
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    i2.d(arrayList, context);
                    this.this$0.exitSelectionMode();
                    fn0.h(null, null, "", null, null, null, 59);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = personPetGroupAlbumSetFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                a aVar = new a(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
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
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ PersonPetGroupAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment, SidePaneState sidePaneState) {
            super(0);
            this.this$0 = personPetGroupAlbumSetFragment;
            this.$newState = sidePaneState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: isResumed:");
            sb.append(this.this$0.isResumed());
            sb.append(" newState=");
            sb.append(this.$newState);
            sb.append(' ');
            PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = this.this$0;
            int i = PersonPetGroupAlbumSetFragment.K0;
            sb.append(personPetGroupAlbumSetFragment.X1());
            return sb.toString();
        }
    }

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13367a;

        public h(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f13367a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13367a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13367a;
        }

        public final int hashCode() {
            return this.f13367a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13367a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        kg8.c(this.d0, 3, new g(this, sidePaneState));
        if (isResumed() && sidePaneState.isFlat()) {
            hma.d(Z2(), getContext(), this.P);
            RecyclerView recyclerView = this.j0;
            GridLayoutManager gridLayoutManager = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            }
            if (gridLayoutManager != null) {
                gridLayoutManager.getSpanCount();
            }
            Context context = getContext();
            if (context != null) {
                p4(context);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i, MotionEvent motionEvent) {
        return this.n0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i, int i2, View view, AlbumViewData albumViewData) {
        COUICardView cOUICardView;
        View view2;
        View rootView;
        ListViewModel<Data, TViewData> listViewModel;
        if (!this.n0) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            w2(getResources().getConfiguration().orientation, getResources().getConfiguration().screenWidthDp, getResources().getConfiguration().screenHeightDp);
            int[] iArr = new int[2];
            if (!(!i2() || (view2 = getView()) == null || (rootView = view2.getRootView()) == null)) {
                rootView.getLocationOnScreen(iArr);
            }
            View H = O3().H(i);
            int i3 = R$id.base_fragment_container;
            int[] iArr2 = thj.n;
            Bundle bundle = new Bundle();
            bundle.putParcelable("albumViewData.key", albumViewData);
            if (H instanceof COUICardView) {
                cOUICardView = (COUICardView) H;
            } else {
                cOUICardView = null;
            }
            if (cOUICardView != null) {
                TriggerViewRectGetter triggerViewRectGetter = new TriggerViewRectGetter(cOUICardView, iArr, 0.0f, false, 12, null);
                float radius = cOUICardView.getRadius();
                Intrinsics.checkNotNullParameter(cOUICardView, "view");
                s58.L(bundle, triggerViewRectGetter, radius, zln.f(cOUICardView, 0, 0, false, 4));
            }
            BaseFragment.C2(this, i3, PersonPetDetailAlbumFragment.class, bundle, iArr2, 25);
        } else if (albumViewData != null && (listViewModel = this.k0) != 0) {
            listViewModel.toggleItemSelection(albumViewData.getPosition());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(PersonPetGroupViewData.class, new l1f(context, true, this.k0, new b(this), new c(this), null)));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.albumsetpage_selection_person_pet_group_album_set_split_tab;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004d, code lost:
        if (com.oplus.aiunit.vision.ogj.h(r5) == false) goto L_0x007b;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.jlb U3(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.aiunit.vision.l99$a r0 = new com.oplus.aiunit.vision.l99$a
            r0.<init>()
            int r1 = r4.S2()
            r0.f(r1)
            android.content.res.Resources r1 = r5.getResources()
            int r2 = com.oplus.gallery.albumsetpage.R$dimen.albumsetpage_person_pet_group_album_set_item_edge_margin
            int r1 = r1.getDimensionPixelSize(r2)
            r0.d = r1
            android.content.res.Resources r1 = r5.getResources()
            int r2 = com.oplus.gallery.albumsetpage.R$dimen.albumsetpage_person_pet_group_album_set_item_gap_horizontal
            int r1 = r1.getDimensionPixelSize(r2)
            r0.e(r1)
            boolean r1 = com.oplus.aiunit.vision.ogj.n(r5)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0050
            com.oplus.aiunit.vision.fma r1 = r4.Z2()
            boolean r1 = com.oplus.aiunit.vision.hma.j(r1)
            if (r1 == 0) goto L_0x0047
            com.oplus.aiunit.vision.fma r4 = r4.Z2()
            boolean r4 = com.oplus.aiunit.vision.hma.g(r4)
            if (r4 == 0) goto L_0x0047
            r2 = r3
        L_0x0047:
            if (r2 != 0) goto L_0x006f
            boolean r4 = com.oplus.aiunit.vision.ogj.h(r5)
            if (r4 == 0) goto L_0x007b
            goto L_0x006f
        L_0x0050:
            boolean r1 = com.oplus.aiunit.vision.ogj.j(r5)
            if (r1 == 0) goto L_0x0071
            com.oplus.aiunit.vision.fma r1 = r4.Z2()
            boolean r1 = com.oplus.aiunit.vision.hma.j(r1)
            if (r1 == 0) goto L_0x006b
            com.oplus.aiunit.vision.fma r4 = r4.Z2()
            boolean r4 = com.oplus.aiunit.vision.hma.g(r4)
            if (r4 == 0) goto L_0x006b
            r2 = r3
        L_0x006b:
            if (r2 == 0) goto L_0x006f
            r3 = 3
            goto L_0x007b
        L_0x006f:
            r3 = 2
            goto L_0x007b
        L_0x0071:
            android.content.res.Resources r4 = r5.getResources()
            int r1 = com.oplus.gallery.basebiz.R$integer.basebiz_person_pet_group_columns_num
            int r3 = r4.getInteger(r1)
        L_0x007b:
            r0.g(r3)
            com.oplus.aiunit.vision.l99 r4 = r0.a()
            android.graphics.RectF r0 = r4.g
            android.content.res.Resources r1 = r5.getResources()
            int r2 = com.oplus.gallery.albumsetpage.R$dimen.albumsetpage_person_pet_group_album_set_item_gap_vertical
            float r1 = r1.getDimension(r2)
            r0.top = r1
            android.content.res.Resources r5 = r5.getResources()
            float r5 = r5.getDimension(r2)
            r0.bottom = r5
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment.U3(android.content.Context):com.oplus.aiunit.vision.jlb");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$raw.base_empty_view_normal;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        LiveData<Integer> totalSizeLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            String fue = t1l.l.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            ListViewModel.setViewData$default(listViewModel, new AlbumViewData(fue, 0, "/PersonPet/PersonPetGroupAlbumSet", true, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        }
        this.E0 = true;
        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
        if (listViewModel2 != 0 && (totalSizeLiveData = listViewModel2.getTotalSizeLiveData()) != null) {
            totalSizeLiveData.observe(getViewLifecycleOwner(), new h(new a(this)));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        return R$string.person_pet_group_empty_desc;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.person_pet_group_empty;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new e(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        ViewModel viewModel = new ViewModelProvider(this).get(PersonPetGroupAlbumSetViewModel.class);
        PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel = (PersonPetGroupAlbumSetViewModel) viewModel;
        personPetGroupAlbumSetViewModel.getClass();
        Intrinsics.checkNotNullParameter("LIST", "<set-?>");
        personPetGroupAlbumSetViewModel.f13377a = "LIST";
        return (ListViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        super.f4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            i1f i1f = new uim.a(this) { // from class: com.oplus.aiunit.vision.i1f
                public final /* synthetic */ PersonPetGroupAlbumSetFragment b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.uim.a
                public final void M() {
                    int i = PersonPetGroupAlbumSetFragment.K0;
                    uim uim = uim.this;
                    Intrinsics.checkNotNullParameter(uim, "$this_apply");
                    PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = this.b;
                    Intrinsics.checkNotNullParameter(personPetGroupAlbumSetFragment, "this$0");
                    int i2 = 0;
                    uim.b = false;
                    int i3 = com.oplus.gallery.basebiz.R$string.base_title_select_image;
                    ListViewModel<Data, TViewData> listViewModel = personPetGroupAlbumSetFragment.k0;
                    if (listViewModel != 0) {
                        i2 = listViewModel.getSelectedItemCount();
                    }
                    personPetGroupAlbumSetFragment.F4(i3, i2);
                    FragmentActivity activity = personPetGroupAlbumSetFragment.getActivity();
                    if (activity != null) {
                        activity.invalidateOptionsMenu();
                    }
                }
            };
            Intrinsics.checkNotNullParameter(i1f, "toolbarAnimationListener");
            a3.f10829a = i1f;
            a3.b();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        super.g4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            h1f h1f = new uim.a(this) { // from class: com.oplus.aiunit.vision.h1f
                public final /* synthetic */ PersonPetGroupAlbumSetFragment b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.uim.a
                public final void M() {
                    int i = PersonPetGroupAlbumSetFragment.K0;
                    uim uim = uim.this;
                    Intrinsics.checkNotNullParameter(uim, "$this_apply");
                    PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = this.b;
                    Intrinsics.checkNotNullParameter(personPetGroupAlbumSetFragment, "this$0");
                    uim.b = true;
                    COUIToolbar cOUIToolbar = personPetGroupAlbumSetFragment.F;
                    if (cOUIToolbar != null) {
                        cOUIToolbar.setTitle(personPetGroupAlbumSetFragment.getString(com.oplus.gallery.basebiz.R$string.group_photo));
                    }
                    FragmentActivity activity = personPetGroupAlbumSetFragment.getActivity();
                    if (activity != null) {
                        activity.invalidateOptionsMenu();
                    }
                }
            };
            Intrinsics.checkNotNullParameter(h1f, "toolbarAnimationListener");
            a3.f10829a = h1f;
            a3.b();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel;
        String str;
        fue fue;
        MediaObject mediaObject;
        shc shc;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        super.j3(menuItem);
        int itemId = menuItem.getItemId();
        prk prk = null;
        if (itemId == com.oplus.gallery.albumsetpage.R$id.action_rename) {
            ListViewModel listViewModel = this.k0;
            if (listViewModel instanceof PersonPetGroupAlbumSetViewModel) {
                personPetGroupAlbumSetViewModel = (PersonPetGroupAlbumSetViewModel) listViewModel;
            } else {
                personPetGroupAlbumSetViewModel = null;
            }
            if (personPetGroupAlbumSetViewModel != null) {
                List list = CollectionsKt.toList(personPetGroupAlbumSetViewModel.getSelectedItems());
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (list != null) {
                    fue = (fue) list.get(0);
                } else {
                    fue = null;
                }
                if (fue != null) {
                    mediaObject = fue.f();
                } else {
                    mediaObject = null;
                }
                if (mediaObject instanceof shc) {
                    shc = (shc) mediaObject;
                } else {
                    shc = null;
                }
                if (shc != null) {
                    str = shc.G();
                    if (str == null) {
                        str = shc.E();
                        Intrinsics.checkNotNullExpressionValue(str, "getName(...)");
                    } else {
                        Intrinsics.checkNotNull(str);
                    }
                } else {
                    str = "";
                }
            } else {
                str = null;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                prk.a aVar = new prk.a();
                Intrinsics.checkNotNullParameter(activity, "context");
                aVar.b = activity;
                aVar.d(getResources().getString(com.oplus.gallery.basebiz.R$string.name_the_group_photo));
                Resources resources = getResources();
                int i = com.oplus.gallery.basebiz.R$string.main_face_group_edit_hint;
                aVar.c(resources.getString(i));
                aVar.f = Integer.valueOf(i);
                int i2 = com.oplus.gallery.basebiz.R$string.person_pet_group_name_invalid_and_re_input;
                aVar.g = Integer.valueOf(i2);
                aVar.h = Integer.valueOf(i2);
                aVar.i = Integer.valueOf(i2);
                aVar.f8660a = this.J0;
                aVar.b(str);
                prk = aVar.a();
            }
            this.I0 = prk;
            if (prk != null) {
                prk.c();
            }
        } else if (itemId == com.oplus.gallery.albumsetpage.R$id.action_disband_group) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new f(this, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        Menu menu;
        boolean z;
        Integer num;
        FragmentActivity activity;
        int i;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            int selectedItemCount = listViewModel.getSelectedItemCount();
            if (this.n0) {
                F4(com.oplus.gallery.basebiz.R$string.base_title_select_image, selectedItemCount);
                MenuCheckButton menuCheckButton = this.H0;
                Integer num2 = null;
                if (menuCheckButton != null) {
                    num = Integer.valueOf(menuCheckButton.getState());
                } else {
                    num = null;
                }
                MenuCheckButton menuCheckButton2 = this.H0;
                if (menuCheckButton2 != null) {
                    if (a4()) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    menuCheckButton2.setState(i);
                }
                MenuCheckButton menuCheckButton3 = this.H0;
                if (menuCheckButton3 != null) {
                    num2 = Integer.valueOf(menuCheckButton3.getState());
                }
                if (!Intrinsics.areEqual(num, num2) && (activity = getActivity()) != null) {
                    activity.invalidateOptionsMenu();
                }
            }
            BottomNavigationView Q2 = Q2();
            if (!(Q2 == null || (menu = Q2.getMenu()) == null)) {
                MenuItem findItem = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_rename);
                Intrinsics.checkNotNullExpressionValue(findItem, "findItem(...)");
                boolean z2 = true;
                if (selectedItemCount == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (findItem.isEnabled() != z) {
                    findItem.setEnabled(z);
                }
                MenuItem findItem2 = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_disband_group);
                Intrinsics.checkNotNullExpressionValue(findItem2, "findItem(...)");
                if (selectedItemCount <= 0) {
                    z2 = false;
                }
                if (findItem2.isEnabled() != z2) {
                    findItem2.setEnabled(z2);
                }
            }
            if (selectedItemCount == listViewModel.getTotalSize() || selectedItemCount == 0) {
                O3().notifyItemRangeChanged(0, O3().getItemCount());
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(context.getResources().getDimension(R$dimen.albumsetpage_person_pet_group_album_set_item_corner_radius)));
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 1);
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(context.getResources().getDimension(R$dimen.albumsetpage_person_pet_group_album_set_item_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.albumsetpage_person_pet_group_item_drawable_frame_stroke_color)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getColor(context, R$color.albumsetpage_person_pet_group_bg_color)));
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        int i;
        MenuCheckButton menuCheckButton;
        int i2;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.clearMenu();
            }
            boolean z = true;
            if (this.n0) {
                COUIToolbar cOUIToolbar2 = this.F;
                if (cOUIToolbar2 != null) {
                    cOUIToolbar2.setIsTitleCenterStyle(true);
                }
                TemplateFragment.t3(this, false);
            } else {
                TemplateFragment.t3(this, true);
                COUIToolbar cOUIToolbar3 = this.F;
                if (cOUIToolbar3 != null) {
                    cOUIToolbar3.setIsTitleCenterStyle(false);
                }
                E4();
            }
            MenuButton menuButton = null;
            this.H0 = null;
            this.G0 = null;
            if (this.n0) {
                menuInflater.inflate(com.oplus.gallery.basebiz.R$menu.base_opt_album_selection, menu);
                MenuItem findItem = menu.findItem(R$id.action_select_all);
                if (findItem != null) {
                    View actionView = findItem.getActionView();
                    if (actionView instanceof MenuCheckButton) {
                        menuCheckButton = (MenuCheckButton) actionView;
                    } else {
                        menuCheckButton = null;
                    }
                    this.H0 = menuCheckButton;
                    if (menuCheckButton != null) {
                        if (a4()) {
                            i2 = 2;
                        } else {
                            i2 = 0;
                        }
                        menuCheckButton.setState(i2);
                        menuCheckButton.setOnClickListener(new f1f(0, this, findItem));
                    }
                }
                MenuItem findItem2 = menu.findItem(R$id.action_cancel);
                if (findItem2 != null) {
                    View actionView2 = findItem2.getActionView();
                    if (actionView2 instanceof MenuButton) {
                        menuButton = (MenuButton) actionView2;
                    }
                    if (menuButton != null) {
                        menuButton.setOnClickListener(new View.OnClickListener(findItem2) { // from class: com.oplus.aiunit.vision.g1f
                            public final /* synthetic */ MenuItem b;

                            {
                                this.b = r2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i3 = PersonPetGroupAlbumSetFragment.K0;
                                PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = PersonPetGroupAlbumSetFragment.this;
                                Intrinsics.checkNotNullParameter(personPetGroupAlbumSetFragment, "this$0");
                                MenuItem menuItem = this.b;
                                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                                if (!e8k.g()) {
                                    personPetGroupAlbumSetFragment.onOptionsItemSelected(menuItem);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            menuInflater.inflate(R$menu.albumsetpage_opt_person_pet_group_set, menu);
            MenuItem findItem3 = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_select);
            this.G0 = findItem3;
            if (findItem3 != null) {
                ListViewModel<Data, TViewData> listViewModel = this.k0;
                if (listViewModel != 0) {
                    i = listViewModel.getTotalSize();
                } else {
                    i = 0;
                }
                if (i <= 0) {
                    z = false;
                }
                findItem3.setEnabled(z);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == com.oplus.gallery.albumsetpage.R$id.action_select) {
            fn0.c(null, null, null, null, null, "2", null, null, null, 991);
            D3();
            return true;
        } else if (itemId == R$id.action_cancel) {
            exitSelectionMode();
            return true;
        } else if (itemId == com.oplus.gallery.albumsetpage.R$id.action_add) {
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            FragmentManager supportFragmentManager = requireActivity.getSupportFragmentManager();
            Bundle createBundle = new SelectAlbumInputData(getString(com.oplus.gallery.basebiz.R$string.choose_people_and_pets), 0, null, "", 0, 0, "/PersonPet/PersonPetAlbumSet", null, true, 166, null).createBundle();
            createBundle.putString("request_key", "createPersonPetGroup.requestKey");
            PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_album_panel_dialog"), 8);
            if (panelDialog == null) {
                return true;
            }
            panelDialog.R1("createPersonPetGroup.requestKey", new e1f(0, panelDialog, requireActivity));
            return true;
        } else if (itemId != R$id.action_select_all) {
            super.onOptionsItemSelected(menuItem);
            return true;
        } else if (!a4()) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel == 0) {
                return true;
            }
            listViewModel.selectAll();
            Unit unit = Unit.INSTANCE;
            return true;
        } else {
            ListViewModel<Data, TViewData> listViewModel2 = this.k0;
            if (listViewModel2 == 0) {
                return true;
            }
            listViewModel2.unselectAll();
            Unit unit2 = Unit.INSTANCE;
            return true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem findItem;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        super.onPrepareOptionsMenu(menu);
        if (isResumed() && (findItem = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_select)) != null) {
            findItem.setVisible(!this.n0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.aiunit.vision.cae
    public final void q0(Animation animation, int i) {
        ListViewModel<Data, TViewData> listViewModel;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(animation, "animation");
        if ((i == thj.l || i == ktk.j) && (listViewModel = this.k0) != 0) {
            listViewModel.setNeedSkipRefreshData(false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
        COUIToolbar cOUIToolbar;
        super.r4();
        if (R3() && (cOUIToolbar = this.F) != null) {
            cOUIToolbar.setTitle(com.oplus.gallery.basebiz.R$string.group_photo);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.aiunit.vision.cae
    public final void t1(Animation animation, int i) {
        ListViewModel<Data, TViewData> listViewModel;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (i == thj.k && (listViewModel = this.k0) != 0) {
            listViewModel.setNeedSkipRefreshData(true);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }
}
