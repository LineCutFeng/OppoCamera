package com.oplus.gallery.albumsetpage.personpet.ui;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.os.BundleKt;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.k0f;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.prk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.uwe;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumViewData;
import com.oplus.gallery.albumsetpage.personpet.PersonPetGroupViewData;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetDetailAlbumHeaderView;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneDependencyAnimation;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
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
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PersonPetDetailAlbumFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/ui/PersonPetDetailAlbumFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetDetailAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetDetailAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetDetailAlbumFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,899:1\n1#2:900\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetDetailAlbumFragment extends BaseAlbumFragment {
    public static final /* synthetic */ int d2 = 0;
    public ima X1;
    public k0f Y1;
    public prk Z1;
    public PanelDialog a2;
    public String S1 = "person_pet_album";
    public final String T1 = "person_pet_details_fragment";
    public final boolean U1 = true;
    public final boolean V1 = true;
    public boolean W1 = true;
    public final e b2 = new e(this);
    public final b c2 = new b(this);

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    @SourceDebugExtension({"SMAP\nPersonPetDetailAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetDetailAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetDetailAlbumFragment$mListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,899:1\n1#2:900\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b implements prk.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PersonPetDetailAlbumFragment f13364a;

        /* compiled from: PersonPetDetailAlbumFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment$mListener$1$onSaved$2", f = "PersonPetDetailAlbumFragment.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $text;
            int label;
            final /* synthetic */ PersonPetDetailAlbumFragment this$0;
            final /* synthetic */ b this$1;

            /* compiled from: PersonPetDetailAlbumFragment.kt */
            @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment$mListener$1$onSaved$2$groupName$1", f = "PersonPetDetailAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0629a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
                final /* synthetic */ String $text;
                int label;
                final /* synthetic */ b this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0629a(b bVar, String str, Continuation<? super C0629a> continuation) {
                    super(2, continuation);
                    this.this$0 = bVar;
                    this.$text = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0629a(this.this$0, this.$text, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    String str;
                    com.oplus.gallery.framework.abilities.data.model.a model;
                    String id;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        b bVar = this.this$0;
                        String str2 = this.$text;
                        bVar.getClass();
                        int i = PersonPetDetailAlbumFragment.d2;
                        PersonPetDetailAlbumFragment personPetDetailAlbumFragment = bVar.f13364a;
                        long l5 = personPetDetailAlbumFragment.l5();
                        IScanDM i2 = e01.i();
                        Context context = zt4.f13129a;
                        Context context2 = null;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        Pair l = i2.l(context, str2, l5, PersonPetDetailAlbumFragment.i5(personPetDetailAlbumFragment));
                        Long l2 = (Long) l.first;
                        Integer num = (Integer) l.second;
                        if (l2 == null || l2.longValue() != l5) {
                            AlbumViewData albumViewData = personPetDetailAlbumFragment.I0;
                            if (albumViewData == null || (id = albumViewData.getId()) == null || (str = StringsKt__StringsJVMKt.replace$default(id, String.valueOf(l5), String.valueOf(l2), false, 4, (Object) null)) == null) {
                                str = "";
                            }
                            Intrinsics.checkNotNull(l2);
                            long longValue = l2.longValue();
                            AlbumViewData albumViewData2 = personPetDetailAlbumFragment.I0;
                            if (albumViewData2 != null) {
                                albumViewData2.setId(str);
                                if (albumViewData2 instanceof PersonPetGroupViewData) {
                                    ((PersonPetGroupViewData) albumViewData2).setGroupId(longValue);
                                } else if (albumViewData2 instanceof PersonPetAlbumViewData) {
                                    ((PersonPetAlbumViewData) albumViewData2).setPersonPetId(longValue);
                                } else {
                                    kg8.e("PersonPetDetailAlbumFragment", "setAlbumViewData:viewData clz type not support!!!", null);
                                }
                            }
                            ListViewModel<Data, TViewData> listViewModel = personPetDetailAlbumFragment.k0;
                            if (!(listViewModel == 0 || (model = listViewModel.getModel()) == null)) {
                                listViewModel.setDataModel(model);
                            }
                        }
                        Intrinsics.checkNotNull(num);
                        if (num.intValue() > 0) {
                            return str2;
                        }
                        String C = e01.i().C(PersonPetDetailAlbumFragment.i5(personPetDetailAlbumFragment), l5);
                        if (C != null) {
                            return C;
                        }
                        Context context3 = zt4.f13129a;
                        if (context3 != null) {
                            context2 = context3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        String string = context2.getResources().getString(R$string.model_ambiguous_face_album);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                    return ((C0629a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonPetDetailAlbumFragment personPetDetailAlbumFragment, b bVar, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = personPetDetailAlbumFragment;
                this.this$1 = bVar;
                this.$text = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.this$1, this.$text, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    C0629a aVar = new C0629a(this.this$1, this.$text, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, aVar, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str = (String) obj;
                PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
                int i2 = PersonPetDetailAlbumFragment.d2;
                TemplateFragment.a aVar2 = personPetDetailAlbumFragment.T;
                if (aVar2 != null) {
                    aVar2.setTitle(str);
                }
                AlbumViewData albumViewData = this.this$0.I0;
                if (albumViewData != null) {
                    albumViewData.setTitle(str);
                }
                if (this.this$0.O3().F() > 0) {
                    this.this$0.O3().notifyItemChanged(0);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
            this.f13364a = personPetDetailAlbumFragment;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            AlbumViewData albumViewData;
            int i;
            String str;
            String str2;
            Bundle specifiedCount;
            Bundle specifiedCount2;
            PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.f13364a;
            k0f k0f = personPetDetailAlbumFragment.Y1;
            if (k0f != null) {
                albumViewData = k0f.g;
            } else {
                albumViewData = null;
            }
            if (personPetDetailAlbumFragment.W1) {
                int i2 = 0;
                personPetDetailAlbumFragment.W1 = false;
                if (personPetDetailAlbumFragment.getActivity() != null) {
                    String g2 = personPetDetailAlbumFragment.g2(null);
                    if (albumViewData == null || (specifiedCount2 = albumViewData.getSpecifiedCount()) == null) {
                        i = 0;
                    } else {
                        i = specifiedCount2.getInt("key_image_count");
                    }
                    String valueOf = String.valueOf(i);
                    if (!(albumViewData == null || (specifiedCount = albumViewData.getSpecifiedCount()) == null)) {
                        i2 = specifiedCount.getInt("key_video_count");
                    }
                    String valueOf2 = String.valueOf(i2);
                    if (albumViewData != null) {
                        str = albumViewData.getTitle();
                    } else {
                        str = null;
                    }
                    Bundle arguments = personPetDetailAlbumFragment.getArguments();
                    if (arguments == null || (str2 = arguments.getString("media-path")) == null) {
                        str2 = "";
                    }
                    fn0.g(null, null, "17", str, str2, g2, valueOf2, valueOf, null, 2, null, 6663);
                }
            }
            prk prk = personPetDetailAlbumFragment.Z1;
            if (prk != null) {
                prk.a();
            }
            personPetDetailAlbumFragment.Z1 = null;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            int i;
            String str2;
            String str3;
            Bundle specifiedCount;
            Bundle specifiedCount2;
            PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.f13364a;
            int i2 = 0;
            personPetDetailAlbumFragment.W1 = false;
            if (str == null) {
                kg8.G(3, personPetDetailAlbumFragment.d0, "onSaved, text is null");
                return;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(personPetDetailAlbumFragment, this, str, null), 2, null);
            String g2 = personPetDetailAlbumFragment.g2(null);
            AlbumViewData albumViewData = personPetDetailAlbumFragment.I0;
            if (albumViewData == null || (specifiedCount2 = albumViewData.getSpecifiedCount()) == null) {
                i = 0;
            } else {
                i = specifiedCount2.getInt("key_image_count");
            }
            String valueOf = String.valueOf(i);
            AlbumViewData albumViewData2 = personPetDetailAlbumFragment.I0;
            if (!(albumViewData2 == null || (specifiedCount = albumViewData2.getSpecifiedCount()) == null)) {
                i2 = specifiedCount.getInt("key_video_count");
            }
            String valueOf2 = String.valueOf(i2);
            AlbumViewData albumViewData3 = personPetDetailAlbumFragment.I0;
            if (albumViewData3 != null) {
                str2 = albumViewData3.getTitle();
            } else {
                str2 = null;
            }
            Bundle arguments = personPetDetailAlbumFragment.getArguments();
            if (arguments == null || (str3 = arguments.getString("media-path")) == null) {
                str3 = "";
            }
            fn0.g(str, null, "17", str2, str3, g2, valueOf2, valueOf, null, 1, null, 6662);
            fn0.h(null, null, null, null, "", null, 47);
            prk prk = personPetDetailAlbumFragment.Z1;
            if (prk != null) {
                prk.a();
            }
            personPetDetailAlbumFragment.Z1 = null;
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ PersonPetDetailAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
            super(1);
            this.this$0 = personPetDetailAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            prk prk = this.this$0.Z1;
            if (prk != null) {
                prk.d();
            }
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ PersonPetDetailAlbumFragment this$0;

        /* compiled from: PersonPetDetailAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<Bundle, Unit> {
            final /* synthetic */ MenuItem $menuItem;
            final /* synthetic */ PersonPetDetailAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MenuItem menuItem, PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
                super(1);
                this.$menuItem = menuItem;
                this.this$0 = personPetDetailAlbumFragment;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                invoke(bundle);
                return Unit.INSTANCE;
            }

            public final void invoke(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                int i = bundle.getInt("key_image_count", 0);
                int i2 = bundle.getInt("key_video_count", 0);
                int i3 = bundle.getInt("key_olive_image_count", 0);
                List integerArrayList = bundle.getIntegerArrayList("key_olive_image_duration");
                if (integerArrayList == null) {
                    integerArrayList = CollectionsKt.emptyList();
                }
                int itemId = this.$menuItem.getItemId();
                this.this$0.V4(integerArrayList, itemId, i, i2, i3);
                if (itemId == R$id.action_free_face_from_group) {
                    this.this$0.E4().q(this.this$0.l5(), this.this$0.O4(), PersonPetDetailAlbumFragment.i5(this.this$0));
                    rkb.b("19", this.this$0.S1, i, i2, null, 48);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PersonPetDetailAlbumFragment personPetDetailAlbumFragment, MenuItem menuItem) {
            super(1);
            this.this$0 = personPetDetailAlbumFragment;
            this.$menuItem = menuItem;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            Intrinsics.checkNotNullParameter(set, "it");
            PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
            a aVar = new a(this.$menuItem, personPetDetailAlbumFragment);
            int i = PersonPetDetailAlbumFragment.d2;
            personPetDetailAlbumFragment.getClass();
            Intrinsics.checkNotNullParameter(aVar, "getSpecifiedCount");
            nrj nrj = personPetDetailAlbumFragment.k0;
            if (nrj != null) {
                nrj.getSelectedItemSpecifiedInfo(CollectionsKt.listOf((Object[]) new String[]{"key_image_count", "key_video_count", "key_olive_image_count", "key_olive_image_duration"}), aVar);
            }
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ PersonPetDetailAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
            super(1);
            this.this$0 = personPetDetailAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke(view);
            return Unit.INSTANCE;
        }

        public final void invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "headView");
            PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
            SidePaneDependencyAnimation sidePaneDependencyAnimation = null;
            if (personPetDetailAlbumFragment.Y1 != null) {
                RecyclerView recyclerView = personPetDetailAlbumFragment.j0;
                if (recyclerView != null) {
                    sidePaneDependencyAnimation = new SidePaneDependencyAnimation(view, recyclerView, view.findViewById(com.oplus.gallery.albumsetpage.R$id.album_cover));
                }
                SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = personPetDetailAlbumFragment.p1;
                if (sidePaneWithAlbumAnimation != null) {
                    sidePaneWithAlbumAnimation.g(personPetDetailAlbumFragment.X1);
                }
                SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation2 = personPetDetailAlbumFragment.p1;
                if (!(sidePaneWithAlbumAnimation2 == null || sidePaneDependencyAnimation == null)) {
                    sidePaneWithAlbumAnimation2.e().add(sidePaneDependencyAnimation);
                }
            }
            personPetDetailAlbumFragment.X1 = sidePaneDependencyAnimation;
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<AlbumViewData, Unit> {
        final /* synthetic */ PersonPetDetailAlbumFragment this$0;

        /* compiled from: PersonPetDetailAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ PersonPetDetailAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
                super(0);
                this.this$0 = personPetDetailAlbumFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
                int i = PersonPetDetailAlbumFragment.d2;
                personPetDetailAlbumFragment.n5();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
            super(1);
            this.this$0 = personPetDetailAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
            invoke(albumViewData);
            return Unit.INSTANCE;
        }

        public final void invoke(AlbumViewData albumViewData) {
            Unit unit;
            Context context;
            if (albumViewData != null) {
                PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
                k0f k0f = personPetDetailAlbumFragment.Y1;
                if (k0f != null) {
                    Intrinsics.checkNotNullParameter(albumViewData, "<set-?>");
                    k0f.g = albumViewData;
                    if (albumViewData.getTotalCount() <= 0) {
                        PersonPetDetailAlbumFragment.j5(personPetDetailAlbumFragment);
                    } else if (personPetDetailAlbumFragment.O3().F() == 0) {
                        personPetDetailAlbumFragment.o5();
                        personPetDetailAlbumFragment.O3().A(k0f);
                        personPetDetailAlbumFragment.O3().notifyItemRangeInserted(0, personPetDetailAlbumFragment.O3().F());
                        k0f.v();
                    } else {
                        personPetDetailAlbumFragment.O3().notifyItemChanged(0);
                        k0f.v();
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.e("PersonPetDetailAlbumFragment", "viewDataBinding " + albumViewData.getTotalCount(), null);
                    if (albumViewData.getTotalCount() > 0 && (context = personPetDetailAlbumFragment.getContext()) != null) {
                        Intrinsics.checkNotNull(context);
                        personPetDetailAlbumFragment.Y1 = new k0f(context, albumViewData, personPetDetailAlbumFragment.k0, new a(personPetDetailAlbumFragment), personPetDetailAlbumFragment.b2, LifecycleOwnerKt.getLifecycleScope(personPetDetailAlbumFragment));
                        personPetDetailAlbumFragment.o5();
                        k0f k0f2 = personPetDetailAlbumFragment.Y1;
                        if (k0f2 != null) {
                            personPetDetailAlbumFragment.O3().A(k0f2);
                            personPetDetailAlbumFragment.O3().notifyDataSetChanged();
                            k0f2.v();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            PersonPetDetailAlbumFragment.j5(this.this$0);
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PersonPetDetailAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
            super(1);
            this.this$0 = personPetDetailAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
                int i = TemplateFragment.c0;
                personPetDetailAlbumFragment.y3(false);
            }
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PersonPetDetailAlbumViewModel $viewModel;
        final /* synthetic */ PersonPetDetailAlbumFragment this$0;

        /* compiled from: PersonPetDetailAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(PersonPetDetailAlbumFragment personPetDetailAlbumFragment, PersonPetDetailAlbumViewModel personPetDetailAlbumViewModel) {
            super(1);
            this.this$0 = personPetDetailAlbumFragment;
            this.$viewModel = personPetDetailAlbumViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (bool.booleanValue()) {
                PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
                int i = PersonPetDetailAlbumFragment.d2;
                personPetDetailAlbumFragment.getClass();
                if (this.$viewModel.B <= 0) {
                    FragmentActivity activity = personPetDetailAlbumFragment.getActivity();
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        PersonPetDetailAlbumFragment personPetDetailAlbumFragment2 = this.this$0;
                        if (baseActivity.getSupportFragmentManager().findFragmentByTag(PersonPetGroupAlbumSetFragment.class.getName()) != null) {
                            personPetDetailAlbumFragment2.y2(a.INSTANCE);
                            String name = PersonPetAlbumSetFragment.class.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            baseActivity.p(0, false, name, false);
                            return;
                        }
                        personPetDetailAlbumFragment2.N2();
                        return;
                    }
                    return;
                }
                personPetDetailAlbumFragment.N2();
            }
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13365a;

        public j(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13365a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13365a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13365a;
        }

        public final int hashCode() {
            return this.f13365a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13365a.invoke(obj);
        }
    }

    public static final int i5(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
        String k5 = personPetDetailAlbumFragment.k5();
        int hashCode = k5.hashCode();
        if (hashCode == -983582202) {
            k5.equals("/PersonPet/PersonAlbum");
        } else if (hashCode != 1600878150) {
            if (hashCode == 1835132452 && k5.equals("/PersonPet/PetAlbum")) {
                return 1;
            }
        } else if (k5.equals("/PersonPet/PersonPetGroupAlbum")) {
            return 2;
        }
        return 0;
    }

    public static final void j5(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
        personPetDetailAlbumFragment.O3().notifyItemRangeRemoved(0, personPetDetailAlbumFragment.O3().F());
        personPetDetailAlbumFragment.O3().G().c();
        personPetDetailAlbumFragment.Y1 = null;
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = personPetDetailAlbumFragment.p1;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.g(personPetDetailAlbumFragment.X1);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i2, MotionEvent motionEvent) {
        return super.C3(i2 - O3().F(), motionEvent);
    }

    /* JADX WARNING: Removed duplicated region for block: B:126:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x012f  */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<java.lang.Integer, com.oplus.aiunit.vision.fue> C4() {
        /*
        // Method dump skipped, instructions count: 528
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment.C4():kotlin.Pair");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final String D4() {
        String D4 = super.D4();
        if (TextUtils.isEmpty(D4)) {
            return requireContext().getString(R$string.base_back_title_with_no_name);
        }
        return D4;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final int H4() {
        int i2;
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        if (this.Y1 == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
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
        if (gridLayoutManager == null || (childAt = gridLayoutManager.getChildAt(i2)) == null) {
            return 0;
        }
        return childAt.getWidth();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final ArrayList<cxc> I4() {
        ArrayList<cxc> I4 = super.I4();
        I4.add(0, new cxc(R$string.base_trim_item, false, 6));
        return I4;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean J4() {
        return this.V1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final Function1<Integer, Integer> L4() {
        return a.INSTANCE;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.base_selection_face_album_without_creation_append_to_split_tab;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        int i2;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        float dimension = context.getResources().getDimension(R$dimen.base_album_fragment_item_view_horizontal_gap);
        aVar.f(S2());
        aVar.e((int) dimension);
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (ogj.j(requireContext)) {
            if (!hma.j(Z2()) || !hma.g(Z2())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i2 = 7;
                aVar.g(i2);
                l99 a2 = aVar.a();
                a2.b = 0;
                a2.f5942a = 1;
                RectF rectF = a2.g;
                rectF.top = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_top);
                rectF.bottom = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_bottom);
                return a2;
            }
        }
        i2 = 5;
        aVar.g(i2);
        l99 a2 = aVar.a();
        a2.b = 0;
        a2.f5942a = 1;
        RectF rectF = a2.g;
        rectF.top = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_top);
        rectF.bottom = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_bottom);
        return a2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean U4() {
        return this.U1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        if (S4()) {
            return R$raw.base_empty_view_search_result;
        }
        return R$raw.base_empty_view_normal;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        if (S4()) {
            return -1;
        }
        return com.oplus.gallery.albumsetpage.R$string.person_pet_group_empty_desc;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.Y0(windowInsetsCompat);
        o5();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        if (S4()) {
            return R$string.main_filter_empty_result;
        }
        return com.oplus.gallery.albumsetpage.R$string.person_pet_group_empty;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new c(this));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String d2() {
        return this.S1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        return this.T1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<qlc, vbb> e4() {
        ViewModel viewModel = new ViewModelProvider(this).get(PersonPetDetailAlbumViewModel.class);
        ((PersonPetDetailAlbumViewModel) viewModel).s = this.U1;
        return (ListViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        return "person_pet_album_detail_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void h4() {
        PersonPetDetailAlbumViewModel personPetDetailAlbumViewModel;
        super.h4();
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof PersonPetDetailAlbumViewModel) {
            personPetDetailAlbumViewModel = (PersonPetDetailAlbumViewModel) androidViewModel;
        } else {
            personPetDetailAlbumViewModel = null;
        }
        if (personPetDetailAlbumViewModel != null) {
            personPetDetailAlbumViewModel.v.observe(this, new j(new f(this)));
            personPetDetailAlbumViewModel.z.observe(this, new j(new g(this)));
            personPetDetailAlbumViewModel.A.observe(this, new j(new h(this)));
            personPetDetailAlbumViewModel.x.observe(this, new j(new i(this, personPetDetailAlbumViewModel)));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        E4().c = menuItem.getItemId();
        Function1<? super Set<fue>, Unit> dVar = new d(this, menuItem);
        Intrinsics.checkNotNullParameter(dVar, "completedHandle");
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            listViewModel.submitSelection(dVar);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        super.k4();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            int selectedItemCount = listViewModel.getSelectedItemCount();
            if (selectedItemCount == listViewModel.getTotalSize() || selectedItemCount == 0) {
                O3().notifyItemRangeChanged(0, O3().getItemCount());
            }
        }
    }

    public final String k5() {
        String modelType;
        AlbumViewData albumViewData = this.I0;
        if (albumViewData == null || (modelType = albumViewData.getModelType()) == null) {
            return "";
        }
        return modelType;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<qlc, vbb> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            int intValue = k().f14055a.f14056a.intValue();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 1);
            styleData.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(intValue));
            styleData.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(intValue));
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), context)));
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
        }
    }

    public final long l5() {
        AlbumViewData albumViewData = this.I0;
        if (albumViewData != null) {
            if (albumViewData instanceof PersonPetGroupViewData) {
                return ((PersonPetGroupViewData) albumViewData).getGroupId();
            }
            if (albumViewData instanceof PersonPetAlbumViewData) {
                return ((PersonPetAlbumViewData) albumViewData).getPersonPetId();
            }
            kg8.e("PersonPetDetailAlbumFragment", "getAlbumId: viewData clz type not support!!!", null);
        }
        return 0;
    }

    public final int m5() {
        String k5 = k5();
        int hashCode = k5.hashCode();
        if (hashCode != -983582202) {
            if (hashCode != 1600878150) {
                if (hashCode == 1835132452 && k5.equals("/PersonPet/PetAlbum")) {
                    return R$string.pet_name_invalid_and_re_input;
                }
            } else if (k5.equals("/PersonPet/PersonPetGroupAlbum")) {
                return R$string.person_pet_group_name_invalid_and_re_input;
            }
        } else if (k5.equals("/PersonPet/PersonAlbum")) {
            return R$string.person_name_invalid_and_re_input;
        }
        return R$string.person_name_invalid_and_re_input;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0126  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n5() {
        /*
        // Method dump skipped, instructions count: 323
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment.n5():void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    public final void o5() {
        float f2;
        boolean z;
        boolean z2;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (ogj.j(requireContext)) {
            f2 = getResources().getDimension(R$dimen.base_default_memory_cover_height_large);
        } else {
            AppUiResponder.b k = k();
            boolean z3 = true;
            if (k.e.f14056a.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (k.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z || !z2) {
                z3 = false;
            }
            if (z3) {
                f2 = getResources().getDimension(R$dimen.base_default_memory_cover_height_landspace_samll);
            } else {
                f2 = getResources().getDimension(R$dimen.base_default_memory_cover_height);
            }
        }
        k0f k0f = this.Y1;
        if (k0f != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) f2);
            Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
            k0f.l = layoutParams;
            PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView = k0f.k;
            if (personPetDetailAlbumHeaderView != null) {
                personPetDetailAlbumHeaderView.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        wmc wmc;
        super.onCreate(bundle);
        this.Q0 = false;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("media-path")) != null) {
            fue b2 = fue.b(string);
            MediaObject f2 = b2.f();
            if (f2 instanceof wmc) {
                wmc = (wmc) f2;
            } else {
                wmc = null;
            }
            if (wmc instanceof uwe) {
                String fue = b2.toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                String string2 = arguments.getString("album_title");
                String str = b2.b;
                Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                a5(new PersonPetAlbumViewData(fue, 0, "/PersonPet/PersonAlbum", true, 0, 0, string2, null, null, null, null, null, null, Long.parseLong(str), 8064, null), BundleKt.bundleOf());
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        int i2;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        if (isResumed()) {
            if (this.n0) {
                super.onCreateOptionsMenu(menu, menuInflater);
                return;
            }
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                i2 = listViewModel.getTotalSize();
            } else {
                i2 = 0;
            }
            if (i2 > 0 || S4()) {
                super.onCreateOptionsMenu(menu, menuInflater);
                MenuItem findItem = menu.findItem(R$id.action_rename_album);
                if (findItem != null) {
                    findItem.setVisible(true);
                }
                MenuItem findItem2 = menu.findItem(R$id.action_set_album_cover);
                if (findItem2 != null) {
                    findItem2.setVisible(true);
                }
                if (Intrinsics.areEqual(k5(), "/PersonPet/PersonPetGroupAlbum")) {
                    menu.addSubMenu(0, R$id.action_disband, 100, R$string.remove_photo_group);
                } else {
                    menu.addSubMenu(0, R$id.action_relation, 99, R$string.relationship_with_me);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        prk prk = this.Z1;
        if (prk != null) {
            prk.a();
        }
        PanelDialog panelDialog = this.a2;
        if (panelDialog != null) {
            panelDialog.dismiss();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01f8  */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onOptionsItemSelected(android.view.MenuItem r44) {
        /*
        // Method dump skipped, instructions count: 513
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
        AlbumViewData albumViewData;
        TemplateFragment.a aVar;
        super.r4();
        k0f k0f = this.Y1;
        if (k0f != null && (albumViewData = k0f.g) != null) {
            AlbumViewData albumViewData2 = this.I0;
            if (albumViewData2 != null) {
                albumViewData2.setTitle(albumViewData.getTitle());
            }
            String title = albumViewData.getTitle();
            if (!this.n0 && R3() && (aVar = this.T) != null) {
                if (TextUtils.isEmpty(title)) {
                    title = requireContext().getString(R$string.base_back_title_with_no_name);
                }
                aVar.setTitle(title);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void x2(String str) {
        this.S1 = str;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void x3() {
        MenuItem findItem;
        String str;
        super.x3();
        BottomNavigationView Q2 = Q2();
        if (Q2 != null && (findItem = Q2.getMenu().findItem(R$id.action_free_face_from_group)) != null) {
            String k5 = k5();
            int hashCode = k5.hashCode();
            if (hashCode == -983582202) {
                if (k5.equals("/PersonPet/PersonAlbum")) {
                    str = getResources().getString(R$string.base_free_from_group);
                    Intrinsics.checkNotNull(str);
                    findItem.setTitle(str);
                }
                str = getResources().getString(R$string.not_they);
                Intrinsics.checkNotNull(str);
                findItem.setTitle(str);
            } else if (hashCode != 1600878150) {
                if (hashCode == 1835132452 && k5.equals("/PersonPet/PetAlbum")) {
                    str = getResources().getString(R$string.not_they);
                    Intrinsics.checkNotNull(str);
                    findItem.setTitle(str);
                }
                str = getResources().getString(R$string.not_they);
                Intrinsics.checkNotNull(str);
                findItem.setTitle(str);
            } else {
                if (k5.equals("/PersonPet/PersonPetGroupAlbum")) {
                    str = getResources().getString(R$string.not_them);
                    Intrinsics.checkNotNull(str);
                    findItem.setTitle(str);
                }
                str = getResources().getString(R$string.not_they);
                Intrinsics.checkNotNull(str);
                findItem.setTitle(str);
            }
        }
    }

    /* compiled from: PersonPetDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ PersonPetDetailAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PersonPetDetailAlbumFragment personPetDetailAlbumFragment) {
            super(1);
            this.this$0 = personPetDetailAlbumFragment;
        }

        public final void invoke(String str) {
            TemplateFragment.a aVar;
            AlbumViewData albumViewData = null;
            k3c.a(yxh.a("afterViewCreated albumNameLiveData albumName=", str, " isSelectionMode="), this.this$0.n0, "PersonPetDetailAlbumFragment", null);
            PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
            int i = PersonPetDetailAlbumFragment.d2;
            AlbumViewData albumViewData2 = personPetDetailAlbumFragment.I0;
            if (albumViewData2 != null) {
                albumViewData2.setTitle(str);
            }
            k0f k0f = this.this$0.Y1;
            if (k0f != null) {
                albumViewData = k0f.g;
            }
            if (albumViewData != null) {
                albumViewData.setTitle(str);
            }
            PersonPetDetailAlbumFragment personPetDetailAlbumFragment2 = this.this$0;
            if (!personPetDetailAlbumFragment2.n0 && personPetDetailAlbumFragment2.R3() && (aVar = personPetDetailAlbumFragment2.T) != null) {
                if (TextUtils.isEmpty(str)) {
                    str = personPetDetailAlbumFragment2.requireContext().getString(R$string.base_back_title_with_no_name);
                }
                aVar.setTitle(str);
            }
            this.this$0.O3().notifyItemChanged(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }
    }
}
