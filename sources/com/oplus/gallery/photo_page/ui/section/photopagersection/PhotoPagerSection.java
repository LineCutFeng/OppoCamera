package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.UiThread;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.coui.appcompat.animation.COUIPhysicalAnimationUtil;
import com.oplus.aiunit.vision.amf;
import com.oplus.aiunit.vision.ang;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.asf;
import com.oplus.aiunit.vision.ayg;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bng;
import com.oplus.aiunit.vision.bpg;
import com.oplus.aiunit.vision.bzg;
import com.oplus.aiunit.vision.c4o;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.cpg;
import com.oplus.aiunit.vision.cxk;
import com.oplus.aiunit.vision.dpg;
import com.oplus.aiunit.vision.dz8;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.gz8;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.hkh;
import com.oplus.aiunit.vision.hog;
import com.oplus.aiunit.vision.jmn;
import com.oplus.aiunit.vision.kc2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.kng;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.ky8;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lng;
import com.oplus.aiunit.vision.log;
import com.oplus.aiunit.vision.lpg;
import com.oplus.aiunit.vision.lxg;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.mng;
import com.oplus.aiunit.vision.mxg;
import com.oplus.aiunit.vision.nng;
import com.oplus.aiunit.vision.nog;
import com.oplus.aiunit.vision.nxg;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.ong;
import com.oplus.aiunit.vision.ou8;
import com.oplus.aiunit.vision.pda;
import com.oplus.aiunit.vision.png;
import com.oplus.aiunit.vision.pog;
import com.oplus.aiunit.vision.ppa;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qig;
import com.oplus.aiunit.vision.qkf;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qng;
import com.oplus.aiunit.vision.qog;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tfg;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.tng;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.tum;
import com.oplus.aiunit.vision.tx0;
import com.oplus.aiunit.vision.umg;
import com.oplus.aiunit.vision.v1c;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vha;
import com.oplus.aiunit.vision.vja;
import com.oplus.aiunit.vision.vng;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.wmg;
import com.oplus.aiunit.vision.xjg;
import com.oplus.aiunit.vision.xmg;
import com.oplus.aiunit.vision.xog;
import com.oplus.aiunit.vision.xx0;
import com.oplus.aiunit.vision.yba;
import com.oplus.aiunit.vision.ygc;
import com.oplus.aiunit.vision.yjg;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zog;
import com.oplus.aiunit.vision.zv5;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.a0;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoPagerSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "f", "TriggerSceneType", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoPagerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerSection.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 Section.kt\ncom/oplus/gallery/foundation/arch/sectionpage/AbsSection\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3044:1\n127#2:3045\n1#3:3046\n46#4,3:3047\n46#4,3:3050\n206#5:3053\n1855#6,2:3054\n1855#6,2:3056\n1855#6,2:3058\n1855#6,2:3060\n1855#6,2:3062\n1855#6,2:3064\n1855#6,2:3066\n1855#6,2:3068\n1855#6,2:3070\n1855#6,2:3072\n1855#6,2:3074\n1855#6,2:3076\n1855#6,2:3078\n1855#6,2:3080\n1855#6,2:3082\n766#6:3084\n857#6,2:3085\n1855#6,2:3087\n*S KotlinDebug\n*F\n+ 1 PhotoPagerSection.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSection\n*L\n154#1:3045\n952#1:3047,3\n985#1:3050,3\n1108#1:3053\n1113#1:3054,2\n1400#1:3056,2\n1413#1:3058,2\n1424#1:3060,2\n1464#1:3062,2\n1473#1:3064,2\n1483#1:3066,2\n1491#1:3068,2\n1498#1:3070,2\n1507#1:3072,2\n1516#1:3074,2\n1522#1:3076,2\n1532#1:3078,2\n1541#1:3080,2\n1550#1:3082,2\n1929#1:3084\n1929#1:3085,2\n1931#1:3087,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoPagerSection extends AbstractPhotoSection {
    public static final PathInterpolator X = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
    public static final PathInterpolator Y = new PathInterpolator(0.0f, 0.0f, 0.4f, 1.0f);
    public boolean B;
    public boolean E;
    public Boolean F;
    public boolean G;
    public int P;
    public boolean Q;
    public Job R;
    public int S;
    public final int T;
    public final qng U;
    public final x V;
    public Pair<String, Float> W;
    public PhotoPager d;
    public qig e;
    public Runnable s;
    public final nng x;
    public final png z;
    public final d f = new d();
    public final LinkedHashSet g = new LinkedHashSet();
    public final ArrayList h = new ArrayList();
    public boolean i = true;
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final LinkedHashSet n = new LinkedHashSet();
    public final ArrayList o = new ArrayList();
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public int r = -1;
    public final ArrayList t = new ArrayList();
    public final vng u = new vng(this);
    public final lng v = new lng(this);
    public final mng w = new mng(this);
    public final ong y = new ong();
    public final j A = new j(this);
    public boolean C = true;
    public boolean D = true;
    public final log H = new log(this);
    public final List<b.e> O = CollectionsKt.listOf(new b.e(w0h.class, new Object() { // from class: com.oplus.aiunit.vision.yog
        @Override // com.oplus.gallery.photo_page.ui.b.c
        public final void a(Context context, int i2, b.f fVar) {
            Intrinsics.checkNotNullParameter(context, "p0");
            Intrinsics.checkNotNullParameter(fVar, "p2");
            PathInterpolator pathInterpolator = PhotoPagerSection.X;
            Job unused = BuildersKt__Builders_commonKt.launch$default(PhotoPagerSection.this.D(), tfj.h(Dispatchers.INSTANCE), null, new ung(context, fVar, null), 2, null);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b.c) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(3, PhotoPagerSection.this, PhotoPagerSection.class, "createOverlay", "createOverlay(Landroid/content/Context;ILkotlin/jvm/functions/Function1;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }, b.a.f14314a));

    /* compiled from: PhotoPagerSection.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSection$TriggerSceneType;", "", "(Ljava/lang/String;I)V", "CONTENT_RENDERER_STATE_CHANGE", "PAGE_TRANSITION_STATE_CHANGE", "SCROLL_STATE_CHANGE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class TriggerSceneType extends Enum<TriggerSceneType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TriggerSceneType[] $VALUES;
        public static final TriggerSceneType CONTENT_RENDERER_STATE_CHANGE = new TriggerSceneType("CONTENT_RENDERER_STATE_CHANGE", 0);
        public static final TriggerSceneType PAGE_TRANSITION_STATE_CHANGE = new TriggerSceneType("PAGE_TRANSITION_STATE_CHANGE", 1);
        public static final TriggerSceneType SCROLL_STATE_CHANGE = new TriggerSceneType("SCROLL_STATE_CHANGE", 2);

        private static final /* synthetic */ TriggerSceneType[] $values() {
            return new TriggerSceneType[]{CONTENT_RENDERER_STATE_CHANGE, PAGE_TRANSITION_STATE_CHANGE, SCROLL_STATE_CHANGE};
        }

        static {
            TriggerSceneType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TriggerSceneType(String str, int i) {
        }

        public static EnumEntries<TriggerSceneType> getEntries() {
            return $ENTRIES;
        }

        public static TriggerSceneType valueOf(String str) {
            return (TriggerSceneType) Enum.valueOf(TriggerSceneType.class, str);
        }

        public static TriggerSceneType[] values() {
            return (TriggerSceneType[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public final class a extends ExploreByTouchHelper {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoPagerSection f14437a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPagerSection photoPagerSection, PhotoPager photoPager) {
            super(photoPager);
            Intrinsics.checkNotNullParameter(photoPager, "host");
            this.f14437a = photoPagerSection;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            return 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List<Integer> list) {
            if (list != null) {
                list.add(0);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (16 != i2) {
                return false;
            }
            PhotoPagerSection photoPagerSection = this.f14437a;
            if (!Intrinsics.areEqual(((PhotoViewModel) photoPagerSection.f13946a.B0()).S().A.getValue(), Boolean.FALSE)) {
                return false;
            }
            PhotoPager photoPager = photoPagerSection.d;
            String str = null;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            Context P = photoPagerSection.f13946a.P();
            if (P != null) {
                str = P.getString(R$string.photopage_talkback_immersive_browse);
            }
            photoPager.announceForAccessibility(str);
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "node");
            accessibilityNodeInfoCompat.setClassName("com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection");
            PhotoPagerSection photoPagerSection = this.f14437a;
            PhotoItemViewData f = e7j.f(PhotoPagerSection.a0(photoPagerSection).H());
            boolean z = false;
            if (f != null && f.n()) {
                z = true;
            }
            PhotoPager photoPager = null;
            if (z) {
                Context P = photoPagerSection.f13946a.P();
                if (P != null) {
                    str2 = P.getString(com.oplus.gallery.basebiz.R$string.model_title_mediatype_video);
                } else {
                    str2 = null;
                }
                accessibilityNodeInfoCompat.setContentDescription(str2);
            } else {
                Context P2 = photoPagerSection.f13946a.P();
                if (P2 != null) {
                    str = P2.getString(com.oplus.gallery.basebiz.R$string.base_media_type_image);
                } else {
                    str = null;
                }
                accessibilityNodeInfoCompat.setContentDescription(str);
            }
            PhotoPager photoPager2 = photoPagerSection.d;
            if (photoPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            } else {
                photoPager = photoPager2;
            }
            accessibilityNodeInfoCompat.setBoundsInParent(photoPager.getCurrentSlotVisibleRect());
            accessibilityNodeInfoCompat.addAction(16);
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $position;
        final /* synthetic */ boolean $usingSmoothScroll;
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(PhotoPagerSection photoPagerSection, int i, boolean z) {
            super(0);
            this.this$0 = photoPagerSection;
            this.$position = i;
            this.$usingSmoothScroll = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoPager photoPager = this.this$0.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.o(this.$position, this.$usingSmoothScroll);
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends kng {
        public final cla<PhotoFragment, PhotoViewModel> b;
        public final a c;
        public final Function0<Boolean> d;
        public final Function0<Boolean> e;
        public final Function2<Integer, Boolean, Boolean> f;
        public final Function1<Integer, Unit> g;
        public final Function1<Integer, Unit> h;
        public final Function1<Integer, Unit> i;
        public final Function1<Float, Unit> j;
        public final Function2<Integer, Rect, Unit> k;
        public final Function2<Integer, Float, Unit> l;
        public final Function1<z, Boolean> m;
        public final Function1<a0, Boolean> n;
        public final Function1<Integer, Unit> o;
        public final Function1<Integer, Unit> p;
        public com.oplus.gallery.photopager.d q;
        public ValueAnimator t;
        public boolean w;
        public Job x;
        public boolean y;
        public final Lazy z;
        public int r = -1;
        public float s = 1.0f;
        public e u = new e(s(), 1015);
        public final float v = 10.0f;
        public boolean A = true;
        public final kc2 B = new kc2(this, 2);

        /* compiled from: PhotoPagerSection.kt */
        /* loaded from: classes9.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public final float f14438a;
            public final float b;
            public final float c;
            public final float d;
            public final float e;
            public final float f;
            public final float g;
            public final float h;
            public final float i;

            public a() {
                this(0);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (Float.compare(this.f14438a, aVar.f14438a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.e, aVar.e) == 0 && Float.compare(this.f, aVar.f) == 0 && Float.compare(this.g, aVar.g) == 0 && Float.compare(this.h, aVar.h) == 0 && Float.compare(this.i, aVar.i) == 0) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Float.hashCode(this.i) + ym4.a(this.h, ym4.a(this.g, ym4.a(this.f, ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f14438a) * 31, 31), 31), 31), 31), 31), 31), 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("InteractiveParams(slideInteractiveScaleLower=");
                sb.append(this.f14438a);
                sb.append(", slideInteractiveScaleUpper=");
                sb.append(this.b);
                sb.append(", slideInteractiveAlphaLower=");
                sb.append(this.c);
                sb.append(", slideInteractiveAlphaUpper=");
                sb.append(this.d);
                sb.append(", cancelSlideDistance=");
                sb.append(this.e);
                sb.append(", outScaleRangeLower=");
                sb.append(this.f);
                sb.append(", outScaleRangeUpper=");
                sb.append(this.g);
                sb.append(", outAlphaRangeLower=");
                sb.append(this.h);
                sb.append(", outAlphaRangeUpper=");
                return tue.b(sb, this.i, ')');
            }

            public a(int i) {
                this.f14438a = 0.0f;
                this.b = 500.0f;
                this.c = 0.0f;
                this.d = 300.0f;
                this.e = 1.0f;
                this.f = 1.05f;
                this.g = 0.7f;
                this.h = 1.0f;
                this.i = 0.0f;
            }
        }

        /* compiled from: PhotoPagerSection.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection$GalleryPhotoMotionCallback$onSlideDownEnd$2", f = "PhotoPagerSection.kt", i = {0}, l = {2614}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
        /* renamed from: com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0848b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $slot;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0848b(b bVar, int i, Continuation<? super C0848b> continuation) {
                super(2, continuation);
                this.this$0 = bVar;
                this.$slot = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0848b bVar = new C0848b(this.this$0, this.$slot, continuation);
                bVar.L$0 = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope;
                long j;
                com.oplus.gallery.basebiz.transition.b bVar;
                xx0<Rect> b;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    qi8.d("PhotoPagerSection.notifyParentPageAppearFocusThumbnail");
                    tum value = this.this$0.b.B0().J().j.getValue();
                    if (value == null || (bVar = value.h) == null || (b = bVar.b()) == null) {
                        j = 0;
                    } else {
                        j = b.f12306a;
                    }
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    if (DelayKt.delay(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope2;
                } else if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    b bVar2 = this.this$0;
                    int i2 = this.$slot;
                    boolean z = bVar2.A;
                    tum value2 = bVar2.b.B0().J().j.getValue();
                    if (value2 != null) {
                        e01.e().e(i2, value2.e, z);
                    }
                }
                qi8.g();
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0848b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoPager photoPager, cla cla, o oVar, q qVar, p pVar, r rVar, s sVar, t tVar, u uVar, v vVar, w wVar, k kVar, l lVar, m mVar, n nVar) {
            super(photoPager);
            a aVar = new a(0);
            Intrinsics.checkNotNullParameter(photoPager, "pager");
            Intrinsics.checkNotNullParameter(cla, "sectionPage");
            Intrinsics.checkNotNullParameter(aVar, "interactiveParams");
            Intrinsics.checkNotNullParameter(oVar, "isSwipeInterrupted");
            Intrinsics.checkNotNullParameter(qVar, "isIntegrationUITransitionTransferringTouch");
            Intrinsics.checkNotNullParameter(pVar, "onSwipeInterrupting");
            Intrinsics.checkNotNullParameter(rVar, "onNotifyPageClicked");
            Intrinsics.checkNotNullParameter(sVar, "onNotifyPageDoubleClicked");
            Intrinsics.checkNotNullParameter(tVar, "onNotifyPageLongPressed");
            Intrinsics.checkNotNullParameter(uVar, "onNotifyPageAlphaChanged");
            Intrinsics.checkNotNullParameter(vVar, "onNotifyPageExit");
            Intrinsics.checkNotNullParameter(wVar, "onNotifyPageRotated");
            Intrinsics.checkNotNullParameter(kVar, "onNotifyPageSlideDown");
            Intrinsics.checkNotNullParameter(lVar, "onNotifyPageSlideUp");
            Intrinsics.checkNotNullParameter(mVar, "onNotifyScaleRotate");
            Intrinsics.checkNotNullParameter(nVar, "onNotifyScaleRotateBegin");
            this.b = cla;
            this.c = aVar;
            this.d = oVar;
            this.e = qVar;
            this.f = pVar;
            this.g = rVar;
            this.h = sVar;
            this.i = tVar;
            this.j = uVar;
            this.k = vVar;
            this.l = wVar;
            this.m = kVar;
            this.n = lVar;
            this.o = mVar;
            this.p = nVar;
            this.z = LazyKt.lazy(new b(photoPager));
        }

        public static float s() {
            return ((float) ogj.h) / 2.0f;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean b(int i, ky8 ky8) {
            ly8 e;
            Intrinsics.checkNotNullParameter(ky8, "animControl");
            hkh hkh = ky8.j;
            float f = hkh.f5123a;
            float a2 = kw5.a(hkh.b, f, 0.5f, f);
            gz8 gz8 = ky8.G;
            int i2 = (a2 > gz8.invoke().floatValue() ? 1 : (a2 == gz8.invoke().floatValue() ? 0 : -1));
            dz8 dz8 = ky8.E;
            boolean z = false;
            cla<PhotoFragment, PhotoViewModel> cla = this.b;
            if (i2 < 0 || a2 > dz8.invoke().floatValue()) {
                kg8.c("PhotoPagerSection", 3, new c(a2, ky8));
                Context P = cla.P();
                if (P != null) {
                    VibratorUtils.e(P, VibratorUtils.EffectType.VIBRATE_TYPE_CUSTOMIZED_WEAK, false);
                }
            }
            h2h a0 = cla.B0().a0();
            a0.j(a0, "twoFingerPhoto");
            if (ky8.j.e == 0.0f) {
                z = true;
            }
            if (z) {
                kg8.c("PhotoPagerSection", 3, new d(ky8, a2));
                kg8.c("PhotoPagerSection", 3, new a(i, a2));
                if (a2 > gz8.invoke().floatValue() + 0.02f) {
                    float min = Math.min(a2, dz8.invoke().floatValue());
                    com.oplus.gallery.photopager.d k = this.f6394a.k(i);
                    if (!(k == null || (e = k.e()) == null)) {
                        PathInterpolator pathInterpolator = nxg.d;
                        Intrinsics.checkNotNullParameter(e, "provider");
                        e.d = new lxg(min);
                    }
                }
            }
            return true;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final void d(float f, int i) {
            this.l.invoke(Integer.valueOf(i), Float.valueOf(f));
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean e(int i) {
            boolean z;
            kg8.e("PhotoPagerSection", "[onSlotSingleTap] Slot: " + i, null);
            qi8.d("PhotoPagerSection.onSlotSingleTap");
            if (this.f6394a.getCurrentSelection() == i) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.g.invoke(Integer.valueOf(i));
            }
            qi8.g();
            return z;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final void f(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            if (this.r == i) {
                boolean z = true;
                tx0.l(true);
                tx0.b(true);
                if (!this.m.invoke(z.b.f14451a).booleanValue()) {
                    this.u = new e(s(), 1015);
                    boolean z2 = this.A;
                    cla<PhotoFragment, PhotoViewModel> cla = this.b;
                    if (z2) {
                        this.f6394a.post(new tng(this, i));
                        tx0.abortAnimation();
                        cla.B0().S().G(PhotoPageManagementViewModel.a.c.f14632a);
                        h2h a0 = cla.B0().a0();
                        a0.j(a0, "downFinish");
                    } else {
                        float f = this.s;
                        tx0.f(f, f, 0.0f, 0.0f);
                        tx0.d();
                        r(1.0f, 300);
                        PhotoInputArgumentsViewModel.c value = cla.B0().J().n.getValue();
                        if (value == null || !value.j) {
                            z = false;
                        }
                        if (!z) {
                            PhotoPageManagementViewModel.n(cla.B0().S(), this.y, null, 6);
                        }
                        this.s = 1.0f;
                        cla.B0().S().G(PhotoPageManagementViewModel.a.b.f14631a);
                    }
                    this.x = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(cla.d()), Dispatchers.getMain(), null, new C0848b(this, i, null), 2, null);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean g(int i) {
            boolean z;
            kg8.e("PhotoPagerSection", "[onSlotDoubleTap] Slot: " + i, null);
            qi8.d("PhotoPagerSection.onSlotDoubleTap");
            if (this.f6394a.getCurrentSelection() == i) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.h.invoke(Integer.valueOf(i));
            }
            qi8.g();
            h2h a0 = this.b.B0().a0();
            a0.j(a0, "doubleClickPhoto");
            return z;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean h(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            com.oplus.gallery.photopager.d k = this.f6394a.k(i);
            if (k != null) {
                this.r = i;
                if (this.n.invoke(a0.a.f14445a).booleanValue()) {
                    return true;
                }
            } else {
                k = null;
            }
            this.q = k;
            return super.h(i, tx0);
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean i(int i, boolean z) {
            return this.f.invoke(Integer.valueOf(i), Boolean.valueOf(z)).booleanValue();
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean j(int i, tx0 tx0) {
            boolean z;
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            com.oplus.gallery.photopager.d k = this.f6394a.k(i);
            if (k != null) {
                this.r = i;
                tx0.l(false);
                tx0.b(false);
                cla<PhotoFragment, PhotoViewModel> cla = this.b;
                Boolean value = cla.B0().S().A.getValue();
                if (value == null) {
                    z = false;
                } else {
                    Intrinsics.checkNotNull(value);
                    z = value.booleanValue();
                }
                this.y = z;
                if (this.m.invoke(z.a.f14450a).booleanValue()) {
                    return true;
                }
                this.w = false;
                this.A = true;
                r(1.0f, 300);
                Job job = this.x;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                tum value2 = cla.B0().J().j.getValue();
                if (value2 != null) {
                    e01.e().a(i, value2.e);
                }
                cla.B0().S().G(PhotoPageManagementViewModel.a.C0895a.f14630a);
            } else {
                k = null;
            }
            this.q = k;
            return true;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean k() {
            return this.d.invoke().booleanValue();
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final void l(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            if (this.r == i && !this.n.invoke(a0.b.f14446a).booleanValue()) {
                Intrinsics.checkNotNullParameter(tx0, "animControl");
            }
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean m(int i, ky8 ky8, float f, float f2) {
            Intrinsics.checkNotNullParameter(ky8, "animControl");
            if (tgc.k(f2, 0.0f) && tgc.k(f, 1.0f)) {
                return true;
            }
            this.o.invoke(Integer.valueOf(i));
            return true;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean n(int i, ky8 ky8, float f, float f2, float f3, float f4, float f5, float f6) {
            Intrinsics.checkNotNullParameter(ky8, "animControl");
            kg8.e("PhotoPagerSection", "[onScaleRotateBegin] Slot:" + i, null);
            this.p.invoke(Integer.valueOf(i));
            return super.n(i, ky8, f, f2, f3, f4, f5, f6);
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final ygc.a o(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            ky8 ky8;
            float f8;
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar2;
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            Intrinsics.checkNotNullParameter(motionEvent, "eventStart");
            Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
            Intrinsics.checkNotNullParameter(aVar, "axisDistance");
            if (this.r != i) {
                ygc.a aVar3 = ygc.f;
                Intrinsics.checkNotNullExpressionValue(aVar3, "emptyMatrix(...)");
                return aVar3;
            }
            boolean booleanValue = this.m.invoke(new z.c(motionEvent, motionEvent2)).booleanValue();
            float f9 = aVar.d;
            if (booleanValue) {
                if (!this.e.invoke().booleanValue()) {
                    tx0.a(0.0f, -f9);
                }
                ygc.a aVar4 = ygc.f;
                Intrinsics.checkNotNullExpressionValue(aVar4, "emptyMatrix(...)");
                return aVar4;
            }
            if (this.q != null) {
                boolean z5 = false;
                if (motionEvent2.getY() - motionEvent.getY() > this.v) {
                    z = true;
                } else {
                    z = false;
                }
                cla<PhotoFragment, PhotoViewModel> cla = this.b;
                PhotoInputArgumentsViewModel.c value = cla.B0().J().n.getValue();
                if (value == null || !value.j) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean z6 = this.w;
                if (!z6 && z) {
                    if (z2) {
                        cla.B0().S().E(klg.j);
                    }
                    cla.B0().S().m("OPERATION_TYPE_SLIDE_DOWN", true, true);
                    this.w = true;
                } else if (z6 && !z) {
                    if (!z2) {
                        PhotoPageManagementViewModel.n(cla.B0().S(), this.y, "OPERATION_TYPE_SLIDE_DOWN", 2);
                    }
                    this.w = false;
                }
                float y = motionEvent2.getY() - motionEvent.getY();
                int i2 = this.f6394a.getContext().getResources().getDisplayMetrics().heightPixels;
                Ref.FloatRef floatRef = new Ref.FloatRef();
                Lazy lazy = this.z;
                if (y < ((float) (-((Number) lazy.getValue()).intValue()))) {
                    f9 = (float) COUIPhysicalAnimationUtil.calcRealOverScrollDist((int) f9, ((Number) lazy.getValue()).intValue() + ((int) y), i2);
                }
                floatRef.element = f9;
                float f10 = 1.0f;
                if (y > ((float) (-((Number) lazy.getValue()).intValue()))) {
                    if (tx0 instanceof ky8) {
                        ky8 = (ky8) tx0;
                    } else {
                        ky8 = null;
                    }
                    if (ky8 == null || (aVar2 = ky8.o) == null) {
                        f8 = motionEvent2.getY();
                    } else {
                        f8 = (aVar2.g() + aVar2.j()) / 2.0f;
                    }
                    float b = w90.b(Math.abs(floatRef.element) * 0.1f, 1.0f, Math.abs(motionEvent2.getY() - f8));
                    if (motionEvent2.getY() > f8) {
                        floatRef.element += b;
                    } else if (motionEvent2.getY() < f8) {
                        floatRef.element -= b;
                    }
                }
                e eVar = new e(tx0, this, aVar, floatRef, motionEvent2);
                e eVar2 = this.u;
                float f11 = eVar2.b;
                if (y > f11) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 != eVar2.f14440a) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4 || f11 * y <= 0.0f) {
                    eVar2.c = RangesKt.coerceIn(y, 0.0f, s());
                    e eVar3 = this.u;
                    if (z3) {
                        f6 = s();
                    } else {
                        f6 = 0.0f;
                    }
                    eVar3.d = f6;
                    this.u.e = RangesKt.coerceIn(y, -s(), 0.0f);
                    e eVar4 = this.u;
                    if (z3) {
                        f7 = 0.0f;
                    } else {
                        f7 = -s();
                    }
                    eVar4.f = f7;
                    e eVar5 = this.u;
                    eVar5.i = eVar5.g;
                    eVar5.j = eVar5.h;
                }
                int i3 = (y > 0.0f ? 1 : (y == 0.0f ? 0 : -1));
                if (i3 >= 0) {
                    e eVar6 = this.u;
                    float f12 = eVar6.d;
                    float f13 = eVar6.c;
                    float f14 = f12 - f13;
                    float f15 = y - f13;
                    if (f14 == 0.0f) {
                        z5 = true;
                    }
                    if (!z5) {
                        f5 = f15 / f14;
                    } else {
                        f5 = 0.0f;
                    }
                    f = RangesKt.coerceIn(f5, 0.0f, 1.0f);
                } else {
                    e eVar7 = this.u;
                    float f16 = eVar7.f;
                    float f17 = eVar7.e;
                    float f18 = f16 - f17;
                    float f19 = y - f17;
                    if (f18 == 0.0f) {
                        z5 = true;
                    }
                    if (!z5) {
                        f4 = f19 / f18;
                    } else {
                        f4 = 0.0f;
                    }
                    f = RangesKt.coerceIn(f4, 0.0f, 1.0f);
                }
                float interpolation = PhotoPagerSection.X.getInterpolation(f);
                float interpolation2 = PhotoPagerSection.Y.getInterpolation(f);
                a aVar5 = this.c;
                if (z3) {
                    f2 = aVar5.i;
                } else {
                    f2 = aVar5.h;
                }
                if (z3 && i3 >= 0) {
                    f3 = aVar5.g;
                } else if (z3 || y >= 0.0f) {
                    f3 = 1.0f;
                } else {
                    f3 = aVar5.f;
                }
                if (y >= 0.0f) {
                    float f20 = this.u.i;
                    f10 = kw5.a(f2, f20, interpolation, f20);
                }
                e eVar8 = this.u;
                float f21 = eVar8.j;
                float a2 = kw5.a(f3, f21, interpolation2, f21);
                eVar8.g = RangesKt.coerceIn(f10, aVar5.i, aVar5.h);
                this.u.h = RangesKt.coerceIn(a2, aVar5.g, aVar5.f);
                eVar.invoke((e) Float.valueOf(this.u.h), Float.valueOf(this.u.g));
                e eVar9 = this.u;
                eVar9.f14440a = z3;
                eVar9.b = y;
            }
            ygc.a aVar6 = ygc.f;
            Intrinsics.checkNotNullExpressionValue(aVar6, "emptyMatrix(...)");
            return aVar6;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final void p(int i) {
            sum.a("[onSlotLongTap] Slot: ", i, "PhotoPagerSection", null);
            this.i.invoke(Integer.valueOf(i));
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final ygc.a q(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            Intrinsics.checkNotNullParameter(motionEvent, "eventStart");
            Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
            Intrinsics.checkNotNullParameter(aVar, "axisDistance");
            if (this.r != i) {
                ygc.a aVar2 = ygc.f;
                Intrinsics.checkNotNullExpressionValue(aVar2, "emptyMatrix(...)");
                return aVar2;
            }
            if (!this.n.invoke(new a0.c(motionEvent, motionEvent2)).booleanValue()) {
                return super.q(i, tx0, motionEvent, motionEvent2, aVar);
            }
            tx0.a(0.0f, -aVar.d);
            ygc.a aVar3 = ygc.f;
            Intrinsics.checkNotNullExpressionValue(aVar3, "emptyMatrix(...)");
            return aVar3;
        }

        public final void r(float f, long j) {
            Object obj;
            float f2;
            ValueAnimator valueAnimator = this.t;
            if (valueAnimator != null) {
                valueAnimator.pause();
            }
            ValueAnimator valueAnimator2 = this.t;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator3 = this.t;
            Float f3 = null;
            if (valueAnimator3 != null) {
                obj = valueAnimator3.getAnimatedValue();
            } else {
                obj = null;
            }
            if (obj instanceof Float) {
                f3 = (Float) obj;
            }
            if (f3 != null) {
                f2 = f3.floatValue();
            } else {
                f2 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addUpdateListener(this.B);
            ofFloat.setDuration(j);
            ofFloat.start();
            this.t = ofFloat;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $position;
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(PhotoPagerSection photoPagerSection, int i) {
            super(0);
            this.this$0 = photoPagerSection;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoPagerSection photoPagerSection = this.this$0;
            int i = this.$position;
            PathInterpolator pathInterpolator = PhotoPagerSection.X;
            photoPagerSection.r0(i);
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public interface c {
        void a(int i, int i2);

        void b();

        void c(int i, int i2);

        void d(int i, int i2);

        void e();

        void f(int i, int i2);
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSelection] ignore, pager not initialized";
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public final class d {

        /* compiled from: PhotoPagerSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2) {
                super(0);
                this.$start = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[DiffCallback.onChanged] start=" + this.$start + ", count=" + this.$count;
            }
        }

        /* compiled from: PhotoPagerSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, int i2) {
                super(0);
                this.$start = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[DiffCallback.onInserted] start=" + this.$start + ", count=" + this.$count;
            }
        }

        /* compiled from: PhotoPagerSection.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ int $from;
            final /* synthetic */ int $to;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i, int i2) {
                super(0);
                this.$from = i;
                this.$to = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[DiffCallback.onMoved] from=" + this.$from + ", to=" + this.$to;
            }
        }

        /* compiled from: PhotoPagerSection.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection$d$d  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0849d extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0849d(int i, int i2) {
                super(0);
                this.$start = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[DiffCallback.onRemoved] start=" + this.$start + ", count=" + this.$count;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        public final void a(int i, int i2) {
            kg8.i("PhotoPagerSection", new a(i, i2), 2);
            PhotoPagerSection photoPagerSection = PhotoPagerSection.this;
            for (c cVar : CollectionsKt.toList(photoPagerSection.g)) {
                cVar.c(i, i2);
            }
            qig qig = photoPagerSection.e;
            if (qig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
                qig = null;
            }
            qig.getClass();
            qig.f13059a.a(new ang(i, i2));
        }

        public final void b(int i, int i2) {
            kg8.i("PhotoPagerSection", new b(i, i2), 2);
            PhotoPagerSection photoPagerSection = PhotoPagerSection.this;
            for (c cVar : CollectionsKt.toList(photoPagerSection.g)) {
                cVar.a(i, i2);
            }
            qig qig = photoPagerSection.e;
            if (qig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
                qig = null;
            }
            qig.getClass();
            qig.f13059a.a(new wmg(i, i2));
        }

        public final void c(int i, int i2) {
            kg8.i("PhotoPagerSection", new c(i, i2), 2);
            PhotoPagerSection photoPagerSection = PhotoPagerSection.this;
            for (c cVar : CollectionsKt.toList(photoPagerSection.g)) {
                cVar.d(i, i2);
            }
            qig qig = photoPagerSection.e;
            if (qig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
                qig = null;
            }
            qig.getClass();
            qig.f13059a.a(new bng(i, i2));
        }

        public final void d(int i, int i2) {
            c4o c4o;
            int i3;
            boolean z;
            kg8.i("PhotoPagerSection", new C0849d(i, i2), 2);
            PhotoPagerSection photoPagerSection = PhotoPagerSection.this;
            for (c cVar : CollectionsKt.toList(photoPagerSection.g)) {
                cVar.f(i, i2);
            }
            PhotoPager photoPager = photoPagerSection.d;
            qig qig = null;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            cxk loadingStrategy = photoPager.getLoadingStrategy();
            if (loadingStrategy instanceof c4o) {
                c4o = (c4o) loadingStrategy;
            } else {
                c4o = null;
            }
            if (c4o != null) {
                i3 = c4o.i.b;
            } else {
                i3 = e7j.g(((PhotoViewModel) photoPagerSection.f13946a.B0()).H());
            }
            if (i3 >= 0 && i <= i3 && i3 < i + i2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                bd2.f(photoPagerSection.D().S().f0, Boolean.TRUE);
                for (Function0 function0 : CollectionsKt.toList(photoPagerSection.h)) {
                    function0.invoke();
                }
            }
            qig qig2 = photoPagerSection.e;
            if (qig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
            } else {
                qig = qig2;
            }
            qig.getClass();
            qig.f13059a.a(new xmg(i, i2));
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return kj1.a(new StringBuilder("[setSelection] ignore, invalid or selected position("), this.$position, ')');
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public boolean f14440a;
        public float b;
        public float c;
        public float d;
        public float e;
        public float f;
        public float g;
        public float h;
        public float i;
        public float j;

        public e() {
            this(0.0f, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f14440a == eVar.f14440a && Float.compare(this.b, eVar.b) == 0 && Float.compare(this.c, eVar.c) == 0 && Float.compare(this.d, eVar.d) == 0 && Float.compare(this.e, eVar.e) == 0 && Float.compare(this.f, eVar.f) == 0 && Float.compare(this.g, eVar.g) == 0 && Float.compare(this.h, eVar.h) == 0 && Float.compare(this.i, eVar.i) == 0 && Float.compare(this.j, eVar.j) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.j) + ym4.a(this.i, ym4.a(this.h, ym4.a(this.g, ym4.a(this.f, ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Boolean.hashCode(this.f14440a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SlideState(isLastSlidingDown=");
            sb.append(this.f14440a);
            sb.append(", lastOffset=");
            sb.append(this.b);
            sb.append(", animStartOffset=");
            sb.append(this.c);
            sb.append(", animEndOffset=");
            sb.append(this.d);
            sb.append(", animUpStartOffset=");
            sb.append(this.e);
            sb.append(", animUpEndOffset=");
            sb.append(this.f);
            sb.append(", currentAlpha=");
            sb.append(this.g);
            sb.append(", currentScale=");
            sb.append(this.h);
            sb.append(", animStartAlpha=");
            sb.append(this.i);
            sb.append(", animStartScale=");
            return tue.b(sb, this.j, ')');
        }

        public e(float f, int i) {
            float f2 = 1.0f;
            float f3 = (i & 4) != 0 ? 1.0f : 0.0f;
            f = (i & 8) != 0 ? 0.0f : f;
            float f4 = (i & 16) != 0 ? 1.0f : 0.0f;
            float f5 = (i & 64) != 0 ? 1.0f : 0.0f;
            float f6 = (i & 128) != 0 ? 1.0f : 0.0f;
            float f7 = (i & 256) != 0 ? 1.0f : 0.0f;
            f2 = (i & 512) == 0 ? 0.0f : f2;
            this.f14440a = false;
            this.b = 0.0f;
            this.c = f3;
            this.d = f;
            this.e = f4;
            this.f = 0.0f;
            this.g = f5;
            this.h = f6;
            this.i = f7;
            this.j = f2;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[setSelection] position="), this.$position, ", only sync viewData to match pager selection");
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final float f14441a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public final float g;
        public final float h;
        public final float i;
        public final int j;
        public final int k;
        public final int l;
        public final int m;
        public final boolean n;
        public final RectF o;

        public f(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, int i2, int i3, int i4, boolean z, RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "currentAabb");
            this.f14441a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = i;
            this.k = i2;
            this.l = i3;
            this.m = i4;
            this.n = z;
            this.o = rectF;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (Float.compare(this.f14441a, fVar.f14441a) == 0 && Float.compare(this.b, fVar.b) == 0 && Float.compare(this.c, fVar.c) == 0 && Float.compare(this.d, fVar.d) == 0 && Float.compare(this.e, fVar.e) == 0 && Float.compare(this.f, fVar.f) == 0 && Float.compare(this.g, fVar.g) == 0 && Float.compare(this.h, fVar.h) == 0 && Float.compare(this.i, fVar.i) == 0 && this.j == fVar.j && this.k == fVar.k && this.l == fVar.l && this.m == fVar.m && this.n == fVar.n && Intrinsics.areEqual(this.o, fVar.o)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.o.hashCode() + rd5.a(this.n, l65.a(this.m, l65.a(this.l, l65.a(this.k, l65.a(this.j, ym4.a(this.i, ym4.a(this.h, ym4.a(this.g, ym4.a(this.f, ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f14441a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SlotTransformPose(pivotX=");
            sb.append(this.f14441a);
            sb.append(", pivotY=");
            sb.append(this.b);
            sb.append(", scaleX=");
            sb.append(this.c);
            sb.append(", scaleY=");
            sb.append(this.d);
            sb.append(", positionX=");
            sb.append(this.e);
            sb.append(", positionY=");
            sb.append(this.f);
            sb.append(", angle=");
            sb.append(this.g);
            sb.append(", minScale=");
            sb.append(this.h);
            sb.append(", maxScale=");
            sb.append(this.i);
            sb.append(", pageWidth=");
            sb.append(this.j);
            sb.append(", pageHeight=");
            sb.append(this.k);
            sb.append(", slotWidth=");
            sb.append(this.l);
            sb.append(", slotHeight=");
            sb.append(this.m);
            sb.append(", isAnimating=");
            sb.append(this.n);
            sb.append(", currentAabb=");
            return ou8.a(sb, this.o, ')');
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        public static final f0 INSTANCE = new f0();

        public f0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSelection] ignore, dataRange is empty";
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14442a;

        static {
            int[] iArr = new int[TriggerSceneType.values().length];
            try {
                iArr[TriggerSceneType.CONTENT_RENDERER_STATE_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TriggerSceneType.PAGE_TRANSITION_STATE_CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TriggerSceneType.SCROLL_STATE_CHANGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14442a = iArr;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $dataRange;
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(int i, IntRange intRange) {
            super(0);
            this.$position = i;
            this.$dataRange = intRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSelection] ignore, position(" + this.$position + ") not in dataRange(" + this.$dataRange + ')';
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $enable;
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Boolean bool, String str) {
            super(0);
            this.$enable = bool;
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<forceUserInputEnable> enable=" + this.$enable + " reason=" + this.$reason;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(int i, PhotoPagerSection photoPagerSection) {
            super(0);
            this.$position = i;
            this.this$0 = photoPagerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSelection] delay, suppressed, position=" + this.$position + ", scheduledSelection=" + this.this$0.r;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<forceUserInputEnable> not changed";
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class i0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(int i, PhotoPagerSection photoPagerSection) {
            super(0);
            this.$position = i;
            this.this$0 = photoPagerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSelection] delay, in layout, position=" + this.$position + ", scheduledSelection=" + this.this$0.r;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<forceUserInputEnable> photoPage is scrolling,return";
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class j0 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoPagerSection f14443a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ int c;

        public j0(PhotoPagerSection photoPagerSection, int i, boolean z) {
            this.f14443a = photoPagerSection;
            this.b = z;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PhotoPagerSection photoPagerSection = this.f14443a;
            int i = photoPagerSection.r;
            if (Intrinsics.areEqual(photoPagerSection.s, this)) {
                photoPagerSection.s = null;
                photoPagerSection.r = -1;
                photoPagerSection.A0(i, this.b);
                photoPagerSection.r0(this.c);
            }
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i, String str) {
            super(0);
            this.$slot = i;
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyPhotoSlotFocusChanged] ignore, focusHint not ready,slot=" + this.$slot + ", reason=" + this.$reason;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class k0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ boolean $usingSmoothScroll;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(int i, boolean z) {
            super(0);
            this.$position = i;
            this.$usingSmoothScroll = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSelection] position=" + this.$position + ", usingSmoothScroll=" + this.$usingSmoothScroll;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;
        final /* synthetic */ int $slot;
        final /* synthetic */ int $viewDataCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i, int i2, String str) {
            super(0);
            this.$viewDataCount = i;
            this.$slot = i2;
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyPhotoSlotFocusChanged] ignore, invalid data range,total=" + this.$viewDataCount + ", slot=" + this.$slot + ", reason=" + this.$reason;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class l0 extends Lambda implements Function0<String> {
        public static final l0 INSTANCE = new l0();

        public l0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updatePagerSwipeableStatus] ignore, photoPager not initialized";
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i, String str) {
            super(0);
            this.$slot = i;
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyPhotoSlotFocusChanged] notify, slot=" + this.$slot + ", reason=" + this.$reason;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class m0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isUserInputEnabled;
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(boolean z, PhotoPagerSection photoPagerSection) {
            super(0);
            this.$isUserInputEnabled = z;
            this.this$0 = photoPagerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updatePagerSwipeableStatus] isSwipingPagerInterrupted=" + this.$isUserInputEnabled + ", isRequestingSwipeableFromOutter=" + this.this$0.C + ", isRequestingSwipeableFromPagerMotion=" + this.this$0.D + ", isRequestingSwipeableFromRenderingStatus=" + this.this$0.E;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ String $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str) {
            super(0);
            this.$entry = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("["), this.$entry, ".notifySlotPresentationRegion] render not ready");
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class n0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $pendingSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n0(int i) {
            super(0);
            this.$pendingSlot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[updateSelectionIfDroveByPager] ignore, pendingSlot="), this.$pendingSlot, ", isFocusSlotDroveByPagerSelection=false");
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ String $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str) {
            super(0);
            this.$entry = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("["), this.$entry, ".notifySlotPresentationRegion] empty region");
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class o0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $pendingSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(int i) {
            super(0);
            this.$pendingSlot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[updateSelectionIfDroveByPager] delaying, pendingSlot="), this.$pendingSlot, ", hasPendingAdapterUpdates=true");
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ String $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str) {
            super(0);
            this.$entry = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("["), this.$entry, ".notifySlotPresentationRegion] invalid value");
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class p0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $pagerSelection;
        final /* synthetic */ int $pendingSlot;
        final /* synthetic */ boolean $useSmoothScroll;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p0(int i, int i2, boolean z) {
            super(0);
            this.$pendingSlot = i;
            this.$pagerSelection = i2;
            this.$useSmoothScroll = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSelectionIfDroveByPager] updating, pendingSlot=" + this.$pendingSlot + ", pagerSelection=" + this.$pagerSelection + ", smooth=" + this.$useSmoothScroll;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ String $entry;
        final /* synthetic */ int $slot;
        final /* synthetic */ RectF $slotAabb;
        final /* synthetic */ int[] $slotLocation;
        final /* synthetic */ Rect $slotPresentRegion;
        final /* synthetic */ Rect $slotVisibleRect;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, int i, Rect rect, RectF rectF, Rect rect2, int[] iArr) {
            super(0);
            this.$entry = str;
            this.$slot = i;
            this.$slotPresentRegion = rect;
            this.$slotAabb = rectF;
            this.$slotVisibleRect = rect2;
            this.$slotLocation = iArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.$entry);
            sb.append(".notifySlotPresentationRegion] slot=");
            sb.append(this.$slot);
            sb.append(", slotPresentRegion=");
            sb.append(this.$slotPresentRegion);
            sb.append(", slotAabb=");
            sb.append(this.$slotAabb);
            sb.append(", slotVisibleRect=");
            sb.append(this.$slotVisibleRect);
            sb.append(", slotLocation=");
            String arrays = Arrays.toString(this.$slotLocation);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            return sb.toString();
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ String $entry;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, int i) {
            super(0);
            this.$entry = str;
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.$entry);
            sb.append(".notifySlotPresentationRegion] photoSlot(");
            return cic.a(sb, this.$slot, ") not found");
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ String $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str) {
            super(0);
            this.$entry = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("["), this.$entry, ".notifySlotPresentationRegion] focus not ready");
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        public static final u INSTANCE = new u();

        public u() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
            invoke(zv5);
            return Unit.INSTANCE;
        }

        public final void invoke(zv5<View, Drawable> zv5) {
            Intrinsics.checkNotNullParameter(zv5, "it");
            vja vja = zv5 instanceof vja ? (vja) zv5 : null;
            if (vja != null) {
                vja.m();
            }
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(PhotoPagerSection photoPagerSection) {
            super(0);
            this.this$0 = photoPagerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recentListener] Receive key event reason recentapps in " + this.this$0;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(String str) {
            super(1);
            this.$reason = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
            invoke(zv5);
            return Unit.INSTANCE;
        }

        public final void invoke(zv5<View, Drawable> zv5) {
            Intrinsics.checkNotNullParameter(zv5, "it");
            yba yba = zv5 instanceof yba ? (yba) zv5 : null;
            if (yba != null) {
                yba.j(this.$reason);
            }
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(PhotoPagerSection photoPagerSection) {
            super(0);
            this.this$0 = photoPagerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onResume] laterExitMode: " + this.this$0.P;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class y implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14444a;

        public y(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14444a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14444a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14444a;
        }

        public final int hashCode() {
            return this.f14444a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14444a.invoke(obj);
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $shouldFocusSlotDroveByPagerSelection;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(boolean z) {
            super(0);
            this.$shouldFocusSlotDroveByPagerSelection = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setFocusSlotDroveByPagerSelection] isFocusSlotDroveByPagerSelection=" + this.$shouldFocusSlotDroveByPagerSelection;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPagerSection(aoj aoj) {
        super(aoj);
        int i2;
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.x = new nng(aoj);
        this.z = new png(aoj, this);
        if (v1c.b()) {
            i2 = 5;
        } else {
            i2 = 7;
        }
        this.T = i2;
        this.U = new qng(this, 0);
        PhotoPagerSectionMode photoPagerSectionMode = PhotoPagerSectionMode.SINGLE;
        this.V = new x(this);
    }

    public static /* synthetic */ void M0(PhotoPagerSection photoPagerSection, TriggerSceneType triggerSceneType, boolean z2, boolean z3, int i2) {
        boolean z4;
        boolean z5;
        if ((i2 & 8) != 0) {
            z4 = false;
        } else {
            z4 = z2;
        }
        if ((i2 & 32) != 0) {
            z5 = false;
        } else {
            z5 = z3;
        }
        photoPagerSection.L0(triggerSceneType, false, z4, false, z5);
    }

    public static final /* synthetic */ PhotoViewModel a0(PhotoPagerSection photoPagerSection) {
        return photoPagerSection.D();
    }

    public static final void b0(PhotoPagerSection photoPagerSection, MotionEvent motionEvent) {
        bzg bzg = (bzg) ((PhotoViewModel) photoPagerSection.f13946a.B0()).S().h0.getValue();
        bzg.getClass();
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        bzg.b = e01.n().d(motionEvent);
    }

    public static boolean m0(PhotoPagerSection photoPagerSection) {
        ly8 ly8;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        com.oplus.gallery.photopager.d e02 = photoPagerSection.e0(photoPagerSection.W());
        ly8 ly82 = null;
        if (e02 != null) {
            ly8 = e02.e();
        } else {
            ly8 = null;
        }
        if (ly8 == null) {
            kg8.K("PhotoPagerSection", "getOrLog: [isPhotoSlotScaled] provider is null.", null);
        } else {
            ly82 = ly8;
        }
        boolean z6 = false;
        if (ly82 != null) {
            ky8 ky8 = ly82.m;
            hkh hkh = ky8.h;
            float f2 = hkh.f5123a;
            hkh hkh2 = ky8.j;
            if (((double) Math.abs(f2 - hkh2.f5123a)) > 1.0E-5d) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 || hkh2.f5123a <= hkh.f5123a) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (((double) Math.abs(hkh.b - hkh2.b)) > 1.0E-5d) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4 || hkh2.b <= hkh.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z3 || z5) {
                z6 = true;
            }
            if (bi8.N()) {
                kg8.c("PhotoPagerSection", 3, new nog(z6, hkh, hkh2));
            }
        }
        return z6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v15, resolved type: char */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean A0(int r10, boolean r11) {
        /*
        // Method dump skipped, instructions count: 340
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.A0(int, boolean):boolean");
    }

    public final void B0(String str, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "reason");
        kg8.z("PhotoPagerSection", null, new xog(z2, str));
        this.C = z2;
        K0();
    }

    public final void C0(Function1<? super f, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        synchronized (this.k) {
            this.k.remove(function1);
        }
    }

    public final void D0(ViewPager.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, Constants.METHOD_CALLBACK);
        if (k0()) {
            PhotoPager photoPager = this.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.q(gVar);
            return;
        }
        synchronized (this.t) {
            this.t.remove(gVar);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (bVar.e.b()) {
            H0();
        }
    }

    public final void E0(Function1<? super z, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        synchronized (this.l) {
            this.l.remove(function1);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean F(boolean z2) {
        if (!k0()) {
            return false;
        }
        p0("onBackPressed");
        return false;
    }

    public final void F0(Function2<? super Integer, ? super MotionEvent, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "listener");
        synchronized (this.j) {
            this.j.remove(function2);
        }
    }

    @UiThread
    public final void G0(Function2<? super Integer, ? super MotionEvent, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "listener");
        this.p.remove(function2);
    }

    public final void H0() {
        String str;
        String str2;
        PhotoItemViewData f2;
        boolean z2;
        PhotoItemViewData f3 = e7j.f(D().H());
        if (f3 != null && (str = f3.c) != null) {
            Pair<String, Float> pair = this.W;
            PhotoPager photoPager = null;
            if (pair != null) {
                str2 = pair.getFirst();
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, str) && (f2 = e7j.f(D().H())) != null) {
                PhotoPager photoPager2 = this.d;
                if (photoPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager = photoPager2;
                }
                com.oplus.gallery.photopager.d k2 = photoPager.k(f2.b);
                if (k2 != null) {
                    ly8 e2 = k2.e();
                    PathInterpolator pathInterpolator = nxg.d;
                    Intrinsics.checkNotNullParameter(e2, "provider");
                    Function0<Float> function0 = e2.d;
                    if (function0 != null) {
                        float floatValue = function0.invoke().floatValue();
                        ky8 ky8 = e2.m;
                        float floatValue2 = ky8.G.invoke().floatValue();
                        float floatValue3 = ky8.E.invoke().floatValue();
                        if (floatValue3 == floatValue2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            e2.d = new mxg(e2, RangesKt.coerceIn((floatValue - floatValue2) / (floatValue3 - floatValue2), 0.0f, 1.0f));
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        boolean z2;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        boolean z3 = false;
        if (value != null) {
            z2 = value.l;
        } else {
            z2 = false;
        }
        if (z2) {
            E0(this.H);
        }
        F0(new Function2<Integer, MotionEvent, Boolean>(this) { // from class: com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.t
            public final Boolean invoke(int i2, MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "p1");
                PhotoPagerSection.b0((PhotoPagerSection) this.receiver, motionEvent);
                return Boolean.FALSE;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
                return invoke(num.intValue(), motionEvent);
            }
        });
        D().H().g.removeObserver(this.v);
        D().S().C.removeObserver(this.U);
        D().H().e.removeObserver(this.w);
        D().S().W.removeObserver(this.x);
        D().S().V.removeObserver(this.y);
        if (k0()) {
            PhotoPager photoPager = this.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.setAdapter(null);
            PhotoPager photoPager2 = this.d;
            if (photoPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager2 = null;
            }
            photoPager2.getClass();
            png png = this.z;
            Intrinsics.checkNotNullParameter(png, "listener");
            photoPager2.h.remove(png);
            PhotoPager photoPager3 = this.d;
            if (photoPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager3 = null;
            }
            photoPager3.getClass();
            j jVar = this.A;
            Intrinsics.checkNotNullParameter(jVar, "listener");
            photoPager3.j.remove(jVar);
        }
        qig qig = this.e;
        if (qig != null) {
            qig.d = null;
        }
        if (k0()) {
            PhotoPager photoPager4 = this.d;
            if (photoPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager4 = null;
            }
            photoPager4.q(this.V);
        }
        ConcurrentHashMap<Integer, CopyOnWriteArrayList<Integer>> concurrentHashMap = lpg.f6868a;
        Intrinsics.checkNotNullParameter(this, "section");
        int b2 = lpg.b(this);
        if (b2 == 0) {
            kg8.K("PhotoPagerSectionModeManager", "[notifyPageSectionDestroyed], host key is invalid. do nothing.", null);
            return;
        }
        PhotoPagerSectionMode a2 = lpg.a(this);
        int hashCode = hashCode();
        ConcurrentHashMap<Integer, CopyOnWriteArrayList<Integer>> concurrentHashMap2 = lpg.f6868a;
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = concurrentHashMap2.get(Integer.valueOf(b2));
        if (copyOnWriteArrayList != null) {
            boolean booleanValue = Boolean.valueOf(copyOnWriteArrayList.remove(Integer.valueOf(hashCode))).booleanValue();
            sum.a("[notifyPageSectionDestroyed], removed listener for instance ", hashCode, "PhotoPagerSectionModeManager", null);
            if (booleanValue) {
                CopyOnWriteArrayList<Integer> copyOnWriteArrayList2 = concurrentHashMap2.get(Integer.valueOf(b2));
                if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.isEmpty()) {
                    z3 = true;
                }
                if (z3) {
                    concurrentHashMap2.remove(Integer.valueOf(b2));
                }
            }
        }
        PhotoPagerSectionMode a3 = lpg.a(this);
        if (a2 != a3) {
            Iterator<vha> it = lpg.b.iterator();
            while (it.hasNext()) {
                it.next().a(a2, a3);
            }
        }
    }

    public final void I0() {
        d.c cVar;
        boolean z2;
        PhotoPageManagementViewModel.FirstFrameRenderingStatus value = D().S().O.getValue();
        PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus = PhotoPageManagementViewModel.FirstFrameRenderingStatus.ALL_READY;
        if (value != firstFrameRenderingStatus) {
            int W = W();
            PhotoPager photoPager = this.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            com.oplus.gallery.photopager.d k2 = photoPager.k(W);
            if (k2 != null && (cVar = k2.l) != null) {
                boolean a2 = cVar.a(d.c.C0975d.b);
                boolean a3 = cVar.a(d.c.b.b);
                if (!a2 || !a3) {
                    if (a2) {
                        firstFrameRenderingStatus = PhotoPageManagementViewModel.FirstFrameRenderingStatus.THUMBNAIL_READY;
                    } else if (a3) {
                        firstFrameRenderingStatus = PhotoPageManagementViewModel.FirstFrameRenderingStatus.CONTENT_READY;
                    } else {
                        firstFrameRenderingStatus = PhotoPageManagementViewModel.FirstFrameRenderingStatus.NONE_READY;
                    }
                }
                PhotoPageManagementViewModel.FirstFrameRenderingStatus value2 = D().S().O.getValue();
                if (value2 != firstFrameRenderingStatus) {
                    kg8.x("PhotoPagerSection", 3, new qog(this, cVar, value2, firstFrameRenderingStatus));
                    PhotoPageManagementViewModel S = D().S();
                    S.getClass();
                    Intrinsics.checkNotNullParameter(firstFrameRenderingStatus, "status");
                    if (firstFrameRenderingStatus.isThumbnailReady() || firstFrameRenderingStatus.isContentReady()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isFirstFrameReady", z2);
                    pda v2 = S.v();
                    if (v2 != null) {
                        pda.a.a(v2, "FIRST_FRAME_RENDERING_STATE", bundle);
                    }
                    PhotoPageManagementViewModel.I(S.O, firstFrameRenderingStatus);
                    S.P.setValue(firstFrameRenderingStatus);
                    if (firstFrameRenderingStatus == PhotoPageManagementViewModel.FirstFrameRenderingStatus.THUMBNAIL_READY || firstFrameRenderingStatus == PhotoPageManagementViewModel.FirstFrameRenderingStatus.CONTENT_READY) {
                        bgi.a("PhotoFragment");
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void J() {
        g0(u.INSTANCE);
    }

    public final void J0() {
        if (k0()) {
            PhotoFragment photoFragment = (PhotoFragment) this.f13946a.w1();
            PhotoPager photoPager = this.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.p(photoFragment.O0(false), photoFragment.B(false), photoFragment.k1(false), photoFragment.i1(false));
        }
    }

    public final void K0() {
        PhotoPager photoPager = null;
        if (!k0()) {
            kg8.P("PhotoPagerSection", null, l0.INSTANCE, 2);
            return;
        }
        Boolean bool = this.F;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            PhotoPager photoPager2 = this.d;
            if (photoPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            } else {
                photoPager = photoPager2;
            }
            photoPager.setUserInputEnabled(booleanValue);
            return;
        }
        boolean z2 = !n0();
        PhotoPager photoPager3 = this.d;
        if (photoPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager3 = null;
        }
        if (photoPager3.m() != z2) {
            kg8.z("PhotoPagerSection", null, new m0(z2, this));
            PhotoPager photoPager4 = this.d;
            if (photoPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            } else {
                photoPager = photoPager4;
            }
            photoPager.setUserInputEnabled(z2);
        }
    }

    public final void L0(TriggerSceneType triggerSceneType, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        y yVar = new y(this);
        int i2 = g.f14442a[triggerSceneType.ordinal()];
        boolean z7 = true;
        if (i2 == 1) {
            if (!z3 || !z2 || !z5) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!z4 || !z2) {
                z7 = false;
            }
            if (z6 || z7) {
                yVar.invoke();
            }
        } else if (i2 != 2) {
            if (i2 == 3 && z5) {
                yVar.invoke();
            }
        } else if (z3) {
            yVar.invoke();
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void N(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        Intrinsics.checkNotNullParameter(str, "reason");
        kg8.i("PhotoPagerSection", new v(this), 2);
        if (str.equals("recentapps") || str.equals("homekey")) {
            g0(new w(str));
        }
    }

    public final void N0(asf asf) {
        int i2 = asf.b;
        if (!this.i) {
            kg8.i("PhotoPagerSection", new n0(i2), 2);
            asf d2 = e7j.d(D().H());
            if (d2 != null) {
                d2.c = true;
                return;
            }
            return;
        }
        PhotoPager photoPager = this.d;
        PhotoPager photoPager2 = null;
        if (photoPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager = null;
        }
        if (photoPager.getHasPendingAdapterUpdates()) {
            kg8.i("PhotoPagerSection", new o0(i2), 2);
            PhotoPager photoPager3 = this.d;
            if (photoPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            } else {
                photoPager2 = photoPager3;
            }
            photoPager2.post(new jmn(this, 1));
            return;
        }
        boolean z2 = asf.c;
        asf.c = true;
        PhotoPager photoPager4 = this.d;
        if (photoPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager4 = null;
        }
        int currentSelection = photoPager4.getCurrentSelection();
        kg8.i("PhotoPagerSection", new p0(i2, currentSelection, z2), 2);
        if (i2 == currentSelection) {
            q0(i2, false);
            return;
        }
        PhotoPager photoPager5 = this.d;
        if (photoPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
        } else {
            photoPager2 = photoPager5;
        }
        photoPager2.post(new Runnable(i2, z2) { // from class: com.oplus.aiunit.vision.sng
            public final /* synthetic */ int b;
            public final /* synthetic */ boolean c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                PhotoPagerSection photoPagerSection = PhotoPagerSection.this;
                Intrinsics.checkNotNullParameter(photoPagerSection, "this$0");
                PhotoPager photoPager6 = photoPagerSection.d;
                if (photoPager6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager6 = null;
                }
                photoPager6.o(this.b, this.c);
            }
        });
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void O(int i2, int i3, Intent intent) {
        if (i2 == 3 && i3 == -1) {
            this.Q = true;
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void P() {
        kg8.i("PhotoPagerSection", new x(this), 2);
        int i2 = this.P;
        qig qig = null;
        boolean z2 = true;
        if (1 == i2 || 2 == i2) {
            Job job = this.R;
            if (job == null || !(!job.isCancelled())) {
                this.R = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(this.f13946a.d()), Dispatchers.getMain(), null, new pog(this, null), 2, null);
            } else {
                kg8.K("PhotoPagerSection", "[updateCache] exitTask is already running", null);
            }
        }
        if (k0() && Intrinsics.areEqual(this.F, Boolean.FALSE)) {
            PhotoPageManagementViewModel.FirstFrameRenderingStatus value = D().S().O.getValue();
            if (value == null || value == PhotoPageManagementViewModel.FirstFrameRenderingStatus.NONE_READY) {
                z2 = false;
            }
            if (z2) {
                f0(null, "onResume");
            }
        }
        if (lpg.a(this) == PhotoPagerSectionMode.SINGLE && D().E().s) {
            tjf E = D().E();
            E.getClass();
            kg8.x("PhotoContentLoadingViewModel", 3, new qkf(false));
            E.s = false;
            qig qig2 = this.e;
            if (qig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
            } else {
                qig = qig2;
            }
            qig.f13059a.a(umg.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        this.Q = false;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        PhotoPager photoPager;
        boolean z2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (PhotoPager) this.f13946a.U0(R$id.photo_view);
        qig qig = new qig(this, D(), (com.oplus.gallery.photo_page.ui.b) ((PhotoFragment) this.f13946a.w1()).n0.getValue());
        this.e = qig;
        qig.d = new Function2<Integer, Boolean, Unit>(this) { // from class: com.oplus.aiunit.vision.gog
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
                invoke(num.intValue(), bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i2, boolean z3) {
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                ((PhotoPagerSection) this.receiver).q0(i2, z3);
            }
        };
        PhotoPager photoPager2 = this.d;
        if (photoPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager2 = null;
        }
        photoPager2.setHostLifecycle(this);
        PhotoPager photoPager3 = this.d;
        if (photoPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager3 = null;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PhotoViewModel D = D();
        PhotoPager photoPager4 = this.d;
        if (photoPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager4 = null;
        }
        photoPager3.setLoadingStrategy(new c4o(new ayg(context, D, new hog(photoPager4)), this.T, 2));
        PhotoPager photoPager5 = this.d;
        if (photoPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager5 = null;
        }
        photoPager5.setOffScreenPageLimit(2);
        PhotoPager photoPager6 = this.d;
        if (photoPager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager6 = null;
        }
        qig qig2 = this.e;
        if (qig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
            qig2 = null;
        }
        photoPager6.setAdapter(qig2);
        w0(new Function2<Integer, MotionEvent, Boolean>(this) { // from class: com.oplus.aiunit.vision.iog
            public final Boolean invoke(int i2, MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "p1");
                PhotoPagerSection.b0((PhotoPagerSection) this.receiver, motionEvent);
                return Boolean.FALSE;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
                return invoke(num.intValue(), motionEvent);
            }
        });
        PhotoPager photoPager7 = this.d;
        if (photoPager7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager7 = null;
        }
        photoPager7.setOnTouchEventCallback(new Function2<Integer, MotionEvent, Boolean>(this) { // from class: com.oplus.aiunit.vision.jog
            /* JADX WARNING: Removed duplicated region for block: B:40:0x00f7  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Boolean invoke(int r8, android.view.MotionEvent r9) {
                /*
                // Method dump skipped, instructions count: 303
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jog.invoke(int, android.view.MotionEvent):java.lang.Boolean");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
                return invoke(num.intValue(), motionEvent);
            }
        });
        PhotoPager photoPager8 = this.d;
        if (photoPager8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager8 = null;
        }
        photoPager8.setOnSlotTransformUpdated(new Function2<Integer, tx0, Unit>(this) { // from class: com.oplus.aiunit.vision.kog
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, tx0 tx0) {
                invoke(num.intValue(), tx0);
                return Unit.INSTANCE;
            }

            public final void invoke(int i2, tx0 tx0) {
                Intrinsics.checkNotNullParameter(tx0, "p1");
                PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.receiver;
                PhotoPager photoPager9 = photoPagerSection.d;
                PhotoPager photoPager10 = null;
                if (photoPager9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager9 = null;
                }
                if (i2 == photoPager9.getCurrentSelection()) {
                    PhotoPager photoPager11 = photoPagerSection.d;
                    if (photoPager11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                        photoPager11 = null;
                    }
                    d k2 = photoPager11.k(i2);
                    if (k2 != null) {
                        ly8 e2 = k2.e();
                        tx0.h().getClass();
                        tx0.h().getClass();
                        float f2 = tx0.h().f5123a;
                        float f3 = tx0.h().b;
                        float f4 = tx0.h().c;
                        float f5 = tx0.h().d;
                        float f6 = tx0.h().e;
                        float floatValue = tx0.g().invoke().floatValue();
                        float floatValue2 = tx0.k().invoke().floatValue();
                        PhotoPager photoPager12 = photoPagerSection.d;
                        if (photoPager12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                            photoPager12 = null;
                        }
                        int width = photoPager12.getWidth();
                        PhotoPager photoPager13 = photoPagerSection.d;
                        if (photoPager13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                        } else {
                            photoPager10 = photoPager13;
                        }
                        PhotoPagerSection.f fVar = new PhotoPagerSection.f(0.0f, 0.0f, f2, f3, f4, f5, f6, floatValue, floatValue2, width, photoPager10.getHeight(), k2.l(), k2.g(), tx0.m(), e2.n());
                        synchronized (photoPagerSection.k) {
                            Iterator it = photoPagerSection.k.iterator();
                            while (it.hasNext()) {
                                ((Function1) it.next()).invoke(fVar);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
            }
        });
        PhotoPager photoPager9 = this.d;
        if (photoPager9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager9 = null;
        }
        PhotoPager photoPager10 = this.d;
        if (photoPager10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager = null;
        } else {
            photoPager = photoPager10;
        }
        photoPager9.setPagerMotionCallback(new b(photoPager, this.f13946a, new o(this), new q(this), new p(this), new r(this), new s(this), new t(this), new u(this), new v(this), new w(this), new k(this), new l(this), new m(this), new n(this)));
        PhotoPager photoPager11 = this.d;
        if (photoPager11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager11 = null;
        }
        photoPager11.f(this.z);
        PhotoPager photoPager12 = this.d;
        if (photoPager12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager12 = null;
        }
        photoPager12.e(this.A);
        PhotoPager photoPager13 = this.d;
        if (photoPager13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager13 = null;
        }
        photoPager13.setVisibility(4);
        J0();
        PhotoPager photoPager14 = this.d;
        if (photoPager14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager14 = null;
        }
        a aVar = new a(this, photoPager14);
        PhotoPager photoPager15 = this.d;
        if (photoPager15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager15 = null;
        }
        ViewCompat.setAccessibilityDelegate(photoPager15, aVar);
        PhotoPager photoPager16 = this.d;
        if (photoPager16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager16 = null;
        }
        photoPager16.setOnHoverListener(new View.OnHoverListener() { // from class: com.oplus.aiunit.vision.rng
            @Override // android.view.View.OnHoverListener
            public final boolean onHover(View view2, MotionEvent motionEvent) {
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                PhotoPagerSection.a aVar2 = PhotoPagerSection.a.this;
                Intrinsics.checkNotNullParameter(aVar2, "$touchHelper");
                return aVar2.dispatchHoverEvent(motionEvent);
            }
        });
        K0();
        D().H().g.observeForever(this.v);
        D().S().u.observe(this, new y(new zog(this)));
        D().S().T.observe(this, new y(new Function1<com.oplus.gallery.photo_page.viewmodel.pagemanagement.a, Unit>(this) { // from class: com.oplus.aiunit.vision.apg
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(a aVar2) {
                invoke(aVar2);
                return Unit.INSTANCE;
            }

            public final void invoke(a aVar2) {
                int i2;
                Intrinsics.checkNotNullParameter(aVar2, "p0");
                PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.receiver;
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                photoPagerSection.getClass();
                kg8.i("PhotoPagerSection", new fpg(aVar2), 2);
                photoPagerSection.K0();
                PhotoPager photoPager17 = photoPagerSection.d;
                PhotoPager photoPager18 = null;
                if (photoPager17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager17 = null;
                }
                photoPager17.suppressLayout(aVar2.a(a.n.b));
                PhotoPager photoPager19 = photoPagerSection.d;
                if (photoPager19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager19 = null;
                }
                photoPager19.setSlotGestureEnabled(!aVar2.a(a.m.b));
                PhotoPager photoPager20 = photoPagerSection.d;
                if (photoPager20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager18 = photoPager20;
                }
                if (!photoPager18.isLayoutSuppressed() && (i2 = photoPagerSection.r) != -1) {
                    photoPagerSection.r = -1;
                    photoPagerSection.A0(i2, false);
                }
            }
        }));
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(D()), Dispatchers.getMain().getImmediate(), null, new bpg(this, null), 2, null);
        D().H().e.observeForever(this.w);
        D().S().C.observeForever(this.U);
        D().S().W.observeForever(this.x);
        D().S().V.observeForever(this.y);
        D().S().O.observe(this, new y(new cpg(this)));
        D().S().Z.observe(this, new y(new dpg(this)));
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (value != null) {
            z2 = value.l;
        } else {
            z2 = false;
        }
        if (z2) {
            v0(this.H);
        }
        synchronized (this.t) {
            Iterator it = this.t.iterator();
            while (it.hasNext()) {
                ViewPager.g gVar = (ViewPager.g) it.next();
                PhotoPager photoPager17 = this.d;
                if (photoPager17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager17 = null;
                }
                photoPager17.n(gVar);
            }
            this.t.clear();
            Unit unit = Unit.INSTANCE;
        }
        if (k0()) {
            PhotoPager photoPager18 = this.d;
            if (photoPager18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager18 = null;
            }
            photoPager18.n(this.V);
        }
        ConcurrentHashMap<Integer, CopyOnWriteArrayList<Integer>> concurrentHashMap = lpg.f6868a;
        Intrinsics.checkNotNullParameter(this, "section");
        int b2 = lpg.b(this);
        if (b2 == 0) {
            kg8.K("PhotoPagerSectionModeManager", "[notifyPageSectionCreated], host key is invalid. do nothing.", null);
            return;
        }
        PhotoPagerSectionMode a2 = lpg.a(this);
        ConcurrentHashMap<Integer, CopyOnWriteArrayList<Integer>> concurrentHashMap2 = lpg.f6868a;
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = concurrentHashMap2.get(Integer.valueOf(b2));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            concurrentHashMap2.put(Integer.valueOf(b2), copyOnWriteArrayList);
        }
        copyOnWriteArrayList.addIfAbsent(Integer.valueOf(hashCode()));
        PhotoPagerSectionMode a3 = lpg.a(this);
        if (a2 != a3) {
            Iterator<vha> it2 = lpg.b.iterator();
            while (it2.hasNext()) {
                it2.next().a(a2, a3);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void V(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        J0();
    }

    @Override // com.oplus.gallery.photo_page.ui.AbstractPhotoSection
    public final List<b.e> X() {
        return this.O;
    }

    public final void c0(d.AbstractC0976d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "listener");
        if (k0()) {
            PhotoPager photoPager = this.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.f(dVar);
        }
    }

    public final void d0() {
        this.r = -1;
        Runnable runnable = this.s;
        if (runnable != null) {
            PhotoPager photoPager = this.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            View rootView = photoPager.getRootView();
            Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
            rootView.removeCallbacks(runnable);
        }
        this.s = null;
    }

    public final com.oplus.gallery.photopager.d e0(int i2) {
        PhotoPager photoPager = null;
        if (k0()) {
            PhotoPager photoPager2 = this.d;
            if (photoPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            } else {
                photoPager = photoPager2;
            }
            return photoPager.k(i2);
        }
        kg8.K("PhotoPagerSection", "findPhotoSlotBySlot, can't find PhotoSlot because photoPager is not initialized", null);
        return null;
    }

    public final void f0(Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        kg8.c("PhotoPagerSection", 3, new h(bool, str));
        if (Intrinsics.areEqual(this.F, bool)) {
            kg8.c("PhotoPagerSection", 3, i.INSTANCE);
            return;
        }
        this.F = bool;
        if (this.S != 1 || !Intrinsics.areEqual(D().I().m.getValue(), Boolean.TRUE)) {
            K0();
        } else {
            kg8.c("PhotoPagerSection", 3, j.INSTANCE);
        }
    }

    public final void g0(Function1<? super zv5<View, Drawable>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        int g2 = e7j.g(D().H());
        int i2 = this.T / 2;
        int i3 = g2 - i2;
        int i4 = g2 + i2;
        if (i3 <= i4) {
            while (true) {
                j0(i3, function1);
                if (i3 != i4) {
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final View h0() {
        zv5<View, Drawable> zv5;
        PhotoPager photoPager = this.d;
        if (photoPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager = null;
        }
        com.oplus.gallery.photopager.d k2 = photoPager.k(W());
        if (k2 == null || (zv5 = k2.k) == null) {
            return null;
        }
        return zv5.v();
    }

    public final d.c i0(int i2) {
        d.c cVar;
        boolean k02 = k0();
        d.c.C0974c cVar2 = d.c.C0974c.b;
        if (!k02) {
            return cVar2;
        }
        PhotoPager photoPager = this.d;
        if (photoPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager = null;
        }
        com.oplus.gallery.photopager.d k2 = photoPager.k(i2);
        if (k2 == null || (cVar = k2.l) == null) {
            return cVar2;
        }
        return cVar;
    }

    public final void j0(int i2, Function1<? super zv5<View, Drawable>, Unit> function1) {
        zv5<View, Drawable> zv5;
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        com.oplus.gallery.photopager.d e02 = e0(i2);
        if (e02 != null && (zv5 = e02.k) != null) {
            function1.invoke(zv5);
        }
    }

    public final boolean k0() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    public final boolean l0() {
        PhotoPager photoPager = this.d;
        if (photoPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager = null;
        }
        if (photoPager.getScrollState() != 0) {
            return true;
        }
        return false;
    }

    public final boolean n0() {
        boolean z2;
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.a value = D().S().T.getValue();
        if (value != null) {
            z2 = value.a(a.m.b);
        } else {
            z2 = false;
        }
        if (z2 || !this.C || !this.D || !this.E) {
            return true;
        }
        return false;
    }

    public final void o0(int i2, String str) {
        boolean z2;
        boolean z3 = true;
        if (this.i) {
            asf d2 = e7j.d(D().H());
            if (d2 == null || !d2.c) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                kg8.i("PhotoPagerSection", new k(i2, str), 2);
                return;
            }
        }
        int j2 = e7j.j(D().H());
        if (i2 < 0 || i2 >= j2) {
            z3 = false;
        }
        if (!z3) {
            kg8.P("PhotoPagerSection", null, new l(j2, i2, str), 2);
            return;
        }
        kg8.i("PhotoPagerSection", new m(i2, str), 2);
        com.oplus.gallery.photo_page.viewmodel.dataloading.j H = D().H();
        H.getClass();
        com.oplus.gallery.photo_page.viewmodel.dataloading.j.y("notifyFocusSlotChanged." + i2, new amf(H, i2));
    }

    public final void p0(String str) {
        boolean z2;
        boolean z3;
        Integer valueOf = Integer.valueOf(W());
        if (valueOf.intValue() >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            valueOf = null;
        }
        if (valueOf != null) {
            int intValue = valueOf.intValue();
            com.oplus.gallery.photopager.d e02 = e0(intValue);
            if (e02 == null) {
                kg8.P("PhotoPagerSection", null, new r(str, intValue), 2);
            } else if (Intrinsics.areEqual(e02.l, d.c.C0974c.b)) {
                kg8.i("PhotoPagerSection", new n(str), 2);
            } else {
                RectF n2 = e02.e().n();
                if (n2.isEmpty()) {
                    kg8.i("PhotoPagerSection", new o(str), 2);
                    return;
                }
                int[] iArr = new int[2];
                e02.i(iArr);
                Rect rect = new Rect();
                e02.j(rect);
                Rect rect2 = new Rect();
                if (Float.isNaN(n2.left) || Float.isNaN(n2.top) || Float.isNaN(n2.right) || Float.isNaN(n2.bottom)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    kg8.i("PhotoPagerSection", new p(str), 2);
                    return;
                }
                rect2.set(RangesKt.coerceAtLeast(MathKt.roundToInt(n2.left) + iArr[0], rect.left), RangesKt.coerceAtLeast(MathKt.roundToInt(n2.top) + iArr[1], rect.top), RangesKt.coerceAtMost(MathKt.roundToInt(n2.right) + iArr[0], rect.right), RangesKt.coerceAtMost(MathKt.roundToInt(n2.bottom) + iArr[1], rect.bottom));
                kg8.i("PhotoPagerSection", new q(str, intValue, rect2, n2, rect, iArr), 2);
                PhotoPageManagementViewModel S = D().S();
                S.getClass();
                Intrinsics.checkNotNullParameter(rect2, "region");
                kg8.c("PhotoPageManagementViewModel", 3, new xjg(rect2));
                if (S.q()) {
                    qi8.b("PhotoPageManagementViewModel.notifyPhotoPresentRegion", new yjg(S, rect2));
                }
            }
        } else {
            kg8.i("PhotoPagerSection", new s(str), 2);
        }
    }

    public final void q0(int i2, boolean z2) {
        boolean z3;
        qlc invoke;
        if (z2) {
            PhotoPageManagementViewModel S = D().S();
            int W = W();
            S.getClass();
            if (!(W == -1 || i2 == -1)) {
                int i3 = W - i2;
                if (Math.abs(i3) == 1) {
                    PhotoViewModel photoViewModel = S.c;
                    boolean areEqual = Intrinsics.areEqual(photoViewModel.I().l.getValue(), Boolean.TRUE);
                    if (W > i2) {
                        if (areEqual) {
                            h2h a02 = photoViewModel.a0();
                            a02.j(a02, "slideLeftDetail");
                        } else {
                            h2h a03 = photoViewModel.a0();
                            a03.j(a03, "slidLeft");
                        }
                    } else if (i2 > W) {
                        if (areEqual) {
                            h2h a04 = photoViewModel.a0();
                            a04.j(a04, "slideRightDetail");
                        } else {
                            h2h a05 = photoViewModel.a0();
                            a05.j(a05, "slidRight");
                        }
                    }
                    PhotoPlaybackViewModel U = photoViewModel.U();
                    U.getClass();
                    if (!(W == -1 || i2 == -1 || Math.abs(i3) != 1)) {
                        PhotoViewModel photoViewModel2 = U.c;
                        PhotoItemViewData f2 = e7j.f(photoViewModel2.H());
                        if (f2 == null || (invoke = U.d.invoke(f2)) == null) {
                            z3 = false;
                        } else {
                            z3 = Integer.valueOf(invoke.G()).equals(3);
                        }
                        if (z3) {
                            if (W > i2) {
                                ppa.a(photoViewModel2.a0(), 0, null, "ACTION_FINISH", "switch_to_pre", null, null, 51);
                            } else if (i2 > W) {
                                ppa.a(photoViewModel2.a0(), 0, null, "ACTION_FINISH", "switch_to_next", null, null, 51);
                            }
                        }
                    }
                }
            }
        }
        if (this.i) {
            o0(i2, "onPagerSelectionChanged");
        }
    }

    public final void r0(int i2) {
        if (!this.i) {
            o0(i2, "onRequestingPagerSelection");
        }
    }

    public final void s0(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "listener");
        synchronized (this.h) {
            if (!this.h.contains(function0)) {
                this.h.add(function0);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void t0(Function1<? super f, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        synchronized (this.k) {
            if (!this.k.contains(function1)) {
                this.k.add(function1);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void u0(ViewPager.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, Constants.METHOD_CALLBACK);
        if (k0()) {
            PhotoPager photoPager = this.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.n(gVar);
            return;
        }
        synchronized (this.t) {
            if (!this.t.contains(gVar)) {
                this.t.add(gVar);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void v0(Function1<? super z, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        synchronized (this.l) {
            if (!this.l.contains(function1)) {
                this.l.add(function1);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void w0(Function2<? super Integer, ? super MotionEvent, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "listener");
        synchronized (this.j) {
            if (!this.j.contains(function2)) {
                this.j.add(function2);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @UiThread
    public final void x0(Function2<? super Integer, ? super MotionEvent, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "listener");
        ArrayList arrayList = this.p;
        if (!arrayList.contains(function2)) {
            arrayList.add(function2);
        }
    }

    public final void y0(d.AbstractC0976d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "listener");
        if (k0()) {
            PhotoPager photoPager = this.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.getClass();
            Intrinsics.checkNotNullParameter(dVar, "listener");
            photoPager.h.remove(dVar);
        }
    }

    public final void z0(boolean z2) {
        int i2;
        if (this.i != z2) {
            kg8.i("PhotoPagerSection", new z(z2), 2);
            this.i = z2;
            if (z2 && k0() && (i2 = this.r) != -1) {
                this.r = -1;
                A0(i2, false);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
    }
}
