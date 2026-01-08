package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.cdj;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.rqd;
import com.oplus.aiunit.vision.sqd;
import com.oplus.aiunit.vision.zl2;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailLayoutAdapter;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: OLiveThumbnailSeekBar.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\u00042\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\tR\u00020\n0\bJ\u0010\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0014\u0010\u0013\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u0016\u0010\u0015\u001a\u00020\u00042\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019J\b\u0010\u001c\u001a\u00020\u0006H\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002R\u0011\u0010!\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010$\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailSeekBar;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/sqd;", "listener", "", "setTrimPositionChangeListener", "Landroid/util/Size;", "getTrimViewSize", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailLayoutAdapter$CoverHolder;", "Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailLayoutAdapter;", "adapter", "setOLiveThumbnailAdapter", "Landroid/graphics/Bitmap;", "bitmap", "setCurrentSelectBitmap", "", "", "adsorbentLengthList", "setAdsorbentLengthList", "Lkotlin/Function0;", "setPlayListener", "", "isInvisible", "setPlayViewInvisible", "", "playPosPercent", "setPlayPosPercent", "getThumbnailLayoutSize", "", "getTrimValidContentWidth", "getSelectPosition", "()F", "selectPosition", "getHasInitPos", "()Z", "hasInitPos", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOLiveThumbnailSeekBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveThumbnailSeekBar.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailSeekBar\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,413:1\n283#2,2:414\n379#2,2:416\n*S KotlinDebug\n*F\n+ 1 OLiveThumbnailSeekBar.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailSeekBar\n*L\n391#1:414,2\n337#1:416,2\n*E\n"})
/* loaded from: classes10.dex */
public final class OLiveThumbnailSeekBar extends FrameLayout {
    public static final /* synthetic */ int h = 0;

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView f14911a;
    public final OLiveTrimView b;
    public final FrameLayout c;
    public long d;
    public long e;
    public long f;
    public Function0<Unit> g;

    /* compiled from: OLiveThumbnailSeekBar.kt */
    /* loaded from: classes10.dex */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f14912a;

        public a(Context context) {
            this.f14912a = context;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f14912a.getResources().getDimension(R$dimen.olive_edit_thumbnail_radius));
        }
    }

    /* compiled from: OLiveThumbnailSeekBar.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setCurrentSelectBitmap] init bitmap";
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveThumbnailSeekBar(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(OLiveThumbnailSeekBar oLiveThumbnailSeekBar, Function1 function1) {
        Intrinsics.checkNotNullParameter(oLiveThumbnailSeekBar, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        int width = oLiveThumbnailSeekBar.getThumbnailLayoutSize().getWidth() - (oLiveThumbnailSeekBar.b.getTrimHandleWidth() * 2);
        int dimensionPixelSize = oLiveThumbnailSeekBar.getResources().getDimensionPixelSize(R$dimen.olive_edit_thumbnail_view_size);
        double d = ((double) width) / ((double) dimensionPixelSize);
        int ceil = (int) Math.ceil(d);
        function1.invoke(Integer.valueOf(ceil));
        kg8.c("OLiveEditThumbnailLayout", 3, new rqd(width, dimensionPixelSize, d, ceil));
    }

    public static void b(com.oplus.gallery.photoeditor.editingvvm.olive.a aVar, OLiveThumbnailSeekBar oLiveThumbnailSeekBar, float f, Function1 function1) {
        int i;
        Intrinsics.checkNotNullParameter(aVar, "$editViewUIConfig");
        Intrinsics.checkNotNullParameter(oLiveThumbnailSeekBar, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$resultCallback");
        float f2 = aVar.a().f2741a;
        int dimensionPixelSize = oLiveThumbnailSeekBar.getResources().getDimensionPixelSize(R$dimen.olive_edit_sound_seekbar_gap);
        FrameLayout frameLayout = oLiveThumbnailSeekBar.c;
        int width = frameLayout.getWidth();
        int width2 = oLiveThumbnailSeekBar.getThumbnailLayoutSize().getWidth();
        OLiveTrimView oLiveTrimView = oLiveThumbnailSeekBar.b;
        int trimHandleWidth = (width2 - (oLiveTrimView.getTrimHandleWidth() * 2)) - oLiveTrimView.getSelectBoxWidth();
        float width3 = (((float) oLiveThumbnailSeekBar.getWidth()) - (((float) (width + (oLiveThumbnailSeekBar.getThumbnailLayoutSize().getWidth() + dimensionPixelSize))) * f2)) / ((float) 2);
        ViewGroup.LayoutParams layoutParams = oLiveThumbnailSeekBar.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            i = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            i = 0;
        }
        float f3 = width3 + ((float) i);
        float selectBoxWidth = ((((float) trimHandleWidth) * f) + ((float) (oLiveTrimView.getSelectBoxWidth() / 2)) + ((float) oLiveTrimView.getTrimHandleWidth()) + ((float) dimensionPixelSize) + ((float) frameLayout.getWidth())) * f2;
        float f4 = f3 + selectBoxWidth;
        function1.invoke(Integer.valueOf((int) f4));
        StringBuilder sb = new StringBuilder("calculationContentPercentWidth, oliveThumbnailLayoutWidth: ");
        sb.append(oLiveThumbnailSeekBar.getWidth());
        sb.append(", thumbnailContentWidth: ");
        sb.append(trimHandleWidth);
        sb.append(", leftParentMarginReal: ");
        zl2.a(sb, f3, ", scaledSelectContentPosition: ", selectBoxWidth, ", contentPercent: ");
        sb.append(f);
        sb.append(", result: ");
        sb.append(f4);
        kg8.e("OLiveEditThumbnailLayout", sb.toString(), null);
    }

    private final Size getThumbnailLayoutSize() {
        RecyclerView recyclerView = this.f14911a;
        return new Size(recyclerView.getWidth(), recyclerView.getHeight());
    }

    private final int getTrimValidContentWidth() {
        return this.b.getTrimValidSelectWidth();
    }

    public final void c(com.oplus.gallery.photoeditor.editingvvm.olive.a aVar, float f, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(aVar, "editViewUIConfig");
        Intrinsics.checkNotNullParameter(function1, "resultCallback");
        if (f < 0.0f) {
            kg8.K("OLiveEditThumbnailLayout", "[calculationContentPercentWidth] contentPercent is invalid. contentPercent = " + f, null);
            function1.invoke(0);
            return;
        }
        post(new Runnable(this, f, function1) { // from class: com.oplus.aiunit.vision.qqd
            public final /* synthetic */ OLiveThumbnailSeekBar b;
            public final /* synthetic */ float c;
            public final /* synthetic */ Function1 d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                OLiveThumbnailSeekBar.b(a.this, this.b, this.c, this.d);
            }
        });
    }

    public final void d(long j, long j2, long j3, long j4) {
        long j5;
        long j6;
        StringBuilder a2 = gq.a("setTrimInitPos totalLength = ", j, ", selectLength = ");
        a2.append(j2);
        ogc.b(a2, ", leftTrim = ", j3, ", rightTrim = ");
        a2.append(j4);
        a2.append(", selectLength = ");
        a2.append(j2);
        a2.append("， ");
        kg8.e("OLiveEditThumbnailLayout", a2.toString(), null);
        if (j > 0) {
            long coerceAtLeast = RangesKt.coerceAtLeast(j3, 0L);
            if (j4 <= 0) {
                j5 = j;
            } else {
                j5 = RangesKt.coerceAtMost(j4, j);
            }
            long coerceIn = RangesKt.coerceIn(j2, coerceAtLeast, j5);
            if (this.e == coerceAtLeast) {
                j6 = j5;
                if (this.f == j6 && this.d == j2) {
                    kg8.e("OLiveEditThumbnailLayout", "setTrimInitPos currentValue == value so return", null);
                    return;
                }
            } else {
                j6 = j5;
            }
            this.b.j(j, coerceAtLeast, j6, coerceIn);
            this.e = coerceAtLeast;
            this.f = j6;
            this.d = coerceIn;
        }
    }

    public final void e(cdj cdj) {
        boolean z;
        Number number;
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(cdj, "scale");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.olive_edit_thumbnail_container_height);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R$dimen.olive_edit_thumbnail_container_margin_bottom);
        if (cdj.b == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            number = Integer.valueOf(dimensionPixelSize2);
        } else {
            number = Float.valueOf(-((((float) 1) - cdj.f2741a) * ((float) dimensionPixelSize)));
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, number.intValue());
        }
    }

    public final void f(cdj cdj) {
        Intrinsics.checkNotNullParameter(cdj, "scale");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.olive_edit_thumbnail_container_height);
        setScaleX(cdj.f2741a);
        setScaleY(cdj.b);
        setTranslationY(-(((((float) 1) - cdj.f2741a) * ((float) dimensionPixelSize)) / ((float) 2)));
    }

    public final boolean getHasInitPos() {
        OLiveTrimView oLiveTrimView = this.b;
        if (!oLiveTrimView.getHasInitPos() || oLiveTrimView.getCurrentSelectBitmap() == null) {
            return false;
        }
        return true;
    }

    public final float getSelectPosition() {
        return this.b.getCurrentSelectPercent();
    }

    public final Size getTrimViewSize() {
        OLiveTrimView oLiveTrimView = this.b;
        return new Size(oLiveTrimView.getWidth(), oLiveTrimView.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        nl.f("onLayout changed = ", z, "OLiveEditThumbnailLayout", null);
        if (z) {
            this.e = 0;
            this.f = 0;
            this.d = 0;
        }
    }

    public final void setAdsorbentLengthList(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "adsorbentLengthList");
        this.b.setAdsorbentLengthList(list);
    }

    public final void setCurrentSelectBitmap(Bitmap bitmap) {
        OLiveTrimView oLiveTrimView = this.b;
        if (oLiveTrimView.getCurrentSelectBitmap() == null) {
            kg8.c("OLiveEditThumbnailLayout", 3, b.INSTANCE);
            Unit unit = Unit.INSTANCE;
        }
        oLiveTrimView.setCurrentSelectBitmap(bitmap);
    }

    public final void setOLiveThumbnailAdapter(RecyclerView.Adapter<OLiveThumbnailLayoutAdapter.CoverHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f14911a.setAdapter(adapter);
    }

    public final void setPlayListener(Function0<Unit> function0) {
        this.g = function0;
    }

    public final void setPlayPosPercent(float f) {
        this.b.setPlayPosPercent(f);
    }

    public final void setPlayViewInvisible(boolean z) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        this.c.setVisibility(i);
    }

    public final void setTrimPositionChangeListener(sqd sqd) {
        this.b.setPositionChangeListener(sqd);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveThumbnailSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveThumbnailSeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OLiveThumbnailSeekBar(android.content.Context r5, android.util.AttributeSet r6, int r7, int r8) {
        /*
            r4 = this;
            r0 = r8 & 2
            if (r0 == 0) goto L_0x0005
            r6 = 0
        L_0x0005:
            r8 = r8 & 4
            r0 = 0
            if (r8 == 0) goto L_0x000b
            r7 = r0
        L_0x000b:
            java.lang.String r8 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r8)
            r4.<init>(r5, r6, r7, r0)
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r5)
            int r7 = com.oplus.gallery.photoeditor.R$layout.olive_edit_thumbnail_layout
            r8 = 1
            android.view.View r6 = r6.inflate(r7, r4, r8)
            int r7 = com.oplus.gallery.photoeditor.R$id.olive_edit_olive_trimView
            android.view.View r7 = r6.findViewById(r7)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView r7 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView) r7
            r4.b = r7
            int r2 = com.oplus.gallery.photoeditor.R$id.olive_edit_olive_thumbnailView
            android.view.View r2 = r6.findViewById(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r4.f14911a = r2
            int r3 = com.oplus.gallery.photoeditor.R$id.olive_edit_play_view
            android.view.View r6 = r6.findViewById(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r4.c = r6
            int r1 = r7.getTrimHandleWidth()
            int r7 = r7.getTrimHandleWidth()
            r2.setPadding(r1, r0, r7, r0)
            r2.setClipToOutline(r8)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar$a r7 = new com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar$a
            r7.<init>(r5)
            r2.setOutlineProvider(r7)
            androidx.recyclerview.widget.LinearLayoutManager r7 = new androidx.recyclerview.widget.LinearLayoutManager
            r7.<init>(r5, r0, r0)
            r2.setLayoutManager(r7)
            r2.setEnabled(r0)
            r4.setLayoutDirection(r0)
            com.oplus.aiunit.vision.fkk r5 = new com.oplus.aiunit.vision.fkk
            r7 = 2
            r5.<init>(r4, r7)
            r6.setOnClickListener(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
