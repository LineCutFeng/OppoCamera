package com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules;

import android.os.Bundle;
import androidx.annotation.IdRes;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.i7n;
import com.oplus.aiunit.vision.ieg;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j3g;
import com.oplus.aiunit.vision.jeg;
import com.oplus.aiunit.vision.jkn;
import com.oplus.aiunit.vision.keg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.l7k;
import com.oplus.aiunit.vision.leg;
import com.oplus.aiunit.vision.meg;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.stg;
import com.oplus.aiunit.vision.t5o;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.ypc;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuShareActionRule;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PhotoMenuShareActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuShareActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuShareActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuShareActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,377:1\n1#2:378\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoMenuShareActionRule extends j3g {
    public final BaseFragment k;
    public final BaseActivity l;
    public final t5o m;

    /* compiled from: PhotoMenuShareActionRule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuShareActionRule$SafeShareCallback;", "Landroidx/lifecycle/LifecycleEventObserver;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class SafeShareCallback implements LifecycleEventObserver {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<BaseFragment> f14627a;
        public final WeakReference<PhotoViewModel> b;
        public final WeakReference<Function0<Unit>> c;

        /* compiled from: PhotoMenuShareActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[SafeShareCallback] Fragment onDestroy, clearing onDone callback";
            }
        }

        public SafeShareCallback(BaseFragment baseFragment, PhotoViewModel photoViewModel, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.f14627a = new WeakReference<>(baseFragment);
            this.b = new WeakReference<>(photoViewModel);
            this.c = new WeakReference<>(function0);
            baseFragment.getLifecycle().addObserver(this);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
            Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
            if (event == Lifecycle.Event.ON_DESTROY) {
                kg8.c("PhotoMenuShareActionRule", 3, a.INSTANCE);
                this.c.clear();
                lifecycleOwner.getLifecycle().removeObserver(this);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMenuShareActionRule(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment, BaseActivity baseActivity, iwh iwh) {
        super("PhotoMenuShareActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(iwh, "session");
        this.k = baseFragment;
        this.l = baseActivity;
        this.m = iwh;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        boolean z;
        boolean z2;
        boolean z3;
        String[] strArr;
        String str;
        fue fue;
        Object obj;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "1", null, new ieg(this), 2);
        boolean z4 = false;
        if (f().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str2 = photoItemViewData.c;
            if (str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                PhotoViewModel photoViewModel = this.c;
                if (Intrinsics.areEqual(photoViewModel.I().l.getValue(), Boolean.TRUE)) {
                    photoViewModel.I().h(false, true);
                }
                if (!ypc.c().a().booleanValue()) {
                    kim.g(R$string.photopage_menu_can_not_create_multiple_editor_and_export);
                    kg8.b("PhotoMenuShareActionRule", 3, "[doShareAction] have exist a video engine, can't enter. ignore!");
                    function0.invoke();
                    return;
                }
                kg8.e("PhotoMenuShareActionRule", "doShareAction id = " + str2 + ", modelType = " + f(), null);
                if (!bq4.e("feature_is_support_user_custom_gallery_share", false, 6)) {
                    kim.g(com.oplus.gallery.basebiz.R$string.base_feature_is_disabled_tip);
                    function0.invoke();
                    return;
                } else if (((Boolean) ps7.k0.getValue()).booleanValue()) {
                    kim.c(R$string.picture3d_function_not_available_in_current_mode);
                    function0.invoke();
                    return;
                } else {
                    if (qlc.G() != 3 || !jkn.f(qlc.J())) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                        Intrinsics.checkNotNullParameter(function0, "onDone");
                        try {
                            Result.Companion companion = Result.Companion;
                            new a7l.a((Object) this.l, new Bundle(), new pkh("router://videoeditor/video_editor_send_activity"), (Integer) null, (Bundle) null, false, false, (Function1) new jeg(qlc), 248).a();
                            obj = Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                        if (r0 != null) {
                            kg8.e("PhotoMenuShareActionRule", "doShareAction : startActivity error", r0);
                        }
                        function0.invoke();
                        return;
                    } else if (qlc instanceof i7n) {
                        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                        Intrinsics.checkNotNullParameter(function0, "onDone");
                        meg meg = new meg(function0, qlc, this);
                        Intrinsics.checkNotNullParameter(meg, "saveActionListener");
                        new stg(meg).a(this.m, qlc, this.l.getCacheDir().getAbsolutePath() + stg.d, false);
                        return;
                    } else {
                        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
                        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                        Intrinsics.checkNotNullParameter(function0, "onDone");
                        if (Intrinsics.areEqual(f(), "/Uri/UriAlbum")) {
                            strArr = r();
                            if (strArr == null) {
                                kg8.u("PhotoMenuShareActionRule", null, leg.INSTANCE, 2);
                                return;
                            }
                        } else {
                            strArr = r();
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("view_data_id", e());
                        bundle.putString("model_type", f());
                        PhotoInputArgumentsViewModel.DataSource value = photoViewModel.J().f.getValue();
                        if (value != null) {
                            z4 = value.g;
                        }
                        bundle.putBoolean("order_revert", z4);
                        bundle.putBoolean("from_photo_page", true);
                        PhotoInputArgumentsViewModel.c value2 = photoViewModel.J().n.getValue();
                        if (value2 != null) {
                            str = value2.C;
                        } else {
                            str = null;
                        }
                        bundle.putString("chain_from", str);
                        if (strArr != null) {
                            bundle.putStringArray("key_uri_array", strArr);
                        }
                        qlc B = vlc.B(qlc);
                        if (B != null) {
                            fue = B.b;
                        } else {
                            fue = null;
                        }
                        if (fue == null) {
                            kg8.u("PhotoMenuShareActionRule", null, keg.INSTANCE, 2);
                            return;
                        }
                        SafeShareCallback safeShareCallback = new SafeShareCallback(this.k, photoViewModel, function0);
                        BaseActivity baseActivity = this.l;
                        fue b = fue.b(str2);
                        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                        l7k.f(baseActivity, bundle, b, photoItemViewData.b, fue, new Function1<Integer, Unit>(safeShareCallback) { // from class: com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.c
                            /* Return type fixed from 'java.lang.Object' to match base method */
                            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                invoke(num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int i) {
                                LifecycleCoroutineScope lifecycleScope;
                                PhotoMenuShareActionRule.SafeShareCallback safeShareCallback2 = (PhotoMenuShareActionRule.SafeShareCallback) this.receiver;
                                if (i == 3) {
                                    BaseFragment baseFragment = safeShareCallback2.f14627a.get();
                                    if (baseFragment == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(baseFragment)) == null || BuildersKt__Builders_commonKt.launch$default(lifecycleScope, Dispatchers.getMain(), null, new a(lifecycleScope, safeShareCallback2, null), 2, null) == null) {
                                        kg8.s("PhotoMenuShareActionRule", 3, null, b.INSTANCE, 4);
                                        Unit unit = Unit.INSTANCE;
                                        return;
                                    }
                                    return;
                                }
                                Function0<Unit> function02 = safeShareCallback2.c.get();
                                if (function02 != null) {
                                    function02.invoke();
                                }
                            }
                        }, h());
                        return;
                    }
                }
            }
        }
        kg8.o("PhotoMenuShareActionRule", "[doShareAction] Cannot share because the ModelType or MediaId of source is missing", null);
        function0.invoke();
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final boolean j() {
        return false;
    }

    public final String[] r() {
        Bundle bundle;
        PhotoInputArgumentsViewModel.DataSource value = this.c.J().f.getValue();
        if (value == null || (bundle = value.j) == null) {
            return null;
        }
        return bundle.getStringArray("key_uri_array");
    }
}
