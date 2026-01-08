package com.oplus.gallery.photo_page.viewmodel.inputarguments;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Size;
import android.view.Display;
import android.view.Window;
import androidx.annotation.StringRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.a2l;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.c65;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.d2l;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.ewf;
import com.oplus.aiunit.vision.f5m;
import com.oplus.aiunit.vision.f8b;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.iwf;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jia;
import com.oplus.aiunit.vision.jwf;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kjd;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.oa5;
import com.oplus.aiunit.vision.qb5;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.rge;
import com.oplus.aiunit.vision.rvf;
import com.oplus.aiunit.vision.s2h;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.tum;
import com.oplus.aiunit.vision.u1l;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.v1l;
import com.oplus.aiunit.vision.w1l;
import com.oplus.aiunit.vision.x1l;
import com.oplus.aiunit.vision.ywc;
import com.oplus.aiunit.vision.z1l;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: PhotoInputArgumentsViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoInputArgumentsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoInputArgumentsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/PhotoInputArgumentsViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,2145:1\n1#2:2146\n17#3,6:2147\n17#3,6:2153\n*S KotlinDebug\n*F\n+ 1 PhotoInputArgumentsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/PhotoInputArgumentsViewModel\n*L\n1030#1:2147,6\n1043#1:2153,6\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoInputArgumentsViewModel extends lyg {
    public static final boolean B;
    public static final String x;
    public static final String y;
    public final PhotoViewModel c;
    public final Lazy d = LazyKt.lazy(new o(this));
    public final MutableLiveData<InvokeFrom> e = new MutableLiveData<>();
    public final MutableLiveData<DataSource> f = new MutableLiveData<>();
    public final MutableLiveData<f> g = new MutableLiveData<>();
    public final MutableLiveData<h> h = new MutableLiveData<>();
    public final MutableLiveData<d> i = new MutableLiveData<>();
    public final MutableLiveData<tum> j = new MutableLiveData<>();
    public final MutableLiveData<e> k = new MutableLiveData<>();
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();
    public final MutableLiveData<b> m = new MutableLiveData<>();
    public final MutableLiveData<c> n = new MutableLiveData<>();
    public Intent o = z;
    public Bundle p = A;
    public final MutableLiveData<com.oplus.gallery.photo_page.viewmodel.menucontrol.h> q = new MutableLiveData<>();
    public final MutableLiveData<Integer> r = new MutableLiveData<>();
    public final MutableLiveData<Display> s = new MutableLiveData<>();
    public final MutableLiveData<Window> t = new MutableLiveData<>();
    public final MutableLiveData<i> u = new MutableLiveData<>();
    public final Lazy v = LazyKt.lazy(new n(this));
    public final Lazy w = LazyKt.lazy(new m(this));
    public static final Intent z = new Intent();
    public static final Bundle A = new Bundle();

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/inputarguments/PhotoInputArgumentsViewModel$BrightnessMode;", "", "(Ljava/lang/String;I)V", "NORMAL", "HIGH", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class BrightnessMode extends Enum<BrightnessMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BrightnessMode[] $VALUES;
        public static final BrightnessMode NORMAL = new BrightnessMode("NORMAL", 0);
        public static final BrightnessMode HIGH = new BrightnessMode("HIGH", 1);

        private static final /* synthetic */ BrightnessMode[] $values() {
            return new BrightnessMode[]{NORMAL, HIGH};
        }

        static {
            BrightnessMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BrightnessMode(String str, int i) {
        }

        public static EnumEntries<BrightnessMode> getEntries() {
            return $ENTRIES;
        }

        public static BrightnessMode valueOf(String str) {
            return (BrightnessMode) Enum.valueOf(BrightnessMode.class, str);
        }

        public static BrightnessMode[] values() {
            return (BrightnessMode[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static final boolean a(String str) {
            if ((StringsKt__StringsJVMKt.startsWith$default(str, PhotoInputArgumentsViewModel.x, false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(str, PhotoInputArgumentsViewModel.y, false, 2, null))) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14605a;
        public final jia b;

        public b(boolean z, oa5 oa5) {
            Intrinsics.checkNotNullParameter(oa5, "launchRule");
            this.f14605a = z;
            this.b = oa5;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f14605a == (bVar = (b) obj).f14605a && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Boolean.hashCode(this.f14605a) * 31);
        }

        public final String toString() {
            return "Exit(isFinishSelf=" + this.f14605a + ", launchRule=" + this.b + ')';
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c {
        public final boolean A;
        public final boolean B;
        public final String C;
        public final int D;
        public final boolean E;
        public final boolean F;
        public final boolean G;
        public final boolean H;
        public final boolean I;
        public final boolean J;
        public final boolean K;

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14606a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final Boolean f;
        public final boolean g;
        public final BrightnessMode h;
        public final boolean i;
        public final boolean j;
        public final boolean k;
        public final boolean l;
        public final IBinder m;
        public final ComponentName n;
        public final boolean o;
        public final boolean p;
        public final boolean q;
        public final boolean r;
        public final Integer s;
        public final boolean t;
        public final boolean u;
        public final boolean v;
        public final boolean w;
        public final boolean x;
        public final boolean y;
        public final boolean z;

        public c() {
            this(false, false, false, false, false, false, null, false, false, false, false, null, null, false, false, false, false, null, false, false, false, false, false, false, false, false, false, null, 0, false, false, false, false, false, false, false, -1, 31);
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f14606a == (cVar = (c) obj).f14606a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e && Intrinsics.areEqual(this.f, cVar.f) && this.g == cVar.g && this.h == cVar.h && this.i == cVar.i && this.j == cVar.j && this.k == cVar.k && this.l == cVar.l && Intrinsics.areEqual(this.m, cVar.m) && Intrinsics.areEqual(this.n, cVar.n) && this.o == cVar.o && this.p == cVar.p && this.q == cVar.q && this.r == cVar.r && Intrinsics.areEqual(this.s, cVar.s) && this.t == cVar.t && this.u == cVar.u && this.v == cVar.v && this.w == cVar.w && this.x == cVar.x && this.y == cVar.y && this.z == cVar.z && this.A == cVar.A && this.B == cVar.B && Intrinsics.areEqual(this.C, cVar.C) && this.D == cVar.D && this.E == cVar.E && this.F == cVar.F && this.G == cVar.G && this.H == cVar.H && this.I == cVar.I && this.J == cVar.J && this.K == cVar.K) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int a2 = rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f14606a) * 31, 31), 31), 31), 31);
            int i5 = 0;
            Boolean bool = this.f;
            if (bool == null) {
                i = 0;
            } else {
                i = bool.hashCode();
            }
            int a3 = rd5.a(this.l, rd5.a(this.k, rd5.a(this.j, rd5.a(this.i, (this.h.hashCode() + rd5.a(this.g, (a2 + i) * 31, 31)) * 31, 31), 31), 31), 31);
            IBinder iBinder = this.m;
            if (iBinder == null) {
                i2 = 0;
            } else {
                i2 = iBinder.hashCode();
            }
            int i6 = (a3 + i2) * 31;
            ComponentName componentName = this.n;
            if (componentName == null) {
                i3 = 0;
            } else {
                i3 = componentName.hashCode();
            }
            int a4 = rd5.a(this.r, rd5.a(this.q, rd5.a(this.p, rd5.a(this.o, (i6 + i3) * 31, 31), 31), 31), 31);
            Integer num = this.s;
            if (num == null) {
                i4 = 0;
            } else {
                i4 = num.hashCode();
            }
            int a5 = rd5.a(this.B, rd5.a(this.A, rd5.a(this.z, rd5.a(this.y, rd5.a(this.x, rd5.a(this.w, rd5.a(this.v, rd5.a(this.u, rd5.a(this.t, (a4 + i4) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
            String str = this.C;
            if (str != null) {
                i5 = str.hashCode();
            }
            return Boolean.hashCode(this.K) + rd5.a(this.J, rd5.a(this.I, rd5.a(this.H, rd5.a(this.G, rd5.a(this.F, rd5.a(this.E, l65.a(this.D, (a5 + i5) * 31, 31), 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Features(isSupportSlideShowPresent=");
            sb.append(this.f14606a);
            sb.append(", isPlaybackPreviewEnabled=");
            sb.append(this.b);
            sb.append(", isSupport10BitImagePresent=");
            sb.append(this.c);
            sb.append(", isSupportHdrVideoPresent=");
            sb.append(this.d);
            sb.append(", shouldUnmute=");
            sb.append(this.e);
            sb.append(", shouldAutoPlay=");
            sb.append(this.f);
            sb.append(", isSupportLensPresent=");
            sb.append(this.g);
            sb.append(", brightnessMode=");
            sb.append(this.h);
            sb.append(", shouldKeepBrightnessWhenDestroy=");
            sb.append(this.i);
            sb.append(", hasSeamlessTransition=");
            sb.append(this.j);
            sb.append(", shouldWaitForSeamlessTransitionFinish=");
            sb.append(this.k);
            sb.append(", hasIntegrationUITransition=");
            sb.append(this.l);
            sb.append(", integrationUIGestureToken=");
            sb.append(this.m);
            sb.append(", multiDisplayCooperationComponentName=");
            sb.append(this.n);
            sb.append(", isTransparentWindowEnabled=");
            sb.append(this.o);
            sb.append(", isForceDarkTheme=");
            sb.append(this.p);
            sb.append(", isDefaultImmersiveStyle=");
            sb.append(this.q);
            sb.append(", isSupportSafeBoxAlbum=");
            sb.append(this.r);
            sb.append(", screenOrientation=");
            sb.append(this.s);
            sb.append(", isBrightnessEnhanceSupported=");
            sb.append(this.t);
            sb.append(", isSupportBrightenUniformity=");
            sb.append(this.u);
            sb.append(", isThumbLineEnabled=");
            sb.append(this.v);
            sb.append(", isShowedOnDefaultDisplay=");
            sb.append(this.w);
            sb.append(", shouldWaitRenderReadyForEnterAnimation=");
            sb.append(this.x);
            sb.append(", isSwipeForbiddenWhenNotRender=");
            sb.append(this.y);
            sb.append(", isHDRAnimationEnabled=");
            sb.append(this.z);
            sb.append(", isInvokeFromCameraForEdit=");
            sb.append(this.A);
            sb.append(", isInvokeFromKeyguardCamera=");
            sb.append(this.B);
            sb.append(", chainFrom=");
            sb.append(this.C);
            sb.append(", photoType=");
            sb.append(this.D);
            sb.append(", isSupportDragOut=");
            sb.append(this.E);
            sb.append(", isSupportRotate=");
            sb.append(this.F);
            sb.append(", shouldSetTaskDescriptionBgBlack=");
            sb.append(this.G);
            sb.append(", isExternalAppDoEntranceAnimation=");
            sb.append(this.H);
            sb.append(", isQuickAlreadyRotated=");
            sb.append(this.I);
            sb.append(", isInvokeFromExternal=");
            sb.append(this.J);
            sb.append(", hasPreTransition=");
            return lg2.c(sb, this.K, ')');
        }

        public c(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, BrightnessMode brightnessMode, boolean z7, boolean z8, boolean z9, boolean z10, IBinder iBinder, ComponentName componentName, boolean z11, boolean z12, boolean z13, boolean z14, Integer num, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, String str, int i, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, int i2, int i3) {
            boolean z31;
            boolean z32;
            boolean z33 = (i2 & 1) != 0 ? false : z;
            boolean z34 = (i2 & 2) != 0 ? false : z2;
            boolean z35 = (i2 & 4) != 0 ? false : z3;
            boolean z36 = (i2 & 8) != 0 ? false : z4;
            boolean z37 = (i2 & 16) != 0 ? false : z5;
            boolean z38 = (i2 & 64) != 0 ? false : z6;
            BrightnessMode brightnessMode2 = (i2 & 128) != 0 ? BrightnessMode.NORMAL : brightnessMode;
            boolean z39 = (i2 & 256) != 0 ? false : z7;
            boolean z40 = (i2 & 512) != 0 ? false : z8;
            boolean z41 = (i2 & 1024) != 0 ? false : z9;
            boolean z42 = (i2 & 2048) != 0 ? false : z10;
            IBinder iBinder2 = (i2 & 4096) != 0 ? null : iBinder;
            ComponentName componentName2 = (i2 & 8192) != 0 ? null : componentName;
            boolean z43 = (i2 & 16384) != 0 ? false : z11;
            boolean z44 = (i2 & 32768) != 0 ? false : z12;
            boolean z45 = (i2 & 65536) != 0 ? false : z13;
            boolean z46 = (i2 & 131072) != 0 ? true : z14;
            Integer num2 = (i2 & 262144) != 0 ? null : num;
            boolean z47 = (i2 & 524288) != 0 ? false : z15;
            boolean z48 = (i2 & 1048576) != 0 ? false : z16;
            boolean z49 = (i2 & 2097152) != 0 ? true : z17;
            boolean z50 = (i2 & 4194304) != 0 ? true : z18;
            boolean z51 = (i2 & 8388608) != 0 ? true : z19;
            boolean z52 = (i2 & 16777216) != 0 ? false : z20;
            boolean z53 = (i2 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? true : z21;
            boolean z54 = (i2 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? false : z22;
            boolean z55 = (i2 & 134217728) != 0 ? false : z23;
            String str2 = (i2 & 268435456) != 0 ? null : str;
            int i4 = (i2 & 536870912) != 0 ? 0 : i;
            boolean z56 = (i2 & 1073741824) != 0 ? true : z24;
            boolean z57 = (i2 & Integer.MIN_VALUE) != 0 ? true : z25;
            boolean z58 = (i3 & 1) != 0 ? false : z26;
            boolean z59 = (i3 & 2) != 0 ? false : z27;
            boolean z60 = (i3 & 4) != 0 ? false : z28;
            boolean z61 = (i3 & 8) != 0 ? false : z29;
            if ((i3 & 16) != 0) {
                z32 = z57;
                z31 = false;
            } else {
                z31 = z30;
                z32 = z57;
            }
            Intrinsics.checkNotNullParameter(brightnessMode2, "brightnessMode");
            this.f14606a = z33;
            this.b = z34;
            this.c = z35;
            this.d = z36;
            this.e = z37;
            this.f = null;
            this.g = z38;
            this.h = brightnessMode2;
            this.i = z39;
            this.j = z40;
            this.k = z41;
            this.l = z42;
            this.m = iBinder2;
            this.n = componentName2;
            this.o = z43;
            this.p = z44;
            this.q = z45;
            this.r = z46;
            this.s = num2;
            this.t = z47;
            this.u = z48;
            this.v = z49;
            this.w = z50;
            this.x = z51;
            this.y = z52;
            this.z = z53;
            this.A = z54;
            this.B = z55;
            this.C = str2;
            this.D = i4;
            this.E = z56;
            this.F = z32;
            this.G = z58;
            this.H = z59;
            this.I = z60;
            this.J = z61;
            this.K = z31;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final com.oplus.gallery.photo_page.viewmodel.menucontrol.h f14607a;
        public final long[] b;
        public final long[] c;
        public final long[] d;

        public d() {
            this(null, null, null, 15);
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(d.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.Menu");
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f14607a, dVar.f14607a) && Arrays.equals(this.b, dVar.b) && Arrays.equals(this.c, dVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = Arrays.hashCode(this.b);
            return Arrays.hashCode(this.c) + ((hashCode + (this.f14607a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "Menu(present=" + this.f14607a + ", enabledActions=" + Arrays.toString(this.b) + ", disabledActions=" + Arrays.toString(this.c) + ", requestFeatures=" + Arrays.toString(this.d) + ')';
        }

        public d(com.oplus.gallery.photo_page.viewmodel.menucontrol.h hVar, long[] jArr, long[] jArr2, int i) {
            hVar = (i & 1) != 0 ? h.a.f : hVar;
            jArr = (i & 2) != 0 ? new long[0] : jArr;
            jArr2 = (i & 4) != 0 ? new long[0] : jArr2;
            long[] jArr3 = (i & 8) != 0 ? new long[0] : null;
            Intrinsics.checkNotNullParameter(hVar, "present");
            Intrinsics.checkNotNullParameter(jArr, "enabledActions");
            Intrinsics.checkNotNullParameter(jArr2, "disabledActions");
            Intrinsics.checkNotNullParameter(jArr3, "requestFeatures");
            this.f14607a = hVar;
            this.b = jArr;
            this.c = jArr2;
            this.d = jArr3;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f14608a;

        public e(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "savePath");
            this.f14608a = uri;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && Intrinsics.areEqual(this.f14608a, ((e) obj).f14608a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f14608a.hashCode();
        }

        public final String toString() {
            return "OutputTo(savePath=" + this.f14608a + ')';
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final int f14609a;
        public final Size b;
        public final String c;
        public final String d;
        public final Drawable e;
        public final boolean f;
        public final boolean g;
        public final Bundle h;

        public f(int i, Size size, String str, String str2, Drawable drawable, boolean z, boolean z2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(str, "itemPath");
            Intrinsics.checkNotNullParameter(str2, "mimeType");
            Intrinsics.checkNotNullParameter(drawable, "thumbnail");
            Intrinsics.checkNotNullParameter(bundle, "extra");
            this.f14609a = i;
            this.b = size;
            this.c = str;
            this.d = str2;
            this.e = drawable;
            this.f = z;
            this.g = z2;
            this.h = bundle;
        }

        public final boolean equals(Object obj) {
            f fVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof f) && this.f14609a == (fVar = (f) obj).f14609a && Intrinsics.areEqual(this.b, fVar.b) && Intrinsics.areEqual(this.c, fVar.c) && Intrinsics.areEqual(this.d, fVar.d) && Intrinsics.areEqual(this.e, fVar.e) && this.f == fVar.f && this.g == fVar.g && Intrinsics.areEqual(this.h, fVar.h)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int b = nl.b(this.d, nl.b(this.c, (hashCode + (Integer.hashCode(this.f14609a) * 31)) * 31, 31), 31);
            return this.h.hashCode() + rd5.a(this.g, rd5.a(this.f, (this.e.hashCode() + b) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PreviewShot(mediaId=");
            sb.append(this.f14609a);
            sb.append(", size=");
            sb.append(this.b);
            sb.append(", itemPath=");
            sb.append(this.c);
            sb.append(", mimeType=");
            sb.append(this.d);
            sb.append(", thumbnail=");
            sb.append(this.e);
            sb.append(", isHdrPhoto=");
            sb.append(this.f);
            sb.append(", isFastCapture=");
            sb.append(this.g);
            sb.append(", extra=");
            return kjd.a(sb, this.h, ')');
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final int f14610a;
        public final long b;
        public final long c;
        public final long d;
        public final long e;
        public final int f;
        public final long g;

        public g() {
            this(Integer.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE, 0, 0, Long.MAX_VALUE);
        }

        public final boolean equals(Object obj) {
            g gVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof g) && this.f14610a == (gVar = (g) obj).f14610a && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && this.e == gVar.e && this.f == gVar.f && this.g == gVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.g) + l65.a(this.f, u8b.a(this.e, u8b.a(this.d, u8b.a(this.c, u8b.a(this.b, Integer.hashCode(this.f14610a) * 31, 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SelectionLimitConfig(selectCountLimit=");
            sb.append(this.f14610a);
            sb.append(", selectSizeLimit=");
            sb.append(this.b);
            sb.append(", selectSingleImageSizeLimit=");
            sb.append(this.c);
            sb.append(", selectSingleVideoSizeLimit=");
            sb.append(this.d);
            sb.append(", minVideoDuration=");
            sb.append(this.e);
            sb.append(", minVideoDurationHintResId=");
            sb.append(this.f);
            sb.append(", maxOliveDuration=");
            return mu7.a(sb, this.g, ')');
        }

        public g(int i, long j, long j2, long j3, long j4, @StringRes int i2, long j5) {
            this.f14610a = i;
            this.b = j;
            this.c = j2;
            this.d = j3;
            this.e = j4;
            this.f = i2;
            this.g = j5;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoInputArgumentsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoInputArgumentsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/PhotoInputArgumentsViewModel$Title\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2145:1\n1#2:2146\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public final Resources f14611a;
        public final boolean b;
        public final ywc c;
        public final int d;
        public final String e;
        public final String f;
        public final boolean g = false;

        public h(Resources resources, boolean z, ywc.c cVar, int i, String str, String str2) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(cVar, "navigationIcon");
            Intrinsics.checkNotNullParameter(str2, SmartOpenProvider.COLUMN_ALBUM_NAME);
            this.f14611a = resources;
            this.b = z;
            this.c = cVar;
            this.d = i;
            this.e = str;
            this.f = str2;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.lang.Object */
        /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        public final String a() {
            String str;
            String str2 = this.e;
            int i = this.d;
            if (i == 0) {
                return str2;
            }
            try {
                Result.Companion companion = Result.Companion;
                str = Result.m99constructorimpl(this.f14611a.getString(i));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                str = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m105isFailureimpl(str)) {
                str2 = str;
            }
            return str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (Intrinsics.areEqual(this.f14611a, hVar.f14611a) && this.b == hVar.b && Intrinsics.areEqual(this.c, hVar.c) && this.d == hVar.d && Intrinsics.areEqual(this.e, hVar.e) && Intrinsics.areEqual(this.f, hVar.f) && this.g == hVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = rd5.a(this.b, this.f14611a.hashCode() * 31, 31);
            int a3 = l65.a(this.d, (this.c.hashCode() + a2) * 31, 31);
            String str = this.e;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return Boolean.hashCode(this.g) + nl.b(this.f, (a3 + i) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Title(resources=");
            sb.append(this.f14611a);
            sb.append(", usePhotoPageToolbar=");
            sb.append(this.b);
            sb.append(", navigationIcon=");
            sb.append(this.c);
            sb.append(", titleId=");
            sb.append(this.d);
            sb.append(", titleText=");
            sb.append(this.e);
            sb.append(", albumName=");
            sb.append(this.f);
            sb.append(", useLightStatusBar=");
            return lg2.c(sb, this.g, ')');
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        public final Rect f14612a;
        public final Rect b;
        public final Rect c;

        public i(Rect rect, Rect rect2, Rect rect3) {
            this.f14612a = rect;
            this.b = rect2;
            this.c = rect3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Intrinsics.areEqual(this.f14612a, iVar.f14612a) && Intrinsics.areEqual(this.b, iVar.b) && Intrinsics.areEqual(this.c, iVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3 = 0;
            Rect rect = this.f14612a;
            if (rect == null) {
                i = 0;
            } else {
                i = rect.hashCode();
            }
            int i4 = i * 31;
            Rect rect2 = this.b;
            if (rect2 == null) {
                i2 = 0;
            } else {
                i2 = rect2.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            Rect rect3 = this.c;
            if (rect3 != null) {
                i3 = rect3.hashCode();
            }
            return i5 + i3;
        }

        public final String toString() {
            return "TransitionThumbRegion(rect=" + this.f14612a + ", rectOrientation90=" + this.b + ", rectOrientation270=" + this.c + ')';
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectForPreviewShot] itemPath is empty, return null";
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<f5m> $drawableFromResource;
        final /* synthetic */ Ref.LongRef $loadTime;
        final /* synthetic */ Ref.LongRef $saveTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Ref.ObjectRef<f5m> objectRef, Ref.LongRef longRef, Ref.LongRef longRef2) {
            super(0);
            this.$drawableFromResource = objectRef;
            this.$saveTime = longRef;
            this.$loadTime = longRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[collectForPreviewShot] drawable=");
            sb.append(this.$drawableFromResource.element);
            sb.append(", saveTime=");
            sb.append(this.$saveTime.element);
            sb.append("ms, loadTime=");
            return tmc.a(sb, this.$loadTime.element, "ms");
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectForPreviewShot] drawable is null, replace with ColorDrawable!";
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<s2h> {
        final /* synthetic */ PhotoInputArgumentsViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(PhotoInputArgumentsViewModel photoInputArgumentsViewModel) {
            super(0);
            this.this$0 = photoInputArgumentsViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final s2h invoke() {
            int color = ContextCompat.getColor(this.this$0.c.f14556a, klg.j.b);
            s2h s2h = new s2h(new qb5(this.this$0.c.f14556a, color, color));
            PhotoInputArgumentsViewModel photoInputArgumentsViewModel = this.this$0;
            rge rge = new rge();
            Intrinsics.checkNotNullParameter(rge, "maker");
            LinkedHashSet linkedHashSet = s2h.b;
            linkedHashSet.add(rge);
            f8b f8b = new f8b(photoInputArgumentsViewModel.c.f14556a, color, color);
            Intrinsics.checkNotNullParameter(f8b, "maker");
            linkedHashSet.add(f8b);
            return s2h;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<s2h> {
        final /* synthetic */ PhotoInputArgumentsViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(PhotoInputArgumentsViewModel photoInputArgumentsViewModel) {
            super(0);
            this.this$0 = photoInputArgumentsViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final s2h invoke() {
            int color = ContextCompat.getColor(this.this$0.c.f14556a, klg.i.b);
            s2h s2h = new s2h(new qb5(this.this$0.c.f14556a, color, color));
            PhotoInputArgumentsViewModel photoInputArgumentsViewModel = this.this$0;
            rge rge = new rge();
            Intrinsics.checkNotNullParameter(rge, "maker");
            LinkedHashSet linkedHashSet = s2h.b;
            linkedHashSet.add(rge);
            f8b f8b = new f8b(photoInputArgumentsViewModel.c.f14556a, color, color);
            Intrinsics.checkNotNullParameter(f8b, "maker");
            linkedHashSet.add(f8b);
            return s2h;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoInputArgumentsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoInputArgumentsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/PhotoInputArgumentsViewModel$resourcingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2145:1\n29#2:2146\n81#3:2147\n*S KotlinDebug\n*F\n+ 1 PhotoInputArgumentsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/PhotoInputArgumentsViewModel$resourcingAbility$2\n*L\n210#1:2146\n210#1:2147\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<dka> {
        final /* synthetic */ PhotoInputArgumentsViewModel this$0;

        /* compiled from: PhotoInputArgumentsViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[resourcingAbility]init resourcingAbility failed , resourcingAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(PhotoInputArgumentsViewModel photoInputArgumentsViewModel) {
            super(0);
            this.this$0 = photoInputArgumentsViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dka invoke() {
            Context applicationContext = this.this$0.c.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(dka.class);
            }
            dka dka = (dka) autoCloseable;
            if (dka == null) {
                kg8.x("PhotoInputArgumentsViewModel", 3, a.INSTANCE);
            }
            return dka;
        }
    }

    static {
        boolean z2;
        new a();
        String fue = t1l.v0.toString();
        Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
        x = fue;
        String fue2 = t1l.u0.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
        y = fue2;
        if (bi8.f2380a) {
            z2 = ((Boolean) ci8.R.getValue()).booleanValue();
        } else {
            z2 = false;
        }
        B = z2;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoInputArgumentsViewModel(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.c = photoViewModel;
    }

    @VisibleForTesting(otherwise = 2)
    public static com.oplus.gallery.photo_page.viewmodel.menucontrol.h m(Bundle bundle, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("media-set-path", "");
        boolean z7 = false;
        boolean z8 = bundle.getBoolean("file-manager-recent", false);
        boolean z9 = bundle.getBoolean("not_display_cshot_btn", false);
        if ((bundle.getInt("media-menu-flag") & 524288) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((bundle.getInt("media-menu-flag") & 4) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        Intrinsics.checkNotNull(string);
        boolean a2 = a.a(string);
        Integer valueOf = Integer.valueOf(bundle.getInt("key_photo_type"));
        if (valueOf != null && valueOf.intValue() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (bundle.getInt("key_photo_select_multi_type") == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 && z6) {
            return h.g.f;
        }
        if (z5 && !z6) {
            return h.C0890h.f;
        }
        if (a2 && !z2) {
            return h.d.f;
        }
        if (a2) {
            return h.j.f;
        }
        if (d0f.b(d2l.f3098a, "toString(...)", string)) {
            return h.a.f;
        }
        if (d0f.b(z1l.f12809a, "toString(...)", string)) {
            return h.k.f;
        }
        if (d0f.b(t1l.K1, "toString(...)", string)) {
            return h.m.f;
        }
        if (d0f.b(a2l.b, "toString(...)", string)) {
            return h.l.f;
        }
        if (d0f.b(u1l.b, "toString(...)", string)) {
            return h.e.f;
        }
        if (z8) {
            return h.f.f;
        }
        if (z9) {
            return h.c.f;
        }
        if (string.length() == 0) {
            z7 = true;
        }
        if (!z7 || (!z3 && !z4)) {
            return h.b.f;
        }
        return h.i.f;
    }

    public static void n(PhotoInputArgumentsViewModel photoInputArgumentsViewModel, Intent intent, Bundle bundle, int i2) {
        long j2;
        int i3;
        String str;
        Uri uri;
        String str2 = null;
        if ((i2 & 1) != 0) {
            intent = null;
        }
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        photoInputArgumentsViewModel.getClass();
        if (intent == null && bundle == null) {
            kg8.P("PhotoInputArgumentsViewModel", null, rvf.INSTANCE, 2);
            return;
        }
        PhotoViewModel photoViewModel = photoInputArgumentsViewModel.c;
        qch value = photoViewModel.U().h.getValue();
        if (value != null) {
            j2 = (long) (((double) value.i) * value.j);
        } else {
            j2 = -1;
        }
        PhotoItemViewData f2 = e7j.f(photoViewModel.H());
        if (f2 != null) {
            i3 = f2.b;
        } else {
            i3 = -1;
        }
        if (f2 != null) {
            str = f2.c;
        } else {
            str = null;
        }
        if (str != null) {
            uri = j45.d(fue.b(str));
        } else {
            uri = null;
        }
        if (f2 != null) {
            str2 = f2.h;
        }
        if (intent != null) {
            intent.setDataAndType(uri, str2);
        }
        if (bundle != null) {
            bundle.putAll(photoInputArgumentsViewModel.o());
            if (str == null) {
                str = "";
            }
            bundle.putString("media-item-path", str);
            bundle.putInt("index-hint", i3);
            bundle.putLong("playback_position", j2);
        }
    }

    public static long p(int i2, boolean z2) {
        if (z2) {
            if (i2 == 1) {
                return 2251799813685248L;
            }
            if (i2 == 2) {
                return 137438953472L;
            }
        }
        return 0;
    }

    public static void r(PhotoInputArgumentsViewModel photoInputArgumentsViewModel, int i2, String str, Uri uri, String str2, int i3) {
        boolean z2;
        if ((i3 & 1) != 0) {
            i2 = -1;
        }
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            uri = null;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        photoInputArgumentsViewModel.getClass();
        if (i2 < 0) {
            if (str == null || str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && uri == null) {
                kg8.P("PhotoInputArgumentsViewModel", null, ewf.INSTANCE, 2);
                return;
            }
        }
        Intent intent = new Intent(photoInputArgumentsViewModel.o);
        intent.setDataAndType(uri, str2);
        Bundle o2 = photoInputArgumentsViewModel.o();
        o2.remove("playback_position");
        o2.putInt("index-hint", i2);
        o2.putString("media-item-path", str);
        photoInputArgumentsViewModel.o = intent;
        photoInputArgumentsViewModel.p = o2;
        DataSource i4 = photoInputArgumentsViewModel.i(intent, o2);
        f j2 = photoInputArgumentsViewModel.j(intent, i4, null, false);
        if (j2 != null) {
            photoInputArgumentsViewModel.g.postValue(j2);
        }
        bd2.f(photoInputArgumentsViewModel.f, i4);
    }

    public static void t(PhotoInputArgumentsViewModel photoInputArgumentsViewModel, Intent intent, Function4 function4) {
        String str;
        boolean z2;
        photoInputArgumentsViewModel.getClass();
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(function4, "updateSlotAction");
        Uri data = intent.getData();
        if (data == null) {
            kg8.e("PhotoInputArgumentsViewModel", "updateSlotByNewDataSource, uri is null, return", null);
            return;
        }
        DataSource value = photoInputArgumentsViewModel.f.getValue();
        if (value != null) {
            str = value.b;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            kg8.e("PhotoInputArgumentsViewModel", "updateSlotByNewDataSource, originSetPath is null, return", null);
            return;
        }
        fue b2 = fue.b(str);
        String stringExtra = intent.getStringExtra("edit_skill");
        String stringExtra2 = intent.getStringExtra("media-item-path");
        if (stringExtra2 != null) {
            fue b3 = fue.b(stringExtra2);
            Intrinsics.checkNotNull(b3);
            fue e2 = j45.e(b3);
            if (e2 == null) {
                kg8.e("PhotoInputArgumentsViewModel", "updateSlotByNewDataSource, targetAlbumPath is null!", null);
                return;
            }
            kg8.i("PhotoInputArgumentsViewModel", new iwf(b2, e2), 2);
            Intrinsics.checkNotNull(b2);
            function4.invoke(intent, Boolean.valueOf(c65.b(b2, e2, stringExtra)), b3, e2);
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(photoInputArgumentsViewModel, null, null, new jwf(data, intent, b2, function4, null, stringExtra, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        q().b.clear();
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x02a5  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02ac  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0328  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x03ac  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x03bf  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x03ba A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x027d  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0287  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x029f  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x02a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(androidx.fragment.app.FragmentActivity r57, android.content.Intent r58, android.os.Bundle r59) {
        /*
        // Method dump skipped, instructions count: 1024
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.h(androidx.fragment.app.FragmentActivity, android.content.Intent, android.os.Bundle):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0028, code lost:
        if (r3 != null) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a3, code lost:
        if (r5 == null) goto L_0x00a6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00da A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0113  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.DataSource i(android.content.Intent r32, android.os.Bundle r33) {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.i(android.content.Intent, android.os.Bundle):com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02ea  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x02f8  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x034e  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x035f  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0362  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x026a  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0271  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0287  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0293  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x02c2  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.f j(android.content.Intent r30, com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.DataSource r31, android.os.Bundle r32, boolean r33) {
        /*
        // Method dump skipped, instructions count: 880
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.j(android.content.Intent, com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource, android.os.Bundle, boolean):com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$f");
    }

    public final Bundle o() {
        return new Bundle(this.p);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        dka dka = (dka) this.d.getValue();
        if (dka != null) {
            dka.close();
        }
    }

    public final s2h q() {
        klg value = this.c.S().f.b.getValue();
        klg klg = klg.i;
        if (Intrinsics.areEqual(value, klg.i)) {
            return (s2h) this.v.getValue();
        }
        return (s2h) this.w.getValue();
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class DataSource {

        /* renamed from: a  reason: collision with root package name */
        public final String f14604a;
        public final String b;
        public final String c;
        public final int d;
        public final String e;
        public final long f;
        public final boolean g;
        public final int h;
        public final g i;
        public final Bundle j;
        public final boolean k;
        public final DataSet l;

        /* compiled from: PhotoInputArgumentsViewModel.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/inputarguments/PhotoInputArgumentsViewModel$DataSource$DataSet;", "", "(Ljava/lang/String;I)V", "CAMERA", "PERSON", "RECYCLE", "MAP", "WIDGET", "OTHER", "SHARED_ALBUM", "PET", "PERSON_PET_GROUP", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes8.dex */
        public static final class DataSet extends Enum<DataSet> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ DataSet[] $VALUES;
            public static final DataSet CAMERA = new DataSet("CAMERA", 0);
            public static final DataSet PERSON = new DataSet("PERSON", 1);
            public static final DataSet RECYCLE = new DataSet("RECYCLE", 2);
            public static final DataSet MAP = new DataSet("MAP", 3);
            public static final DataSet WIDGET = new DataSet("WIDGET", 4);
            public static final DataSet OTHER = new DataSet("OTHER", 5);
            public static final DataSet SHARED_ALBUM = new DataSet("SHARED_ALBUM", 6);
            public static final DataSet PET = new DataSet("PET", 7);
            public static final DataSet PERSON_PET_GROUP = new DataSet("PERSON_PET_GROUP", 8);

            private static final /* synthetic */ DataSet[] $values() {
                return new DataSet[]{CAMERA, PERSON, RECYCLE, MAP, WIDGET, OTHER, SHARED_ALBUM, PET, PERSON_PET_GROUP};
            }

            static {
                DataSet[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private DataSet(String str, int i) {
            }

            public static EnumEntries<DataSet> getEntries() {
                return $ENTRIES;
            }

            public static DataSet valueOf(String str) {
                return (DataSet) Enum.valueOf(DataSet.class, str);
            }

            public static DataSet[] values() {
                return (DataSet[]) $VALUES.clone();
            }
        }

        public DataSource(String str, String str2, String str3, int i, String str4, long j, boolean z, int i2, g gVar, Bundle bundle) {
            DataSet dataSet;
            Intrinsics.checkNotNullParameter(str, "modelType");
            Intrinsics.checkNotNullParameter(str2, "setPath");
            Intrinsics.checkNotNullParameter(str3, "itemPath");
            Intrinsics.checkNotNullParameter(str4, "shareId");
            Intrinsics.checkNotNullParameter(bundle, "extra");
            this.f14604a = str;
            this.b = str2;
            this.c = str3;
            this.d = i;
            this.e = str4;
            this.f = j;
            this.g = z;
            this.h = i2;
            this.i = gVar;
            this.j = bundle;
            this.k = str2.length() > 0;
            String str5 = PhotoInputArgumentsViewModel.x;
            if (a.a(str2)) {
                dataSet = DataSet.CAMERA;
            } else if (d0f.b(v1l.d, "toString(...)", str2)) {
                dataSet = DataSet.PERSON;
            } else if (d0f.b(z1l.f12809a, "toString(...)", str2)) {
                dataSet = DataSet.RECYCLE;
            } else if (d0f.b(t1l.K1, "toString(...)", str2)) {
                dataSet = DataSet.WIDGET;
            } else if (d0f.b(t1l.h1, "toString(...)", str2)) {
                dataSet = DataSet.MAP;
            } else if (d0f.b(a2l.b, "toString(...)", str2)) {
                dataSet = DataSet.SHARED_ALBUM;
            } else if (d0f.b(x1l.b, "toString(...)", str2)) {
                dataSet = DataSet.PET;
            } else if (d0f.b(w1l.c, "toString(...)", str2)) {
                dataSet = DataSet.PERSON_PET_GROUP;
            } else {
                dataSet = DataSet.OTHER;
            }
            this.l = dataSet;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DataSource)) {
                return false;
            }
            DataSource dataSource = (DataSource) obj;
            if (Intrinsics.areEqual(this.f14604a, dataSource.f14604a) && Intrinsics.areEqual(this.b, dataSource.b) && Intrinsics.areEqual(this.c, dataSource.c) && this.d == dataSource.d && Intrinsics.areEqual(this.e, dataSource.e) && this.f == dataSource.f && this.g == dataSource.g && this.h == dataSource.h && Intrinsics.areEqual(this.i, dataSource.i) && Intrinsics.areEqual(this.j, dataSource.j)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = l65.a(this.h, rd5.a(this.g, u8b.a(this.f, nl.b(this.e, l65.a(this.d, nl.b(this.c, nl.b(this.b, this.f14604a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
            g gVar = this.i;
            if (gVar == null) {
                i = 0;
            } else {
                i = gVar.hashCode();
            }
            return this.j.hashCode() + ((a2 + i) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DataSource(modelType=");
            sb.append(this.f14604a);
            sb.append(", setPath=");
            sb.append(this.b);
            sb.append(", itemPath=");
            sb.append(this.c);
            sb.append(", focus=");
            sb.append(this.d);
            sb.append(", shareId=");
            sb.append(this.e);
            sb.append(", playbackPosition=");
            sb.append(this.f);
            sb.append(", shouldReverseDataOrder=");
            sb.append(this.g);
            sb.append(", selectionDataId=");
            sb.append(this.h);
            sb.append(", selectionLimitConfig=");
            sb.append(this.i);
            sb.append(", extra=");
            return kjd.a(sb, this.j, ')');
        }

        public DataSource() {
            this("", "", "", -1, "", -1, false, -1, null, new Bundle());
        }
    }
}
