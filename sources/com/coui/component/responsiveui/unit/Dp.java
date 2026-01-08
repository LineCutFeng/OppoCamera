package com.coui.component.responsiveui.unit;

import android.content.Context;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.j61;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Dp.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0002J\u0011\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002J\u0011\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002J\u0011\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/coui/component/responsiveui/unit/Dp;", "", "Landroid/content/Context;", "context", "", "toPixel", "other", "", "compareTo", "plus", "minus", TtmlNode.TAG_DIV, "", "equals", "hashCode", "", "toString", a.b, Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getValue", "()F", "value", "<init>", "(F)V", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class Dp {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final float f1351a;

    /* compiled from: Dp.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/coui/component/responsiveui/unit/Dp$Companion;", "", "()V", "pixel2Dp", "Lcom/coui/component/responsiveui/unit/Dp;", "context", "Landroid/content/Context;", "pixel", "", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Dp pixel2Dp(Context context, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            return DpKt.pixel2Dp(i, context);
        }

        public Companion() {
        }
    }

    public Dp(float f) {
        this.f1351a = f;
    }

    public final int compareTo(Dp dp) {
        Intrinsics.checkNotNullParameter(dp, "other");
        return Float.compare(this.f1351a, dp.f1351a);
    }

    public final Dp div(Dp dp) {
        Intrinsics.checkNotNullParameter(dp, "other");
        return new Dp(this.f1351a / dp.f1351a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Dp.class == obj.getClass() && Float.compare(this.f1351a, ((Dp) obj).f1351a) == 0) {
            return true;
        }
        return false;
    }

    public final float getValue() {
        return this.f1351a;
    }

    public int hashCode() {
        return Float.hashCode(this.f1351a);
    }

    public final Dp minus(Dp dp) {
        Intrinsics.checkNotNullParameter(dp, "other");
        return new Dp(this.f1351a - dp.f1351a);
    }

    public final Dp plus(Dp dp) {
        Intrinsics.checkNotNullParameter(dp, "other");
        return new Dp(this.f1351a + dp.f1351a);
    }

    public final float toPixel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.f1351a * context.getResources().getDisplayMetrics().density;
    }

    public String toString() {
        return j61.a(new StringBuilder(), this.f1351a, " dp");
    }
}
