package com.oplus.gallery.photopagerindicator;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.cng;
import com.oplus.aiunit.vision.dng;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.ygj;
import com.oplus.aiunit.vision.z0b;
import com.oplus.aiunit.vision.zmg;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import com.oplus.gallery.photopagerindicator.a;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PhotoPagerIndicator.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u000489\u0003:R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R(\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@BX\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR>\u0010\u0017\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0006@BX\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR*\u0010&\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\u001f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010+\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00188\u0006@FX\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010*R*\u0010/\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00188\u0006@FX\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010*R*\u00107\u001a\u0002002\u0006\u0010\t\u001a\u0002008\u0006@FX\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006;"}, d2 = {"Lcom/oplus/gallery/photopagerindicator/PhotoPagerIndicator;", "Landroid/view/ViewGroup;", "Lcom/oplus/gallery/photopagerindicator/PhotoPagerIndicator$c;", "b", "Lkotlin/Lazy;", "getSpacesItemDecoration", "()Lcom/oplus/gallery/photopagerindicator/PhotoPagerIndicator$c;", "spacesItemDecoration", "Lcom/oplus/gallery/photopagerindicator/IndicatorInnerAdapter;", "value", "e", "Lcom/oplus/gallery/photopagerindicator/IndicatorInnerAdapter;", "setIndicatorInnerAdapter", "(Lcom/oplus/gallery/photopagerindicator/IndicatorInnerAdapter;)V", "indicatorInnerAdapter", "Lcom/oplus/gallery/photopagerindicator/a;", "Lcom/oplus/gallery/photopagerindicator/a$a;", "f", "Lcom/oplus/gallery/photopagerindicator/a;", "getAdapter", "()Lcom/oplus/gallery/photopagerindicator/a;", "setAdapter", "(Lcom/oplus/gallery/photopagerindicator/a;)V", "adapter", "", "<set-?>", "i", "I", "getCurrentItem", "()I", "currentItem", "Lcom/oplus/gallery/photopagerindicator/PhotoPagerIndicator$Orientation;", "j", "Lcom/oplus/gallery/photopagerindicator/PhotoPagerIndicator$Orientation;", "getOrientation", "()Lcom/oplus/gallery/photopagerindicator/PhotoPagerIndicator$Orientation;", "setOrientation", "(Lcom/oplus/gallery/photopagerindicator/PhotoPagerIndicator$Orientation;)V", "orientation", "k", "getItemWidth", "setItemWidth", "(I)V", "itemWidth", "l", "getItemSpacing", "setItemSpacing", "itemSpacing", "", "m", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getExtraFriction", "()F", "setExtraFriction", "(F)V", "extraFriction", ExifInterface.TAG_ORIENTATION, com.baidu.mapauto.auth.net.a.b, "c", "photopager_release"}, k = 1, mv = {1, 8, 0})
@ExperimentalUnsignedTypes
@SourceDebugExtension({"SMAP\nPhotoPagerIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerIndicator.kt\ncom/oplus/gallery/photopagerindicator/PhotoPagerIndicator\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n233#2,3:542\n1#3:545\n*S KotlinDebug\n*F\n+ 1 PhotoPagerIndicator.kt\ncom/oplus/gallery/photopagerindicator/PhotoPagerIndicator\n*L\n280#1:542,3\n*E\n"})
/* loaded from: classes10.dex */
public final class PhotoPagerIndicator extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayoutManager f15230a;
    public final Lazy b;
    public final z0b c;
    public PhotoPager d;
    public IndicatorInnerAdapter e;
    public a<? extends a.AbstractC0978a> f;
    public final d g;
    public final a h;
    public int i;
    public Orientation j;
    public int k;
    public int l;
    public float m;

    /* compiled from: PhotoPagerIndicator.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photopagerindicator/PhotoPagerIndicator$Orientation;", "", "value", "", "(Ljava/lang/String;II)V", "getValue$photopager_release", "()I", "HORIZONTAL", "VERTICAL", "photopager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public enum Orientation {
        HORIZONTAL(0),
        VERTICAL(1);
        
        private final int value;

        Orientation(int i) {
            this.value = i;
        }

        public final int getValue$photopager_release() {
            return this.value;
        }
    }

    /* compiled from: PhotoPagerIndicator.kt */
    /* loaded from: classes10.dex */
    public static final class a extends ViewPager.g {

        /* renamed from: a  reason: collision with root package name */
        public final ygj f15232a;
        public b b = b.SCROLL_FROM_NONE;

        public a(PhotoPagerIndicator$scrollEventListener$1 photoPagerIndicator$scrollEventListener$1, LinearSnapHelper linearSnapHelper) {
            Intrinsics.checkNotNullParameter(photoPagerIndicator$scrollEventListener$1, "scrollEventListener");
            Intrinsics.checkNotNullParameter(linearSnapHelper, "snapHelper");
            this.f15232a = photoPagerIndicator$scrollEventListener$1;
            photoPagerIndicator$scrollEventListener$1.e(new PhotoPagerIndicator$ScrollHelper$indicatorScrollListener$1(linearSnapHelper, this));
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void a(int i) {
            b bVar;
            if (i == 0) {
                bVar = b.SCROLL_FROM_NONE;
            } else if (i != 1) {
                bVar = this.b;
            } else {
                bVar = b.SCROLL_FROM_PAGER;
            }
            this.b = bVar;
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void b(int i, float f, int i2) {
            ygj ygj = this.f15232a;
            ygj.b(i);
            if (this.b != b.SCROLL_FROM_INDICATOR) {
                ygj.d(f, i);
            }
        }
    }

    /* compiled from: PhotoPagerIndicator.kt */
    /* loaded from: classes10.dex */
    public enum b {
        SCROLL_FROM_PAGER,
        SCROLL_FROM_INDICATOR,
        SCROLL_FROM_NONE
    }

    /* compiled from: PhotoPagerIndicator.kt */
    /* loaded from: classes10.dex */
    public static final class c extends RecyclerView.ItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        public final LinearLayoutManager f15233a;
        public int b;

        public c(LinearLayoutManager linearLayoutManager, int i) {
            Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
            this.f15233a = linearLayoutManager;
            this.b = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
            Intrinsics.checkNotNullParameter(rect, "outRect");
            Intrinsics.checkNotNullParameter(recyclerView, "parent");
            if (this.f15233a.getOrientation() == 0) {
                rect.right = this.b;
            } else {
                rect.bottom = this.b;
            }
        }
    }

    /* compiled from: PhotoPagerIndicator.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<c> {
        final /* synthetic */ PhotoPagerIndicator this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoPagerIndicator photoPagerIndicator) {
            super(0);
            this.this$0 = photoPagerIndicator;
        }

        @Override // kotlin.jvm.functions.Function0
        public final c invoke() {
            PhotoPagerIndicator photoPagerIndicator = this.this$0;
            return new c(photoPagerIndicator.f15230a, photoPagerIndicator.getItemSpacing());
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPagerIndicator(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final c getSpacesItemDecoration() {
        return (c) this.b.getValue();
    }

    private final void setIndicatorInnerAdapter(IndicatorInnerAdapter indicatorInnerAdapter) {
        if (!Intrinsics.areEqual(this.e, indicatorInnerAdapter)) {
            this.e = indicatorInnerAdapter;
            this.c.setAdapter(indicatorInnerAdapter);
        }
    }

    public final void a(PhotoPager photoPager) {
        cng<dng> cng;
        cng<dng> cng2;
        PhotoPager photoPager2 = this.d;
        d dVar = this.g;
        a aVar = this.h;
        if (photoPager2 != null) {
            zmg adapter = photoPager2.getAdapter();
            if (!(adapter == null || (cng2 = adapter.f13059a) == null)) {
                synchronized (cng2.f2912a) {
                    cng2.f2912a.remove(dVar);
                    Unit unit = Unit.INSTANCE;
                }
            }
            photoPager2.q(aVar);
        }
        this.d = photoPager;
        if (photoPager != null) {
            zmg adapter2 = photoPager.getAdapter();
            if (!(adapter2 == null || (cng = adapter2.f13059a) == null)) {
                synchronized (cng.f2912a) {
                    cng.f2912a.add(dVar);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            photoPager.n(aVar);
        }
        n85.a("PhotoPagerIndicator", "[bindPhotoPager] pager: " + photoPager);
    }

    public final a<? extends a.AbstractC0978a> getAdapter() {
        return this.f;
    }

    public final int getCurrentItem() {
        return this.i;
    }

    public final float getExtraFriction() {
        return this.m;
    }

    public final int getItemSpacing() {
        return this.l;
    }

    public final int getItemWidth() {
        return this.k;
    }

    public final Orientation getOrientation() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        Orientation orientation = this.j;
        Orientation orientation2 = Orientation.HORIZONTAL;
        z0b z0b = this.c;
        if (orientation == orientation2) {
            i6 = (z0b.getMeasuredWidth() - this.k) / 2;
            i5 = i6 - this.l;
            z0b.setPadding(i6, 0, i5, 0);
        } else {
            i6 = (z0b.getMeasuredHeight() - this.k) / 2;
            i5 = i6 - this.l;
            z0b.setPadding(0, i6, 0, i5);
        }
        n85.a("PhotoPagerIndicator", "[adjustPagePadding] paddingStart: " + i6 + ", paddingEnd: " + i5);
        if (z) {
            z0b.scrollToPosition(this.i);
        }
        z0b.layout(getPaddingLeft(), getPaddingTop(), z0b.getMeasuredWidth() + getPaddingLeft(), z0b.getMeasuredHeight() + getPaddingTop());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c.measure(i, i2);
    }

    public final void setAdapter(a<? extends a.AbstractC0978a> aVar) {
        Unit unit;
        if (!Intrinsics.areEqual(this.f, aVar)) {
            this.f = aVar;
            if (aVar != null) {
                setIndicatorInnerAdapter(new IndicatorInnerAdapter(aVar));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                setIndicatorInnerAdapter(null);
            }
        }
    }

    public final void setExtraFriction(float f) {
        boolean z;
        if (f == this.m) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            z0b z0b = this.c;
            z0b.getClass();
            float coerceAtLeast = RangesKt.coerceAtLeast(f, 0.0f);
            z0b.f12788a = coerceAtLeast;
            this.m = coerceAtLeast;
            n85.a("PhotoPagerIndicator", "[extraFriction.set] extraFriction: " + f);
        }
    }

    public final void setItemSpacing(int i) {
        if (i >= 0 && this.l != i) {
            this.l = i;
            c spacesItemDecoration = getSpacesItemDecoration();
            z0b z0b = this.c;
            z0b.removeItemDecoration(spacesItemDecoration);
            getSpacesItemDecoration().b = i;
            z0b.addItemDecoration(getSpacesItemDecoration());
            requestLayout();
            n85.a("PhotoPagerIndicator", "[itemSpacing.set] itemSpacing: " + i);
        }
    }

    public final void setItemWidth(int i) {
        if (i > 0 && this.k != i) {
            this.k = i;
            requestLayout();
            n85.a("PhotoPagerIndicator", "[itemWidth.set] itemWidth: " + i);
        }
    }

    public final void setOrientation(Orientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "value");
        if (this.j != orientation) {
            this.j = orientation;
            this.f15230a.setOrientation(orientation.getValue$photopager_release());
            n85.a("PhotoPagerIndicator", "[orientation.set] orientation: " + orientation);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPagerIndicator(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoPagerIndicator(android.content.Context r6, android.util.AttributeSet r7, int r8, int r9) {
        /*
            r5 = this;
            r0 = r9 & 2
            if (r0 == 0) goto L_0x0005
            r7 = 0
        L_0x0005:
            r9 = r9 & 4
            r0 = 0
            if (r9 == 0) goto L_0x000b
            r8 = r0
        L_0x000b:
            java.lang.String r9 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r9)
            r5.<init>(r6, r7, r8, r0)
            androidx.recyclerview.widget.LinearSnapHelper r9 = new androidx.recyclerview.widget.LinearSnapHelper
            r9.<init>()
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.<init>(r6, r0, r0)
            r5.f15230a = r1
            com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$e r2 = new com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$e
            r2.<init>(r5)
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2)
            r5.b = r2
            com.oplus.aiunit.vision.z0b r2 = new com.oplus.aiunit.vision.z0b
            r2.<init>(r6, r7)
            int r3 = androidx.core.view.ViewCompat.generateViewId()
            r2.setId(r3)
            android.view.ViewGroup$LayoutParams r3 = new android.view.ViewGroup$LayoutParams
            r4 = -1
            r3.<init>(r4, r4)
            r5.addView(r2, r3)
            r2.setLayoutManager(r1)
            r2.setClipToPadding(r0)
            r9.attachToRecyclerView(r2)
            r5.c = r2
            com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$d r1 = new com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$d
            r1.<init>(r5)
            r5.g = r1
            com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$scrollEventListener$1 r1 = new com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$scrollEventListener$1
            r1.<init>(r6, r5)
            com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$a r2 = new com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$a
            r2.<init>(r1, r9)
            r5.h = r2
            com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$Orientation r9 = com.oplus.gallery.photopagerindicator.PhotoPagerIndicator.Orientation.HORIZONTAL
            r5.j = r9
            if (r7 == 0) goto L_0x0099
            int[] r9 = com.oplus.gallery.photopager.R$styleable.PhotoPagerIndicator
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r9, r8, r0)
            java.lang.String r7 = "context.obtainStyledAttr…defStyleRes\n            )"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            int r7 = com.oplus.gallery.photopager.R$styleable.PhotoPagerIndicator_itemWidth
            android.content.res.Resources r8 = r5.getResources()
            int r9 = com.oplus.gallery.photopager.R$dimen.photoview__indicator_default_item_width
            int r8 = r8.getDimensionPixelSize(r9)
            int r7 = r6.getDimensionPixelSize(r7, r8)
            r5.setItemWidth(r7)
            int r7 = com.oplus.gallery.photopager.R$styleable.PhotoPagerIndicator_itemSpacing
            android.content.res.Resources r8 = r5.getResources()
            int r9 = com.oplus.gallery.photopager.R$dimen.photoview__indicator_default_item_spacing
            int r8 = r8.getDimensionPixelSize(r9)
            int r7 = r6.getDimensionPixelOffset(r7, r8)
            r5.setItemSpacing(r7)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r6.recycle()
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopagerindicator.PhotoPagerIndicator.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* compiled from: PhotoPagerIndicator.kt */
    /* loaded from: classes10.dex */
    public static final class d implements dng {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoPagerIndicator f15234a;

        public d(PhotoPagerIndicator photoPagerIndicator) {
            this.f15234a = photoPagerIndicator;
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void a(int i) {
            IndicatorInnerAdapter indicatorInnerAdapter = this.f15234a.e;
            if (indicatorInnerAdapter != null) {
                indicatorInnerAdapter.notifyItemChanged(i);
            }
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void b(int i, int i2) {
            IndicatorInnerAdapter indicatorInnerAdapter = this.f15234a.e;
            if (indicatorInnerAdapter != null) {
                indicatorInnerAdapter.notifyItemRangeChanged(i, i2);
            }
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void c(int i, int i2) {
            IndicatorInnerAdapter indicatorInnerAdapter = this.f15234a.e;
            if (indicatorInnerAdapter != null) {
                indicatorInnerAdapter.notifyItemMoved(i, i2);
            }
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void d(int i) {
            IndicatorInnerAdapter indicatorInnerAdapter = this.f15234a.e;
            if (indicatorInnerAdapter != null) {
                indicatorInnerAdapter.notifyItemRangeChanged(i, 1);
            }
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void e(int i, int i2) {
            IndicatorInnerAdapter indicatorInnerAdapter = this.f15234a.e;
            if (indicatorInnerAdapter != null) {
                indicatorInnerAdapter.notifyItemRangeRemoved(i, i2);
            }
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void f(int i, int i2) {
            IndicatorInnerAdapter indicatorInnerAdapter = this.f15234a.e;
            if (indicatorInnerAdapter != null) {
                indicatorInnerAdapter.notifyItemRangeInserted(i, i2);
            }
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void g() {
            IndicatorInnerAdapter indicatorInnerAdapter = this.f15234a.e;
            if (indicatorInnerAdapter != null) {
                indicatorInnerAdapter.notifyDataSetChanged();
            }
        }

        @Override // com.oplus.aiunit.vision.dng
        public final void h() {
        }
    }
}
