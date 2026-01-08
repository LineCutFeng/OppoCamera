package com.oplus.gallery.business_lib.timeline.draw;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.icu.text.DateFormat;
import android.icu.text.SimpleDateFormat;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import android.util.Size;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.c2n;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.glb;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.ocm;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.w65;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.foundation.util.collections.ConcurrentExtraMap;
import com.support.appcompat.R$color;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;

/* compiled from: TimelineImmersiveDrawer.kt */
@SourceDebugExtension({"SMAP\nTimelineImmersiveDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineImmersiveDrawer.kt\ncom/oplus/gallery/business_lib/timeline/draw/TimelineImmersiveDrawer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,344:1\n1#2:345\n1855#3,2:346\n819#3:348\n847#3,2:349\n1855#3,2:351\n*S KotlinDebug\n*F\n+ 1 TimelineImmersiveDrawer.kt\ncom/oplus/gallery/business_lib/timeline/draw/TimelineImmersiveDrawer\n*L\n138#1:346,2\n268#1:348\n268#1:349,2\n282#1:351,2\n*E\n"})
/* loaded from: classes8.dex */
public final class TimelineImmersiveDrawer extends BaseDecorationDrawer<ocm> {
    public static final /* synthetic */ int w = 0;
    public glb k;
    public final Lazy l;
    public final Lazy o;
    public final Lazy p;
    public final Paint r;
    public final Lazy s;
    public int t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy m = LazyKt.lazy(j.INSTANCE);
    public final Lazy n = LazyKt.lazy(f.INSTANCE);
    public final Lazy q = LazyKt.lazy(new g(this));

    /* compiled from: TimelineImmersiveDrawer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/draw/TimelineImmersiveDrawer$AlphaForegroundColorSpan;", "Landroid/text/style/ForegroundColorSpan;", "color", "", "(Lcom/oplus/gallery/business_lib/timeline/draw/TimelineImmersiveDrawer;I)V", "alpha", "changeColor", "setAlpha", "", "alphaProcess", "", "updateDrawState", "textPaint", "Landroid/text/TextPaint;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public final class AlphaForegroundColorSpan extends ForegroundColorSpan {
        private int alpha;
        private int changeColor;
        private final int color;

        public AlphaForegroundColorSpan(int i) {
            super(i);
            this.color = i;
            this.alpha = Color.alpha(i);
            this.changeColor = i;
        }

        public final void setAlpha(float f) {
            this.changeColor = Color.argb((int) (((float) this.alpha) * f), Color.red(this.color), Color.green(this.color), Color.blue(this.color));
        }

        @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            textPaint.setColor(this.changeColor);
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* compiled from: TimelineImmersiveDrawer.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.draw.TimelineImmersiveDrawer$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0673a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f13646a;

            static {
                int[] iArr = new int[TimeNodeType.values().length];
                try {
                    iArr[TimeNodeType.YEAR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TimeNodeType.MONTH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f13646a = iArr;
            }
        }

        @JvmStatic
        public static boolean a(gam gam, glb glb, boolean z) {
            boolean z2;
            Intrinsics.checkNotNullParameter(gam, "timeNode");
            Intrinsics.checkNotNullParameter(glb, "config");
            int i = C0673a.f13646a[glb.e.ordinal()];
            if (i == 1 ? w65.k(gam.e) <= glb.b * 3 : i != 2 || w65.k(gam.e) <= glb.b * 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 || z) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13647a;

        static {
            int[] iArr = new int[TimeNodeType.values().length];
            try {
                iArr[TimeNodeType.YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeNodeType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13647a = iArr;
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (COUIDarkModeUtil.isNightMode(this.$context)) {
                i = this.$context.getColor(R$color.coui_color_label_secondary_dark);
            } else {
                i = this.$context.getColor(R$color.coui_color_label_secondary);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelOffset(R$dimen.base_timeline_immersive_time_title_padding_start_end));
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelOffset(R$dimen.base_timeline_immersive_time_title_radius));
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Typeface> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return (Typeface) c2n.f.getValue();
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineImmersiveDrawer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TimelineImmersiveDrawer timelineImmersiveDrawer) {
            super(0);
            this.this$0 = timelineImmersiveDrawer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.k.j);
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (COUIDarkModeUtil.isNightMode(this.$context)) {
                i = this.$context.getColor(R$color.coui_color_primary_neutral_dark);
            } else {
                i = this.$context.getColor(R$color.coui_color_primary_neutral);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.base_timeline_time_title_text_size));
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Typeface> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return c2n.b();
        }
    }

    /* compiled from: TimelineImmersiveDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_start));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineImmersiveDrawer(Context context, glb glb) {
        super(context, glb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        this.k = glb;
        this.l = LazyKt.lazy(new k(context));
        this.o = LazyKt.lazy(new i(context));
        this.p = LazyKt.lazy(new h(context));
        Paint paint = new Paint();
        paint.setColor(context.getResources().getColor(com.oplus.gallery.basebiz.R$color.base_timeline_title_backgound, null));
        paint.setStyle(Paint.Style.FILL);
        this.r = paint;
        this.s = LazyKt.lazy(new e(context));
        this.u = LazyKt.lazy(new d(context));
        this.v = LazyKt.lazy(new c(context));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.gam, com.oplus.aiunit.vision.is1] */
    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer
    public final void n(gam gam, ocm ocm) {
        boolean z;
        CharSequence charSequence;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ocm ocm2 = ocm;
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(ocm2, "nodeDecoration");
        if ((ocm2.f || ocm2.g != m() || ConcurrentExtraMap.getCharSequence$default(gam.n, "timeTitle", null, 2, null) == null) && a.a(gam, this.k, ocm2.m)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ocm2.f = false;
            ocm2.g = m();
            Rect rect = ocm2.c;
            int width = rect.width() - r();
            long j2 = gam.c;
            int i2 = b.f13647a[this.k.e.ordinal()];
            Lazy lazy = this.p;
            Lazy lazy2 = this.n;
            ConcurrentExtraMap concurrentExtraMap = gam.n;
            if (i2 == 1) {
                Date date = new Date(j2);
                Locale locale = Locale.getDefault();
                uam.k kVar = uam.f10726a;
                if (locale.getLanguage().equals("zh")) {
                    str = new SimpleDateFormat("yyyy 年", Locale.CHINA).format(date);
                    Intrinsics.checkNotNull(str);
                } else {
                    str = uam.w(date);
                    Intrinsics.checkNotNull(str);
                }
                SpannableString spannableString = new SpannableString(str);
                AlphaForegroundColorSpan alphaForegroundColorSpan = new AlphaForegroundColorSpan(((Number) lazy.getValue()).intValue());
                spannableString.setSpan(alphaForegroundColorSpan, 0, str.length(), 33);
                spannableString.setSpan(new TypefaceSpan((Typeface) lazy2.getValue()), 0, str.length(), 33);
                concurrentExtraMap.put("timeTitleColorSpan", CollectionsKt.listOf(alphaForegroundColorSpan));
                charSequence = spannableString;
            } else if (i2 != 2) {
                charSequence = "";
            } else {
                Date date2 = new Date(j2);
                uam.k kVar2 = uam.f10726a;
                String format = DateFormat.getInstanceForSkeleton("yMMM").format(date2);
                Intrinsics.checkNotNullExpressionValue(format, "getYearMonthDate(...)");
                if (Locale.getDefault().getLanguage().equals("zh")) {
                    str3 = new SimpleDateFormat("yyyy 年", Locale.CHINA).format(date2);
                    Intrinsics.checkNotNullExpressionValue(str3, "getChinaTimeString(...)");
                    str2 = format;
                    str4 = new SimpleDateFormat("M 月", Locale.CHINA).format(date2);
                    Intrinsics.checkNotNullExpressionValue(str4, "getChinaTimeString(...)");
                } else {
                    str2 = format;
                    str3 = uam.w(date2);
                    Intrinsics.checkNotNullExpressionValue(str3, "getYearDate(...)");
                    str4 = DateFormat.getInstanceForSkeleton("MMM").format(date2);
                    Intrinsics.checkNotNullExpressionValue(str4, "getMDate(...)");
                }
                if (Locale.getDefault().getLanguage().equals("zh")) {
                    str5 = mu4.b(str3, ' ', str4);
                } else {
                    str5 = str2;
                }
                int i3 = StringsKt__StringsKt.indexOf$default((CharSequence) str5, str3, 0, false, 6, (Object) null);
                int length = str3.length() + i3;
                ArrayList arrayList = new ArrayList();
                for (Object obj : CollectionsKt.listOf((Object[]) new IntRange[]{new IntRange(0, i3), new IntRange(length, str5.length())})) {
                    if (!w65.j((IntRange) obj)) {
                        arrayList.add(obj);
                    }
                }
                SpannableString spannableString2 = new SpannableString(str5);
                if (i3 != -1) {
                    ArrayList arrayList2 = new ArrayList();
                    AlphaForegroundColorSpan alphaForegroundColorSpan2 = new AlphaForegroundColorSpan(((Number) this.v.getValue()).intValue());
                    spannableString2.setSpan(alphaForegroundColorSpan2, i3, length, 17);
                    arrayList2.add(alphaForegroundColorSpan2);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        IntRange intRange = (IntRange) it.next();
                        if (!w65.j(intRange)) {
                            AlphaForegroundColorSpan alphaForegroundColorSpan3 = new AlphaForegroundColorSpan(((Number) lazy.getValue()).intValue());
                            spannableString2.setSpan(alphaForegroundColorSpan3, intRange.getFirst(), intRange.getLast(), 17);
                            spannableString2.setSpan(new TypefaceSpan((Typeface) lazy2.getValue()), intRange.getFirst(), intRange.getLast(), 17);
                            arrayList2.add(alphaForegroundColorSpan3);
                            it = it;
                        }
                    }
                    concurrentExtraMap.put("timeTitleColorSpan", CollectionsKt.toList(arrayList2));
                }
                charSequence = spannableString2;
            }
            concurrentExtraMap.putCharSequence("timeTitle", charSequence);
            String obj2 = charSequence.toString();
            l().setTypeface((Typeface) lazy2.getValue());
            TextPaint l = l();
            Lazy lazy3 = this.o;
            l.setTextSize(((Number) lazy3.getValue()).floatValue());
            this.t = width;
            int width2 = rect.width();
            Lazy lazy4 = this.q;
            int intValue = ((Number) lazy4.getValue()).intValue() / 2;
            StringBuilder a2 = d61.a(obj2, Soundex.SILENT_MARKER);
            a2.append(((Number) lazy3.getValue()).floatValue());
            String sb = a2.toString();
            Intrinsics.checkNotNullParameter(sb, "key");
            Lazy<ConcurrentHashMap<String, Size>> lazy5 = BaseDecorationDrawer.j;
            Size size = lazy5.getValue().get(sb);
            if (size == null) {
                size = new Size((int) l().measureText(obj2), (int) (l().descent() - l().ascent()));
                Intrinsics.checkNotNullParameter(sb, "key");
                Intrinsics.checkNotNullParameter(size, "size");
                lazy5.getValue().put(sb, size);
            }
            int width3 = size.getWidth();
            int height = size.getHeight() / 2;
            boolean z2 = ocm2.g;
            Rect rect2 = ocm2.d;
            if (z2) {
                int r = width2 - r();
                rect2.right = r;
                rect2.left = (r - width3) - (q() * 2);
            } else {
                int r2 = r();
                rect2.left = r2;
                rect2.right = (q() * 2) + r2 + width3;
            }
            rect2.top = 0;
            rect2.bottom = ((Number) lazy4.getValue()).intValue();
            boolean z3 = ocm2.g;
            Rect rect3 = ocm2.e;
            if (z3) {
                int r3 = (width2 - r()) - q();
                rect3.right = r3;
                rect3.left = r3 - width3;
            } else {
                int q = q() + r();
                rect3.left = q;
                rect3.right = q + width3;
            }
            rect3.top = intValue - height;
            rect3.bottom = intValue + height;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.graphics.Canvas, com.oplus.aiunit.vision.gam, com.oplus.aiunit.vision.is1, float] */
    @Override // com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer
    public final void o(Canvas canvas, gam gam, ocm ocm, float f2) {
        boolean z;
        List list;
        ocm ocm2 = ocm;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        Intrinsics.checkNotNullParameter(ocm2, "nodeDecoration");
        List<AlphaForegroundColorSpan> list2 = null;
        CharSequence charSequence$default = ConcurrentExtraMap.getCharSequence$default(gam.n, "timeTitle", null, 2, null);
        if (a.a(gam, this.k, ocm2.m)) {
            boolean z2 = false;
            if (charSequence$default == null || charSequence$default.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                float f3 = ocm2.l * f2;
                Rect rect = ocm2.d;
                if (!rect.isEmpty()) {
                    if (rect.left <= rect.right && rect.top <= rect.bottom) {
                        z2 = true;
                    }
                    if (z2) {
                        float intValue = (float) ((Number) this.s.getValue()).intValue();
                        RectF rectF = new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
                        rectF.offset(0.0f, (float) ocm2.k);
                        Paint paint = this.r;
                        paint.setAlpha((int) (f3 * ((float) 255)));
                        canvas.drawRoundRect(rectF, intValue, intValue, paint);
                    }
                }
                float f4 = ocm2.l * f2;
                Object obj = gam.n.get((Object) "timeTitleColorSpan");
                if (obj instanceof List) {
                    list = (List) obj;
                } else {
                    list = null;
                }
                if (list != null) {
                    if (true ^ list.isEmpty()) {
                        list2 = list;
                    }
                    if (list2 != null) {
                        for (AlphaForegroundColorSpan alphaForegroundColorSpan : list2) {
                            alphaForegroundColorSpan.setAlpha(f4);
                        }
                    }
                }
                BaseDecorationDrawer.h(this, canvas, ocm2.e, ocm2.k, BaseDecorationDrawer.j(this, charSequence$default, this.t, ((Number) this.o.getValue()).floatValue(), (Typeface) this.m.getValue(), ((Number) this.p.getValue()).intValue()), f2 * ocm2.l, 4);
            }
        }
    }

    public final int q() {
        return ((Number) this.u.getValue()).intValue();
    }

    public final int r() {
        return ((Number) this.l.getValue()).intValue();
    }
}
