package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tnj;
import com.oplus.aiunit.vision.unj;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SectionSeekBarTextLayout.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001R6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/SectionSeekBarTextLayout;", "Landroid/widget/LinearLayout;", "", "", "value", com.baidu.mapauto.auth.net.a.b, "Ljava/util/List;", "getTextList", "()Ljava/util/List;", "setTextList", "(Ljava/util/List;)V", "textList", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSectionSeekBarTextLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionSeekBarTextLayout.kt\ncom/oplus/gallery/videoeditorpage/widget/SectionSeekBarTextLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
/* loaded from: classes11.dex */
public final class SectionSeekBarTextLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public List<String> f15899a;
    public boolean b;
    public final LayoutInflater c;
    public final float d;

    /* compiled from: SectionSeekBarTextLayout.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTextLayout] no need update weight";
        }
    }

    /* compiled from: SectionSeekBarTextLayout.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTextLayout] width is not ready";
        }
    }

    /* compiled from: SectionSeekBarTextLayout.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $alignment;
        final /* synthetic */ float $weight;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, int i) {
            super(0);
            this.$weight = f;
            this.$alignment = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "weight: " + this.$weight + ", alignment: " + this.$alignment;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SectionSeekBarTextLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        LinearLayout.LayoutParams layoutParams;
        Pair pair;
        if (!this.b) {
            kg8.H("SectionSeekBarTextLayout", 3, a.INSTANCE);
        } else if (getWidth() <= 0) {
            kg8.H("SectionSeekBarTextLayout", 3, b.INSTANCE);
        } else {
            this.b = false;
            float f = (float) 2;
            float f2 = this.d;
            float width = ((((float) getWidth()) - (f2 * f)) / ((float) getChildCount())) - ((float) 1);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                LinearLayout.LayoutParams layoutParams3 = null;
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                } else {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    float f3 = (width / f) + f2;
                    if (i == 0) {
                        pair = new Pair(Float.valueOf(f3), 5);
                    } else if (i == getChildCount() - 1) {
                        pair = new Pair(Float.valueOf(f3), 6);
                    } else {
                        pair = new Pair(Float.valueOf(width), 4);
                    }
                    float floatValue = ((Number) pair.component1()).floatValue();
                    int intValue = ((Number) pair.component2()).intValue();
                    kg8.c("SectionSeekBarTextLayout", 3, new c(floatValue, intValue));
                    layoutParams.width = 0;
                    layoutParams.weight = floatValue;
                    childAt.setTextAlignment(intValue);
                    layoutParams3 = layoutParams;
                }
                childAt.setLayoutParams(layoutParams3);
            }
        }
    }

    public final List<String> getTextList() {
        return this.f15899a;
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }

    public final void setTextList(List<String> list) {
        int childCount;
        View view;
        Intrinsics.checkNotNullParameter(list, "value");
        this.f15899a = list;
        int size = list.size();
        kg8.c("SectionSeekBarTextLayout", 3, new tnj(this, size));
        if (getChildCount() > size) {
            int childCount2 = getChildCount() - size;
            if (childCount2 > 0) {
                for (int i = 0; i < childCount2; i++) {
                    if (getChildCount() <= 0) {
                        view = null;
                    } else {
                        view = getChildAt(getChildCount() - 1);
                    }
                    if (view != null) {
                        removeView(view);
                    }
                }
            }
        } else if (getChildCount() < size && (childCount = size - getChildCount()) > 0) {
            for (int i2 = 0; i2 < childCount; i2++) {
                this.c.inflate(R$layout.videoeditor_save_resolution_textbar_text, (ViewGroup) this, true);
            }
        }
        ArrayList arrayList = new ArrayList(list);
        int childCount3 = getChildCount();
        int i3 = 0;
        while (true) {
            if (i3 >= childCount3) {
                break;
            } else if (arrayList.size() <= 0) {
                kg8.s("SectionSeekBarTextLayout", 3, null, new unj(arrayList), 4);
                break;
            } else {
                View childAt = getChildAt(i3);
                if (childAt instanceof SuitableSizeG2TextView) {
                    ((SuitableSizeG2TextView) childAt).setText((CharSequence) arrayList.get(0));
                    arrayList.remove(0);
                }
                i3++;
            }
        }
        this.b = true;
        a();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SectionSeekBarTextLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SectionSeekBarTextLayout(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SectionSeekBarTextLayout(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            r1.f15899a = r3
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            java.lang.String r3 = "from(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r1.c = r2
            android.content.res.Resources r2 = r1.getResources()
            int r3 = com.oplus.gallery.videoeditorpage.R$dimen.videoeditor_save_resolution_seek_bar_side_point_offset
            float r2 = r2.getDimension(r3)
            r1.d = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.SectionSeekBarTextLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
