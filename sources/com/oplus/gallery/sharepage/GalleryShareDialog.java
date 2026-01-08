package com.oplus.gallery.sharepage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.q2i;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.uue;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.ypc;
import com.oplus.aiunit.vision.yt4;
import com.oplus.aiunit.vision.z1n;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.model.data.local.set.d;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.appcompat.R$attr;
import com.support.panel.R$color;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: GalleryShareDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharepage/GalleryShareDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "Lcom/oplus/aiunit/vision/ypc$a;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryShareDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryShareDialog.kt\ncom/oplus/gallery/sharepage/GalleryShareDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,316:1\n1#2:317\n*E\n"})
/* loaded from: classes10.dex */
public final class GalleryShareDialog extends PanelDialog implements ypc.a {
    public static final /* synthetic */ int B = 0;
    public Function0<Unit> A;
    public boolean r;
    public final Lazy s = LazyKt.lazy(new e(this));
    public com.oplus.gallery.framework.abilities.data.model.a<qlc> t;
    public lsj<fue> u;
    public boolean v;
    public boolean w;
    public boolean x;
    public TrackCallerEntry y;
    public fue z;

    /* compiled from: GalleryShareDialog.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public static void a(Context context) {
            if (context instanceof Activity) {
                kg8.e("GalleryResolverDialog", "exitGalleryShare. Successful, context=" + context + ", isCancel=false", null);
                try {
                    Intent intent = new Intent((String) y11.a.v.getValue());
                    intent.setPackage((String) y11.f.k.getValue());
                    intent.putExtra("dismiss_type", 1);
                    ((Activity) context).sendBroadcast(intent);
                    ((Activity) context).finish();
                } catch (Exception e) {
                    kg8.o("GalleryResolverDialog", "exitGalleryShare. " + e.getMessage(), null);
                }
            } else {
                kg8.K("GalleryResolverDialog", "exitGalleryShare. Failed, context is not Activity, context=" + context, null);
            }
        }

        public static boolean b(AppUiResponder.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "config");
            if (bVar.g.f14056a == AppUiResponder.ScreenMode.SMALL && bVar.e.f14056a.intValue() == 2 && !bVar.i.f14056a.booleanValue()) {
                return true;
            }
            return false;
        }

        public static void c(Window window, boolean z) {
            WindowInsetsControllerCompat insetsController;
            if (window != null) {
                SystemBarController systemBarController = new SystemBarController(window);
                if (z) {
                    systemBarController.t();
                    systemBarController.y(0);
                    return;
                }
                SystemBarController.Impl impl = systemBarController.b;
                SystemBarController systemBarController2 = SystemBarController.this;
                qol.a(impl, systemBarController2.f14020a, "showStatusBar");
                Window window2 = systemBarController2.f14020a;
                if (window2 != null) {
                    UILog.b(systemBarController2.c, "showStatusBar. ");
                    WindowInsetsControllerCompat insetsController2 = WindowCompat.getInsetsController(window2, window2.getDecorView());
                    if (insetsController2 != null) {
                        insetsController2.show(WindowInsetsCompat.Type.statusBars());
                    }
                }
                systemBarController.y(window.getContext().getColor(R$color.coui_panel_navigation_bar_color));
                SystemBarController systemBarController3 = SystemBarController.this;
                qol.a(impl, systemBarController3.f14020a, "setNaviBarAppearance");
                Window window3 = systemBarController3.f14020a;
                if (window3 != null && (insetsController = WindowCompat.getInsetsController(window3, window3.getDecorView())) != null && !insetsController.isAppearanceLightNavigationBars()) {
                    UILog.b(systemBarController3.c, "setNaviBarAppearance: isLight=true");
                    insetsController.setAppearanceLightNavigationBars(true);
                }
            }
        }
    }

    /* compiled from: GalleryShareDialog.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.GalleryShareDialog$onDismiss$1", f = "GalleryShareDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GalleryShareDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GalleryShareDialog galleryShareDialog, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = galleryShareDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HashSet hashSet;
            String str;
            String str2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GalleryShareDialog galleryShareDialog = this.this$0;
                lsj<fue> lsj = galleryShareDialog.u;
                if (lsj != null) {
                    AtomicInteger atomicInteger = lsj.h;
                    Object clone = ((HashSet) lsj.h(false)).clone();
                    String str3 = null;
                    if (clone instanceof HashSet) {
                        hashSet = (HashSet) clone;
                    } else {
                        hashSet = null;
                    }
                    if (hashSet != null) {
                        int size = hashSet.size();
                        int h = z1n.h(hashSet);
                        int i = size - h;
                        TrackCallerEntry trackCallerEntry = galleryShareDialog.y;
                        if (trackCallerEntry != null) {
                            str = trackCallerEntry.getCurrentAlbumName();
                        } else {
                            str = null;
                        }
                        TrackCallerEntry trackCallerEntry2 = galleryShareDialog.y;
                        if (trackCallerEntry2 != null) {
                            str2 = trackCallerEntry2.getPath();
                        } else {
                            str2 = null;
                        }
                        TrackCallerEntry trackCallerEntry3 = galleryShareDialog.y;
                        if (trackCallerEntry3 != null) {
                            str3 = trackCallerEntry3.getTrackAlbumPageInfo();
                        }
                        fn0.g(null, null, "1", str, str2, str3, String.valueOf(h), String.valueOf(i), null, null, null, 7175);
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

    /* compiled from: GalleryShareDialog.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStart";
        }
    }

    /* compiled from: GalleryShareDialog.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ GalleryShareDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(GalleryShareDialog galleryShareDialog, Throwable th) {
            super(0);
            this.this$0 = galleryShareDialog;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStart:err isFinish=" + yt4.b(this.this$0.getContext()) + ' ' + this.$it;
        }
    }

    /* compiled from: GalleryShareDialog.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<SendMediaFragment> {
        final /* synthetic */ GalleryShareDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(GalleryShareDialog galleryShareDialog) {
            super(0);
            this.this$0 = galleryShareDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SendMediaFragment invoke() {
            int i = SendMediaFragment.j0;
            GalleryShareDialog galleryShareDialog = this.this$0;
            Intrinsics.checkNotNullParameter(galleryShareDialog, "panelDialog");
            SendMediaFragment sendMediaFragment = new SendMediaFragment();
            sendMediaFragment.E = galleryShareDialog;
            lsj<fue> lsj = galleryShareDialog.u;
            sendMediaFragment.C = lsj != null ? Integer.valueOf(lsj.f6904a) : null;
            sendMediaFragment.D = galleryShareDialog.t;
            return sendMediaFragment;
        }
    }

    public GalleryShareDialog() {
        setIsShowInMaxHeight(true);
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final void M0() {
        V1(false);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog
    /* renamed from: Q1 */
    public final COUIBottomSheetDialog onCreateDialog(Bundle bundle) {
        AppUiResponder.b k;
        COUIBottomSheetDialog Q1 = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(Q1, "onCreateDialog(...)");
        com.oplus.gallery.foundation.uikit.responsiveui.d N1 = N1();
        if (!(N1 == null || (k = N1.k()) == null)) {
            a.c(Q1.getWindow(), U1(k));
        }
        return Q1;
    }

    public final boolean U1(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        if (!this.w || !a.b(bVar)) {
            return false;
        }
        return true;
    }

    public final void V1(boolean z) {
        kg8.e("GalleryResolverDialog", "dismiss.", null);
        this.r = z;
        FragmentActivity activity = getActivity();
        if (activity != null && (activity.isDestroyed() || activity.isFinishing())) {
            kg8.e("GalleryResolverDialog", "dismiss, activity is destroyed or finish", null);
        } else if (getFragmentManager() == null) {
            kg8.e("GalleryResolverDialog", "dismiss, fragmentManager is null", null);
        } else {
            super.dismiss();
        }
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        if (bVar.e.b()) {
            a.c(P1(), U1(bVar));
        }
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, com.coui.appcompat.panel.COUIBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        V1(true);
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final boolean isActive() {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        FragmentActivity activity = getActivity();
        if (activity == null || (lifecycle = activity.getLifecycle()) == null || (currentState = lifecycle.getCurrentState()) == null) {
            return false;
        }
        return currentState.isAtLeast(Lifecycle.State.RESUMED);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        kg8.e("GalleryResolverDialog", "onCancel.", null);
        this.r = true;
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Unit unit;
        boolean z;
        fue fue;
        super.onCreate(bundle);
        kg8.e("GalleryResolverDialog", "onCreate", null);
        ypc.c().d(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.u = uue.c.b(arguments.getInt("key_selection_data_id", -1));
            String string = arguments.getString("key-media-path");
            if (string == null || string.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!Boolean.valueOf(!z).booleanValue()) {
                string = null;
            }
            if (string != null) {
                fue = fue.b(string);
            } else {
                fue = null;
            }
            this.z = fue;
            String string2 = arguments.getString("view_data_id");
            String string3 = arguments.getString("model_type");
            Intrinsics.checkNotNull(string3);
            String[] stringArray = arguments.getStringArray("key_uri_array");
            Bundle a2 = yn.a("path_str", string2);
            if (stringArray != null) {
                a2.putStringArray("key_uri_array", stringArray);
            }
            if (Intrinsics.areEqual("/Local/CShotAlbum", string3)) {
                int i = com.oplus.gallery.business_lib.model.data.local.set.d.F;
                a2.putIntegerArrayList("bucketIdList", CollectionsKt.arrayListOf(Integer.valueOf(d.b.a("/.AllCShotSet"))));
                a2.putString("bucketName", "");
            }
            this.t = y45.c(a2, string3);
            this.v = arguments.getBoolean("is_from_external", false);
            this.x = arguments.getBoolean("order_revert", false);
            this.w = arguments.getBoolean("from_photo_page", false);
            this.y = (TrackCallerEntry) arguments.getParcelable("track_caller_entry");
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.e("GalleryResolverDialog", "onCreate, args is null", null);
        }
        setSkipCollapsed(true);
        setFirstShowCollapsed(false);
        Context context = getContext();
        int i2 = R$attr.couiColorBackgroundElevatedWithCard;
        Integer valueOf = Integer.valueOf(COUIThemeUtils.getThemeAttrColor(context, i2));
        Integer valueOf2 = Integer.valueOf(COUIThemeUtils.getThemeAttrColor(getContext(), i2));
        PanelFragment panelFragment = new PanelFragment();
        panelFragment.setContentFragment((SendMediaFragment) this.s.getValue());
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        panelFragment.setDefaultMenuEnable(false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(0);
        panelFragment.setBackgroundColor(valueOf);
        panelFragment.setNavColor(valueOf2);
        panelFragment.setDragViewVisibility(8);
        panelFragment.setIsShowInMaxHeight(false);
        panelFragment.setPanelDragListener(new q2i(this, 3));
        S1(panelFragment);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ypc.c().e(this);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        k3c.a(new StringBuilder("onDismiss. mIsFromExternal="), this.v, "GalleryResolverDialog", null);
        if (this.v) {
            a.a(getContext());
        }
        if (!this.r && (function0 = this.A) != null) {
            function0.invoke();
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new b(this, null), 3, null);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, com.coui.appcompat.panel.COUIBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Object obj;
        kg8.c("GalleryResolverDialog", 3, c.INSTANCE);
        try {
            Result.Companion companion = Result.Companion;
            super.onStart();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("GalleryResolverDialog", 3, null, new d(this, r0), 4);
        }
    }
}
