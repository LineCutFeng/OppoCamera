package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.preference.Preference;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment;
import com.coui.appcompat.preference.COUIRecommendedPreference;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.d17;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.ibe;
import com.oplus.aiunit.vision.ifk;
import com.oplus.aiunit.vision.jfk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.lfk;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.sck;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vck;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wae;
import com.oplus.aiunit.vision.wbf;
import com.oplus.aiunit.vision.xek;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ydb;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.basebiz.sidepane.ISidePaneWithViewStateAdjust;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$xml;
import com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumSettingViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumSettingFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSettingFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumFragment;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/wae;", "Lcom/oplus/aiunit/vision/ibe;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "SharedAlbumSettingPreferenceFragment", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumSettingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumSettingFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSettingFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,372:1\n78#2,5:373\n56#2,3:378\n*S KotlinDebug\n*F\n+ 1 SharedAlbumSettingFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSettingFragment\n*L\n69#1:373,5\n70#1:378,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumSettingFragment extends BaseSharedAlbumFragment implements View.OnClickListener, wae, ibe {
    public static final /* synthetic */ int i0 = 0;
    public COUIButton d0;
    public final Lazy e0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public final Lazy f0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumSettingViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment$special$$inlined$viewModels$default$2
        final /* synthetic */ Function0 $ownerProducer;

        {
            this.$ownerProducer = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }, null);
    public final a g0 = new a();
    public boolean h0 = true;

    /* compiled from: SharedAlbumSettingFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSettingFragment$SharedAlbumSettingPreferenceFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceWithAppbarFragment;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nSharedAlbumSettingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumSettingFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSettingFragment$SharedAlbumSettingPreferenceFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,372:1\n78#2,5:373\n1549#3:378\n1620#3,3:379\n*S KotlinDebug\n*F\n+ 1 SharedAlbumSettingFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSettingFragment$SharedAlbumSettingPreferenceFragment\n*L\n259#1:373,5\n316#1:378\n316#1:379,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class SharedAlbumSettingPreferenceFragment extends COUIPreferenceWithAppbarFragment {
        public static final /* synthetic */ int i = 0;
        public final Lazy d = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new SharedAlbumSettingFragment$SharedAlbumSettingPreferenceFragment$special$$inlined$activityViewModels$default$1(this), new SharedAlbumSettingFragment$SharedAlbumSettingPreferenceFragment$special$$inlined$activityViewModels$default$2(this));
        public final Lazy e = LazyKt.lazy(new c(this));
        public COUIJumpPreference f;
        public COUIRecommendedPreference g;
        public ISidePaneWithViewStateAdjust h;

        /* compiled from: SharedAlbumSettingFragment.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ SharedAlbumSettingPreferenceFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment) {
                super(1);
                this.this$0 = sharedAlbumSettingPreferenceFragment;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                if (!bool.booleanValue()) {
                    kg8.K("SharedAlbumSettingPreferenceFragment", "onCreate is not login", null);
                    vck.a(this.this$0);
                }
            }
        }

        /* compiled from: SharedAlbumSettingFragment.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ SharedAlbumSettingPreferenceFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment) {
                super(1);
                this.this$0 = sharedAlbumSettingPreferenceFragment;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                if (!bool.booleanValue()) {
                    kim.c(R$string.shared_album_state_enable);
                    vck.a(this.this$0);
                }
            }
        }

        /* compiled from: SharedAlbumSettingFragment.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<SharedAlbumSettingViewModel> {
            final /* synthetic */ SharedAlbumSettingPreferenceFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment) {
                super(0);
                this.this$0 = sharedAlbumSettingPreferenceFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final SharedAlbumSettingViewModel invoke() {
                SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment = this.this$0;
                int i = SharedAlbumSettingPreferenceFragment.i;
                Fragment requireParentFragment = sharedAlbumSettingPreferenceFragment.requireParentFragment();
                Intrinsics.checkNotNullExpressionValue(requireParentFragment, "requireParentFragment(...)");
                return (SharedAlbumSettingViewModel) new ViewModelProvider(requireParentFragment).get(SharedAlbumSettingViewModel.class);
            }
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getString(com.oplus.gallery.basebiz.R$string.base_permission_setting);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            Lazy lazy = this.d;
            ((SharedAlbumMainViewModel) lazy.getValue()).d.observe(this, new e(new a(this)));
            ((SharedAlbumMainViewModel) lazy.getValue()).D().observe(this, new e(new b(this)));
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            String str2;
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.sharedalbum_setting_preference);
            this.f = (COUIJumpPreference) findPreference("rename_album_title");
            this.g = (COUIRecommendedPreference) findPreference("shared_album_faq");
            COUIJumpPreference cOUIJumpPreference = this.f;
            if (cOUIJumpPreference != null) {
                SharedAlbumResponse sharedAlbumResponse = ((SharedAlbumSettingViewModel) this.e.getValue()).f15456a;
                if (sharedAlbumResponse == null || (str2 = sharedAlbumResponse.getAlbumName()) == null) {
                    str2 = "";
                }
                cOUIJumpPreference.setAssignment(str2);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            super.onDestroy();
            this.h = null;
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            String str;
            if (preference != null) {
                str = preference.getKey();
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual("rename_album_title", str) || !bc3.a()) {
                return false;
            }
            Lazy lazy = this.e;
            ((SharedAlbumSettingViewModel) lazy.getValue()).C("rename", null);
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            sck.a(requireContext, ((SharedAlbumSettingViewModel) lazy.getValue()).f15456a, null, new a(this));
            return false;
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onViewCreated(View view, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, bundle);
            getToolbar().setNavigationOnClickListener(new d17(this, 1));
            ISidePaneWithViewStateAdjust iSidePaneWithViewStateAdjust = this.h;
            if (iSidePaneWithViewStateAdjust != null) {
                COUIToolbar toolbar = getToolbar();
                Intrinsics.checkNotNullExpressionValue(toolbar, "getToolbar(...)");
                iSidePaneWithViewStateAdjust.v(toolbar);
            }
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            if (xxb.d(requireContext)) {
                ifk ifk = new ifk(this);
                Lazy lazy = this.e;
                ((SharedAlbumSettingViewModel) lazy.getValue()).e.observe(this, ifk);
                SharedAlbumSettingViewModel sharedAlbumSettingViewModel = (SharedAlbumSettingViewModel) lazy.getValue();
                sharedAlbumSettingViewModel.getClass();
                Job unused = BuildersKt__Builders_commonKt.launch$default(sharedAlbumSettingViewModel, Dispatchers.getIO(), null, new lfk(sharedAlbumSettingViewModel, null), 2, null);
            }
        }
    }

    /* compiled from: SharedAlbumSettingFragment.kt */
    /* loaded from: classes10.dex */
    public final class a {
        public int f;

        /* renamed from: a  reason: collision with root package name */
        public String f15432a = "";
        public String b = "";
        public String c = "";
        public String d = "";
        public String e = "";
        public String g = "";
        public String h = "";

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }
    }

    /* compiled from: SharedAlbumSettingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumSettingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumSettingFragment sharedAlbumSettingFragment) {
            super(1);
            this.this$0 = sharedAlbumSettingFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                kg8.K("SharedAlbumSettingFragment", "onCreate is not login", null);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumSettingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumSettingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumSettingFragment sharedAlbumSettingFragment) {
            super(1);
            this.this$0 = sharedAlbumSettingFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                kim.c(R$string.shared_album_state_enable);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumSettingFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment$onPushProcessor$1", f = "SharedAlbumSettingFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SharedAlbumMessage $sharedAlbumMessage;
        int label;
        final /* synthetic */ SharedAlbumSettingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SharedAlbumSettingFragment sharedAlbumSettingFragment, SharedAlbumMessage sharedAlbumMessage, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumSettingFragment;
            this.$sharedAlbumMessage = sharedAlbumMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, this.$sharedAlbumMessage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SharedAlbumSettingFragment sharedAlbumSettingFragment = this.this$0;
                int i = SharedAlbumSettingFragment.i0;
                SharedAlbumResponse sharedAlbumResponse = sharedAlbumSettingFragment.B3().f15456a;
                String str2 = null;
                if (sharedAlbumResponse != null) {
                    str = sharedAlbumResponse.getAlbumId();
                } else {
                    str = null;
                }
                SharedAlbumResponse album = this.$sharedAlbumMessage.getAlbum();
                if (album != null) {
                    str2 = album.getAlbumId();
                }
                if (Intrinsics.areEqual(str, str2) && (Intrinsics.areEqual(this.$sharedAlbumMessage.getType(), "0012") || Intrinsics.areEqual(this.$sharedAlbumMessage.getType(), "0022"))) {
                    FragmentActivity activity = this.this$0.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
                    String name = this.this$0.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    boolean unused = ((BaseActivity) activity).u(1, name);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumSettingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15433a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15433a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15433a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15433a;
        }

        public final int hashCode() {
            return this.f15433a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15433a.invoke(obj);
        }
    }

    public final SharedAlbumSettingViewModel B3() {
        return (SharedAlbumSettingViewModel) this.f0.getValue();
    }

    @Override // com.oplus.aiunit.vision.wae
    public final void D1(SharedAlbumMessage sharedAlbumMessage) {
        Intrinsics.checkNotNullParameter(sharedAlbumMessage, "sharedAlbumMessage");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new d(this, sharedAlbumMessage, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void P0(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        View findViewById = view.findViewById(R$id.btn_delete_or_quite);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        COUIButton cOUIButton = (COUIButton) findViewById;
        this.d0 = cOUIButton;
        SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment = null;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDeleteOrQuite");
            cOUIButton = null;
        }
        cOUIButton.setOnClickListener(this);
        if (getArguments() == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        ((SharedAlbumMainViewModel) this.e0.getValue()).C(this);
        SharedAlbumResponse sharedAlbumResponse = (SharedAlbumResponse) ydb.c(requireArguments().getString("bundle_current_album"), SharedAlbumResponse.class);
        if (sharedAlbumResponse == null) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.onBackPressed();
                return;
            }
            return;
        }
        this.h0 = sharedAlbumResponse.getMaster();
        B3().f15456a = sharedAlbumResponse;
        a aVar = this.g0;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, "currentAlbum");
        boolean master = sharedAlbumResponse.getMaster();
        SharedAlbumSettingFragment sharedAlbumSettingFragment = SharedAlbumSettingFragment.this;
        if (master) {
            String string = sharedAlbumSettingFragment.getString(R$string.shared_album_delete_album);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aVar.f15432a = string;
            String string2 = sharedAlbumSettingFragment.getString(R$string.shared_album_no_network_unable_delete_album);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            aVar.b = string2;
            String string3 = sharedAlbumSettingFragment.getString(R$string.shared_album_network_error_unable_delete_album);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            aVar.c = string3;
            String string4 = sharedAlbumSettingFragment.getString(com.oplus.gallery.basebiz.R$string.base_delete_selected_this_album, sharedAlbumResponse.getAlbumName());
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            aVar.d = string4;
            String string5 = sharedAlbumSettingFragment.getString(R$string.shared_album_delete_all_no_content, sharedAlbumResponse.getAlbumName());
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            aVar.e = string5;
            aVar.f = R$string.shared_album_delete;
            String string6 = sharedAlbumSettingFragment.getString(R$string.shared_album_deleted_album, sharedAlbumResponse.getAlbumName());
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            aVar.g = string6;
            aVar.h = IndexProtocol.METHOD_DELETE;
        } else {
            String string7 = sharedAlbumSettingFragment.getString(R$string.shared_album_quit_album);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            aVar.f15432a = string7;
            String string8 = sharedAlbumSettingFragment.getString(R$string.shared_album_no_network_unable_exit_album);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            aVar.b = string8;
            String string9 = sharedAlbumSettingFragment.getString(R$string.shared_album_network_error_unable_exit_album);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            aVar.c = string9;
            String string10 = sharedAlbumSettingFragment.getString(com.oplus.gallery.basebiz.R$string.base_exit_this_album, sharedAlbumResponse.getAlbumName());
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            aVar.d = string10;
            String string11 = sharedAlbumSettingFragment.getString(com.oplus.gallery.basebiz.R$string.base_exit_this_album_description);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            aVar.e = string11;
            aVar.f = com.oplus.gallery.basebiz.R$string.base_runtime_permission_runtime_cancel;
            String string12 = sharedAlbumSettingFragment.getString(R$string.shared_album_exit_album, sharedAlbumResponse.getAlbumName());
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            aVar.g = string12;
            aVar.h = "quit";
        }
        COUIButton cOUIButton2 = this.d0;
        if (cOUIButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDeleteOrQuite");
            cOUIButton2 = null;
        }
        cOUIButton2.setText(aVar.f15432a);
        Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag("SharedAlbumSettingPreferenceFragment");
        if (findFragmentByTag instanceof SharedAlbumSettingPreferenceFragment) {
            sharedAlbumSettingPreferenceFragment = (SharedAlbumSettingPreferenceFragment) findFragmentByTag;
        }
        if (sharedAlbumSettingPreferenceFragment == null) {
            sharedAlbumSettingPreferenceFragment = new SharedAlbumSettingPreferenceFragment();
        }
        getChildFragmentManager().beginTransaction().replace(R$id.shared_album_setting_container, sharedAlbumSettingPreferenceFragment, "SharedAlbumSettingPreferenceFragment").commitAllowingStateLoss();
        sharedAlbumSettingPreferenceFragment.h = this.Z;
        B3().c.observe(this, new e(new jfk(this)));
        xek xek = xek.f12082a;
        xek.b(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.shared_album_fragment_setting;
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void f0(String str) {
        Intrinsics.checkNotNullParameter(str, "albumId");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!bc3.a()) {
            return;
        }
        if (!NetworkMonitor.d) {
            kim.h(this.g0.b);
            B3().C(this.g0.h, null);
            return;
        }
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        er4.a aVar = new er4.a(requireContext);
        a aVar2 = this.g0;
        aVar.f8573a.setMessage((CharSequence) aVar2.e);
        aVar.f8573a.setNeutralButton(aVar2.f, (DialogInterface.OnClickListener) new wbf(this, 1));
        aVar.f8573a.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.hfk
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2 = SharedAlbumSettingFragment.i0;
                SharedAlbumSettingFragment sharedAlbumSettingFragment = SharedAlbumSettingFragment.this;
                Intrinsics.checkNotNullParameter(sharedAlbumSettingFragment, "this$0");
                dialogInterface.dismiss();
                sharedAlbumSettingFragment.B3().C(sharedAlbumSettingFragment.g0.h, TrackHelper.KEY_CANCEL);
            }
        });
        aVar.j(aVar2.d);
        aVar.a().k();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.e0;
        ((SharedAlbumMainViewModel) lazy.getValue()).d.observe(this, new e(new b(this)));
        ((SharedAlbumMainViewModel) lazy.getValue()).D().observe(this, new e(new c(this)));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        menu.clear();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((SharedAlbumMainViewModel) this.e0.getValue()).F(this);
        xek xek = xek.f12082a;
        xek.c(this);
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void q1(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        String albumName = sharedAlbumResponse.getAlbumName();
        if (albumName != null) {
            boolean z = this.h0;
            a aVar = this.g0;
            if (z) {
                String string = getString(com.oplus.gallery.basebiz.R$string.base_delete_selected_this_album, albumName);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                aVar.getClass();
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                aVar.d = string;
                String string2 = getString(R$string.shared_album_delete_all_no_content, albumName);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                aVar.e = string2;
                return;
            }
            String string3 = getString(com.oplus.gallery.basebiz.R$string.base_exit_this_album, albumName);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            aVar.getClass();
            Intrinsics.checkNotNullParameter(string3, "<set-?>");
            aVar.d = string3;
        }
    }
}
