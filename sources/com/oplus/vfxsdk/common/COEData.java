package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.ui2;
import com.oplus.aiunit.vision.xr4;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b%\b\b\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0007\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012&\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0012¢\u0006\u0004\bD\u0010EJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\t\u001a\u00020\u0007HÆ\u0003J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003J)\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0012HÆ\u0003J\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00072\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u001a\u001a\u00020\u000e2(\b\u0002\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0012HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010(\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\"\u0010\u0017\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010/\u001a\u0004\b4\u00101\"\u0004\b5\u00103R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u00106\u001a\u0004\b7\u0010\r\"\u0004\b8\u00109R\"\u0010\u001a\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>RB\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/oplus/vfxsdk/common/COEData;", "", "", "component1", "", "component2", "component3", "", "component4", "component5", "", "Lcom/oplus/vfxsdk/common/Layer;", "component6", "()[Lcom/oplus/vfxsdk/common/Layer;", "Lcom/oplus/aiunit/vision/ui2;", "component7", "Ljava/util/HashMap;", "Lcom/oplus/vfxsdk/common/AnimatorValue;", "Lkotlin/collections/HashMap;", "component8", "name", "v", "mV", "cT", "cV", "layers", "expressions", "animParams", "copy", "(Ljava/lang/String;IIJJ[Lcom/oplus/vfxsdk/common/Layer;Lcom/oplus/aiunit/vision/ui2;Ljava/util/HashMap;)Lcom/oplus/vfxsdk/common/COEData;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "I", "getV", "()I", "setV", "(I)V", "getMV", "setMV", "J", "getCT", "()J", "setCT", "(J)V", "getCV", "setCV", "[Lcom/oplus/vfxsdk/common/Layer;", "getLayers", "setLayers", "([Lcom/oplus/vfxsdk/common/Layer;)V", "Lcom/oplus/aiunit/vision/ui2;", "getExpressions", "()Lcom/oplus/aiunit/vision/ui2;", "setExpressions", "(Lcom/oplus/aiunit/vision/ui2;)V", "Ljava/util/HashMap;", "getAnimParams", "()Ljava/util/HashMap;", "setAnimParams", "(Ljava/util/HashMap;)V", "<init>", "(Ljava/lang/String;IIJJ[Lcom/oplus/vfxsdk/common/Layer;Lcom/oplus/aiunit/vision/ui2;Ljava/util/HashMap;)V", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class COEData {
    private HashMap<String, AnimatorValue> animParams;
    private long cT;
    private long cV;
    private ui2 expressions;
    private Layer[] layers;
    private int mV;
    private String name;
    private int v;

    public COEData(String str, int i, int i2, long j, long j2, Layer[] layerArr, ui2 ui2, HashMap<String, AnimatorValue> hashMap) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(layerArr, "layers");
        Intrinsics.checkNotNullParameter(ui2, "expressions");
        this.name = str;
        this.v = i;
        this.mV = i2;
        this.cT = j;
        this.cV = j2;
        this.layers = layerArr;
        this.expressions = ui2;
        this.animParams = hashMap;
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.v;
    }

    public final int component3() {
        return this.mV;
    }

    public final long component4() {
        return this.cT;
    }

    public final long component5() {
        return this.cV;
    }

    public final Layer[] component6() {
        return this.layers;
    }

    public final ui2 component7() {
        return this.expressions;
    }

    public final HashMap<String, AnimatorValue> component8() {
        return this.animParams;
    }

    public final COEData copy(String str, int i, int i2, long j, long j2, Layer[] layerArr, ui2 ui2, HashMap<String, AnimatorValue> hashMap) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(layerArr, "layers");
        Intrinsics.checkNotNullParameter(ui2, "expressions");
        return new COEData(str, i, i2, j, j2, layerArr, ui2, hashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof COEData)) {
            return false;
        }
        COEData cOEData = (COEData) obj;
        if (Intrinsics.areEqual(this.name, cOEData.name) && this.v == cOEData.v && this.mV == cOEData.mV && this.cT == cOEData.cT && this.cV == cOEData.cV && Intrinsics.areEqual(this.layers, cOEData.layers) && Intrinsics.areEqual(this.expressions, cOEData.expressions) && Intrinsics.areEqual(this.animParams, cOEData.animParams)) {
            return true;
        }
        return false;
    }

    public final HashMap<String, AnimatorValue> getAnimParams() {
        return this.animParams;
    }

    public final long getCT() {
        return this.cT;
    }

    public final long getCV() {
        return this.cV;
    }

    public final ui2 getExpressions() {
        return this.expressions;
    }

    public final Layer[] getLayers() {
        return this.layers;
    }

    public final int getMV() {
        return this.mV;
    }

    public final String getName() {
        return this.name;
    }

    public final int getV() {
        return this.v;
    }

    public int hashCode() {
        int i;
        int a2 = u8b.a(this.cV, u8b.a(this.cT, l65.a(this.mV, l65.a(this.v, this.name.hashCode() * 31, 31), 31), 31), 31);
        int hashCode = (this.expressions.hashCode() + ((Arrays.hashCode(this.layers) + a2) * 31)) * 31;
        HashMap<String, AnimatorValue> hashMap = this.animParams;
        if (hashMap == null) {
            i = 0;
        } else {
            i = hashMap.hashCode();
        }
        return hashCode + i;
    }

    public final void setAnimParams(HashMap<String, AnimatorValue> hashMap) {
        this.animParams = hashMap;
    }

    public final void setCT(long j) {
        this.cT = j;
    }

    public final void setCV(long j) {
        this.cV = j;
    }

    public final void setExpressions(ui2 ui2) {
        Intrinsics.checkNotNullParameter(ui2, "<set-?>");
        this.expressions = ui2;
    }

    public final void setLayers(Layer[] layerArr) {
        Intrinsics.checkNotNullParameter(layerArr, "<set-?>");
        this.layers = layerArr;
    }

    public final void setMV(int i) {
        this.mV = i;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setV(int i) {
        this.v = i;
    }

    public String toString() {
        String str = this.name;
        int i = this.v;
        int i2 = this.mV;
        long j = this.cT;
        long j2 = this.cV;
        String arrays = Arrays.toString(this.layers);
        ui2 ui2 = this.expressions;
        HashMap<String, AnimatorValue> hashMap = this.animParams;
        StringBuilder b = xr4.b("COEData(name=", str, ", v=", i, ", mV=");
        b.append(i2);
        b.append(", cT=");
        b.append(j);
        ogc.b(b, ", cV=", j2, ", layers=");
        b.append(arrays);
        b.append(", expressions=");
        b.append(ui2);
        b.append(", animParams=");
        b.append(hashMap);
        b.append(")");
        return b.toString();
    }

    public /* synthetic */ COEData(String str, int i, int i2, long j, long j2, Layer[] layerArr, ui2 ui2, HashMap hashMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? 0 : j, (i3 & 16) != 0 ? 1 : j2, layerArr, ui2, hashMap);
    }
}
