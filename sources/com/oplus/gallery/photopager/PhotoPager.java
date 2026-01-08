package com.oplus.gallery.photopager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Px;
import androidx.core.app.NotificationCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.akd;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bte;
import com.oplus.aiunit.vision.bwk;
import com.oplus.aiunit.vision.bxk;
import com.oplus.aiunit.vision.c4o;
import com.oplus.aiunit.vision.cng;
import com.oplus.aiunit.vision.cxk;
import com.oplus.aiunit.vision.d4o;
import com.oplus.aiunit.vision.dm2;
import com.oplus.aiunit.vision.dng;
import com.oplus.aiunit.vision.dxk;
import com.oplus.aiunit.vision.e4o;
import com.oplus.aiunit.vision.e8d;
import com.oplus.aiunit.vision.f4o;
import com.oplus.aiunit.vision.gwk;
import com.oplus.aiunit.vision.gxk;
import com.oplus.aiunit.vision.hxk;
import com.oplus.aiunit.vision.ixk;
import com.oplus.aiunit.vision.jxk;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kng;
import com.oplus.aiunit.vision.kxg;
import com.oplus.aiunit.vision.ky8;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.nxk;
import com.oplus.aiunit.vision.oc7;
import com.oplus.aiunit.vision.qza;
import com.oplus.aiunit.vision.r4o;
import com.oplus.aiunit.vision.tx0;
import com.oplus.aiunit.vision.ugc;
import com.oplus.aiunit.vision.uug;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.vug;
import com.oplus.aiunit.vision.wo;
import com.oplus.aiunit.vision.yfj;
import com.oplus.aiunit.vision.ygc;
import com.oplus.aiunit.vision.zmg;
import com.oplus.aiunit.vision.zv5;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.photopager.d;
import com.oplus.gallery.photopager.e;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoPager.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\t\u0005g\r\u0013hijklR*\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u0011\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u001aR.\u0010#\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010'\u001a\u00020$2\u0006\u0010\u0004\u001a\u00020$8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00102\u001a\u00020+8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101RR\u0010@\u001a2\u0012\u0013\u0012\u001104¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0013\u0012\u001108¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020$038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?RR\u0010G\u001a2\u0012\u0013\u0012\u001104¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0013\u0012\u00110A¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(B\u0012\u0004\u0012\u00020C038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bD\u0010;\u001a\u0004\bE\u0010=\"\u0004\bF\u0010?R\u0017\u0010M\u001a\u00020H8F¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR*\u0010T\u001a\u0002042\u0006\u0010\u0004\u001a\u0002048F@FX\u000e¢\u0006\u0012\u0012\u0004\bR\u0010S\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010W\u001a\u0002042\u0006\u0010\u0004\u001a\u0002048F@FX\u000e¢\u0006\f\u001a\u0004\bU\u0010O\"\u0004\bV\u0010QR\u0011\u0010Y\u001a\u0002048F¢\u0006\u0006\u001a\u0004\bX\u0010OR\u0017\u0010\\\u001a\u0002048F¢\u0006\f\u0012\u0004\b[\u0010S\u001a\u0004\bZ\u0010OR(\u0010b\u001a\u0004\u0018\u00010]2\b\u0010\u0004\u001a\u0004\u0018\u00010]8F@FX\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010d\u001a\u00020$2\u0006\u0010\u0004\u001a\u00020$8F@FX\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010(\"\u0004\bc\u0010*R\u0011\u0010f\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\be\u0010(¨\u0006m"}, d2 = {"Lcom/oplus/gallery/photopager/PhotoPager;", "Landroid/view/ViewGroup;", "Landroidx/core/view/NestedScrollingChild;", "Lcom/oplus/aiunit/vision/cxk;", "value", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/aiunit/vision/cxk;", "getLoadingStrategy", "()Lcom/oplus/aiunit/vision/cxk;", "setLoadingStrategy", "(Lcom/oplus/aiunit/vision/cxk;)V", "loadingStrategy", "Lcom/oplus/gallery/photopager/e;", "c", "Lkotlin/Lazy;", "getSlotScratch", "()Lcom/oplus/gallery/photopager/e;", "slotScratch", "Lcom/oplus/aiunit/vision/bwk;", "d", "getSlotFocusStrategy", "()Lcom/oplus/aiunit/vision/bwk;", "slotFocusStrategy", "Lcom/oplus/gallery/photopager/viewpager/widget/ViewPager;", "l", "getPager", "()Lcom/oplus/gallery/photopager/viewpager/widget/ViewPager;", "pager", "Lcom/oplus/aiunit/vision/zmg;", "m", "Lcom/oplus/aiunit/vision/zmg;", "getAdapter", "()Lcom/oplus/aiunit/vision/zmg;", "setAdapter", "(Lcom/oplus/aiunit/vision/zmg;)V", "adapter", "", "n", "Z", "isSlotGestureEnabled", "()Z", "setSlotGestureEnabled", "(Z)V", "Lcom/oplus/aiunit/vision/kng;", "p", "Lcom/oplus/aiunit/vision/kng;", "getPagerMotionCallback", "()Lcom/oplus/aiunit/vision/kng;", "setPagerMotionCallback", "(Lcom/oplus/aiunit/vision/kng;)V", "pagerMotionCallback", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "slot", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "q", "Lkotlin/jvm/functions/Function2;", "getOnTouchEventCallback", "()Lkotlin/jvm/functions/Function2;", "setOnTouchEventCallback", "(Lkotlin/jvm/functions/Function2;)V", "onTouchEventCallback", "Lcom/oplus/aiunit/vision/tx0;", "animationControl", "", "r", "getOnSlotTransformUpdated", "setOnSlotTransformUpdated", "onSlotTransformUpdated", "Landroid/graphics/Rect;", "t", "Landroid/graphics/Rect;", "getCurrentSlotVisibleRect", "()Landroid/graphics/Rect;", "currentSlotVisibleRect", "getOffScreenPageLimit", "()I", "setOffScreenPageLimit", "(I)V", "getOffScreenPageLimit$annotations", "()V", "offScreenPageLimit", "getPageWidth", "setPageWidth", "pageWidth", "getCurrentSelection", "currentSelection", "getScrollState", "getScrollState$annotations", "scrollState", "Landroidx/lifecycle/LifecycleOwner;", "getHostLifecycle", "()Landroidx/lifecycle/LifecycleOwner;", "setHostLifecycle", "(Landroidx/lifecycle/LifecycleOwner;)V", "hostLifecycle", "setUserInputEnabled", "isUserInputEnabled", "getHasPendingAdapterUpdates", "hasPendingAdapterUpdates", "b", "e", "f", "g", "PhotoViewPager", "h", "photopager_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhotoPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1038:1\n233#2,3:1039\n1855#3,2:1042\n1855#3,2:1044\n1855#3,2:1046\n1855#3,2:1048\n1855#3,2:1050\n40#4:1052\n56#4:1053\n*S KotlinDebug\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager\n*L\n567#1:1039,3\n275#1:1042,2\n295#1:1044,2\n319#1:1046,2\n350#1:1048,2\n616#1:1050,2\n669#1:1052\n669#1:1053\n*E\n"})
/* loaded from: classes10.dex */
public final class PhotoPager extends ViewGroup implements NestedScrollingChild {
    public static final /* synthetic */ int v = 0;

    /* renamed from: a  reason: collision with root package name */
    public cxk f15177a;
    public final Rect b;
    public final Lazy c;
    public final Lazy d;
    public final PhotoPager$internalViewPagerAdapter$1 e;
    public final c f;
    public final Class<?> g;
    public final LinkedHashSet h;
    public final b i;
    public final LinkedHashSet j;
    public final a k;
    public final Lazy l;
    public zmg m;
    public boolean n;
    public final i o;
    public kng p;
    public Function2<? super Integer, ? super MotionEvent, Boolean> q;
    public Function2<? super Integer, ? super tx0, Unit> r;
    public int s;
    public final Rect t;
    public final ParasiticLifecycle u;

    /* compiled from: PhotoPager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photopager/PhotoPager$PhotoViewPager;", "Lcom/oplus/gallery/photopager/viewpager/widget/ViewPager;", "photopager_release"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nPhotoPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager$PhotoViewPager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1038:1\n1#2:1039\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class PhotoViewPager extends ViewPager {
        public RecyclerView v;

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a extends MutablePropertyReference0Impl {
            public a(Object obj) {
                super(obj, PhotoViewPager.class, "internalRecyclerViewImpl", "getInternalRecyclerViewImpl()Landroidx/recyclerview/widget/RecyclerView;", 0);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                RecyclerView recyclerView = ((PhotoViewPager) this.receiver).v;
                if (recyclerView != null) {
                    return recyclerView;
                }
                Intrinsics.throwUninitializedPropertyAccessException("internalRecyclerViewImpl");
                return null;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PhotoViewPager) this.receiver).v = (RecyclerView) obj;
            }
        }

        /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public PhotoViewPager(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0, 12, 0);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager
        public final RecyclerView e(Context context) {
            ViewPager.k kVar = new ViewPager.k(context);
            new a(this).set(kVar);
            kVar.setItemAnimator(new d());
            Intrinsics.checkNotNullExpressionValue(kVar, "super.onCreateRecyclerVi…r = PhotoItemAnimator() }");
            return kVar;
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager
        public final void setPageTransformer(ViewPager.i iVar) {
            RecyclerView recyclerView = this.v;
            RecyclerView recyclerView2 = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalRecyclerViewImpl");
                recyclerView = null;
            }
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            super.setPageTransformer(iVar);
            RecyclerView recyclerView3 = this.v;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalRecyclerViewImpl");
            } else {
                recyclerView2 = recyclerView3;
            }
            recyclerView2.setItemAnimator(itemAnimator);
        }

        /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public PhotoViewPager(Context context, AttributeSet attributeSet, int i) {
            this(context, attributeSet, i, 8, 0);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public PhotoViewPager(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4, int r5) {
            /*
                r0 = this;
                r5 = r4 & 2
                if (r5 == 0) goto L_0x0005
                r2 = 0
            L_0x0005:
                r4 = r4 & 4
                r5 = 0
                if (r4 == 0) goto L_0x000b
                r3 = r5
            L_0x000b:
                java.lang.String r4 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
                r0.<init>(r1, r2, r3, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.PhotoPager.PhotoViewPager.<init>(android.content.Context, android.util.AttributeSet, int, int, int):void");
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public PhotoViewPager(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    /* compiled from: PhotoPager.kt */
    @SourceDebugExtension({"SMAP\nPhotoPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager$InternalContentRendererStatusListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1038:1\n1855#2,2:1039\n*S KotlinDebug\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager$InternalContentRendererStatusListener\n*L\n988#1:1039,2\n*E\n"})
    /* loaded from: classes10.dex */
    public final class a implements d.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.photopager.d.a
        public final void a(int i, Object obj, boolean z, boolean z2) {
            for (d.a aVar : CollectionsKt.toSet(PhotoPager.this.j)) {
                aVar.a(i, obj, z, z2);
            }
        }
    }

    /* compiled from: PhotoPager.kt */
    @SourceDebugExtension({"SMAP\nPhotoPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager$InternalRenderingStatusListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1038:1\n1855#2,2:1039\n*S KotlinDebug\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager$InternalRenderingStatusListener\n*L\n974#1:1039,2\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b implements d.AbstractC0976d {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.gallery.photopager.d.AbstractC0976d
        public final void r(int i, Object obj, d.c cVar, d.c cVar2) {
            Intrinsics.checkNotNullParameter(cVar, "oldRenderingStatus");
            Intrinsics.checkNotNullParameter(cVar2, "newRenderingStatus");
            for (d.AbstractC0976d dVar : CollectionsKt.toSet(PhotoPager.this.h)) {
                dVar.r(i, obj, cVar, cVar2);
            }
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public final class c extends ViewPager.g {

        /* renamed from: a  reason: collision with root package name */
        public int f15180a = -1;
        public boolean b;

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $state;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$state = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPageScrollStateChanged] state: " + this.$state;
            }
        }

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ float $positionOffset;
            final /* synthetic */ int $positionOffsetPixels;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, float f, int i2) {
                super(0);
                this.$position = i;
                this.$positionOffset = f;
                this.$positionOffsetPixels = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPageScrolled] position: " + this.$position + ", offset: " + this.$positionOffset + ", scrollX: " + this.$positionOffsetPixels;
            }
        }

        /* compiled from: PhotoPager.kt */
        /* renamed from: com.oplus.gallery.photopager.PhotoPager$c$c  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0971c extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ int $selectedPage;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0971c(int i, int i2) {
                super(0);
                this.$position = i;
                this.$selectedPage = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[onPageSelected] selectedPage: ");
                sb.append(this.$position);
                sb.append(this.$selectedPage == -1 ? ", but slot count is empty" : "");
                return sb.toString();
            }
        }

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPageSelected] position equals currentFocusedPage: " + this.this$0.f15180a;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void a(int i) {
            boolean z;
            if (i != 0) {
                z = true;
                if (i != 1) {
                    z = this.b;
                }
            } else {
                z = false;
            }
            this.b = z;
            n85.b("PhotoPager", new a(i));
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void b(int i, float f, int i2) {
            n85.b("PhotoPager", new b(i, f, i2));
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void c(int i) {
            boolean z;
            int i2;
            PhotoPager photoPager = PhotoPager.this;
            zmg adapter = photoPager.getAdapter();
            if (adapter == null || adapter.b() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = i;
            }
            n85.b("PhotoPager", new C0971c(i, i2));
            zmg adapter2 = photoPager.getAdapter();
            if (adapter2 != null) {
                adapter2.j(i2, this.b);
            }
            if (i == this.f15180a) {
                n85.b("PhotoPager", new d(this));
            } else {
                photoPager.getSlotFocusStrategy().b(this.f15180a);
            }
            photoPager.getSlotFocusStrategy().a(i);
            photoPager.getLoadingStrategy().b(i2);
            this.f15180a = i;
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends DefaultItemAnimator {
        @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
        public final boolean animateAppearance(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(itemHolderInfo2, "postLayoutInfo");
            dispatchAnimationFinished(viewHolder);
            return false;
        }

        @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
        public final boolean animatePersistence(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(itemHolderInfo, "preInfo");
            Intrinsics.checkNotNullParameter(itemHolderInfo2, "postInfo");
            ViewParent parent = viewHolder.itemView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            if (itemHolderInfo2.right <= 0 || itemHolderInfo2.left >= view.getWidth()) {
                dispatchAnimationFinished(viewHolder);
                return false;
            } else if (itemHolderInfo2.bottom > 0 && itemHolderInfo2.top < view.getHeight()) {
                return super.animatePersistence(viewHolder, itemHolderInfo, itemHolderInfo2);
            } else {
                dispatchAnimationFinished(viewHolder);
                return false;
            }
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends com.oplus.gallery.photopager.viewpager.widget.b {
        public final ViewPager b;
        public final Rect c = new Rect();
        public final Rect d = new Rect();

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ float $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f) {
                super(0);
                this.$position = f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[transformPage] isStaticMovePage,position=" + this.$position;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(@Px int i, ViewPager viewPager) {
            super(i);
            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
            this.b = viewPager;
        }

        /* JADX WARNING: Removed duplicated region for block: B:32:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.gallery.photopager.viewpager.widget.b, com.oplus.gallery.photopager.viewpager.widget.ViewPager.i
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void transformPage(android.view.View r7, float r8) {
            /*
                r6 = this;
                java.lang.String r0 = "page"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                android.view.ViewParent r0 = r7.getParent()
                boolean r1 = r0 instanceof androidx.recyclerview.widget.RecyclerView
                r2 = 0
                if (r1 == 0) goto L_0x0011
                androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
                goto L_0x0012
            L_0x0011:
                r0 = r2
            L_0x0012:
                r1 = 1
                r3 = 0
                if (r0 == 0) goto L_0x001e
                boolean r4 = r0.isAnimating()
                if (r4 != r1) goto L_0x001e
                r4 = r1
                goto L_0x001f
            L_0x001e:
                r4 = r3
            L_0x001f:
                if (r4 == 0) goto L_0x006c
                android.view.ViewGroup$LayoutParams r4 = r7.getLayoutParams()
                boolean r5 = r4 instanceof androidx.recyclerview.widget.RecyclerView.LayoutParams
                if (r5 == 0) goto L_0x002c
                r2 = r4
                androidx.recyclerview.widget.RecyclerView$LayoutParams r2 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) r2
            L_0x002c:
                if (r2 == 0) goto L_0x003c
                int r2 = r2.getViewLayoutPosition()
                com.oplus.gallery.photopager.viewpager.widget.ViewPager r4 = r6.b
                int r4 = r4.getCurrentItem()
                if (r2 != r4) goto L_0x003c
                r2 = r1
                goto L_0x003d
            L_0x003c:
                r2 = r3
            L_0x003d:
                double r4 = (double) r8
                double r4 = java.lang.Math.rint(r4)
                float r4 = (float) r4
                int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r4 != 0) goto L_0x0049
                r4 = r1
                goto L_0x004a
            L_0x0049:
                r4 = r3
            L_0x004a:
                if (r4 == 0) goto L_0x006d
                if (r2 != 0) goto L_0x006d
                android.graphics.Rect r2 = r6.c
                r7.getGlobalVisibleRect(r2)
                android.graphics.Rect r4 = r6.d
                r0.getGlobalVisibleRect(r4)
                int r0 = r2.width()
                int r2 = r4.width()
                if (r0 == r2) goto L_0x006d
                com.oplus.gallery.photopager.PhotoPager$e$a r0 = new com.oplus.gallery.photopager.PhotoPager$e$a
                r0.<init>(r8)
                java.lang.String r1 = "PhotoPager"
                com.oplus.aiunit.vision.n85.b(r1, r0)
            L_0x006c:
                r1 = r3
            L_0x006d:
                if (r1 != 0) goto L_0x0072
                super.transformPage(r7, r8)
            L_0x0072:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.PhotoPager.e.transformPage(android.view.View, float):void");
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public final class f implements dxk {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f() {
        }

        @Override // com.oplus.aiunit.vision.dxk
        public final int a() {
            return PhotoPager.this.e.getItemCount();
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public final class g implements gxk {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public g() {
        }

        @Override // com.oplus.aiunit.vision.gxk
        public final void a(int i, d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "photoSlot");
            e slotScratch = PhotoPager.this.getSlotScratch();
            slotScratch.getClass();
            Intrinsics.checkNotNullParameter(dVar, "photoSlot");
            n85.b("SlotScratch", new ixk(i, dVar));
            TreeMap<Integer, d> treeMap = slotScratch.g;
            d dVar2 = treeMap.get(Integer.valueOf(i));
            if (dVar2 != null && !Intrinsics.areEqual(dVar2, dVar)) {
                jxk jxk = new jxk(i);
                Intrinsics.checkNotNullParameter("SlotScratch", TriggerEvent.NOTIFICATION_TAG);
                Intrinsics.checkNotNullParameter(jxk, "msgBlock");
                n85.f.invoke("SlotScratch", null, jxk);
            }
            treeMap.remove(Integer.valueOf(i));
        }

        @Override // com.oplus.aiunit.vision.gxk
        public final void b(int i, d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "photoSlot");
            e slotScratch = PhotoPager.this.getSlotScratch();
            slotScratch.getClass();
            Intrinsics.checkNotNullParameter(dVar, "photoSlot");
            n85.b("SlotScratch", new hxk(i, dVar));
            TreeMap<Integer, d> treeMap = slotScratch.g;
            d remove = treeMap.remove(Integer.valueOf(i));
            if (remove != null) {
                StringBuilder a2 = be8.a("[attachPhotoSlot] slot=", i, " exits, photoSlot=");
                a2.append(remove.b);
                a2.append(", will replace it");
                n85.c("SlotScratch", a2.toString(), null);
            }
            if (dVar.b != i) {
                dVar.b = i;
            }
            treeMap.put(Integer.valueOf(i), dVar);
            e.a aVar = slotScratch.b;
            dm2 dm2 = slotScratch.h;
            aVar.a(dm2);
            aVar.b(dm2);
        }

        @Override // com.oplus.aiunit.vision.gxk
        public final d c() {
            Function2<RectF, Rect, Unit> function2;
            PhotoPager photoPager = PhotoPager.this;
            e slotScratch = photoPager.getSlotScratch();
            d dVar = (d) slotScratch.e.poll();
            if (dVar == null) {
                dVar = new d(slotScratch.f15193a);
            }
            if (dVar.c == null) {
                SlotContainerView slotContainerView = new SlotContainerView(dVar, dVar.f15190a);
                Intrinsics.checkNotNullParameter(slotContainerView, "<set-?>");
                dVar.c = slotContainerView;
            } else {
                dVar.f();
            }
            dVar.a();
            dVar.b();
            zv5<View, Drawable> zv5 = dVar.k;
            if (zv5 == null || (function2 = zv5.F()) == null) {
                function2 = uug.INSTANCE;
            }
            gwk gwk = dVar.e;
            gwk.getClass();
            Intrinsics.checkNotNullParameter(function2, "<set-?>");
            gwk.g = function2;
            gwk.h();
            b bVar = photoPager.i;
            Intrinsics.checkNotNullParameter(bVar, "listener");
            dVar.q.add(bVar);
            bVar.r(dVar.b, dVar.g, d.c.C0974c.b, dVar.l);
            a aVar = photoPager.k;
            Intrinsics.checkNotNullParameter(aVar, "listener");
            dVar.r.add(aVar);
            aVar.a(dVar.b, dVar.g, false, dVar.m);
            return dVar;
        }

        @Override // com.oplus.aiunit.vision.gxk
        public final void d(d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "photoSlot");
            PhotoPager photoPager = PhotoPager.this;
            b bVar = photoPager.i;
            Intrinsics.checkNotNullParameter(bVar, "listener");
            LinkedHashSet linkedHashSet = dVar.q;
            linkedHashSet.remove(bVar);
            a aVar = photoPager.k;
            Intrinsics.checkNotNullParameter(aVar, "listener");
            LinkedHashSet linkedHashSet2 = dVar.r;
            linkedHashSet2.remove(aVar);
            e slotScratch = photoPager.getSlotScratch();
            slotScratch.getClass();
            Intrinsics.checkNotNullParameter(dVar, "photoSlot");
            n85.b("PhotoSlot", vug.INSTANCE);
            for (kxg kxg : CollectionsKt.toSet(dVar.o)) {
                dVar.d(kxg);
            }
            gwk gwk = dVar.e;
            if (!Intrinsics.areEqual(gwk.b, (Object) null)) {
                SlotContainerView slotContainerView = gwk.b;
                if (slotContainerView != null) {
                    slotContainerView.removeOnLayoutChangeListener(gwk.o);
                }
                gwk.b = null;
            }
            dVar.f().setOnConstrainAreaChanged(null);
            dVar.f().setOnContentSizeChanged(null);
            dVar.g = null;
            dVar.j = true;
            if (dVar.c != null) {
                dVar.f().setShouldThumbnailGoneWhenContentValid(true);
            }
            SlotContainerView f = dVar.f();
            f.c.setImageDrawable(null);
            f.setRecommendSize(new Size(0, 0));
            f.setContentSize(new Size(0, 0));
            linkedHashSet.clear();
            linkedHashSet2.clear();
            ky8 ky8 = gwk.m;
            ky8.getClass();
            n85.b("AbsScrollerAnimControl", wo.INSTANCE);
            ky8.f = new Size(0, 0);
            ky8.g = new qza(0, 0, 0, 0);
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar2 = ky8.o;
            aVar2.k(0.0f, 0.0f);
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar3 = ky8.p;
            aVar3.k(0.0f, 0.0f);
            ygc ygc = ky8.m;
            ygc.reset();
            oc7.b(ygc, ky8.j);
            akd.d(ygc, aVar3);
            ygc ygc2 = ky8.l;
            ygc2.reset();
            oc7.b(ygc2, ky8.i);
            akd.d(ygc2, aVar2);
            zv5<View, Drawable> zv5 = dVar.k;
            if (zv5 != null) {
                zv5.J();
            }
            dVar.q(null);
            dVar.v(null);
            if (dVar.b != -1) {
                dVar.b = -1;
            }
            dVar.t = false;
            dVar.s = false;
            LinkedList linkedList = slotScratch.e;
            if (linkedList.size() < slotScratch.c) {
                linkedList.offer(dVar);
            }
        }

        @Override // com.oplus.aiunit.vision.gxk
        public final void e(int i, d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "photoSlot");
            e slotScratch = PhotoPager.this.getSlotScratch();
            slotScratch.getClass();
            Intrinsics.checkNotNullParameter(dVar, "photoSlot");
            if (n85.f7485a.c) {
                n85.b("SlotScratch", new nxk(i, dVar));
            }
            dVar.t = false;
            Function4<? super Integer, ? super d, ? super Boolean, ? super Boolean, Unit> function4 = slotScratch.d;
            if (function4 != null) {
                function4.invoke(Integer.valueOf(i), dVar, Boolean.valueOf(dVar.s), Boolean.valueOf(dVar.t));
            }
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public final class h implements e.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public h() {
        }

        @Override // com.oplus.gallery.photopager.e.a
        public final void a(dm2 dm2) {
            Intrinsics.checkNotNullParameter(dm2, "runnable");
            PhotoPager.this.removeCallbacks(dm2);
        }

        @Override // com.oplus.gallery.photopager.e.a
        public final void b(dm2 dm2) {
            Intrinsics.checkNotNullParameter(dm2, "runnable");
            PhotoPager.this.post(dm2);
        }
    }

    /* compiled from: PhotoPager.kt */
    @SourceDebugExtension({"SMAP\nPhotoPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager$adapterObserver$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1038:1\n1855#2,2:1039\n*S KotlinDebug\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager$adapterObserver$1\n*L\n375#1:1039,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class i implements dng {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoPager f15184a;

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onDataSetChanged]";
            }
        }

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSlotBatchEventFinished]";
            }
        }

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $startSlot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i, int i2) {
                super(0);
                this.$startSlot = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSlotBatchInserted] startSlot: " + this.$startSlot + ", count: " + this.$count;
            }
        }

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $startSlot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(int i, int i2) {
                super(0);
                this.$startSlot = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSlotBatchRemoved] startSlot: " + this.$startSlot + ", count: " + this.$count;
            }
        }

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            final /* synthetic */ int $slot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(int i) {
                super(0);
                this.$slot = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSlotInvalidated] slot: " + this.$slot;
            }
        }

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $startSlot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(int i, int i2) {
                super(0);
                this.$startSlot = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSlotInvalidated] startSlot: " + this.$startSlot + ", count: " + this.$count;
            }
        }

        /* compiled from: PhotoPager.kt */
        /* loaded from: classes10.dex */
        public static final class g extends Lambda implements Function0<String> {
            final /* synthetic */ int $from;
            final /* synthetic */ int $to;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(int i, int i2) {
                super(0);
                this.$from = i;
                this.$to = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSlotMoved] from: " + this.$from + ", to: " + this.$to;
            }
        }

        public i(PhotoPager photoPager) {
            this.f15184a = photoPager;
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void a(int i) {
            n85.b("PhotoPager", new e(i));
            this.f15184a.getLoadingStrategy().m(i);
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void b(int i, int i2) {
            n85.b("PhotoPager", new f(i, i2));
            this.f15184a.getLoadingStrategy().f(i, i2);
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void c(int i, int i2) {
            n85.b("PhotoPager", new g(i, i2));
            PhotoPager photoPager = this.f15184a;
            photoPager.getLoadingStrategy().e(i, i2);
            photoPager.e.notifyItemMoved(i, i2);
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void d(int i) {
            n85.b("PhotoPager", new a(i, 1));
            IntRange until = RangesKt.until(i, i + 1);
            PhotoPager photoPager = this.f15184a;
            cxk loadingStrategy = photoPager.getLoadingStrategy();
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                loadingStrategy.g(((IntIterator) it).nextInt());
            }
            photoPager.e.notifyItemRangeChanged(i, 1);
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void e(int i, int i2) {
            n85.b("PhotoPager", new d(i, i2));
            PhotoPager photoPager = this.f15184a;
            photoPager.getLoadingStrategy().k(i, i2);
            photoPager.e.notifyItemRangeRemoved(i, i2);
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void f(int i, int i2) {
            n85.b("PhotoPager", new c(i, i2));
            PhotoPager photoPager = this.f15184a;
            photoPager.getLoadingStrategy().j(i, i2);
            photoPager.e.notifyItemRangeInserted(i, i2);
        }

        @Override // com.oplus.aiunit.vision.dng
        @SuppressLint({"NotifyDataSetChanged"})
        public final void g() {
            n85.b("PhotoPager", a.INSTANCE);
            PhotoPager photoPager = this.f15184a;
            photoPager.getLoadingStrategy().c();
            photoPager.e.notifyDataSetChanged();
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void h() {
            n85.b("PhotoPager", b.INSTANCE);
            this.f15184a.getLoadingStrategy().d();
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<Class<? extends Object>, CharSequence> {
        public static final j INSTANCE = new j();

        public j() {
            super(1);
        }

        public final CharSequence invoke(Class<? extends Object> cls) {
            Intrinsics.checkNotNullParameter(cls, "it");
            String name = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            return name;
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function2<Integer, tx0, Unit> {
        public static final k INSTANCE = new k();

        public k() {
            super(2);
        }

        public final void invoke(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, tx0 tx0) {
            invoke(num.intValue(), tx0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function2<Integer, MotionEvent, Boolean> {
        public static final l INSTANCE = new l();

        public l() {
            super(2);
        }

        public final Boolean invoke(int i, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "<anonymous parameter 1>");
            return Boolean.FALSE;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
            return invoke(num.intValue(), motionEvent);
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<ViewPager> {
        final /* synthetic */ AttributeSet $attrs;
        final /* synthetic */ Context $context;
        final /* synthetic */ int $defStyleAttr;
        final /* synthetic */ int $defStyleRes;
        final /* synthetic */ PhotoPager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(PhotoPager photoPager, Context context, AttributeSet attributeSet, int i, int i2) {
            super(0);
            this.this$0 = photoPager;
            this.$context = context;
            this.$attrs = attributeSet;
            this.$defStyleAttr = i;
            this.$defStyleRes = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewPager invoke() {
            Object obj;
            Constructor l;
            Object obj2;
            PhotoPager photoPager = this.this$0;
            Context context = this.$context;
            AttributeSet attributeSet = this.$attrs;
            int i = this.$defStyleAttr;
            int i2 = this.$defStyleRes;
            Class<?> cls = photoPager.g;
            try {
                Result.Companion companion = Result.Companion;
                l = PhotoPager.l(cls);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (l != null) {
                l.setAccessible(true);
                int parameterCount = l.getParameterCount();
                if (parameterCount == 2) {
                    obj2 = l.newInstance(context, attributeSet);
                } else if (parameterCount == 3) {
                    obj2 = l.newInstance(context, attributeSet, Integer.valueOf(i));
                } else if (parameterCount == 4) {
                    obj2 = l.newInstance(context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2));
                } else {
                    throw new NoSuchMethodException();
                }
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.oplus.gallery.photopager.viewpager.widget.ViewPager");
                ViewPager viewPager = (ViewPager) obj2;
                if (viewPager != null) {
                    obj = Result.m99constructorimpl(viewPager);
                    if (Result.m102exceptionOrNullimpl(obj) != null) {
                        n85.c("PhotoPager", "[createViewPagerInstance] cannot new an instance of the specified '" + cls + "', create default ViewPager class instance instead", null);
                        obj = new PhotoViewPager(context, attributeSet, i, i2);
                    }
                    ViewPager viewPager2 = (ViewPager) obj;
                    PhotoPager photoPager2 = this.this$0;
                    viewPager2.setPageTransformer(new e(viewPager2.getResources().getDimensionPixelSize(R$dimen.photoview__pager_default_gap), viewPager2));
                    viewPager2.setId(ViewCompat.generateViewId());
                    viewPager2.setDescendantFocusability(131072);
                    viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    viewPager2.setOrientation(0);
                    viewPager2.c.f15222a.add(photoPager2.f);
                    photoPager2.attachViewToParent(viewPager2, 0, viewPager2.getLayoutParams());
                    viewPager2.setAdapter(photoPager2.e);
                    return viewPager2;
                }
            }
            throw new NoSuchMethodException();
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ Lifecycle.Event $event;
        final /* synthetic */ LifecycleOwner $source;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super(0);
            this.$source = lifecycleOwner;
            this.$event = event;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onLifecycleChanged] state: " + this.$source.getLifecycle().getCurrentState() + " event: " + this.$event;
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;
        final /* synthetic */ PhotoPager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i, PhotoPager photoPager) {
            super(0);
            this.$slot = i;
            this.this$0 = photoPager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSelection] selects to Page." + this.$slot + ", isLayoutSuppressed: " + this.this$0.getPager().isLayoutSuppressed();
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager\n*L\n1#1,432:1\n670#2,2:433\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class p implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoPager f15186a;

        public p(PhotoPager photoPager) {
            this.f15186a = photoPager;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.removeOnLayoutChangeListener(this);
            this.f15186a.getPager().f();
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ int $bottom;
        final /* synthetic */ int $left;
        final /* synthetic */ int $right;
        final /* synthetic */ int $top;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i, int i2, int i3, int i4) {
            super(0);
            this.$left = i;
            this.$top = i2;
            this.$right = i3;
            this.$bottom = i4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[setSlotOverlayInset] left=");
            sb.append(this.$left);
            sb.append(", top=");
            sb.append(this.$top);
            sb.append(", right=");
            sb.append(this.$right);
            sb.append(", bottom=");
            return kj1.a(sb, this.$bottom, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSlotOverlayInset] is repetition. ignore";
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<e> {
        final /* synthetic */ PhotoPager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(PhotoPager photoPager) {
            super(0);
            this.this$0 = photoPager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final e invoke() {
            return this.this$0.getSlotScratch();
        }
    }

    /* compiled from: PhotoPager.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<e> {
        final /* synthetic */ Context $context;
        final /* synthetic */ PhotoPager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(Context context, PhotoPager photoPager) {
            super(0);
            this.$context = context;
            this.this$0 = photoPager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final e invoke() {
            Context context = this.$context;
            PhotoPager photoPager = this.this$0;
            e eVar = new e(context, new h(), photoPager.getLoadingStrategy().h());
            eVar.d = new a(this.this$0);
            return eVar;
        }

        /* compiled from: PhotoPager.kt */
        @SourceDebugExtension({"SMAP\nPhotoPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPager.kt\ncom/oplus/gallery/photopager/PhotoPager$slotScratch$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1038:1\n1#2:1039\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function4<Integer, d, Boolean, Boolean, Unit> {
            final /* synthetic */ PhotoPager this$0;

            /* compiled from: PhotoPager.kt */
            /* renamed from: com.oplus.gallery.photopager.PhotoPager$t$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0972a extends Lambda implements Function0<String> {
                final /* synthetic */ d $photoSlot;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0972a(d dVar) {
                    super(0);
                    this.$photoSlot = dVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onSlotConnectChanged] photoSlot=" + this.$photoSlot + ", isViewBind is true, isSlidingWindowBind is true";
                }
            }

            /* compiled from: PhotoPager.kt */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ d $photoSlot;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(d dVar) {
                    super(0);
                    this.$photoSlot = dVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onSlotConnectChanged] photoSlot=" + this.$photoSlot + ", isViewBind is false, isSlidingWindowBind is false";
                }
            }

            /* compiled from: PhotoPager.kt */
            /* loaded from: classes10.dex */
            public static final class c extends Lambda implements Function0<String> {
                final /* synthetic */ d $photoSlot;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(d dVar) {
                    super(0);
                    this.$photoSlot = dVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onSlotConnectChanged] photoSlot=" + this.$photoSlot + ", isViewBind is false, isSlidingWindowBind is true";
                }
            }

            /* compiled from: PhotoPager.kt */
            /* loaded from: classes10.dex */
            public static final class d extends Lambda implements Function2<Integer, tx0, Unit> {
                public static final d INSTANCE = new d();

                public d() {
                    super(2);
                }

                public final void invoke(int i, tx0 tx0) {
                    Intrinsics.checkNotNullParameter(tx0, "<anonymous parameter 1>");
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, tx0 tx0) {
                    invoke(num.intValue(), tx0);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PhotoPager photoPager) {
                super(4);
                this.this$0 = photoPager;
            }

            public final void invoke(int i, d dVar, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(dVar, "photoSlot");
                if (z && z2) {
                    if (n85.f7485a.c) {
                        n85.b("PhotoPager", new C0972a(dVar));
                    }
                    gwk gwk = dVar.e;
                    PhotoPager photoPager = this.this$0;
                    gwk.h = photoPager.n;
                    Function2<Integer, MotionEvent, Boolean> onTouchEventCallback = photoPager.getOnTouchEventCallback();
                    Intrinsics.checkNotNullParameter(onTouchEventCallback, "value");
                    gwk gwk2 = dVar.e;
                    gwk2.getClass();
                    Intrinsics.checkNotNullParameter(onTouchEventCallback, "<set-?>");
                    gwk2.d = onTouchEventCallback;
                    dVar.s(this.this$0.getPagerMotionCallback());
                    Function2<Integer, tx0, Unit> onSlotTransformUpdated = this.this$0.getOnSlotTransformUpdated();
                    Intrinsics.checkNotNullParameter(onSlotTransformUpdated, "<set-?>");
                    dVar.f = onSlotTransformUpdated;
                    Rect rect = this.this$0.b;
                    dVar.t(rect.left, rect.top, rect.right, rect.bottom);
                } else if (!z && !z2) {
                    if (n85.f7485a.c) {
                        n85.b("PhotoPager", new b(dVar));
                    }
                    cxk loadingStrategy = this.this$0.getLoadingStrategy();
                    Object obj = null;
                    c4o c4o = loadingStrategy instanceof c4o ? (c4o) loadingStrategy : null;
                    if (c4o != null) {
                        Intrinsics.checkNotNullParameter(dVar, "photoSlot");
                        if (n85.f7485a.c) {
                            n85.b("WindowLoadingStrategy", new d4o(i, dVar));
                        }
                        if (!dVar.t && !dVar.s) {
                            LinkedHashSet linkedHashSet = c4o.g;
                            Iterator it = linkedHashSet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (Intrinsics.areEqual(((r4o) next).e, dVar)) {
                                    obj = next;
                                    break;
                                }
                            }
                            r4o r4o = (r4o) obj;
                            if (r4o == null) {
                                n85.b("WindowLoadingStrategy", new f4o(i));
                                return;
                            }
                            ((Handler) c4o.h.getValue()).removeCallbacksAndMessages(Integer.valueOf(r4o.hashCode()));
                            linkedHashSet.remove(r4o);
                            c4o.n(i, r4o);
                        } else if (n85.f7485a.c) {
                            n85.b("WindowLoadingStrategy", e4o.INSTANCE);
                        }
                    }
                } else if (!z && z2) {
                    if (n85.f7485a.c) {
                        n85.b("PhotoPager", new c(dVar));
                    }
                    dVar.s(e8d.f3580a);
                    d dVar2 = d.INSTANCE;
                    Intrinsics.checkNotNullParameter(dVar2, "<set-?>");
                    dVar.f = dVar2;
                }
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, d dVar, Boolean bool, Boolean bool2) {
                invoke(num.intValue(), dVar, bool.booleanValue(), bool2.booleanValue());
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPager(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* access modifiers changed from: private */
    public final ViewPager getPager() {
        return (ViewPager) this.l.getValue();
    }

    /* access modifiers changed from: private */
    public final bwk getSlotFocusStrategy() {
        return (bwk) this.d.getValue();
    }

    /* access modifiers changed from: private */
    public final e getSlotScratch() {
        return (e) this.c.getValue();
    }

    public static RecyclerView j(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt != null && (childAt instanceof RecyclerView)) {
                return (RecyclerView) childAt;
            }
        }
        return null;
    }

    public static Constructor l(Class cls) {
        Class cls2 = Integer.TYPE;
        for (Class[] clsArr : CollectionsKt.listOf((Object[]) new Class[][]{new Class[]{Context.class, AttributeSet.class, cls2, cls2}, new Class[]{Context.class, AttributeSet.class, cls2}, new Class[]{Context.class, AttributeSet.class}})) {
            try {
                Result.Companion companion = Result.Companion;
                return cls.getConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                if (vp1.c(th) != null) {
                    String q2 = ArraysKt.q(clsArr, null, null, null, j.INSTANCE, 31);
                    n85.c("PhotoPager", "[findViewPagerConstructor] no match constructor found for [" + q2 + ']', null);
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(d.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.j.add(aVar);
        for (d dVar : CollectionsKt.filterNotNull(getSlotScratch().g.values())) {
            aVar.a(dVar.b, dVar.g, false, dVar.m);
        }
    }

    public final void f(d.AbstractC0976d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "listener");
        this.h.add(dVar);
        for (d dVar2 : CollectionsKt.filterNotNull(getSlotScratch().g.values())) {
            dVar.r(dVar2.b, dVar2.g, d.c.C0974c.b, dVar2.l);
        }
    }

    public final void g(ViewPager viewPager) {
        Unit unit;
        boolean z;
        int i2;
        RecyclerView j2 = j(viewPager);
        if (j2 != null) {
            boolean z2 = true;
            if (this.s == -1) {
                z = true;
                i2 = 0;
            } else {
                i2 = (getWidth() - this.s) / 2;
                z = false;
            }
            if (j2.getPaddingStart() == i2 && j2.getPaddingEnd() == i2) {
                z2 = false;
            }
            if (z2) {
                j2.setPaddingRelative(i2, j2.getPaddingTop(), i2, j2.getPaddingBottom());
                j2.setClipChildren(z);
                j2.setClipToPadding(z);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            n85.c("PhotoPager", "[adjustPagePadding] No RecyclerView found in children, please check invoking position", null);
        }
    }

    public final zmg getAdapter() {
        return this.m;
    }

    public final int getCurrentSelection() {
        return getPager().getCurrentItem();
    }

    public final Rect getCurrentSlotVisibleRect() {
        d dVar = getSlotScratch().g.get(Integer.valueOf(getCurrentSelection()));
        Rect rect = this.t;
        if (dVar != null) {
            Matrix matrix = dVar.f().getMatrix();
            Intrinsics.checkNotNullExpressionValue(matrix, "container.matrix");
            Intrinsics.checkNotNullParameter(matrix, "matrix");
            float width = (float) dVar.f().getWidth();
            float height = (float) dVar.f().getHeight();
            float[] fArr = {0.0f, 0.0f, width, 0.0f, 0.0f, height, width, height};
            matrix.mapPoints(fArr);
            Rect rect2 = new Rect((int) ((Number) ugc.c(Float.valueOf(fArr[0]), Float.valueOf(fArr[2]), Float.valueOf(fArr[4]), Float.valueOf(fArr[6]))).floatValue(), (int) ((Number) ugc.c(Float.valueOf(fArr[1]), Float.valueOf(fArr[3]), Float.valueOf(fArr[5]), Float.valueOf(fArr[7]))).floatValue(), (int) ((Number) ugc.b(Float.valueOf(fArr[0]), Float.valueOf(fArr[2]), Float.valueOf(fArr[4]), Float.valueOf(fArr[6]))).floatValue(), (int) ((Number) ugc.b(Float.valueOf(fArr[1]), Float.valueOf(fArr[3]), Float.valueOf(fArr[5]), Float.valueOf(fArr[7]))).floatValue());
            Rect rect3 = dVar.h;
            rect3.set(rect2);
            rect.set(rect3);
        } else {
            rect.setEmpty();
        }
        return rect;
    }

    public final boolean getHasPendingAdapterUpdates() {
        return getPager().j.hasPendingAdapterUpdates();
    }

    public final LifecycleOwner getHostLifecycle() {
        return this.u.f15175a;
    }

    public final cxk getLoadingStrategy() {
        return this.f15177a;
    }

    public final int getOffScreenPageLimit() {
        return getPager().getOffscreenPageLimit();
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super com.oplus.aiunit.vision.tx0, kotlin.Unit>, kotlin.jvm.functions.Function2<java.lang.Integer, com.oplus.aiunit.vision.tx0, kotlin.Unit> */
    public final Function2<Integer, tx0, Unit> getOnSlotTransformUpdated() {
        return this.r;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super android.view.MotionEvent, java.lang.Boolean>, kotlin.jvm.functions.Function2<java.lang.Integer, android.view.MotionEvent, java.lang.Boolean> */
    public final Function2<Integer, MotionEvent, Boolean> getOnTouchEventCallback() {
        return this.q;
    }

    public final int getPageWidth() {
        RecyclerView j2 = j(this);
        if (j2 != null) {
            return (j2.getWidth() - j2.getPaddingLeft()) - j2.getPaddingRight();
        }
        return -1;
    }

    public final kng getPagerMotionCallback() {
        return this.p;
    }

    public final int getScrollState() {
        return getPager().getScrollState();
    }

    public final void h() {
        ViewPager pager = getPager();
        synchronized (pager) {
            if (pager.j.getParent() != pager) {
                n85.f("ViewPager", "[disableItemAnimator] Skip, ViewPager initializing is not finished", null);
            } else if (pager.j.getItemAnimator() == null) {
                n85.f("ViewPager", "[disableItemAnimator] Skip, ItemAnimator is already disabled", null);
            } else {
                pager.u = pager.j.getItemAnimator();
                pager.j.setItemAnimator(null);
            }
        }
    }

    public final void i() {
        RecyclerView.ItemAnimator itemAnimator;
        ViewPager pager = getPager();
        synchronized (pager) {
            if (!(pager.u == null || pager.j.getItemAnimator() == (itemAnimator = pager.u))) {
                pager.j.setItemAnimator(itemAnimator);
                return;
            }
            n85.f("ViewPager", "[enableItemAnimator] Skip, ItemAnimator is not yet disabled", null);
        }
    }

    public final d k(int i2) {
        return getSlotScratch().g.get(Integer.valueOf(i2));
    }

    public final boolean m() {
        return getPager().r;
    }

    public final void n(ViewPager.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, Constants.METHOD_CALLBACK);
        getPager().c.f15222a.add(gVar);
    }

    public final void o(int i2, boolean z) {
        ViewPager pager = getPager();
        if (!pager.n.f7695a.m) {
            pager.h(i2, z, true);
            Unit unit = Unit.INSTANCE;
            getPager().addOnLayoutChangeListener(new p(this));
            n85.b("PhotoPager", new o(i2, this));
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager is fake dragging");
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        RecyclerView j2;
        g(getPager());
        if (z && (j2 = j(getPager())) != null) {
            j2.scrollToPosition(getCurrentSelection());
        }
        getPager().layout(0, 0, getPager().getMeasuredWidth(), getPager().getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        getPager().measure(i2, i3);
    }

    public final void p(int i2, int i3, int i4, int i5) {
        n85.b("PhotoPager", new q(i2, i3, i4, i5));
        Rect rect = this.b;
        if (rect.left == i2 && rect.top == i3 && rect.right == i4 && rect.bottom == i5) {
            n85.b("PhotoPager", r.INSTANCE);
            return;
        }
        rect.set(i2, i3, i4, i5);
        for (d dVar : getSlotScratch().g.values()) {
            dVar.t(i2, i3, i4, i5);
        }
    }

    public final void q(ViewPager.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, Constants.METHOD_CALLBACK);
        getPager().c.f15222a.remove(gVar);
    }

    public final void setAdapter(zmg zmg) {
        cng<dng> cng;
        cng<dng> cng2;
        synchronized (this) {
            if (!Intrinsics.areEqual(this.m, zmg)) {
                if (getHostLifecycle() == null) {
                    n85.c("PhotoPager", "hostLifecycle can't be null and should assign hostLifecycle before setup adapter", null);
                    Unit unit = Unit.INSTANCE;
                }
                zmg zmg2 = this.m;
                if (!(zmg2 == null || (cng2 = zmg2.f13059a) == null)) {
                    i iVar = this.o;
                    synchronized (cng2.f2912a) {
                        cng2.f2912a.remove(iVar);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                this.m = zmg;
                if (!(zmg == null || (cng = zmg.f13059a) == null)) {
                    i iVar2 = this.o;
                    synchronized (cng.f2912a) {
                        cng.f2912a.add(iVar2);
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
                this.f15177a.i(zmg != null ? zmg : yfj.f12543a, new f(), new g());
                Unit unit4 = Unit.INSTANCE;
            }
        }
    }

    public final void setHostLifecycle(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        ParasiticLifecycle parasiticLifecycle = this.u;
        if (!Intrinsics.areEqual(parasiticLifecycle.f15175a, lifecycleOwner)) {
            LifecycleOwner lifecycleOwner2 = parasiticLifecycle.f15175a;
            bte bte = parasiticLifecycle.d;
            if (!(lifecycleOwner2 == null || (lifecycle2 = lifecycleOwner2.getLifecycle()) == null)) {
                lifecycle2.removeObserver(bte);
            }
            if (!(lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null)) {
                lifecycle.addObserver(bte);
            }
            parasiticLifecycle.f15175a = lifecycleOwner;
        }
        if (getHostLifecycle() == null) {
            n85.c("PhotoPager", "hostLifecycle can't be null and should assign hostLifecycle before setup adapter", null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setLoadingStrategy(cxk cxk) {
        Intrinsics.checkNotNullParameter(cxk, "value");
        if (!Intrinsics.areEqual(this.f15177a, cxk)) {
            this.f15177a.detach();
            this.f15177a = cxk;
            bxk bxk = this.m;
            if (bxk == null) {
                bxk = yfj.f12543a;
            }
            cxk.i(bxk, new f(), new g());
        }
    }

    public final void setOffScreenPageLimit(int i2) {
        getPager().setOffscreenPageLimit(i2);
    }

    public final void setOnSlotTransformUpdated(Function2<? super Integer, ? super tx0, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.r = function2;
    }

    public final void setOnTouchEventCallback(Function2<? super Integer, ? super MotionEvent, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.q = function2;
    }

    public final void setPageWidth(int i2) {
        this.s = i2;
        g(getPager());
    }

    public final void setPagerMotionCallback(kng kng) {
        Intrinsics.checkNotNullParameter(kng, "<set-?>");
        this.p = kng;
    }

    public final void setSlotGestureEnabled(boolean z) {
        if (z != this.n) {
            this.n = z;
            for (d dVar : CollectionsKt.filterNotNull(getSlotScratch().g.values())) {
                dVar.e.h = this.n;
            }
        }
    }

    public final void setUserInputEnabled(boolean z) {
        getPager().setUserInputEnabled(z);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPager(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoPager(android.content.Context r10, android.util.AttributeSet r11, int r12, int r13) {
        /*
        // Method dump skipped, instructions count: 348
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.PhotoPager.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    public static /* synthetic */ void getOffScreenPageLimit$annotations() {
    }

    public static /* synthetic */ void getScrollState$annotations() {
    }
}
