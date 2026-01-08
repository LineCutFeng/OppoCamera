package com.oplus.gallery.videoeditorpage.video.business.sort;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.aiunit.vision.d1l;
import com.oplus.aiunit.vision.e1l;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.uc3;
import com.oplus.aiunit.vision.wv5;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.yd4;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortIconView;
import com.oplus.gallery.videoeditorpage.widget.SuitableSizeG2TextView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSortItemView.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0007\u001a\u00020\u0006R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001b\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001d\u0010\u0017R\u001b\u0010!\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010\u0017R\u001b\u0010%\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010\u0010\u001a\u0004\b(\u0010)R\u001b\u0010-\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b+\u0010\u0010\u001a\u0004\b,\u0010)R\u001b\u00102\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u0010\u0010\u001a\u0004\b0\u00101R\u001d\u00107\u001a\u0004\u0018\u0001038BX\u0002¢\u0006\f\n\u0004\b4\u0010\u0010\u001a\u0004\b5\u00106R$\u0010>\u001a\u0002082\u0006\u00109\u001a\u0002088\u0006@BX.¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/sort/EditorSortItemView;", "Landroid/widget/FrameLayout;", "", "selected", "", "setSelected", "", "getCurrentIndex", com.baidu.mapauto.auth.net.a.b, "Z", "isNeedDrawTimelineAxis", "()Z", "setNeedDrawTimelineAxis", "(Z)V", "Landroid/graphics/Paint;", "b", "Lkotlin/Lazy;", "getTimelinePaint", "()Landroid/graphics/Paint;", "timelinePaint", "", "c", "getTimelineAxisWidth", "()F", "timelineAxisWidth", "d", "getTimelineAxisRadius", "timelineAxisRadius", "e", "getTimelineAxisFillRadius", "timelineAxisFillRadius", "f", "getTimelineAxisBorder", "timelineAxisBorder", "g", "getTimelineAxisBorderColor", "()I", "timelineAxisBorderColor", "Lcom/oplus/gallery/videoeditorpage/widget/SuitableSizeG2TextView;", "h", "getIndexTextView", "()Lcom/oplus/gallery/videoeditorpage/widget/SuitableSizeG2TextView;", "indexTextView", "i", "getTimeTextView", "timeTextView", "Lcom/oplus/gallery/videoeditorpage/video/business/sort/EditorSortIconView;", "j", "getThumbnailView", "()Lcom/oplus/gallery/videoeditorpage/video/business/sort/EditorSortIconView;", "thumbnailView", "Landroid/graphics/drawable/Drawable;", "l", "getBgDrawable", "()Landroid/graphics/drawable/Drawable;", "bgDrawable", "Lcom/oplus/aiunit/vision/uc3;", "<set-?>", "p", "Lcom/oplus/aiunit/vision/uc3;", "getData", "()Lcom/oplus/aiunit/vision/uc3;", "data", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorSortItemView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15793a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public RectF m;
    public long n;
    public long o;
    public uc3 p;

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorSortItemView f15794a;

        public a(EditorSortItemView editorSortItemView) {
            this.f15794a = editorSortItemView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            EditorSortItemView editorSortItemView = this.f15794a;
            float timelineAxisBorder = 0.0f - editorSortItemView.getTimelineAxisBorder();
            editorSortItemView.m = new RectF(timelineAxisBorder, 0.0f, editorSortItemView.getTimelineAxisWidth() + timelineAxisBorder, (float) editorSortItemView.getHeight());
            editorSortItemView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Drawable> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return AppCompatResources.getDrawable(this.$context, R$drawable.videoeditor_sort_item_foreground);
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<SuitableSizeG2TextView> {
        final /* synthetic */ EditorSortItemView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorSortItemView editorSortItemView) {
            super(0);
            this.this$0 = editorSortItemView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SuitableSizeG2TextView invoke() {
            return (SuitableSizeG2TextView) this.this$0.findViewById(R$id.indexTextView);
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ EditorSortItemView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorSortItemView editorSortItemView) {
            super(0);
            this.this$0 = editorSortItemView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (this.this$0.getLayoutDirection() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<EditorSortIconView> {
        final /* synthetic */ EditorSortItemView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditorSortItemView editorSortItemView) {
            super(0);
            this.this$0 = editorSortItemView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorSortIconView invoke() {
            return (EditorSortIconView) this.this$0.findViewById(R$id.thumbnailView);
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<SuitableSizeG2TextView> {
        final /* synthetic */ EditorSortItemView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(EditorSortItemView editorSortItemView) {
            super(0);
            this.this$0 = editorSortItemView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SuitableSizeG2TextView invoke() {
            return (SuitableSizeG2TextView) this.this$0.findViewById(R$id.timeTextView);
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.videoeditor_sort_timeline_axis_border_width));
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getColor(R$color.videoeditor_sort_timeline_axis_border_color));
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.videoeditor_sort_timeline_axis_fill_radius));
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.videoeditor_sort_timeline_axis_radius));
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.videoeditor_sort_timeline_axis_width));
        }
    }

    /* compiled from: EditorSortItemView.kt */
    /* loaded from: classes11.dex */
    public static final class l extends Lambda implements Function0<Paint> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            return paint;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorSortItemView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Drawable getBgDrawable() {
        return (Drawable) this.l.getValue();
    }

    private final SuitableSizeG2TextView getIndexTextView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SuitableSizeG2TextView) value;
    }

    private final EditorSortIconView getThumbnailView() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EditorSortIconView) value;
    }

    private final SuitableSizeG2TextView getTimeTextView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SuitableSizeG2TextView) value;
    }

    /* access modifiers changed from: private */
    public final float getTimelineAxisBorder() {
        return ((Number) this.f.getValue()).floatValue();
    }

    private final int getTimelineAxisBorderColor() {
        return ((Number) this.g.getValue()).intValue();
    }

    private final float getTimelineAxisFillRadius() {
        return ((Number) this.e.getValue()).floatValue();
    }

    private final float getTimelineAxisRadius() {
        return ((Number) this.d.getValue()).floatValue();
    }

    /* access modifiers changed from: private */
    public final float getTimelineAxisWidth() {
        return ((Number) this.c.getValue()).floatValue();
    }

    private final Paint getTimelinePaint() {
        return (Paint) this.b.getValue();
    }

    public final void c(uc3 uc3, int i2) {
        boolean z;
        Bitmap bitmap;
        Long l2;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(uc3, "data");
        this.p = uc3;
        d(i2);
        getTimeTextView().setText(uc3.d);
        EditorSortIconView thumbnailView = getThumbnailView();
        String str = uc3.f10748a;
        Intrinsics.checkNotNullExpressionValue(str, "getClipFilePath(...)");
        long j2 = uc3.c;
        thumbnailView.getClass();
        Intrinsics.checkNotNullParameter(str, "mediaPath");
        thumbnailView.b = i2;
        EditorSortIconView.a aVar = thumbnailView.f15791a;
        if (aVar == null || aVar.f15792a != j2) {
            z = false;
        } else {
            z = true;
        }
        if (!z || !Intrinsics.areEqual(thumbnailView.c, str) || thumbnailView.getDrawable() == null) {
            thumbnailView.setImageDrawable(null);
            thumbnailView.f15791a = null;
            thumbnailView.c = str;
            xmm xmm = xmm.f12190a;
            Intrinsics.checkNotNullParameter(str, "mediaPath");
            Bitmap bitmap2 = xmm.h.get(new Triple(Integer.valueOf(i2), str, Long.valueOf(j2)));
            if (bitmap2 != null) {
                thumbnailView.setImageBitmap(bitmap2);
                StringBuilder sb = new StringBuilder("[setThumbnail] TrackHelper.firstThumbnail: clipIndex = ");
                sb.append(i2);
                sb.append(", path = ");
                t58.c(sb, str, "EditorSortIconView", 3);
                return;
            }
            a aVar2 = new a(thumbnailView, i2, str, j2);
            Intrinsics.checkNotNullParameter(str, "mediaPath");
            Intrinsics.checkNotNullParameter(aVar2, "bitmapCallback");
            if (d1l.f3085a == null) {
                d1l.b = new d1l.b();
                NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
                d1l.f3085a = nvsIconGenerator;
                nvsIconGenerator.setIconCallback(d1l.b);
                kg8.b("SortBitmapGeneratorManager", 3, "[getIconGenerator] create new generator");
            }
            NvsIconGenerator nvsIconGenerator2 = d1l.f3085a;
            if (nvsIconGenerator2 != null) {
                bitmap = nvsIconGenerator2.getIconFromCache(str, j2, 1);
            } else {
                bitmap = null;
            }
            kg8.b("SortBitmapGeneratorManager", 3, "[getIconGenerator] reuse generator for: " + str + " position " + j2);
            NvsIconGenerator nvsIconGenerator3 = d1l.f3085a;
            if (nvsIconGenerator3 != null) {
                l2 = Long.valueOf(nvsIconGenerator3.getIcon(str, j2, 1));
            } else {
                l2 = null;
            }
            if (l2 != null) {
                l2.longValue();
                d1l.b bVar = d1l.b;
                if (!(bVar == null || (arrayList = bVar.f3087a) == null)) {
                    arrayList.add(new d1l.a(l2, aVar2));
                }
            }
            Pair pair = new Pair(bitmap, l2);
            Bitmap bitmap3 = (Bitmap) pair.component1();
            Long l3 = (Long) pair.component2();
            if (bitmap3 != null) {
                thumbnailView.setImageBitmap(bitmap3);
                kg8.b("EditorSortIconView", 3, "[setThumbnail] fromCache: clipIndex = " + i2 + ", task = " + thumbnailView.f15791a + ", path = " + str);
            }
            thumbnailView.f15791a = new EditorSortIconView.a(j2, l3);
        }
    }

    public final void d(int i2) {
        getIndexTextView().setText(String.valueOf(i2 + 1));
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (isSelected() && this.f15793a) {
            RectF rectF = new RectF(this.m);
            rectF.top -= getTimelineAxisBorder();
            rectF.bottom += getTimelineAxisBorder();
            Lazy lazy = this.k;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                rectF.left = ((float) canvas.getWidth()) - rectF.left;
                rectF.right = ((float) canvas.getWidth()) - rectF.right;
            }
            getTimelinePaint().setColor(getTimelineAxisBorderColor());
            canvas.drawRoundRect(rectF, getTimelineAxisRadius(), getTimelineAxisRadius(), getTimelinePaint());
            RectF rectF2 = new RectF(this.m);
            rectF2.left += getTimelineAxisBorder();
            rectF2.right -= getTimelineAxisBorder();
            if (((Boolean) lazy.getValue()).booleanValue()) {
                rectF2.left = ((float) canvas.getWidth()) - rectF2.left;
                rectF2.right = ((float) canvas.getWidth()) - rectF2.right;
            }
            getTimelinePaint().setColor(-1);
            canvas.drawRoundRect(rectF2, getTimelineAxisFillRadius(), getTimelineAxisFillRadius(), getTimelinePaint());
            wv5.a(canvas, getBgDrawable(), (float) getWidth(), (float) getHeight(), 0.0f, DrawType.CENTER_CROP);
        }
    }

    public final void e(long j2) {
        boolean z;
        long j3 = this.o + getData().b;
        long j4 = this.o;
        if (j4 > j2 || j2 > j3) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float width = (((float) (j2 - j4)) / ((float) getData().b)) * ((float) getWidth());
            this.m.left = width - (getTimelineAxisWidth() / 2.0f);
            if (this.m.left < 0.0f - getTimelineAxisBorder()) {
                this.m.left = 0.0f - getTimelineAxisBorder();
            } else if (this.m.left + getTimelineAxisWidth() > ((float) getWidth()) + getTimelineAxisBorder()) {
                this.m.left = (((float) getWidth()) + getTimelineAxisBorder()) - getTimelineAxisWidth();
            }
            RectF rectF = this.m;
            rectF.right = rectF.left + getTimelineAxisWidth();
            invalidate();
            return;
        }
        StringBuilder a2 = gq.a("[updatePlaybackProgress] position out of size.position = ", j2, ", start = ");
        a2.append(this.n);
        ogc.b(a2, ", end = ", j3, ", index = ");
        a2.append(getCurrentIndex());
        kg8.l("EditorSortItemView", 3, a2.toString(), null);
    }

    public final void f() {
        Long l2;
        ArrayList arrayList;
        EditorSortIconView thumbnailView = getThumbnailView();
        kg8.b("EditorSortIconView", 3, "[viewRecycled] clipIndex = " + thumbnailView.b + " , task = " + thumbnailView.f15791a);
        EditorSortIconView.a aVar = thumbnailView.f15791a;
        if (!(aVar == null || (l2 = aVar.b) == null)) {
            long longValue = l2.longValue();
            d1l.b bVar = d1l.b;
            if (!(bVar == null || (arrayList = bVar.f3087a) == null)) {
                arrayList.removeIf(new yd4(new e1l(longValue), 1));
            }
        }
        thumbnailView.c = "";
        thumbnailView.b = 0;
    }

    public final int getCurrentIndex() {
        return Integer.parseInt(getIndexTextView().getText().toString()) - 1;
    }

    public final uc3 getData() {
        uc3 uc3 = this.p;
        if (uc3 != null) {
            return uc3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("data");
        return null;
    }

    public final void setNeedDrawTimelineAxis(boolean z) {
        this.f15793a = z;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        this.m.left = 0.0f - getTimelineAxisBorder();
        RectF rectF = this.m;
        rectF.right = rectF.left + getTimelineAxisWidth();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorSortItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorSortItemView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EditorSortItemView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$l r3 = com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView.l.INSTANCE
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.b = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$k r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$k
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.c = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$j r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$j
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.d = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$i r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$i
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.e = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$g r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$g
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.f = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$h r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$h
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.g = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$c r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$c
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.h = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$f r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$f
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.i = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$e r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$e
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.j = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$d r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$d
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.k = r3
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$b r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$b
            r3.<init>(r2)
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r3)
            r1.l = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r1.m = r2
            android.view.ViewTreeObserver r2 = r1.getViewTreeObserver()
            com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$a r3 = new com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView$a
            r3.<init>(r1)
            r2.addOnGlobalLayoutListener(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
