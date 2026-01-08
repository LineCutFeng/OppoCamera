package com.oplus.gallery.sharepage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.oplus.aiunit.vision.a71;
import com.oplus.aiunit.vision.ax9;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cn4;
import com.oplus.aiunit.vision.cpj;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.dxh;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwj;
import com.oplus.aiunit.vision.gwj;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kpj;
import com.oplus.aiunit.vision.kwj;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.lwj;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mj5;
import com.oplus.aiunit.vision.nk2;
import com.oplus.aiunit.vision.owj;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rye;
import com.oplus.aiunit.vision.tcd;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.wvj;
import com.oplus.aiunit.vision.xl9;
import com.oplus.aiunit.vision.xvj;
import com.oplus.aiunit.vision.zn4;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.sharepage.sendbyapp.ListSendByAppsFragment;
import com.oplus.gallery.sharepage.sendbyapp.PagerSendByAppsFragment;
import com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment;
import com.oplus.gallery.sharepage.viewmodel.ShareViewModel;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import com.oplus.gallery.sharepage.widget.ShareScrollView;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SendMediaFragment.kt */
@Deprecated(message = "废弃代码")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharepage/SendMediaFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSendMediaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1154:1\n329#2,4:1155\n329#2,4:1159\n283#2,2:1170\n84#2:1174\n1#3:1163\n29#4:1164\n29#4:1166\n29#4:1168\n81#5:1165\n81#5:1167\n81#5:1169\n1855#6,2:1172\n*S KotlinDebug\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment\n*L\n389#1:1155,4\n395#1:1159,4\n655#1:1170,2\n1127#1:1174\n609#1:1164\n619#1:1166\n624#1:1168\n609#1:1165\n619#1:1167\n624#1:1169\n849#1:1172,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SendMediaFragment extends BaseFragment implements SharedPreferences.OnSharedPreferenceChangeListener {
    public static final /* synthetic */ int j0 = 0;
    public Integer C;
    public com.oplus.gallery.framework.abilities.data.model.a<qlc> D;
    public GalleryShareDialog E;
    public ShareGalleryAdapter F;
    public SendByAppsFragment G;
    public SendByOShareFragment H;
    public SendByNearbyShare O;
    public ShareScrollView P;
    public ShareGalleryRecyclerView Q;
    public TextView R;
    public TextView S;
    public cpj T;
    public kpj U;
    public long V;
    public OneTouchShareController W;
    public mj5 Z;
    public volatile boolean a0;
    public final Lazy X = LazyKt.lazy(new m(this));
    public final Lazy Y = LazyKt.lazy(h.INSTANCE);
    public final Lazy b0 = LazyKt.lazy(f.INSTANCE);
    public final Lazy c0 = LazyKt.lazy(k.INSTANCE);
    public final Lazy d0 = LazyKt.lazy(e.INSTANCE);
    public final Lazy e0 = LazyKt.lazy(l.INSTANCE);
    public final Lazy f0 = LazyKt.lazy(new d(this));
    public final b g0 = new b(this, new Handler(Looper.getMainLooper()));
    public final c h0 = new c(this, new Handler(Looper.getMainLooper()));
    public final ef8 i0 = new ef8(this, 8);

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15463a;

        static {
            int[] iArr = new int[ShareUtils.OShareShowType.values().length];
            try {
                iArr[ShareUtils.OShareShowType.SHOW_WITH_OLD_UI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShareUtils.OShareShowType.SHOW_WITH_NEW_UI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShareUtils.OShareShowType.HIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ShareUtils.OShareShowType.SHOW_IN_APP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15463a = iArr;
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends dn9 {
        public final /* synthetic */ SendMediaFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SendMediaFragment sendMediaFragment, Handler handler) {
            super(handler);
            this.b = sendMediaFragment;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            boolean f = e01.j().f();
            SendMediaFragment sendMediaFragment = this.b;
            sendMediaFragment.I2().b = f;
            kpj kpj = sendMediaFragment.U;
            if (kpj != null) {
                kpj.x = f;
                COUICheckBox cOUICheckBox = kpj.s;
                if (cOUICheckBox != null) {
                    cOUICheckBox.setChecked(f);
                }
            }
            kg8.e("SendMediaFragment", "onChange, imageFormatStatus.isConvertFormatEnabled=" + f, null);
            SendMediaFragment.H2(sendMediaFragment);
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends dn9 {
        public final /* synthetic */ SendMediaFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SendMediaFragment sendMediaFragment, Handler handler) {
            super(handler);
            this.b = sendMediaFragment;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            boolean a2 = e01.j().a();
            SendMediaFragment sendMediaFragment = this.b;
            sendMediaFragment.L2().b = a2;
            kpj kpj = sendMediaFragment.U;
            if (kpj != null) {
                kpj.y = a2;
                COUICheckBox cOUICheckBox = kpj.t;
                if (cOUICheckBox != null) {
                    cOUICheckBox.setChecked(a2);
                }
            }
            kg8.e("SendMediaFragment", "onChange, videoFormatStatus.isConvertFormatEnabled=" + a2, null);
            SendMediaFragment.H2(sendMediaFragment);
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<View.OnLayoutChangeListener> {
        final /* synthetic */ SendMediaFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SendMediaFragment sendMediaFragment) {
            super(0);
            this.this$0 = sendMediaFragment;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(SendMediaFragment sendMediaFragment, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ShareGalleryRecyclerView shareGalleryRecyclerView;
            Intrinsics.checkNotNullParameter(sendMediaFragment, "this$0");
            if (i4 - i2 != i8 - i6 && (shareGalleryRecyclerView = sendMediaFragment.Q) != null) {
                int i9 = ((System.currentTimeMillis() - sendMediaFragment.V) > 150 ? 1 : ((System.currentTimeMillis() - sendMediaFragment.V) == 150 ? 0 : -1));
                ef8 ef8 = sendMediaFragment.i0;
                if (i9 <= 0) {
                    shareGalleryRecyclerView.removeCallbacks(ef8);
                    shareGalleryRecyclerView.postDelayed(ef8, 150);
                } else if (shareGalleryRecyclerView.getHandler() != null && !shareGalleryRecyclerView.getHandler().hasCallbacks(ef8)) {
                    shareGalleryRecyclerView.post(ef8);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final View.OnLayoutChangeListener invoke() {
            return new rye(this.this$0, 1);
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<cn4> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final cn4 invoke() {
            cn4 cn4 = new cn4();
            cn4.b = ax9.e() && ax9.c();
            return cn4;
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<dxh> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dxh invoke() {
            dxh dxh = new dxh();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            dxh.b = zn4.b(context, "pref_security_share_send_erase_location", false);
            return dxh;
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyDataRunnable] GalleryView layout, refresh GalleryView";
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<ShareUtils.OShareShowType> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ShareUtils.OShareShowType invoke() {
            return ShareUtils.e();
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class j implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15464a;

        public j(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f15464a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15464a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15464a;
        }

        public final int hashCode() {
            return this.f15464a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15464a.invoke(obj);
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<dxh> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dxh invoke() {
            dxh dxh = new dxh();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            dxh.b = zn4.b(context, "pref_security_share_send_erase_take_photo", false);
            return dxh;
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<cn4> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final cn4 invoke() {
            cn4 cn4 = new cn4();
            cn4.b = xl9.b();
            return cn4;
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<ShareViewModel> {
        final /* synthetic */ SendMediaFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(SendMediaFragment sendMediaFragment) {
            super(0);
            this.this$0 = sendMediaFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ShareViewModel invoke() {
            return (ShareViewModel) new ViewModelProvider(this.this$0).get(ShareViewModel.class);
        }
    }

    public static final void G2(SendMediaFragment sendMediaFragment, Function1 function1) {
        Set<fue> set;
        lsj<fue> lsj;
        FragmentActivity activity = sendMediaFragment.getActivity();
        if (activity != null) {
            GalleryShareDialog galleryShareDialog = sendMediaFragment.E;
            boolean z = false;
            if (galleryShareDialog == null || (lsj = galleryShareDialog.u) == null) {
                set = null;
            } else {
                AtomicInteger atomicInteger = lsj.h;
                set = lsj.h(false);
            }
            if (set != null && !set.isEmpty()) {
                z = true;
            }
            if (!z) {
                kg8.H("SendMediaFragment", 3, wvj.INSTANCE);
            } else {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendMediaFragment), tfj.f(Dispatchers.INSTANCE), null, new xvj(activity, set, sendMediaFragment, function1, null), 2, null);
            }
        }
    }

    public static final void H2(SendMediaFragment sendMediaFragment) {
        boolean z;
        cpj cpj = sendMediaFragment.T;
        if (cpj != null) {
            cpj.g = sendMediaFragment.I2().b();
            cpj.h = sendMediaFragment.L2().b();
        }
        OneTouchShareController oneTouchShareController = sendMediaFragment.W;
        if (oneTouchShareController != null) {
            cpj cpj2 = sendMediaFragment.T;
            boolean z2 = false;
            if (cpj2 != null) {
                z = cpj2.g;
            } else {
                z = false;
            }
            if (cpj2 != null) {
                z2 = cpj2.h;
            }
            oneTouchShareController.h(z, z2);
        }
    }

    public final cn4 I2() {
        return (cn4) this.d0.getValue();
    }

    public final dxh J2() {
        return (dxh) this.b0.getValue();
    }

    public final dxh K2() {
        return (dxh) this.c0.getValue();
    }

    public final cn4 L2() {
        return (cn4) this.e0.getValue();
    }

    public final ShareViewModel M2() {
        return (ShareViewModel) this.X.getValue();
    }

    public final boolean N2() {
        if (J2().f3469a || K2().f3469a || I2().f2906a || L2().f2906a) {
            return true;
        }
        return false;
    }

    public final void O2() {
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.b()));
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(R$dimen.common_round_drawable_frame_stroke_width)));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), getContext())));
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        M2().addStyle(StyleType.TYPE_RECT_THUMB_STYLE, styleData);
    }

    public final void P2() {
        boolean z;
        boolean z2;
        cpj cpj = this.T;
        boolean z3 = false;
        if (cpj != null) {
            dxh J2 = J2();
            boolean z4 = true;
            if (!J2.f3469a || !J2.b) {
                z2 = false;
            } else {
                z2 = true;
            }
            cpj.e = z2;
            dxh K2 = K2();
            if (!K2.f3469a || !K2.b) {
                z4 = false;
            }
            cpj.f = z4;
        }
        OneTouchShareController oneTouchShareController = this.W;
        if (oneTouchShareController != null) {
            cpj cpj2 = this.T;
            if (cpj2 != null) {
                z = cpj2.e;
            } else {
                z = false;
            }
            if (cpj2 != null) {
                z3 = cpj2.f;
            }
            oneTouchShareController.i(z, z3);
        }
    }

    public final void Q2() {
        Resources resources;
        String str;
        Context context = getContext();
        if (context != null) {
            resources = context.getResources();
        } else {
            resources = null;
        }
        if (resources != null) {
            Set<fue> selectedItems = M2().getSelectedItems();
            int size = selectedItems.size();
            int i2 = 0;
            for (fue fue : selectedItems) {
                if (j45.j(fue) == 3) {
                    i2++;
                }
            }
            TextView textView = this.R;
            if (textView != null) {
                if (size == 0) {
                    str = resources.getString(R$string.base_title_select_image);
                } else if (size > 0 && i2 == 0) {
                    str = resources.getQuantityString(R$plurals.base_title_has_select, size, Integer.valueOf(size));
                } else if (size <= 0 || i2 != size) {
                    str = resources.getQuantityString(R$plurals.base_title_has_select, size, Integer.valueOf(size));
                } else {
                    str = resources.getQuantityString(R$plurals.base_title_has_select, size, Integer.valueOf(size));
                }
                textView.setText(str);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        qi8.b("SendMediaFragment.initView", new fwj(this, view));
        Q2();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.f(Dispatchers.INSTANCE), null, new owj(this, false, true, null, null), 2, null);
        ShareScrollView shareScrollView = this.P;
        if (shareScrollView != null) {
            shareScrollView.addOnLayoutChangeListener(new nk2(this, 1));
        }
        ShareScrollView shareScrollView2 = this.P;
        if (shareScrollView2 != null) {
            OneShotPreDrawListener.add(shareScrollView2, new kwj(this, shareScrollView2));
        }
        GalleryShareDialog galleryShareDialog = this.E;
        if (galleryShareDialog != null) {
            lwj lwj = new lwj(this);
            galleryShareDialog.p = lwj;
            COUIBottomSheetDialog cOUIBottomSheetDialog = galleryShareDialog.d;
            if (cOUIBottomSheetDialog != null) {
                cOUIBottomSheetDialog.setAnimationListener(lwj);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.main_resolver_dialog_send_media_fragment;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        kpj kpj;
        boolean z;
        WindowInsetsControllerCompat insetsController;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        AppUiResponder.c<Boolean> cVar = bVar.h;
        if (cVar.b()) {
            if (cVar.f14056a.booleanValue()) {
                t();
            } else {
                R1();
            }
        }
        if (bVar.b() && (kpj = this.U) != null) {
            if (kpj.a()) {
                Window h2 = h2();
                GalleryShareDialog galleryShareDialog = this.E;
                if (galleryShareDialog != null) {
                    z = galleryShareDialog.U1(bVar);
                } else {
                    z = false;
                }
                if (h2 != null) {
                    SystemBarController systemBarController = new SystemBarController(h2);
                    if (z) {
                        systemBarController.t();
                        systemBarController.y(0);
                    } else {
                        SystemBarController.Impl impl = systemBarController.b;
                        SystemBarController systemBarController2 = SystemBarController.this;
                        qol.a(impl, systemBarController2.f14020a, "showStatusBar");
                        Window window = systemBarController2.f14020a;
                        if (window != null) {
                            UILog.b(systemBarController2.c, "showStatusBar. ");
                            WindowInsetsControllerCompat insetsController2 = WindowCompat.getInsetsController(window, window.getDecorView());
                            if (insetsController2 != null) {
                                insetsController2.show(WindowInsetsCompat.Type.statusBars());
                            }
                        }
                        systemBarController.y(h2.getContext().getColor(com.support.panel.R$color.coui_panel_navigation_bar_color));
                        SystemBarController systemBarController3 = SystemBarController.this;
                        qol.a(impl, systemBarController3.f14020a, "setNaviBarAppearance");
                        Window window2 = systemBarController3.f14020a;
                        if (!(window2 == null || (insetsController = WindowCompat.getInsetsController(window2, window2.getDecorView())) == null || insetsController.isAppearanceLightNavigationBars())) {
                            UILog.b(systemBarController3.c, "setNaviBarAppearance: isLight=true");
                            insetsController.setAppearanceLightNavigationBars(true);
                        }
                    }
                }
            }
            vnb vnb = kpj.z;
            if (vnb != null) {
                vnb.m();
            }
        }
        O2();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = this.D;
        if (this.C == null || aVar == null) {
            kg8.P("SendMediaFragment", null, gwj.INSTANCE, 2);
        } else {
            aVar.setPositiveOrder(M2().isPositiveOrderFromSetting());
            aVar.forceDirty();
            M2().m.m(aVar);
            M2().setDataModel(aVar);
            M2().getActiveInfoLiveData().observe(this, new j(new a(this)));
        }
        O2();
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        O2();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SendByAppsFragment sendByAppsFragment;
        CpuFrequencyManager.a(CpuFrequencyManager.Action.GAME_BOOST_L3, 1000);
        super.onCreate(bundle);
        kg8.e("SendMediaFragment", "onCreate.", null);
        if (this.E != null) {
            if (!a71.b(requireContext()) || !ps7.n() || ((Boolean) ShareUtils.h.getValue()).booleanValue()) {
                GalleryShareDialog galleryShareDialog = this.E;
                Intrinsics.checkNotNull(galleryShareDialog);
                Intrinsics.checkNotNullParameter(galleryShareDialog, "panelDialog");
                sendByAppsFragment = new PagerSendByAppsFragment();
                sendByAppsFragment.E = galleryShareDialog;
                sendByAppsFragment.F = galleryShareDialog.u;
            } else {
                GalleryShareDialog galleryShareDialog2 = this.E;
                Intrinsics.checkNotNull(galleryShareDialog2);
                Intrinsics.checkNotNullParameter(galleryShareDialog2, "panelDialog");
                sendByAppsFragment = new ListSendByAppsFragment();
                sendByAppsFragment.E = galleryShareDialog2;
                sendByAppsFragment.F = galleryShareDialog2.u;
            }
            sendByAppsFragment.C = new Function2<Activity, Function1<? super Set<? extends fue>, ? extends Unit>, Unit>(this) { // from class: com.oplus.gallery.sharepage.SendMediaFragment.i
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Function1<? super Set<? extends fue>, ? extends Unit> function1) {
                    invoke(activity, (Function1<? super Set<fue>, Unit>) function1);
                    return Unit.INSTANCE;
                }

                public final void invoke(Activity activity, Function1<? super Set<fue>, Unit> function1) {
                    SendMediaFragment.G2((SendMediaFragment) this.receiver, function1);
                }
            };
            this.G = sendByAppsFragment;
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction(...)");
            int i2 = R$id.send_apps_fragment;
            SendByAppsFragment sendByAppsFragment2 = this.G;
            Intrinsics.checkNotNull(sendByAppsFragment2);
            beginTransaction.add(i2, sendByAppsFragment2);
            Lazy lazy = this.Y;
            int i3 = a.f15463a[((ShareUtils.OShareShowType) lazy.getValue()).ordinal()];
            if (i3 == 1) {
                GalleryShareDialog galleryShareDialog3 = this.E;
                if (galleryShareDialog3 != null) {
                    Intrinsics.checkNotNullParameter(galleryShareDialog3, "panelDialog");
                    SendByOShareFragment sendByOShareFragment = new SendByOShareFragment();
                    sendByOShareFragment.G = galleryShareDialog3.u;
                    sendByOShareFragment.E = new Function2<Activity, Function1<? super Set<? extends fue>, ? extends Unit>, Unit>(this) { // from class: com.oplus.aiunit.vision.ewj
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Function1<? super Set<? extends fue>, ? extends Unit> function1) {
                            invoke(activity, (Function1<? super Set<fue>, Unit>) function1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Activity activity, Function1<? super Set<fue>, Unit> function1) {
                            SendMediaFragment.G2((SendMediaFragment) this.receiver, function1);
                        }
                    };
                    this.H = sendByOShareFragment;
                }
                SendByOShareFragment sendByOShareFragment2 = this.H;
                if (sendByOShareFragment2 != null) {
                    beginTransaction.add(R$id.send_oshare_fragment, sendByOShareFragment2);
                }
                kg8.e("SendMediaFragment", "add SendOShareFragment", null);
            } else if (i3 != 2) {
                kg8.e("SendMediaFragment", "not add SendOShareFragment , OShareShowType = " + ((ShareUtils.OShareShowType) lazy.getValue()), null);
            } else {
                GalleryShareDialog galleryShareDialog4 = this.E;
                if (galleryShareDialog4 != null) {
                    Intrinsics.checkNotNullParameter(galleryShareDialog4, "panelDialog");
                    SendByOShareFragment sendByOShareFragment3 = new SendByOShareFragment();
                    sendByOShareFragment3.G = galleryShareDialog4.u;
                    sendByOShareFragment3.E = new Function2<Activity, Function1<? super Set<? extends fue>, ? extends Unit>, Unit>(this) { // from class: com.oplus.aiunit.vision.ewj
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Function1<? super Set<? extends fue>, ? extends Unit> function1) {
                            invoke(activity, (Function1<? super Set<fue>, Unit>) function1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Activity activity, Function1<? super Set<fue>, Unit> function1) {
                            SendMediaFragment.G2((SendMediaFragment) this.receiver, function1);
                        }
                    };
                    this.H = sendByOShareFragment3;
                }
                SendByOShareFragment sendByOShareFragment4 = this.H;
                if (sendByOShareFragment4 != null) {
                    beginTransaction.add(R$id.new_send_oshare_fragment, sendByOShareFragment4);
                }
                kg8.e("SendMediaFragment", "add newSendOShareFragment", null);
            }
            beginTransaction.commitAllowingStateLoss();
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            this.T = new cpj(requireActivity, c2(), M2());
            tcd.c(requireContext(), "use_enable_heif_convert", this.g0);
            tcd.c(requireContext(), "pref_video_auto_convert_key", this.h0);
            zn4.d(requireContext()).registerOnSharedPreferenceChangeListener(this);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        vnb vnb;
        super.onDestroy();
        kg8.e("SendMediaFragment", "onDestroy.", null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        ShareGalleryRecyclerView shareGalleryRecyclerView = this.Q;
        if (shareGalleryRecyclerView != null) {
            shareGalleryRecyclerView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.f0.getValue());
        }
        ShareGalleryRecyclerView shareGalleryRecyclerView2 = this.Q;
        if (shareGalleryRecyclerView2 != null) {
            shareGalleryRecyclerView2.removeCallbacks(this.i0);
        }
        c2().k();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        zn4.d(context).unregisterOnSharedPreferenceChangeListener(this);
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        String[] strArr = tcd.f10289a;
        et4.b(context2, this.g0);
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        et4.b(context3, this.h0);
        kpj kpj = this.U;
        if (kpj != null) {
            kpj.b = null;
            if (!kpj.a()) {
                kpj = null;
            }
            if (!(kpj == null || (vnb = kpj.z) == null)) {
                vnb.b();
                Unit unit = Unit.INSTANCE;
            }
        }
        OneTouchShareController oneTouchShareController = this.W;
        if (oneTouchShareController != null) {
            oneTouchShareController.b();
        }
        this.W = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        c2().l();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        c2().m();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            kg8.e("SendMediaFragment", "onSharedPreferenceChanged: key is null", null);
        } else if (sharedPreferences == null) {
            kg8.e("SendMediaFragment", "onSharedPreferenceChanged: sp is null", null);
        } else if (isDetached()) {
            kg8.e("SendMediaFragment", "onSharedPreferenceChanged: fragment detached:", null);
        } else {
            if (Intrinsics.areEqual("pref_security_share_send_erase_location", str) || Intrinsics.areEqual("pref_security_share_send_erase_take_photo", str)) {
                J2().b = sharedPreferences.getBoolean("pref_security_share_send_erase_location", false);
                kpj kpj = this.U;
                if (kpj != null) {
                    boolean z = J2().b;
                    kpj.v = z;
                    COUICheckBox cOUICheckBox = kpj.q;
                    if (cOUICheckBox != null) {
                        cOUICheckBox.setChecked(z);
                    }
                }
                K2().b = sharedPreferences.getBoolean("pref_security_share_send_erase_take_photo", false);
                kpj kpj2 = this.U;
                if (kpj2 != null) {
                    boolean z2 = K2().b;
                    kpj2.w = z2;
                    COUICheckBox cOUICheckBox2 = kpj2.r;
                    if (cOUICheckBox2 != null) {
                        cOUICheckBox2.setChecked(z2);
                    }
                }
                P2();
            }
            kg8.e("SendMediaFragment", "onSharedPreferenceChanged: loc:" + J2() + ",shot:" + K2() + " k=" + str, null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        OShareServiceManager oShareServiceManager;
        super.onStart();
        if (!bq4.e("feature_is_support_one_touch_share", false, 6)) {
            kg8.K("SendMediaFragment", "[enableOneTouchShare] Failed : OneTouchShare is not supported!", null);
            return;
        }
        if (this.W == null) {
            SendByOShareFragment sendByOShareFragment = this.H;
            if (sendByOShareFragment != null) {
                oShareServiceManager = sendByOShareFragment.F;
            } else {
                oShareServiceManager = null;
            }
            kg8.e("SendMediaFragment", "[enableOneTouchShare] oShareServiceManager = " + oShareServiceManager, null);
            OneTouchShareController oneTouchShareController = new OneTouchShareController(getActivity(), this, c2(), oShareServiceManager, 16);
            this.W = oneTouchShareController;
            oneTouchShareController.i = 2;
            oneTouchShareController.d();
        }
        kg8.e("SendMediaFragment", "[enableOneTouchShare] setOrUpdateSharePaths : selectedItems = " + M2().getSelectedItems().size() + ' ', null);
        Set<fue> selectedItems = M2().getSelectedItems();
        OneTouchShareController oneTouchShareController2 = this.W;
        if (oneTouchShareController2 != null) {
            oneTouchShareController2.j(selectedItems);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        OneTouchShareController oneTouchShareController = this.W;
        if (oneTouchShareController != null) {
            oneTouchShareController.b();
        }
        this.W = null;
    }
}
