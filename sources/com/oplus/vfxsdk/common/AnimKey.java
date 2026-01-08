package com.oplus.vfxsdk.common;

import android.animation.TimeInterpolator;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.oca;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.ym4;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b8\u00109J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0005HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003Jg\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\rHÆ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001aHÖ\u0001J\u0013\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010\u0010\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010 \u001a\u0004\b#\u0010\"\"\u0004\b$\u0010%R\u001a\u0010\u0011\u001a\u00020\u00058\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b'\u0010(R\"\u0010\u0012\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010%R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0015\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010,\u001a\u0004\b/\u0010.R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010&\u001a\u0004\b0\u0010(\"\u0004\b1\u00102R$\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/oplus/vfxsdk/common/AnimKey;", "Lcom/oplus/aiunit/vision/oca;", "", "component1", "component2", "", "component3", "component4", "component5", "", "component6", "component7", "component8", "Landroid/animation/TimeInterpolator;", "component9", "time", "value", "type", "cacheValue", "ipol", "bezier", "spring", "expr", "interpolator", "copy", "toString", "", "hashCode", "", "other", "", "equals", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getTime", "()F", "getValue", "setValue", "(F)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getCacheValue", "setCacheValue", "getIpol", "[F", "getBezier", "()[F", "getSpring", "getExpr", "setExpr", "(Ljava/lang/String;)V", "Landroid/animation/TimeInterpolator;", "getInterpolator", "()Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "<init>", "(FFLjava/lang/String;FLjava/lang/String;[F[FLjava/lang/String;Landroid/animation/TimeInterpolator;)V", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AnimKey implements oca {
    private final float[] bezier;
    private float cacheValue;
    private String expr;
    private TimeInterpolator interpolator;
    private final String ipol;
    private final float[] spring;
    private final float time;
    private final String type;
    private float value;

    public AnimKey(float f, float f2, String str, float f3, String str2, float[] fArr, float[] fArr2, String str3, TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "ipol");
        Intrinsics.checkNotNullParameter(fArr, "bezier");
        Intrinsics.checkNotNullParameter(fArr2, "spring");
        this.time = f;
        this.value = f2;
        this.type = str;
        this.cacheValue = f3;
        this.ipol = str2;
        this.bezier = fArr;
        this.spring = fArr2;
        this.expr = str3;
        this.interpolator = timeInterpolator;
    }

    public final float component1() {
        return this.time;
    }

    public final float component2() {
        return this.value;
    }

    public final String component3() {
        return this.type;
    }

    public final float component4() {
        return this.cacheValue;
    }

    public final String component5() {
        return this.ipol;
    }

    public final float[] component6() {
        return this.bezier;
    }

    public final float[] component7() {
        return this.spring;
    }

    public final String component8() {
        return this.expr;
    }

    public final TimeInterpolator component9() {
        return this.interpolator;
    }

    public final AnimKey copy(float f, float f2, String str, float f3, String str2, float[] fArr, float[] fArr2, String str3, TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "ipol");
        Intrinsics.checkNotNullParameter(fArr, "bezier");
        Intrinsics.checkNotNullParameter(fArr2, "spring");
        return new AnimKey(f, f2, str, f3, str2, fArr, fArr2, str3, timeInterpolator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimKey)) {
            return false;
        }
        AnimKey animKey = (AnimKey) obj;
        if (Float.compare(this.time, animKey.time) == 0 && Float.compare(this.value, animKey.value) == 0 && Intrinsics.areEqual(this.type, animKey.type) && Float.compare(this.cacheValue, animKey.cacheValue) == 0 && Intrinsics.areEqual(this.ipol, animKey.ipol) && Intrinsics.areEqual(this.bezier, animKey.bezier) && Intrinsics.areEqual(this.spring, animKey.spring) && Intrinsics.areEqual(this.expr, animKey.expr) && Intrinsics.areEqual(this.interpolator, animKey.interpolator)) {
            return true;
        }
        return false;
    }

    public final float[] getBezier() {
        return this.bezier;
    }

    @Override // com.oplus.aiunit.vision.oca
    public float getCacheValue() {
        return this.cacheValue;
    }

    public final String getExpr() {
        return this.expr;
    }

    public final TimeInterpolator getInterpolator() {
        return this.interpolator;
    }

    public final String getIpol() {
        return this.ipol;
    }

    public final float[] getSpring() {
        return this.spring;
    }

    @Override // com.oplus.aiunit.vision.oca
    public float getTime() {
        return this.time;
    }

    public String getType() {
        return this.type;
    }

    @Override // com.oplus.aiunit.vision.oca
    public float getValue() {
        return this.value;
    }

    public int hashCode() {
        int i;
        int a2 = ij8.a(this.spring, ij8.a(this.bezier, nl.b(this.ipol, ym4.a(this.cacheValue, nl.b(this.type, ym4.a(this.value, Float.hashCode(this.time) * 31, 31), 31), 31), 31), 31), 31);
        String str = this.expr;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (a2 + i) * 31;
        TimeInterpolator timeInterpolator = this.interpolator;
        if (timeInterpolator != null) {
            i2 = timeInterpolator.hashCode();
        }
        return i3 + i2;
    }

    @Override // com.oplus.aiunit.vision.oca
    public void setCacheValue(float f) {
        this.cacheValue = f;
    }

    public final void setExpr(String str) {
        this.expr = str;
    }

    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.interpolator = timeInterpolator;
    }

    @Override // com.oplus.aiunit.vision.oca
    public void setValue(float f) {
        this.value = f;
    }

    public String toString() {
        float f = this.time;
        float f2 = this.value;
        String str = this.type;
        float f3 = this.cacheValue;
        String str2 = this.ipol;
        String arrays = Arrays.toString(this.bezier);
        String arrays2 = Arrays.toString(this.spring);
        String str3 = this.expr;
        TimeInterpolator timeInterpolator = this.interpolator;
        StringBuilder a2 = d0f.a("AnimKey(time=", f, ", value=", f2, ", type=");
        a2.append(str);
        a2.append(", cacheValue=");
        a2.append(f3);
        a2.append(", ipol=");
        ydo.a(a2, str2, ", bezier=", arrays, ", spring=");
        ydo.a(a2, arrays2, ", expr=", str3, ", interpolator=");
        a2.append(timeInterpolator);
        a2.append(")");
        return a2.toString();
    }

    public /* synthetic */ AnimKey(float f, float f2, String str, float f3, String str2, float[] fArr, float[] fArr2, String str3, TimeInterpolator timeInterpolator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, str, f3, str2, fArr, fArr2, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : timeInterpolator);
    }
}
