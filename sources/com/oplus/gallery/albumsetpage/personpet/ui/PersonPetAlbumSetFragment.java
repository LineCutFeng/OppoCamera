package com.oplus.gallery.albumsetpage.personpet.ui;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.a65;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bze;
import com.oplus.aiunit.vision.cze;
import com.oplus.aiunit.vision.db1;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fze;
import com.oplus.aiunit.vision.gye;
import com.oplus.aiunit.vision.gze;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.hye;
import com.oplus.aiunit.vision.iye;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.jye;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.ktk;
import com.oplus.aiunit.vision.kye;
import com.oplus.aiunit.vision.kze;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lk;
import com.oplus.aiunit.vision.lye;
import com.oplus.aiunit.vision.lze;
import com.oplus.aiunit.vision.mid;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.mye;
import com.oplus.aiunit.vision.oa1;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.prk;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.so0;
import com.oplus.aiunit.vision.sze;
import com.oplus.aiunit.vision.thj;
import com.oplus.aiunit.vision.tze;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.uze;
import com.oplus.aiunit.vision.v92;
import com.oplus.aiunit.vision.vd0;
import com.oplus.aiunit.vision.vri;
import com.oplus.aiunit.vision.vye;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.albumsetpage.R$color;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.R$menu;
import com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumViewData;
import com.oplus.gallery.albumsetpage.personpet.PersonPetGroupViewData;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetListItemAnimator;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Function;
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
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PersonPetAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1110:1\n329#2,2:1111\n331#2,2:1121\n142#3,8:1113\n1#4:1123\n29#5:1124\n29#5:1126\n81#6:1125\n81#6:1127\n*S KotlinDebug\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment\n*L\n223#1:1111,2\n223#1:1121,2\n225#1:1113,8\n1009#1:1124\n1086#1:1126\n1009#1:1125\n1086#1:1127\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int Q0;
    public boolean H0;
    public prk I0;
    public vye N0;
    public final String G0 = "person_album_set_fragment";
    public final r J0 = new r(this);
    public final s K0 = new s(this);
    public final a L0 = new a(this);
    public final oa1<FloatingTipsView> M0 = new oa1<>(LifecycleOwnerKt.getLifecycleScope(this), null, false, new l(this), 6);
    public final Lazy O0 = LazyKt.lazy(k.INSTANCE);
    public boolean P0 = true;

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a implements prk.b {

        /* renamed from: a */
        public final /* synthetic */ PersonPetAlbumSetFragment f13362a;

        /* compiled from: PersonPetAlbumSetFragment.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$a$a */
        /* loaded from: classes8.dex */
        public static final class C0627a extends Lambda implements Function1<AlbumViewData, Unit> {
            final /* synthetic */ String $text;
            final /* synthetic */ PersonPetAlbumSetFragment this$0;
            final /* synthetic */ a this$1;

            /* compiled from: PersonPetAlbumSetFragment.kt */
            @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$confirmListener$1$onSaved$2$1", f = "PersonPetAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$a$a$a */
            /* loaded from: classes8.dex */
            public static final class C0628a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ AlbumViewData $albumViewData;
                final /* synthetic */ String $text;
                int label;
                final /* synthetic */ a this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0628a(a aVar, AlbumViewData albumViewData, String str, Continuation<? super C0628a> continuation) {
                    super(2, continuation);
                    this.this$0 = aVar;
                    this.$albumViewData = albumViewData;
                    this.$text = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0628a(this.this$0, this.$albumViewData, this.$text, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    long j;
                    Context context;
                    int i;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        a aVar = this.this$0;
                        AlbumViewData albumViewData = this.$albumViewData;
                        String str = this.$text;
                        aVar.getClass();
                        if (albumViewData instanceof PersonPetGroupViewData) {
                            j = ((PersonPetGroupViewData) albumViewData).getGroupId();
                        } else if (albumViewData instanceof PersonPetAlbumViewData) {
                            j = ((PersonPetAlbumViewData) albumViewData).getPersonPetId();
                        } else {
                            kg8.e("PersonPetAlbumSetFragment", "getAlbumId: viewData clz type not support!!", null);
                            j = 0;
                        }
                        IScanDM i2 = e01.i();
                        Context context2 = zt4.f13129a;
                        if (context2 != null) {
                            context = context2;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        String modelType = albumViewData.getModelType();
                        int hashCode = modelType.hashCode();
                        if (hashCode == -983582202) {
                            modelType.equals("/PersonPet/PersonAlbum");
                        } else if (hashCode != 1600878150) {
                            if (hashCode == 1835132452 && modelType.equals("/PersonPet/PetAlbum")) {
                                i = 1;
                                i2.l(context, str, j, i);
                                return Unit.INSTANCE;
                            }
                        } else if (modelType.equals("/PersonPet/PersonPetGroupAlbum")) {
                            i = 2;
                            i2.l(context, str, j, i);
                            return Unit.INSTANCE;
                        }
                        i = 0;
                        i2.l(context, str, j, i);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0628a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0627a(PersonPetAlbumSetFragment personPetAlbumSetFragment, a aVar, String str) {
                super(1);
                this.this$0 = personPetAlbumSetFragment;
                this.this$1 = aVar;
                this.$text = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
                invoke(albumViewData);
                return Unit.INSTANCE;
            }

            public final void invoke(AlbumViewData albumViewData) {
                Intrinsics.checkNotNullParameter(albumViewData, "albumViewData");
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new C0628a(this.this$1, albumViewData, this.$text, null), 2, null);
                fn0.h(null, null, null, null, "", null, 47);
                prk prk = this.this$0.I0;
                if (prk != null) {
                    prk.a();
                }
                PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
                personPetAlbumSetFragment.I0 = null;
                if (personPetAlbumSetFragment.isResumed()) {
                    this.this$0.exitSelectionMode();
                }
            }
        }

        public a(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            this.f13362a = personPetAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.f13362a;
            prk prk = personPetAlbumSetFragment.I0;
            if (prk != null) {
                prk.a();
            }
            personPetAlbumSetFragment.I0 = null;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            int i = PersonPetAlbumSetFragment.Q0;
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.f13362a;
            personPetAlbumSetFragment.getClass();
            if (str == null) {
                kg8.G(3, personPetAlbumSetFragment.d0, "onSaved, text is null");
            } else {
                personPetAlbumSetFragment.Q4(new C0627a(personPetAlbumSetFragment, this, str));
            }
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* compiled from: PersonPetAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ PersonPetAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
                super(0);
                this.this$0 = personPetAlbumSetFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "initRecyclerView onAnimationsFinished refresh=" + this.this$0.O3().y;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(0);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
            int i = PersonPetAlbumSetFragment.Q0;
            kg8.c(personPetAlbumSetFragment.d0, 3, new a(personPetAlbumSetFragment));
            MultiTypeListAdapter.S(this.this$0.O3(), null, this.this$0.O3().y, 1);
            this.this$0.O3().y = false;
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(0);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
            int i = PersonPetAlbumSetFragment.Q0;
            return Boolean.valueOf(personPetAlbumSetFragment.B4());
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(0);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
            int i = PersonPetAlbumSetFragment.Q0;
            return Boolean.valueOf(personPetAlbumSetFragment.z4());
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Pair<? extends Integer, ? extends Integer>> {
        public e(Object obj) {
            super(0, obj, PersonPetAlbumSetFragment.class, "getItemSize", "getItemSize()Lkotlin/Pair;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pair<? extends Integer, ? extends Integer> invoke() {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = (PersonPetAlbumSetFragment) this.receiver;
            int i = PersonPetAlbumSetFragment.Q0;
            int S2 = personPetAlbumSetFragment.S2();
            if (S2 < personPetAlbumSetFragment.requireContext().getResources().getDimensionPixelSize(R$dimen.face_album_set_medium_width)) {
                int dimensionPixelSize = S2 - (personPetAlbumSetFragment.requireContext().getResources().getDimensionPixelSize(R$dimen.base_person_pet_group_title_padding_h) * 2);
                return new Pair<>(Integer.valueOf(dimensionPixelSize), Integer.valueOf((int) (((double) dimensionPixelSize) * 0.7317073170731707d)));
            }
            return new Pair<>(Integer.valueOf(personPetAlbumSetFragment.requireContext().getResources().getDimensionPixelSize(com.oplus.gallery.albumsetpage.R$dimen.albumsetpage_person_pet_group_album_set_item_width)), Integer.valueOf(personPetAlbumSetFragment.requireContext().getResources().getDimensionPixelSize(com.oplus.gallery.albumsetpage.R$dimen.albumsetpage_person_pet_group_album_set_item_height)));
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        public f(Object obj) {
            super(0, obj, PersonPetAlbumSetFragment.class, "gotoGroupAlbumSetPage", "gotoGroupAlbumSetPage()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = (PersonPetAlbumSetFragment) this.receiver;
            int i = PersonPetAlbumSetFragment.Q0;
            personPetAlbumSetFragment.getClass();
            BaseFragment.C2(personPetAlbumSetFragment, R$id.base_fragment_container, PersonPetGroupAlbumSetFragment.class, null, BaseFragment.B, 57);
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        public g(Object obj) {
            super(0, obj, PersonPetAlbumSetFragment.class, "startPersonPetSelectionFragment", "startPersonPetSelectionFragment()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = (PersonPetAlbumSetFragment) this.receiver;
            int i = PersonPetAlbumSetFragment.Q0;
            FragmentActivity requireActivity = personPetAlbumSetFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            FragmentManager supportFragmentManager = requireActivity.getSupportFragmentManager();
            Bundle createBundle = new SelectAlbumInputData(personPetAlbumSetFragment.getResources().getString(personPetAlbumSetFragment.N4()), 0, null, "", 0, 0, "/PersonPet/PersonPetAlbumSet", null, true, 166, null).createBundle();
            createBundle.putString("request_key", "createPersonPetGroup.requestKey");
            PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_album_panel_dialog"), 8);
            if (panelDialog != null) {
                panelDialog.R1("createPersonPetGroup.requestKey", new hye(panelDialog, personPetAlbumSetFragment));
            }
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(0);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
            int i = PersonPetAlbumSetFragment.Q0;
            BaseListAdapter<AlbumViewData> O3 = personPetAlbumSetFragment.O3();
            if (personPetAlbumSetFragment.O3().F() > 0) {
                personPetAlbumSetFragment.O3().notifyItemRangeRemoved(0, O3.F());
                personPetAlbumSetFragment.O3().G().c();
                vye vye = personPetAlbumSetFragment.N0;
                if (vye != null) {
                    vye.o = null;
                }
                if (vye != null) {
                    vye.p = null;
                }
                personPetAlbumSetFragment.N0 = null;
            }
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    @SourceDebugExtension({"SMAP\nPersonPetAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment$getListAdapter$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1110:1\n1#2:1111\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class i extends lk {
        public final ArrayList b;

        public i(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(personPetAlbumSetFragment.F3());
            this.b = arrayList;
        }

        @Override // com.oplus.aiunit.vision.lk
        public final ArrayList d() {
            return this.b;
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$getSelectedItem$1", f = "PersonPetAlbumSetFragment.kt", i = {}, l = {810}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPersonPetAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment$getSelectedItem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1110:1\n1#2:1111\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<AlbumViewData, Unit> $callback;
        int label;
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* compiled from: PersonPetAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$getSelectedItem$1$1", f = "PersonPetAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nPersonPetAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment$getSelectedItem$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1110:1\n1#2:1111\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<AlbumViewData, Unit> $callback;
            final /* synthetic */ AlbumViewData $data;
            int label;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.basebiz.uikit.AlbumViewData, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumViewData albumViewData, Function1<? super AlbumViewData, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$data = albumViewData;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$data, this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AlbumViewData albumViewData = this.$data;
                    if (albumViewData != null) {
                        this.$callback.invoke(albumViewData);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.basebiz.uikit.AlbumViewData, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(PersonPetAlbumSetFragment personPetAlbumSetFragment, Function1<? super AlbumViewData, Unit> function1, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = personPetAlbumSetFragment;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AlbumViewData albumViewData;
            Object obj2;
            Iterable iterable;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
                if (personPetAlbumSetFragment.H0) {
                    vye vye = personPetAlbumSetFragment.N0;
                    if (vye == null || (iterable = vye.s.d) == null) {
                        albumViewData = null;
                    } else {
                        Iterator it = iterable.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            obj3 = it.next();
                            if (a65.h((AlbumViewData) obj3)) {
                                break;
                            }
                        }
                        albumViewData = (AlbumViewData) obj3;
                    }
                } else {
                    Iterator<T> it2 = personPetAlbumSetFragment.O3().d.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it2.next();
                        if (a65.h((AlbumViewData) obj2)) {
                            break;
                        }
                    }
                    albumViewData = (AlbumViewData) obj2;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                a aVar = new a(albumViewData, this.$callback, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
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
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_pet_classify", false, 6));
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<FloatingTipsView> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* compiled from: PersonPetAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<NetworkFloatingViewHelper.ClickType, Unit> {
            final /* synthetic */ PersonPetAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
                super(1);
                this.this$0 = personPetAlbumSetFragment;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NetworkFloatingViewHelper.ClickType clickType) {
                invoke(clickType);
                return Unit.INSTANCE;
            }

            public final void invoke(NetworkFloatingViewHelper.ClickType clickType) {
                Intrinsics.checkNotNullParameter(clickType, "<anonymous parameter 0>");
                PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
                int i = PersonPetAlbumSetFragment.Q0;
                personPetAlbumSetFragment.T4();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(0);
            this.this$0 = personPetAlbumSetFragment;
        }

        public static final void invoke$lambda$1$lambda$0(PersonPetAlbumSetFragment personPetAlbumSetFragment, FloatingTipsView floatingTipsView) {
            boolean z;
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(personPetAlbumSetFragment, "this$0");
            Intrinsics.checkNotNullParameter(floatingTipsView, "$this_apply");
            if (personPetAlbumSetFragment.getActivity() != null) {
                FragmentActivity activity = personPetAlbumSetFragment.getActivity();
                boolean z2 = true;
                if (activity == null || !activity.isDestroyed()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    FragmentActivity activity2 = personPetAlbumSetFragment.getActivity();
                    if (activity2 == null || !activity2.isFinishing()) {
                        z2 = false;
                    }
                    if (!z2) {
                        CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 81;
                        View view = personPetAlbumSetFragment.getView();
                        if (view instanceof ViewGroup) {
                            viewGroup = (ViewGroup) view;
                        } else {
                            viewGroup = null;
                        }
                        if (viewGroup != null) {
                            viewGroup.addView(floatingTipsView, layoutParams);
                        }
                        PersonPetAlbumSetFragment.K4(personPetAlbumSetFragment, floatingTipsView);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final FloatingTipsView invoke() {
            NetworkFloatingViewHelper.TipsType tipsType = NetworkFloatingViewHelper.TipsType.PERSON;
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            FloatingTipsView a2 = NetworkFloatingViewHelper.a(tipsType, requireContext, new a(this.this$0));
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
            View view = personPetAlbumSetFragment.getView();
            if (view != null) {
                view.post(new vri(1, personPetAlbumSetFragment, a2));
            }
            return a2;
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(1);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FloatingTipsView floatingTipsView) {
            invoke(floatingTipsView);
            return Unit.INSTANCE;
        }

        public final void invoke(FloatingTipsView floatingTipsView) {
            Intrinsics.checkNotNullParameter(floatingTipsView, "it");
            PersonPetAlbumSetFragment.K4(this.this$0, floatingTipsView);
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function1<AlbumViewData, Unit> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(1);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
            invoke(albumViewData);
            return Unit.INSTANCE;
        }

        public final void invoke(AlbumViewData albumViewData) {
            Intrinsics.checkNotNullParameter(albumViewData, "it");
            PersonPetAlbumSetFragment.I4(this.this$0, albumViewData.getTitle(), albumViewData.getModelType());
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function1<AlbumViewData, Unit> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(1);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
            invoke(albumViewData);
            return Unit.INSTANCE;
        }

        public final void invoke(AlbumViewData albumViewData) {
            Intrinsics.checkNotNullParameter(albumViewData, "it");
            PersonPetAlbumSetFragment.I4(this.this$0, albumViewData.getTitle(), albumViewData.getModelType());
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(1);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.k4();
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(1);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
            personPetAlbumSetFragment.H0 = z;
            if (z) {
                personPetAlbumSetFragment.u4(false);
                personPetAlbumSetFragment.f0 = false;
                RecyclerView recyclerView = personPetAlbumSetFragment.j0;
                if (recyclerView != null) {
                    recyclerView.setNestedScrollingEnabled(false);
                }
                PersonPetAlbumSetFragment.super.D3();
                return;
            }
            PersonPetAlbumSetFragment.super.exitSelectionMode();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function1<Integer, Unit> {
        public static final t INSTANCE = new t();

        /* compiled from: PersonPetAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "create group fail.";
            }
        }

        /* compiled from: PersonPetAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "create exist group success.";
            }
        }

        /* compiled from: PersonPetAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "haven’t group photo.";
            }
        }

        /* compiled from: PersonPetAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "create new group.";
            }
        }

        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            if (num != null && num.intValue() == -1) {
                kg8.s("PersonPetAlbumSetFragment", 3, null, a.INSTANCE, 4);
                kim.g(R$string.photo_group_created_fail);
            } else if (num != null && num.intValue() == 2) {
                kg8.c("PersonPetAlbumSetFragment", 3, b.INSTANCE);
                kim.g(R$string.photo_group_created);
            } else if (num != null && num.intValue() == 1) {
                kg8.s("PersonPetAlbumSetFragment", 3, null, c.INSTANCE, 4);
                kim.g(com.oplus.gallery.albumsetpage.R$string.person_pet_group_empty);
            } else if (num != null && num.intValue() == 0) {
                kg8.s("PersonPetAlbumSetFragment", 3, null, d.INSTANCE, 4);
            }
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(PersonPetAlbumSetFragment personPetAlbumSetFragment, SidePaneState sidePaneState) {
            super(0);
            this.this$0 = personPetAlbumSetFragment;
            this.$newState = sidePaneState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: isResumed:");
            sb.append(this.this$0.isResumed());
            sb.append(" newState=");
            sb.append(this.$newState);
            sb.append(' ');
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
            int i = PersonPetAlbumSetFragment.Q0;
            sb.append(personPetAlbumSetFragment.X1());
            return sb.toString();
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ PersonPetAlbumSetFragment this$0;

        /* compiled from: PersonPetAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$refreshNetworkFloatingView$1$1", f = "PersonPetAlbumSetFragment.kt", i = {}, l = {Constant.CODE_EXECUTE_TIMEOUT}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ PersonPetAlbumSetFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonPetAlbumSetFragment personPetAlbumSetFragment, Continuation<? super a> continuation) {
                super(1, continuation);
                this.this$0 = personPetAlbumSetFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:21:0x004e A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L_0x0017
                    if (r1 != r2) goto L_0x000f
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x004f
                L_0x000f:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0017:
                    kotlin.ResultKt.throwOnFailure(r6)
                    com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment r6 = r5.this$0
                    r5.label = r2
                    int r1 = com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.Q0
                    boolean r1 = r6.n0
                    if (r1 != 0) goto L_0x0046
                    android.content.Context r1 = com.oplus.aiunit.vision.zt4.f13129a
                    r3 = 0
                    if (r1 == 0) goto L_0x002a
                    goto L_0x0030
                L_0x002a:
                    java.lang.String r1 = "context"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r1 = r3
                L_0x0030:
                    java.lang.String r4 = "need_show_peralbum_network_tip"
                    boolean r1 = com.oplus.aiunit.vision.r8j.b(r1, r3, r4, r2)
                    if (r1 == 0) goto L_0x0046
                    boolean r1 = com.oplus.aiunit.vision.vid.d()
                    if (r1 != 0) goto L_0x0046
                    java.lang.String r1 = "authorize_request_server_update_and_download"
                    java.lang.Object r5 = r6.m2(r1, r5)
                    goto L_0x004b
                L_0x0046:
                    r5 = 0
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                L_0x004b:
                    r6 = r5
                    if (r6 != r0) goto L_0x004f
                    return r0
                L_0x004f:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.v.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(PersonPetAlbumSetFragment personPetAlbumSetFragment) {
            super(1);
            this.this$0 = personPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FloatingTipsView floatingTipsView) {
            invoke(floatingTipsView);
            return Unit.INSTANCE;
        }

        public final void invoke(FloatingTipsView floatingTipsView) {
            Intrinsics.checkNotNullParameter(floatingTipsView, "networkFloatingView");
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.this$0);
            a aVar = new a(this.this$0, null);
            Intrinsics.checkNotNullParameter(floatingTipsView, "networkFloatingView");
            Intrinsics.checkNotNullParameter(lifecycleScope, "scope");
            Intrinsics.checkNotNullParameter(aVar, "shouldShowFunc");
            Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new mid(aVar, floatingTipsView, null), 3, null);
        }
    }

    /* compiled from: PersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class w implements Observer, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f13363a;

        public w(t tVar) {
            Intrinsics.checkNotNullParameter(tVar, "function");
            this.f13363a = tVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13363a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13363a;
        }

        public final int hashCode() {
            return this.f13363a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13363a.invoke(obj);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00e0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void I4(com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment r9, java.lang.String r10, java.lang.String r11) {
        /*
        // Method dump skipped, instructions count: 301
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.I4(com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final void J4(PersonPetAlbumSetFragment personPetAlbumSetFragment, String str) {
        GalleryApplication galleryApplication;
        Object obj;
        FragmentActivity activity = personPetAlbumSetFragment.getActivity();
        if (activity != null) {
            Context applicationContext = activity.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(bja.class);
            } else {
                obj = th;
            }
            bja bja = (bja) obj;
            if (bja != null) {
                try {
                    bja.r8(str);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(bja, th2);
                    }
                }
            }
        }
    }

    public static final void K4(PersonPetAlbumSetFragment personPetAlbumSetFragment, FloatingTipsView floatingTipsView) {
        int i2;
        personPetAlbumSetFragment.getClass();
        if (floatingTipsView.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = floatingTipsView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int dimensionPixelSize = floatingTipsView.getResources().getDimensionPixelSize(R$dimen.main_floating_network_margin_horizontal);
                Context context = floatingTipsView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (ogj.k(context)) {
                    i2 = floatingTipsView.getResources().getDimensionPixelSize(R$dimen.main_floating_layout_margin_bottom_height);
                } else {
                    i2 = floatingTipsView.getResources().getDimensionPixelSize(com.support.snackbar.R$dimen.coui_snack_bar_margin_bottom);
                }
                marginLayoutParams.setMargins(dimensionPixelSize, marginLayoutParams.topMargin, dimensionPixelSize, i2);
                floatingTipsView.setLayoutParams(marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    public static int P4(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -983582202) {
            if (hashCode != 1600878150) {
                if (hashCode == 1835132452 && str.equals("/PersonPet/PetAlbum")) {
                    return R$string.pet_name_invalid_and_re_input;
                }
            } else if (str.equals("/PersonPet/PersonPetGroupAlbum")) {
                return R$string.person_pet_group_name_invalid_and_re_input;
            }
        } else if (str.equals("/PersonPet/PersonAlbum")) {
            return R$string.person_name_invalid_and_re_input;
        }
        return R$string.person_name_invalid_and_re_input;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        boolean z;
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        kg8.c(this.d0, 3, new u(this, sidePaneState));
        vye vye = this.N0;
        if (!(vye == null || (personPetAlbumSetHeaderView = vye.u) == null)) {
            personPetAlbumSetHeaderView.g();
        }
        Context context = getContext();
        if (context != null) {
            if (!isResumed() || !sidePaneState.isFlat()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                context = null;
            }
            if (context != null) {
                vye vye2 = this.N0;
                if (vye2 != null) {
                    vye2.z = vye2.h.invoke();
                    PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView2 = vye2.u;
                    if (personPetAlbumSetHeaderView2 != null) {
                        personPetAlbumSetHeaderView2.f();
                    }
                }
                S4();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    public final int A4(int i2) {
        return 8;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i2, MotionEvent motionEvent) {
        return this.n0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i2, int i3, View view, AlbumViewData albumViewData) {
        long personPetId;
        int[] iArr;
        String str;
        Bundle bundle;
        COUICardView cOUICardView;
        View view2;
        View rootView;
        ListViewModel<Data, TViewData> listViewModel;
        if (albumViewData == null) {
            return;
        }
        if (!this.n0) {
            boolean z = albumViewData instanceof PersonPetGroupViewData;
            if (z) {
                personPetId = ((PersonPetGroupViewData) albumViewData).getGroupId();
            } else if (albumViewData instanceof PersonPetAlbumViewData) {
                personPetId = ((PersonPetAlbumViewData) albumViewData).getPersonPetId();
            } else {
                kg8.e("PersonPetAlbumSetFragment", "gotoDetailFragment: viewData clz type not support!!!", null);
                return;
            }
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            if (z) {
                w2(getResources().getConfiguration().orientation, getResources().getConfiguration().screenWidthDp, getResources().getConfiguration().screenHeightDp);
            }
            int[] iArr2 = new int[2];
            if (!(!i2() || (view2 = getView()) == null || (rootView = view2.getRootView()) == null)) {
                rootView.getLocationOnScreen(iArr2);
            }
            int i4 = R$id.base_fragment_container;
            if (z) {
                iArr = thj.n;
            } else {
                iArr = BaseFragment.B;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("albumViewData.key", albumViewData);
            if (z) {
                if (view instanceof COUICardView) {
                    cOUICardView = (COUICardView) view;
                } else {
                    cOUICardView = null;
                }
                if (cOUICardView != null) {
                    str = "PersonPetAlbumSetFragment";
                    bundle = bundle2;
                    TriggerViewRectGetter triggerViewRectGetter = new TriggerViewRectGetter(cOUICardView, iArr2, 0.0f, false, 12, null);
                    float radius = cOUICardView.getRadius();
                    Intrinsics.checkNotNullParameter(cOUICardView, "view");
                    s58.L(bundle, triggerViewRectGetter, radius, zln.f(cOUICardView, 0, 0, false, 4));
                    BaseFragment.C2(this, i4, PersonPetDetailAlbumFragment.class, bundle, iArr, 25);
                    db1.a("gotoDetailFragment: person pet album set: ", personPetId, str, null);
                }
            }
            str = "PersonPetAlbumSetFragment";
            bundle = bundle2;
            BaseFragment.C2(this, i4, PersonPetDetailAlbumFragment.class, bundle, iArr, 25);
            db1.a("gotoDetailFragment: person pet album set: ", personPetId, str, null);
        } else if ((albumViewData instanceof PersonPetAlbumViewData) && (listViewModel = this.k0) != 0) {
            listViewModel.toggleItemSelection(albumViewData.getPosition());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int D3() {
        u4(true);
        this.f0 = true;
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(true);
        }
        vye vye = this.N0;
        if (vye != null) {
            int i2 = vye.A;
            vye.v(false);
        }
        this.H0 = false;
        return super.D3();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(PersonPetAlbumViewData.class, new sze(context, this.k0, new c(this), new d(this))));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        vye vye = this.N0;
        if (vye != null && (personPetAlbumSetHeaderView = vye.u) != null) {
            personPetAlbumSetHeaderView.i();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final BaseListAdapter<AlbumViewData> L3() {
        return new BaseListAdapter<AlbumViewData>(this, K3(), new i(this)) { // from class: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$getListAdapter$1
            public final /* synthetic */ PersonPetAlbumSetFragment B;

            {
                this.B = r1;
            }

            /* renamed from: Y */
            public final void W(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i2, AlbumViewData albumViewData) {
                Bundle supportedAbilities;
                Intrinsics.checkNotNullParameter(baseListViewHolder, "baseListViewHolder");
                if (!(!this.B.H0 || albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
                    supportedAbilities.putBoolean("isSelected", true);
                }
                super.Q(baseListViewHolder, i2, albumViewData);
            }
        };
    }

    public final void L4(List<fue> list) {
        PersonPetAlbumSetViewModel personPetAlbumSetViewModel;
        Set<fue> selectedItems;
        if (list == null) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel == 0 || (selectedItems = listViewModel.getSelectedItems()) == null) {
                list = null;
            } else {
                list = CollectionsKt.toList(selectedItems);
            }
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
        }
        if (this.n0) {
            exitSelectionMode();
        }
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof PersonPetAlbumSetViewModel) {
            personPetAlbumSetViewModel = (PersonPetAlbumSetViewModel) androidViewModel;
        } else {
            personPetAlbumSetViewModel = null;
        }
        if (personPetAlbumSetViewModel != null) {
            Intrinsics.checkNotNullParameter(list, "paths");
            Job unused = BuildersKt__Builders_commonKt.launch$default(personPetAlbumSetViewModel, Dispatchers.getIO(), null, new tze(personPetAlbumSetViewModel, list, null), 2, null);
        }
    }

    public final vye M4() {
        RecyclerView recyclerView;
        if (!R4()) {
            return null;
        }
        vye vye = this.N0;
        if (vye == null) {
            vye vye2 = new vye(this, new e(this), new f(this), new g(this), new h(this));
            PersonPetGroupAlbumSetViewModel y = vye2.y();
            LiveData<Boolean> selectionMode = y.getSelectionMode();
            vye.c cVar = new vye.c(new fze(vye2));
            PersonPetAlbumSetFragment personPetAlbumSetFragment = vye2.g;
            selectionMode.observe(personPetAlbumSetFragment, cVar);
            y.getActiveInfoLiveData().observe(personPetAlbumSetFragment, new vye.c(new gze(vye2, y)));
            PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = vye2.u;
            if (!(personPetAlbumSetHeaderView == null || (recyclerView = personPetAlbumSetHeaderView.getRecyclerView()) == null)) {
                recyclerView.setMotionEventSplittingEnabled(false);
                recyclerView.setAdapter(vye2.s);
                PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator = new PersonPetAlbumSetListItemAnimator();
                personPetAlbumSetListItemAnimator.f13373a = new cze(vye2);
                recyclerView.setItemAnimator(personPetAlbumSetListItemAnimator);
                recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(vye2) { // from class: com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$initRecyclerView$1$2
                    public final /* synthetic */ vye b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView2, int i2, int i3) {
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        RecyclerView.LayoutManager layoutManager = RecyclerView.this.getLayoutManager();
                        if (layoutManager != null) {
                            boolean z = true;
                            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() != layoutManager.getItemCount() - 1) {
                                z = false;
                            }
                            this.b.v = z;
                        }
                    }
                });
            }
            PersonPetGroupAlbumSetViewModel y2 = vye2.y();
            y2.setSpanCount(1);
            StyleType styleType = StyleType.TYPE_THUMB_STYLE;
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            Context context = vye2.f4837a;
            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.albumsetpage_person_pet_group_album_set_item_corner_radius)));
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 1);
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.albumsetpage_person_pet_group_album_set_item_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.albumsetpage_person_pet_group_item_drawable_frame_stroke_color)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getColor(context, R$color.albumsetpage_person_pet_group_bg_color)));
            y2.addStyle(styleType, styleData);
            ListViewModel.setViewData$default(vye2.y(), new AlbumViewData("", 0, "/PersonPet/PersonPetGroupAlbumSet", true, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
            vye2.y().setVisibleRange(vye2.x, vye2.y);
            PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView2 = vye2.u;
            if (personPetAlbumSetHeaderView2 != null) {
                personPetAlbumSetHeaderView2.setOnGroupTitleClickListener(new kze(vye2));
            }
            PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView3 = vye2.u;
            if (personPetAlbumSetHeaderView3 != null) {
                personPetAlbumSetHeaderView3.setonCreateGroupClickCallback(new lze(vye2));
            }
            vye2.o = this.J0;
            vye2.p = this.K0;
            vye = vye2;
        }
        this.N0 = vye;
        return vye;
    }

    public final int N4() {
        if (!R4()) {
            return R$string.base_select_face_album;
        }
        if (uze.c()) {
            return R$string.choose_pets;
        }
        if (uze.b()) {
            return R$string.base_select_face_album;
        }
        return R$string.choose_people_and_pets;
    }

    public final int O4() {
        if (!R4()) {
            return R$string.model_face_album_set;
        }
        if (uze.c()) {
            return com.oplus.gallery.framework.datatmp.R$string.pet;
        }
        if (uze.b()) {
            return R$string.model_face_album_set;
        }
        return R$string.person_pet_group_title;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        if (this.H0) {
            return R$menu.albumsetpage_selection_person_pet_group_album_set_split_tab;
        }
        return R$menu.album_selection_all_person_pet_album_set_split_tab;
    }

    public final void Q4(Function1<? super AlbumViewData, Unit> function1) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new j(this, function1, null), 2, null);
    }

    public final boolean R4() {
        return ((Boolean) this.O0.getValue()).booleanValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int S2() {
        fma Z2;
        int i2 = 0;
        if (g3() && (Z2 = Z2()) != null && hma.h(Z2) && hma.i(Z2)) {
            i2 = hma.f(Z2);
        }
        return k().f14055a.f14056a.intValue() - i2;
    }

    public final void S4() {
        RecyclerView.LayoutManager layoutManager;
        GalleryGridLayoutManager galleryGridLayoutManager;
        if (K3().c != vd0.a(S2(), getContext())) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            jlb U3 = U3(requireContext);
            Intrinsics.checkNotNullParameter(U3, "<set-?>");
            this.i0 = U3;
            RecyclerView recyclerView = this.j0;
            l99 l99 = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof GalleryGridLayoutManager) {
                galleryGridLayoutManager = (GalleryGridLayoutManager) layoutManager;
            } else {
                galleryGridLayoutManager = null;
            }
            if (galleryGridLayoutManager != null) {
                jlb K3 = K3();
                if (K3 instanceof l99) {
                    l99 = (l99) K3;
                }
                if (l99 != null) {
                    jlb K32 = K3();
                    Intrinsics.checkNotNull(K32, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.bean.GridLayoutDetail");
                    l99.i = ((l99) K32).i;
                }
                D4();
                B3();
                galleryGridLayoutManager.setSpanCount(K3().c);
            }
            BaseListAdapter<AlbumViewData> O3 = O3();
            O3.notifyItemRangeChanged(0, O3.getItemCount());
        }
    }

    public final void T4() {
        this.M0.b(new v(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        int S2 = S2();
        aVar.f(S2);
        aVar.d = context.getResources().getDimensionPixelSize(R$dimen.base_person_pet_group_title_padding_h);
        aVar.e(context.getResources().getDimensionPixelSize(R$dimen.base_album_set_fragment_item_view_horizontal_gap));
        aVar.g(vd0.a(S2, context));
        l99 a2 = aVar.a();
        a2.f5942a = 1;
        RectF rectF = a2.g;
        rectF.top = context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_top_gap);
        rectF.bottom = context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_bottom_gap);
        return a2;
    }

    public final void U4(boolean z) {
        if (z) {
            uim a3 = a3();
            int i2 = 0;
            if (a3 != null) {
                a3.b = false;
            }
            int N4 = N4();
            if (this.H0) {
                vye vye = this.N0;
                if (vye != null) {
                    i2 = vye.x();
                }
            } else {
                ListViewModel<Data, TViewData> listViewModel = this.k0;
                if (listViewModel != 0) {
                    i2 = listViewModel.getSelectedItemCount();
                }
            }
            F4(N4, i2);
            T4();
        } else {
            uim a32 = a3();
            if (a32 != null) {
                a32.b = true;
            }
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(getString(O4()));
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void V1() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Context applicationContext = activity.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(bja.class);
            } else {
                autoCloseable = null;
            }
            bja bja = (bja) autoCloseable;
            if (bja != null) {
                try {
                    Boolean A1 = bja.A1("authorize_face_scan");
                    Boolean A12 = bja.A1("authorize_request_server_update_and_download");
                    if (!(A1 == null || A12 == null)) {
                        if (!A1.booleanValue() && !A12.booleanValue()) {
                            Context context = getContext();
                            if (context != null) {
                                Intrinsics.checkNotNull(context);
                                mwe.b(context, new kye(this, context));
                            }
                        } else if (!A1.booleanValue() && A12.booleanValue()) {
                            Context context2 = getContext();
                            if (context2 != null) {
                                Intrinsics.checkNotNull(context2);
                                mwe.g(context2, new mye(this));
                            }
                        } else if (!A1.booleanValue() || A12.booleanValue()) {
                            AutoCloseableKt.closeFinally(bja, null);
                            return;
                        } else {
                            Context context3 = getContext();
                            if (context3 != null) {
                                Intrinsics.checkNotNull(context3);
                                int i2 = mwe.f7357a;
                                mwe.d(context3, new lye(this, context3), null);
                            }
                        }
                        AutoCloseableKt.closeFinally(bja, null);
                        return;
                    }
                    AutoCloseableKt.closeFinally(bja, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(bja, th);
                        throw th2;
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$raw.base_empty_view_normal;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.N0 = M4();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            ListViewModel.setViewData$default(listViewModel, new AlbumViewData("", 0, "/PersonPet/PersonPetAlbumSet", true, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        }
        this.E0 = false;
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator = new PersonPetAlbumSetListItemAnimator();
            personPetAlbumSetListItemAnimator.f13373a = new b(this);
            recyclerView.setItemAnimator(personPetAlbumSetListItemAnimator);
            recyclerView.setClickable(!this.H0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        if (R4()) {
            return R$string.people_and_pets_empty_state_desc;
        }
        return R$string.base_no_face_album_detail_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.Y0(windowInsetsCompat);
        k3(R2());
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_person_and_pet_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_person_pet_set;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        vye vye = this.N0;
        if (vye != null) {
            Intrinsics.checkNotNullParameter(bVar, "config");
            if (bVar.f14055a.b() || bVar.g.b()) {
                vye.i().post(new b31(vye, 2));
            }
        }
        if (bVar.e.b()) {
            this.M0.b(new m(this));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean b4() {
        return !this.H0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        throw null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(PersonPetAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.rla
    public final void exitSelectionMode() {
        u4(true);
        this.f0 = true;
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(true);
        }
        vye vye = this.N0;
        if (vye != null) {
            vye.w();
        }
        this.H0 = false;
        super.exitSelectionMode();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        RecyclerView.LayoutManager layoutManager;
        Menu menu;
        MenuItem findItem;
        super.f4();
        RecyclerView recyclerView = this.j0;
        GalleryGridLayoutManager galleryGridLayoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GalleryGridLayoutManager) {
            galleryGridLayoutManager = (GalleryGridLayoutManager) layoutManager;
        }
        if (galleryGridLayoutManager != null) {
            galleryGridLayoutManager.setScrollVerticallyEnable(!this.H0);
        }
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            jye jye = new uim.a() { // from class: com.oplus.aiunit.vision.jye
                @Override // com.oplus.aiunit.vision.uim.a
                public final void M() {
                    int i2 = PersonPetAlbumSetFragment.Q0;
                    PersonPetAlbumSetFragment personPetAlbumSetFragment = PersonPetAlbumSetFragment.this;
                    Intrinsics.checkNotNullParameter(personPetAlbumSetFragment, "this$0");
                    personPetAlbumSetFragment.U4(true);
                }
            };
            Intrinsics.checkNotNullParameter(jye, "toolbarAnimationListener");
            a3.f10829a = jye;
            a3.b();
        }
        BottomNavigationView Q2 = Q2();
        if (Q2 != null && (menu = Q2.getMenu()) != null && (findItem = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_create_group)) != null) {
            findItem.setVisible(R4());
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "face_album_set_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        RecyclerView.LayoutManager layoutManager;
        Menu menu;
        super.g4();
        vye vye = this.N0;
        GalleryGridLayoutManager galleryGridLayoutManager = null;
        if (vye != null) {
            if (!vye.m) {
                vye = null;
            }
            if (vye != null) {
                vye.w();
            }
        }
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GalleryGridLayoutManager) {
            galleryGridLayoutManager = (GalleryGridLayoutManager) layoutManager;
        }
        if (galleryGridLayoutManager != null) {
            galleryGridLayoutManager.setScrollVerticallyEnable(!this.H0);
        }
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            iye iye = new uim.a() { // from class: com.oplus.aiunit.vision.iye
                @Override // com.oplus.aiunit.vision.uim.a
                public final void M() {
                    int i2 = PersonPetAlbumSetFragment.Q0;
                    PersonPetAlbumSetFragment personPetAlbumSetFragment = PersonPetAlbumSetFragment.this;
                    Intrinsics.checkNotNullParameter(personPetAlbumSetFragment, "this$0");
                    personPetAlbumSetFragment.U4(false);
                }
            };
            Intrinsics.checkNotNullParameter(iye, "toolbarAnimationListener");
            a3.f10829a = iye;
            a3.b();
        }
        BottomNavigationView Q2 = Q2();
        if (!(Q2 == null || (menu = Q2.getMenu()) == null)) {
            MenuItem findItem = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_merge_person_pet_album);
            if (findItem != null) {
                Intrinsics.checkNotNull(findItem);
                if (findItem.isEnabled()) {
                    findItem.setEnabled(false);
                }
            }
            MenuItem findItem2 = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_create_group);
            if (findItem2 != null) {
                Intrinsics.checkNotNull(findItem2);
                if (findItem2.isEnabled()) {
                    findItem2.setEnabled(false);
                }
            }
            MenuItem findItem3 = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_remove);
            if (findItem3 != null) {
                Intrinsics.checkNotNull(findItem3);
                if (findItem3.isEnabled()) {
                    findItem3.setEnabled(false);
                }
            }
            MenuItem findItem4 = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_rename_person_pet_album);
            if (findItem4 != null) {
                Intrinsics.checkNotNull(findItem4);
                if (findItem4.isEnabled()) {
                    findItem4.setEnabled(false);
                }
            }
            MenuItem findItem5 = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_rename);
            if (findItem5 != null) {
                Intrinsics.checkNotNull(findItem5);
                if (findItem5.isEnabled()) {
                    findItem5.setEnabled(false);
                }
            }
            MenuItem findItem6 = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_disband_group);
            if (findItem6 != null) {
                Intrinsics.checkNotNull(findItem6);
                if (findItem6.isEnabled()) {
                    findItem6.setEnabled(false);
                }
            }
        }
        T4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void h4() {
        PersonPetAlbumSetViewModel personPetAlbumSetViewModel;
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof PersonPetAlbumSetViewModel) {
            personPetAlbumSetViewModel = (PersonPetAlbumSetViewModel) androidViewModel;
        } else {
            personPetAlbumSetViewModel = null;
        }
        if (personPetAlbumSetViewModel != null) {
            personPetAlbumSetViewModel.d.observe(this, new w(t.INSTANCE));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j3(android.view.MenuItem r14) {
        /*
        // Method dump skipped, instructions count: 441
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.j3(android.view.MenuItem):void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void k3(int i2) {
        boolean z;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            RecyclerView recyclerView = null;
            if (!Q2.a()) {
                Q2 = null;
            }
            if (Q2 != null) {
                if (i2 > 0) {
                    i2 += T2();
                }
                RecyclerView recyclerView2 = this.j0;
                if (recyclerView2 != null) {
                    if (i2 != recyclerView2.getPaddingBottom()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        recyclerView = recyclerView2;
                    }
                    if (recyclerView != null) {
                        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i2);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0064  */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k4() {
        /*
        // Method dump skipped, instructions count: 344
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.k4():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        if (getContext() != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
            K3().getClass();
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 8);
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(com.oplus.gallery.basebiz.R$color.common_round_drawable_frame_stroke_color, null)));
            Context context = getContext();
            int i2 = R$attr.gColorPressBackground;
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, i2)));
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
            StyleData copy = styleData.copy();
            copy.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            copy.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(R$dimen.base_album_item_cover_image_corner_radius)));
            K3().getClass();
            copy.put(StyleData.KEY_THUMB_SIZE_TYPE, 8);
            copy.put(StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, Float.valueOf(getResources().getDimension(R$dimen.common_grid_drawable_child_rect_padding)));
            copy.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(K3().h));
            copy.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(K3().h));
            copy.put(StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, Float.valueOf(getResources().getDimension(R$dimen.common_grid_drawable_child_rect_gap)));
            copy.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), i2)));
            StyleData copy2 = styleData.copy();
            copy2.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
            copy2.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), i2)));
            Unit unit = Unit.INSTANCE;
            copy.put(StyleData.KEY_SUB_STYLE, copy2);
            listViewModel.addStyle(StyleType.TYPE_GRID_THUMB_STYLE, copy);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void m4(int i2) {
        super.m4(i2);
        T4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void n4(AlbumViewData[] albumViewDataArr) {
        boolean z;
        View view;
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView;
        AlbumViewData[] albumViewDataArr2 = albumViewDataArr;
        Intrinsics.checkNotNullParameter(albumViewDataArr2, "viewDataArray");
        if (albumViewDataArr2.length == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        boolean z3 = this.P0;
        if (z3 != z2) {
            this.P0 = !z3;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }
        if (O3().L() <= 1) {
            vye vye = this.N0;
            if (vye != null && (personPetAlbumSetHeaderView = vye.u) != null) {
                ObjectAnimator ofInt = ObjectAnimator.ofInt(personPetAlbumSetHeaderView, "height", personPetAlbumSetHeaderView.getHeight(), 0);
                ofInt.setDuration(400L);
                ofInt.addUpdateListener(new so0(personPetAlbumSetHeaderView, 1));
                Intrinsics.checkNotNullExpressionValue(ofInt, "apply(...)");
                ofInt.addListener(new bze(vye, personPetAlbumSetHeaderView));
                ofInt.start();
                return;
            }
            return;
        }
        if (O3().F() <= 0 && (view = getView()) != null) {
            view.post(new v92(this, 2));
        }
        if (!this.n0) {
            String string = getString(O4());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(string);
            }
            vye vye2 = this.N0;
            if (vye2 != null) {
                Intrinsics.checkNotNullParameter(string, "faceName");
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView2 = vye2.u;
                if (personPetAlbumSetHeaderView2 != null) {
                    personPetAlbumSetHeaderView2.setFaceTitle(string);
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        COUITextView cOUITextView;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.clearMenu();
            }
            int i2 = 0;
            if (this.n0) {
                COUIToolbar cOUIToolbar2 = this.F;
                if (cOUIToolbar2 != null) {
                    cOUIToolbar2.setIsTitleCenterStyle(true);
                }
                TemplateFragment.t3(this, false);
                menuInflater.inflate(com.oplus.gallery.basebiz.R$menu.base_opt_album_cancel, menu);
                MenuItem findItem = menu.findItem(R$id.action_cancel);
                if (findItem != null) {
                    View actionView = findItem.getActionView();
                    if (actionView instanceof COUITextView) {
                        cOUITextView = (COUITextView) actionView;
                    } else {
                        cOUITextView = null;
                    }
                    if (cOUITextView != null) {
                        cOUITextView.setOnClickListener(new gye(0, this, findItem));
                        return;
                    }
                    return;
                }
                return;
            }
            TemplateFragment.t3(this, true);
            COUIToolbar cOUIToolbar3 = this.F;
            if (cOUIToolbar3 != null) {
                cOUIToolbar3.setIsTitleCenterStyle(false);
            }
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                i2 = listViewModel.getTotalSize();
            }
            if (i2 > 0) {
                menuInflater.inflate(R$menu.main_opt_all_person_pet_set, menu);
                E4();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        prk prk = this.I0;
        if (prk != null) {
            prk.a();
        }
        super.onDestroy();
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
        } else if (itemId != R$id.action_cancel) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            exitSelectionMode();
            return true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem findItem;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        super.onPrepareOptionsMenu(menu);
        if (isResumed() && (findItem = menu.findItem(com.oplus.gallery.albumsetpage.R$id.action_select)) != null) {
            findItem.setVisible(this.P0 & (!this.n0));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        S4();
        T4();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.aiunit.vision.cae
    public final void q0(Animation animation, int i2) {
        vye vye;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(animation, "animation");
        if ((i2 == thj.l || i2 == ktk.j) && (vye = this.N0) != null) {
            vye.y().setNeedSkipRefreshData(false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
        COUIToolbar cOUIToolbar;
        TemplateFragment.G2(this);
        if (!this.n0 && (cOUIToolbar = this.F) != null) {
            cOUIToolbar.setTitle(getString(O4()));
        }
        COUIToolbar cOUIToolbar2 = this.F;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.setIsTitleCenterStyle(false);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.aiunit.vision.cae
    public final void t1(Animation animation, int i2) {
        vye vye;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (i2 == thj.k && (vye = this.N0) != null) {
            vye.y().setNeedSkipRefreshData(true);
        }
    }
}
