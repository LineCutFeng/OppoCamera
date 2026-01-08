package com.oplus.gallery.albumsetpage.maptravel.ui;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.dk5;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.gda;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.hda;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i7c;
import com.oplus.aiunit.vision.j7c;
import com.oplus.aiunit.vision.jda;
import com.oplus.aiunit.vision.k7c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ktk;
import com.oplus.aiunit.vision.l7c;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.n7c;
import com.oplus.aiunit.vision.n8c;
import com.oplus.aiunit.vision.nhm;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.o7c;
import com.oplus.aiunit.vision.p7c;
import com.oplus.aiunit.vision.q7c;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.saa;
import com.oplus.aiunit.vision.taa;
import com.oplus.aiunit.vision.thj;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.u8c;
import com.oplus.aiunit.vision.v7c;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y7l;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.travel.utils.ScreenStateHelper;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MapTravelTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\b\tB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/saa;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "Lcom/oplus/aiunit/vision/jda;", "Lcom/oplus/gallery/framework/abilities/map/IMapAbility$h;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMapTravelTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapTravelTabFragment.kt\ncom/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1098:1\n1#2:1099\n96#3,13:1100\n262#3,2:1119\n29#4:1113\n81#5:1114\n1855#6,2:1115\n1855#6,2:1117\n1855#6,2:1121\n1855#6,2:1123\n*S KotlinDebug\n*F\n+ 1 MapTravelTabFragment.kt\ncom/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragment\n*L\n271#1:1100,13\n585#1:1119,2\n280#1:1113\n280#1:1114\n324#1:1115,2\n423#1:1117,2\n817#1:1121,2\n860#1:1123,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MapTravelTabFragment extends TemplateFragment implements saa, com.oplus.gallery.basebiz.sidepane.a, jda, IMapAbility.h {
    public static final /* synthetic */ int C0 = 0;
    public a A0;
    public COUISegmentButtonLayout d0;
    public LinearLayout e0;
    public FrameLayout f0;
    public int g0;
    public ViewPager2 h0;
    public FrameLayout i0;
    public l7c j0;
    public boolean k0;
    public boolean l0;
    public MapTravelTabFragmentAdapter n0;
    public boolean o0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public b m0 = new b(this);
    public final Lazy p0 = LazyKt.lazy(c.INSTANCE);
    public int q0 = -1;
    public final ArrayList r0 = new ArrayList();
    public final Lazy v0 = LazyKt.lazy(new e(this));
    public final ArrayList z0 = new ArrayList();
    public final MapTravelTabFragment$onPageChangeListener$1 B0 = new MapTravelTabFragment$onPageChangeListener$1(this);

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a implements IMapAbility.a {

        /* renamed from: a  reason: collision with root package name */
        public BaseActivity f13357a;
        public CoroutineScope b;

        /* compiled from: MapTravelTabFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment$CaptureRegionImpl$onCaptureMapRegion$1$1", f = "MapTravelTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0626a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ BaseActivity $activity;
            final /* synthetic */ Bitmap $it;
            final /* synthetic */ ScreenStateHelper.ScreenState $screenState;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0626a(BaseActivity baseActivity, Bitmap bitmap, ScreenStateHelper.ScreenState screenState, Continuation<? super C0626a> continuation) {
                super(2, continuation);
                this.$activity = baseActivity;
                this.$it = bitmap;
                this.$screenState = screenState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0626a(this.$activity, this.$it, this.$screenState, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.oplus.gallery.albumsetpage.travel.utils.d dVar = com.oplus.gallery.albumsetpage.travel.utils.d.f13450a;
                    Context applicationContext = this.$activity.getApplicationContext();
                    Bitmap bitmap = this.$it;
                    ScreenStateHelper.ScreenState screenState = this.$screenState;
                    dVar.getClass();
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    Intrinsics.checkNotNullParameter(screenState, "screenState");
                    if (applicationContext != null) {
                        if (screenState == ScreenStateHelper.ScreenState.MULTI_WINDOW) {
                            kg8.b("MapMaskFilesHelper", 3, "saveMapMaskBitmap, MULTI_WINDOW state, no need to save mask");
                        } else {
                            try {
                                Result.Companion companion = Result.Companion;
                                File a2 = com.oplus.gallery.albumsetpage.travel.utils.d.a(applicationContext, screenState);
                                File file = new File(a2.getAbsolutePath() + ".tmp");
                                File parentFile = a2.getParentFile();
                                if (parentFile != null && !parentFile.exists()) {
                                    kg8.c("MapMaskFilesHelper", 3, new com.oplus.gallery.albumsetpage.travel.utils.a(parentFile.mkdirs(), parentFile));
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                kg8.c("MapMaskFilesHelper", 3, new com.oplus.gallery.albumsetpage.travel.utils.b(file));
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileOutputStream, null);
                                if (!file.renameTo(a2)) {
                                    file.delete();
                                    kg8.c("MapMaskFilesHelper", 3, com.oplus.gallery.albumsetpage.travel.utils.c.INSTANCE);
                                }
                                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                            }
                            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                            if (r0 != null) {
                                kg8.l("MapMaskFilesHelper", 3, "saveMapMaskBitmap, failed to save bitmap: " + r0.getMessage(), null);
                            }
                        }
                    }
                    this.$it.recycle();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0626a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(BaseActivity baseActivity, LifecycleCoroutineScope lifecycleCoroutineScope) {
            this.f13357a = baseActivity;
            this.b = lifecycleCoroutineScope;
        }

        @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.a
        public final void a(LatLng latLng, Bitmap bitmap, int i) {
            Intrinsics.checkNotNullParameter(latLng, "location");
            kg8.b("MapTravelTabFragment", 3, "onCaptureMapRegion, bitmap:" + bitmap + ", code:" + i);
            BaseActivity baseActivity = this.f13357a;
            if (baseActivity == null || baseActivity.isDestroyed() || baseActivity.isFinishing()) {
                kg8.b("MapTravelTabFragment", 3, "onCaptureMapRegion " + baseActivity + " activity is destory or finished");
            } else if (bitmap != null) {
                ScreenStateHelper.ScreenState a2 = new ScreenStateHelper(baseActivity).a();
                CoroutineScope coroutineScope = this.b;
                if (coroutineScope != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new C0626a(baseActivity, bitmap, a2, null), 2, null);
                }
            }
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends y7l<MapTravelTabFragment> {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MapTravelTabFragment mapTravelTabFragment) {
            super(mapTravelTabFragment, Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(mapTravelTabFragment, "fragment");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.os.Message, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.y7l
        public final void a(Message message, MapTravelTabFragment mapTravelTabFragment) {
            MapTravelTabFragment mapTravelTabFragment2 = mapTravelTabFragment;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            Intrinsics.checkNotNullParameter(mapTravelTabFragment2, "fragment");
            if (mapTravelTabFragment2.isAdded() && !mapTravelTabFragment2.isDetached()) {
                int i = message.what;
                if (i != 1) {
                    if (i == 2) {
                        int i2 = MapTravelTabFragment.C0;
                        mapTravelTabFragment2.H3();
                    }
                } else if (mapTravelTabFragment2.k0) {
                    kg8.b("MapTravelTabFragment", 3, "animationMask timeout, hide it");
                    mapTravelTabFragment2.G3(8);
                }
            }
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<gnb> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gnb invoke() {
            return new gnb();
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MapTravelTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MapTravelTabFragment mapTravelTabFragment) {
            super(0);
            this.this$0 = mapTravelTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Bundle arguments = this.this$0.getArguments();
            return Boolean.valueOf(arguments != null ? arguments.getBoolean("target_map") : false);
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends n58 {
        public final /* synthetic */ MapTravelTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MapTravelTabFragment mapTravelTabFragment) {
            super(mapTravelTabFragment);
            this.b = mapTravelTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            MapTravelTabFragment mapTravelTabFragment = this.b;
            mapTravelTabFragment.O1(true);
            mapTravelTabFragment.E3();
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            kg8.b("MapTravelTabFragment", 3, "onUpdate windowInsets " + windowInsetsCompat + ", ");
            MapTravelTabFragment mapTravelTabFragment = this.b;
            mapTravelTabFragment.y(0);
            mapTravelTabFragment.E3();
            Insets d = qol.d(windowInsetsCompat, true);
            mapTravelTabFragment.I0(d.left, 0, d.right, 0);
            LinearLayout linearLayout = mapTravelTabFragment.e0;
            if (linearLayout != null) {
                if (mapTravelTabFragment.d3()) {
                    i = mapTravelTabFragment.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom_extra) + d.bottom;
                } else if (mapTravelTabFragment.e3()) {
                    i = mapTravelTabFragment.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom);
                } else {
                    i = d.bottom;
                }
                zln.p(linearLayout, 0, 0, 0, i, 7);
            }
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $animId;
        final /* synthetic */ MapTravelTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, MapTravelTabFragment mapTravelTabFragment) {
            super(0);
            this.$animId = i;
            this.this$0 = mapTravelTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onFragmentTransitionEnd, animId ");
            sb.append(this.$animId);
            sb.append(", firstSelectMap:");
            MapTravelTabFragment mapTravelTabFragment = this.this$0;
            int i = MapTravelTabFragment.C0;
            sb.append(mapTravelTabFragment.D3());
            sb.append(", isFragmentTransitionEnd:");
            sb.append(this.this$0.l0);
            return sb.toString();
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "triggerMapCapture executed for the first time";
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "synergy is enable, skip triggerMapCapture";
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "scheduleMaskTimeout";
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $visibility;
        final /* synthetic */ MapTravelTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i, MapTravelTabFragment mapTravelTabFragment) {
            super(0);
            this.$visibility = i;
            this.this$0 = mapTravelTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setAnimationMaskVisibility, visibility:" + this.$visibility + ", animationMask:" + this.this$0.i0 + ", isAnimationMaskVisible:" + this.this$0.k0;
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setupMap";
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFragmentTransitionEnd: cannot setup Map!";
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter;
        TemplateFragment z;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (isResumed() && (mapTravelTabFragmentAdapter = this.n0) != null && (z = mapTravelTabFragmentAdapter.z(this.q0)) != null) {
            hma.d(Z2(), getContext(), z.L2());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B3() {
        /*
            r5 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r5.h0
            r1 = 0
            if (r0 == 0) goto L_0x0011
            r2 = 0
            android.view.View r0 = r0.getChildAt(r2)
            boolean r2 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            if (r2 == 0) goto L_0x0011
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            goto L_0x0012
        L_0x0011:
            r0 = r1
        L_0x0012:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "correctViewPagerPosition:cur="
            r2.<init>(r3)
            androidx.viewpager2.widget.ViewPager2 r3 = r5.h0
            if (r3 == 0) goto L_0x0026
            int r3 = r3.getCurrentItem()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x0027
        L_0x0026:
            r3 = r1
        L_0x0027:
            r2.append(r3)
            java.lang.String r3 = ",rv="
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MapTravelTabFragment"
            r4 = 3
            com.oplus.aiunit.vision.kg8.b(r3, r4, r2)
            androidx.viewpager2.widget.ViewPager2 r5 = r5.h0
            if (r5 == 0) goto L_0x0048
            int r5 = r5.getCurrentItem()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
        L_0x0048:
            if (r1 == 0) goto L_0x0053
            int r5 = r1.intValue()
            if (r0 == 0) goto L_0x0053
            r0.scrollToPosition(r5)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment.B3():void");
    }

    public final taa C3() {
        TemplateFragment templateFragment;
        MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter = this.n0;
        if (mapTravelTabFragmentAdapter != null) {
            templateFragment = mapTravelTabFragmentAdapter.z(this.q0);
        } else {
            templateFragment = null;
        }
        if (templateFragment instanceof taa) {
            return (taa) templateFragment;
        }
        return null;
    }

    public final boolean D3() {
        return ((Boolean) this.v0.getValue()).booleanValue();
    }

    public final void E3() {
        if (isResumed() && getContext() != null) {
            N1(0);
        }
    }

    public final void F3(long j2) {
        kg8.c("MapTravelTabFragment", 3, j.INSTANCE);
        b bVar = this.m0;
        if (bVar != null) {
            bVar.removeMessages(1);
            bVar.sendEmptyMessageDelayed(1, j2);
        }
    }

    public final void G3(int i2) {
        boolean z;
        float f2;
        long j2;
        kg8.c("MapTravelTabFragment", 3, new k(i2, this));
        FrameLayout frameLayout = this.i0;
        if (frameLayout != null) {
            boolean z2 = true;
            if (i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            this.k0 = z;
            if (i2 == 8) {
                l7c l7c = this.j0;
                if (l7c != null) {
                    View view = l7c.d.get();
                    if (view == null) {
                        kg8.H("MaskAlphaAnimator", 3, q7c.INSTANCE);
                    } else if (l7c.f6651a <= 0) {
                        kg8.H("MaskAlphaAnimator", 3, new p7c(l7c));
                        view.setVisibility(i2);
                    } else {
                        View view2 = l7c.d.get();
                        if (view2 == null) {
                            kg8.H("MaskAlphaAnimator", 3, k7c.INSTANCE);
                        } else if (l7c.e == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, "alpha", l7c.b, l7c.c);
                            Context context = view2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            Float f3 = l7c.f;
                            if (f3 != null) {
                                f2 = f3.floatValue();
                            } else {
                                kg8.H("MaskAlphaAnimator", 3, i7c.INSTANCE);
                                l7c.a(context);
                                Float f4 = l7c.f;
                                if (f4 != null) {
                                    f2 = f4.floatValue();
                                } else {
                                    f2 = 1.0f;
                                }
                            }
                            if (f2 != 0.0f) {
                                z2 = false;
                            }
                            if (z2) {
                                j2 = l7c.f6651a;
                            } else {
                                j2 = (long) (((float) l7c.f6651a) / f2);
                            }
                            ofFloat.setDuration(j2);
                            ofFloat.setInterpolator(new LinearInterpolator());
                            ofFloat.addListener(new j7c(view2, l7c, i2));
                            l7c.e = ofFloat;
                        }
                        if (l7c.d.get() == null) {
                            kg8.H("MaskAlphaAnimator", 3, n7c.INSTANCE);
                            return;
                        }
                        ObjectAnimator objectAnimator = l7c.e;
                        if (objectAnimator != null) {
                            if (objectAnimator.isRunning()) {
                                kg8.c("MaskAlphaAnimator", 3, o7c.INSTANCE);
                                objectAnimator.cancel();
                            }
                            objectAnimator.start();
                        }
                    }
                }
            } else {
                frameLayout.setVisibility(i2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public final void H3() {
        TemplateFragment templateFragment;
        gda gda;
        kg8.c("MapTravelTabFragment", 3, l.INSTANCE);
        this.x0 = true;
        b bVar = this.m0;
        if (bVar != null) {
            bVar.removeMessages(2);
        }
        MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter = this.n0;
        Unit unit = null;
        if (mapTravelTabFragmentAdapter != null) {
            templateFragment = mapTravelTabFragmentAdapter.z(0);
        } else {
            templateFragment = null;
        }
        if (templateFragment instanceof gda) {
            gda = (gda) templateFragment;
        } else {
            gda = null;
        }
        if (gda != null) {
            gda.y0();
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.H("MapTravelTabFragment", 3, m.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean L2() {
        boolean z;
        taa C3 = C3();
        if (C3 != null) {
            z = C3.u();
        } else {
            z = false;
        }
        nl.f("currentShouldToolbarTint ", z, "MapTravelTabFragment", null);
        return z;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.h
    public final void N() {
        StringBuilder sb = new StringBuilder("onMapReady, isAnimationMaskVisible:");
        sb.append(this.k0);
        sb.append(", isFragmentTransitionEnd:");
        al2.b(sb, this.l0, "MapTravelTabFragment", 3);
        if (this.k0) {
            F3(200);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean U1() {
        return this.y0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.oplus.gallery.basebiz.uikit.activity.BaseActivity] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W1(android.view.View r22, android.os.Bundle r23) {
        /*
        // Method dump skipped, instructions count: 727
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment.W1(android.view.View, android.os.Bundle):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.map_travel_fragment_layout;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (bVar.f14055a.b()) {
            this.y0 = true;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.h
    public final void b1() {
        TemplateFragment templateFragment;
        al2.b(new StringBuilder("onMapStatusChangeFinish, hasTriggeredMapCapture:"), this.u0, "MapTravelTabFragment", 3);
        if (!this.u0 && D3()) {
            this.u0 = true;
            if (!e01.n().c()) {
                MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter = this.n0;
                hda hda = null;
                if (mapTravelTabFragmentAdapter != null) {
                    templateFragment = mapTravelTabFragmentAdapter.z(0);
                } else {
                    templateFragment = null;
                }
                if (templateFragment instanceof hda) {
                    hda = (hda) templateFragment;
                }
                if (hda != null) {
                    hda.J0(this.A0);
                }
                kg8.c("MapTravelTabFragment", 3, h.INSTANCE);
            } else {
                kg8.c("MapTravelTabFragment", 3, i.INSTANCE);
            }
            if (this.k0) {
                F3(200);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
        boolean z = !sidePaneState.isVisible();
        ViewPager2 viewPager2 = this.h0;
        if (viewPager2 != null) {
            viewPager2.setUserInputEnabled(z);
        }
        B3();
        E3();
    }

    @Override // com.oplus.aiunit.vision.jda
    public final void g(int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        kg8.b("MapTravelTabFragment", 3, "checkPageImmersiveState position " + i2 + ", isForceStart " + z + ", isNeedAnimation " + z2);
        StringBuilder sb = new StringBuilder("checkBottomImmersiveTint isForceStart  ");
        sb.append(z);
        sb.append(", isNeedAnimation ");
        sb.append(z2);
        kg8.b("MapTravelTabFragment", 3, sb.toString());
        taa C3 = C3();
        if (C3 != null) {
            boolean I1 = C3.I1();
            if (this.o0 != I1) {
                kg8.c("MapTravelTabFragment", 3, new n8c(I1));
            }
            this.o0 = I1;
            ArrayList arrayList = this.z0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((dk5) it.next()).g();
            }
            arrayList.clear();
            boolean z3 = this.o0;
            kg8.c("MapTravelTabFragment", 3, new u8c(z3, z2));
            Context context = getContext();
            if (context != null) {
                COUISegmentButtonLayout cOUISegmentButtonLayout = null;
                nl.f("refreshSegmentButtonTextColor ", z3, "MapTravelTabFragment", null);
                COUISegmentButtonLayout cOUISegmentButtonLayout2 = this.d0;
                if (!(cOUISegmentButtonLayout2 == null || cOUISegmentButtonLayout2.getSegmentCount() == 0)) {
                    if (COUIDarkModeUtil.isNightMode(context)) {
                        i3 = R$color.base_white;
                    } else {
                        i3 = R$color.base_blur_disable_segment_selected_button_text_color;
                    }
                    cOUISegmentButtonLayout2.setSegmentSelectedTextColor(context.getColor(i3));
                    if (COUIDarkModeUtil.isNightMode(context)) {
                        i4 = R$color.base_white;
                    } else {
                        i4 = R$color.base_blur_disable_segment_unselected_button_text_color;
                    }
                    cOUISegmentButtonLayout2.setSegmentUnselectedTextColor(context.getColor(i4));
                }
                ArrayList arrayList2 = new ArrayList();
                COUISegmentButtonLayout cOUISegmentButtonLayout3 = this.d0;
                if (cOUISegmentButtonLayout3 instanceof View) {
                    cOUISegmentButtonLayout = cOUISegmentButtonLayout3;
                }
                if (cOUISegmentButtonLayout != null) {
                    arrayList2.add(cOUISegmentButtonLayout);
                }
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    Lazy lazy = this.p0;
                    if (hasNext) {
                        Drawable background = ((View) it2.next()).getBackground();
                        Intrinsics.checkNotNullExpressionValue(background, "getBackground(...)");
                        nhm nhm = new nhm(context, background, (gnb) lazy.getValue(), R$color.base_blur_button_color);
                        nhm.f();
                        arrayList.add(nhm);
                    } else {
                        ((gnb) lazy.getValue()).g(!z3, z2);
                        return;
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return hma.j(Z2());
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new f(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            fragment.onActivityResult(i2, i3, intent);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        b bVar;
        kg8.b("MapTravelTabFragment", 3, "onCreate");
        super.onCreate(bundle);
        this.O = true;
        Context context = getContext();
        if (context == null && (context = zt4.f13129a) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(context);
        boolean a2 = v7c.a.a(context);
        this.w0 = a2;
        if (a2 && !this.x0 && (bVar = this.m0) != null) {
            bVar.sendEmptyMessageDelayed(2, 700);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        TemplateFragment templateFragment;
        hda hda;
        kg8.b("MapTravelTabFragment", 3, "onDestroy");
        MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter = this.n0;
        if (mapTravelTabFragmentAdapter != null) {
            templateFragment = mapTravelTabFragmentAdapter.z(0);
        } else {
            templateFragment = null;
        }
        if (templateFragment instanceof hda) {
            hda = (hda) templateFragment;
        } else {
            hda = null;
        }
        if (hda != null) {
            hda.F(this);
        }
        b bVar = this.m0;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
        }
        this.m0 = null;
        super.onDestroy();
        a aVar = this.A0;
        if (aVar != null) {
            kg8.b("MapTravelTabFragment", 3, "release");
            aVar.f13357a = null;
            aVar.b = null;
        }
        this.A0 = null;
        l7c l7c = this.j0;
        if (l7c != null) {
            kg8.b("MaskAlphaAnimator", 3, "releaseObjectAnimator");
            ObjectAnimator objectAnimator = l7c.e;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                objectAnimator.removeAllListeners();
                objectAnimator.removeAllUpdateListeners();
            }
            l7c.e = null;
            l7c.d.clear();
        }
        ArrayList arrayList = this.z0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((dk5) it.next()).g();
        }
        arrayList.clear();
        Lazy lazy = this.p0;
        ((gnb) lazy.getValue()).c();
        ((gnb) lazy.getValue()).d();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        ViewGroup viewGroup;
        super.onPause();
        View view = getView();
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        TemplateFragment.M2(viewGroup, this.r0);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        TemplateFragment.G2(this);
        E3();
        TemplateFragment.r3(this.r0);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.aiunit.vision.cae
    public final void q0(Animation animation, int i2) {
        View view;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.l0 = true;
        kg8.c("MapTravelTabFragment", 3, new g(i2, this));
        int i3 = thj.j;
        if (i2 == i3 || i2 == thj.m) {
            if (i2 == thj.m && (view = getView()) != null) {
                view.setAlpha(0.0f);
            }
            View view2 = getView();
            if (view2 != null) {
                view2.setForceDarkAllowed(this.t0);
            }
        }
        if (i2 == i3 || i2 == ktk.h) {
            if (this.w0 && !this.x0) {
                H3();
            }
            if (D3()) {
                F3(1000);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        boolean z;
        Integer num;
        boolean z2;
        TemplateFragment z3;
        boolean z4 = true;
        if (this.n0 != null) {
            z = true;
        } else {
            z = false;
        }
        ViewPager2 viewPager2 = this.h0;
        if (viewPager2 != null) {
            num = Integer.valueOf(viewPager2.getCurrentItem());
        } else {
            num = null;
        }
        if (num != null) {
            num.intValue();
            MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter = this.n0;
            if (mapTravelTabFragmentAdapter == null || (z3 = mapTravelTabFragmentAdapter.z(num.intValue())) == null || z3.q2()) {
                z2 = false;
                if (z && z2) {
                    z4 = false;
                }
                u4c.a("onBackPressed ", z4, "MapTravelTabFragment", 3);
                return z4;
            }
        }
        z2 = true;
        if (z) {
            z4 = false;
        }
        u4c.a("onBackPressed ", z4, "MapTravelTabFragment", 3);
        return z4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r1.isForceDarkAllowed() == true) goto L_0x002b;
     */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.aiunit.vision.cae
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t1(android.view.animation.Animation r4, int r5) {
        /*
            r3 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r4 = 0
            r3.l0 = r4
            java.lang.String r0 = "onFragmentTransitionStart animId "
            java.lang.String r1 = "MapTravelTabFragment"
            r2 = 3
            com.oplus.aiunit.vision.mq.b(r0, r5, r1, r2)
            int r0 = com.oplus.aiunit.vision.thj.j
            if (r5 == r0) goto L_0x001c
            int r1 = com.oplus.aiunit.vision.thj.m
            if (r5 != r1) goto L_0x0040
        L_0x001c:
            android.view.View r1 = r3.getView()
            if (r1 == 0) goto L_0x002a
            boolean r1 = r1.isForceDarkAllowed()
            r2 = 1
            if (r1 != r2) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r2 = r4
        L_0x002b:
            r3.t0 = r2
            android.view.View r1 = r3.getView()
            if (r1 != 0) goto L_0x0034
            goto L_0x0037
        L_0x0034:
            r1.setForceDarkAllowed(r4)
        L_0x0037:
            android.widget.FrameLayout r1 = r3.f0
            if (r1 == 0) goto L_0x0040
            int r2 = r3.g0
            r1.setBackgroundColor(r2)
        L_0x0040:
            boolean r1 = r3.D3()
            if (r1 == 0) goto L_0x004f
            if (r5 == r0) goto L_0x004c
            int r0 = com.oplus.aiunit.vision.ktk.h
            if (r5 != r0) goto L_0x004f
        L_0x004c:
            r3.G3(r4)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment.t1(android.view.animation.Animation, int):void");
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (isResumed() && getContext() != null && ResourceUtils.e(getContext())) {
            B3();
        }
    }

    @Override // com.oplus.aiunit.vision.saa
    public final void S() {
    }

    @Override // com.oplus.aiunit.vision.saa
    public final void z0() {
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnAttach$1\n+ 2 MapTravelTabFragment.kt\ncom/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragment\n*L\n1#1,432:1\n272#2,2:433\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f13358a;
        public final /* synthetic */ MapTravelTabFragment b;
        public final /* synthetic */ fma c;

        public d(View view, MapTravelTabFragment mapTravelTabFragment, fma fma) {
            this.f13358a = view;
            this.b = mapTravelTabFragment;
            this.c = fma;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.f13358a.removeOnAttachStateChangeListener(this);
            boolean z = !hma.k(this.c);
            int i = MapTravelTabFragment.C0;
            ViewPager2 viewPager2 = this.b.h0;
            if (viewPager2 != null) {
                viewPager2.setUserInputEnabled(z);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i2) {
    }
}
