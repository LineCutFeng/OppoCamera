package com.oplus.gallery.photo_page.widget.autostepsize;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u61;
import com.oplus.gallery.photo_page.R$styleable;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: AutoStepSizeFrameLayout.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0004\u000b\fR*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@GX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/autostepsize/AutoStepSizeFrameLayout;", "Landroid/widget/FrameLayout;", "", "value", com.baidu.mapauto.auth.net.a.b, "I", "getConstraintConfigId", "()I", "setConstraintConfigId", "(I)V", "constraintConfigId", "b", "c", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAutoStepSizeFrameLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoStepSizeFrameLayout.kt\ncom/oplus/gallery/photo_page/widget/autostepsize/AutoStepSizeFrameLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1#2:360\n*E\n"})
/* loaded from: classes8.dex */
public class AutoStepSizeFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public int f14655a;
    public final ArrayList b;

    /* compiled from: AutoStepSizeFrameLayout.kt */
    @SourceDebugExtension({"SMAP\nAutoStepSizeFrameLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoStepSizeFrameLayout.kt\ncom/oplus/gallery/photo_page/widget/autostepsize/AutoStepSizeFrameLayout$SizeConfigurationParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1#2:360\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b {
        public static a a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AutoStepSizeFrameLayoutConfig);
            a aVar = new a(obtainStyledAttributes.getDimensionPixelSize(R$styleable.AutoStepSizeFrameLayoutConfig_smallestWidth, 0), obtainStyledAttributes.getInteger(R$styleable.AutoStepSizeFrameLayoutConfig_columnTotalCount, 0), obtainStyledAttributes.getInteger(R$styleable.AutoStepSizeFrameLayoutConfig_columnContentCount, 0), obtainStyledAttributes.getDimensionPixelSize(R$styleable.AutoStepSizeFrameLayoutConfig_paddingHorizontal, 0), obtainStyledAttributes.getDimensionPixelSize(R$styleable.AutoStepSizeFrameLayoutConfig_gapHorizontal, 0), obtainStyledAttributes.getDimensionPixelSize(R$styleable.AutoStepSizeFrameLayoutConfig_smallestHeight, 0), obtainStyledAttributes.getInteger(R$styleable.AutoStepSizeFrameLayoutConfig_rowTotalCount, 0), obtainStyledAttributes.getInteger(R$styleable.AutoStepSizeFrameLayoutConfig_rowContentCount, 0), obtainStyledAttributes.getDimensionPixelSize(R$styleable.AutoStepSizeFrameLayoutConfig_paddingVertical, 0), obtainStyledAttributes.getDimensionPixelSize(R$styleable.AutoStepSizeFrameLayoutConfig_gapVertical, 0));
            obtainStyledAttributes.recycle();
            return aVar;
        }
    }

    /* compiled from: AutoStepSizeFrameLayout.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f14657a;
        public final int b;

        public c(int i, int i2) {
            this.f14657a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f14657a == (cVar = (c) obj).f14657a && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f14657a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SuitableMeasureSpec(widthMeasureSpec=");
            sb.append(this.f14657a);
            sb.append(", heightMeasureSpec=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoStepSizeFrameLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: finally extract failed */
    public final void a() {
        ArrayList arrayList = this.b;
        arrayList.clear();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = this.f14655a;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList2 = new ArrayList();
        if (i != 0) {
            XmlResourceParser xml = context.getResources().getXml(i);
            try {
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                while (true) {
                    int next = xml.next();
                    if (next == 1) {
                        break;
                    } else if (next == 2 && Intrinsics.areEqual(xml.getName(), MapController.ITEM_LAYER_TAG)) {
                        Intrinsics.checkNotNull(asAttributeSet);
                        arrayList2.add(b.a(context, asAttributeSet));
                    }
                }
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(xml, null);
                CollectionsKt.sort(arrayList2);
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
        arrayList.addAll(arrayList2);
    }

    public final int getConstraintConfigId() {
        return this.f14655a;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        c cVar;
        Object obj;
        int i3;
        int i4;
        boolean z;
        super.onMeasure(i, i2);
        ArrayList arrayList = this.b;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int measuredWidth = getMeasuredWidth();
        int mode3 = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode3 == Integer.MIN_VALUE) {
            measuredWidth = Math.max(size, measuredWidth);
        } else if (mode3 == 1073741824) {
            measuredWidth = Math.max(size, measuredWidth);
        }
        int measuredHeight = getMeasuredHeight();
        int mode4 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode4 == Integer.MIN_VALUE) {
            measuredHeight = Math.max(size2, measuredHeight);
        } else if (mode4 == 1073741824) {
            measuredHeight = Math.max(size2, measuredHeight);
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            cVar = null;
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            a aVar = (a) obj;
            if (measuredWidth < aVar.f14656a || measuredHeight < aVar.f) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        a aVar2 = (a) obj;
        if (aVar2 != null) {
            int i5 = aVar2.b;
            if (i5 <= 0) {
                i3 = measuredWidth;
            } else {
                int i6 = aVar2.e;
                i3 = RangesKt.coerceIn((int) (((((double) ((measuredWidth - (aVar2.d * 2)) + i6)) / ((double) i5)) * ((double) aVar2.c)) - ((double) i6)), 0, measuredWidth);
            }
            int i7 = aVar2.g;
            if (i7 <= 0) {
                i4 = measuredHeight;
            } else {
                int i8 = aVar2.j;
                i4 = RangesKt.coerceIn((int) (((((double) ((measuredHeight - (aVar2.i * 2)) + i8)) / ((double) i7)) * ((double) aVar2.h)) - ((double) i8)), 0, measuredHeight);
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, mode);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, mode2);
            StringBuilder a2 = bl2.a("width: ", measuredWidth, " -> ", i3, ", height: ");
            u61.b(a2, measuredHeight, " -> ", i4, ", config: ");
            a2.append(aVar2);
            kg8.e("AutoStepSizeFrameLayout", a2.toString(), null);
            cVar = new c(makeMeasureSpec, makeMeasureSpec2);
        }
        if (cVar != null) {
            super.onMeasure(cVar.f14657a, cVar.b);
        }
    }

    @MainThread
    public final void setConstraintConfigId(int i) {
        if (this.f14655a != i) {
            this.f14655a = i;
            a();
            requestLayout();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoStepSizeFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoStepSizeFrameLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AutoStepSizeFrameLayout(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 2
            if (r0 == 0) goto L_0x0005
            r4 = 0
        L_0x0005:
            r6 = r6 & 4
            r0 = 0
            if (r6 == 0) goto L_0x000b
            r5 = r0
        L_0x000b:
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            r2.<init>(r3, r4, r5, r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r2.b = r5
            int[] r5 = com.oplus.gallery.photo_page.R$styleable.AutoStepSizeFrameLayout
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r4 = com.oplus.gallery.photo_page.R$styleable.AutoStepSizeFrameLayout_constraintConfig
            java.lang.String r5 = r3.getString(r4)
            if (r5 == 0) goto L_0x003d
            int r6 = r5.hashCode()
            r1 = 48
            if (r6 == r1) goto L_0x0034
            goto L_0x003d
        L_0x0034:
            java.lang.String r6 = "0"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x003d
            goto L_0x0043
        L_0x003d:
            int r5 = com.oplus.gallery.photo_page.R$xml.foundation_autostepsizeframelayout_config
            int r0 = r3.getResourceId(r4, r5)
        L_0x0043:
            r2.setConstraintConfigId(r0)
            r3.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.widget.autostepsize.AutoStepSizeFrameLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* compiled from: AutoStepSizeFrameLayout.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public static final class a implements Comparable<a> {

        /* renamed from: a  reason: collision with root package name */
        public final int f14656a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;

        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f14656a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
            this.j = i10;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            Intrinsics.checkNotNullParameter(aVar2, "other");
            int i = aVar2.f14656a;
            int i2 = this.f14656a;
            if (i2 >= i) {
                int i3 = aVar2.f;
                if (i2 <= i3) {
                    int i4 = this.f;
                    if (i4 >= i3) {
                        if (i4 <= i3) {
                            return 0;
                        }
                    }
                }
                return 1;
            }
            return -1;
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14656a == (aVar = (a) obj).f14656a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && this.i == aVar.i && this.j == aVar.j) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            return Integer.hashCode(this.j) + l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f14656a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        }

        @Override // java.lang.Object
        public final String toString() {
            StringBuilder sb = new StringBuilder("SizeConfiguration(smallestWidth=");
            sb.append(this.f14656a);
            sb.append(", columnTotalCount=");
            sb.append(this.b);
            sb.append(", columnContentCount=");
            sb.append(this.c);
            sb.append(", paddingHorizontal=");
            sb.append(this.d);
            sb.append(", gapHorizontal=");
            sb.append(this.e);
            sb.append(", smallestHeight=");
            sb.append(this.f);
            sb.append(", rowTotalCount=");
            sb.append(this.g);
            sb.append(", rowContentCount=");
            sb.append(this.h);
            sb.append(", paddingVertical=");
            sb.append(this.i);
            sb.append(", gapVertical=");
            return kj1.a(sb, this.j, ')');
        }

        public a() {
            this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        }
    }
}
