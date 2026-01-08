package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.cm0;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.ydo;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bE\b\b\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00122\u0010\r\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t\u0018\u00010\u000ej\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t\u0018\u0001`\u0010\u0012&\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0017¢\u0006\u0002\u0010\u001cJ\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0014HÆ\u0003J\t\u0010I\u001a\u00020\u0017HÆ\u0003J\t\u0010J\u001a\u00020\u0017HÆ\u0003J\t\u0010K\u001a\u00020\u0017HÆ\u0003J\t\u0010L\u001a\u00020\u0017HÆ\u0003J\t\u0010M\u001a\u00020\u0017HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0016\u0010Q\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00109J\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003¢\u0006\u0002\u0010>J5\u0010S\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t\u0018\u00010\u000ej\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t\u0018\u0001`\u0010HÆ\u0003J)\u0010T\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0010HÆ\u0003J\t\u0010U\u001a\u00020\u0014HÆ\u0003J\u0002\u0010V\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t24\b\u0002\u0010\r\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t\u0018\u00010\u000ej\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t\u0018\u0001`\u00102(\b\u0002\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u0017HÆ\u0001¢\u0006\u0002\u0010WJ\u0013\u0010X\u001a\u00020\u00142\b\u0010Y\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Z\u001a\u00020\u0017HÖ\u0001J\t\u0010[\u001a\u00020\u0003HÖ\u0001R:\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0018\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u001a\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u001a\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\u001a\u0010\u0019\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001a\u0010\u0015\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010,\"\u0004\b0\u0010.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u001a\u0010\u001b\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\"\"\u0004\b5\u0010$RF\u0010\r\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t\u0018\u00010\u000ej\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t\u0018\u0001`\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001e\"\u0004\b7\u0010 R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u00102¨\u0006\\"}, d2 = {"Lcom/oplus/vfxsdk/common/Layer;", "", "id", "", "name", "type", "transform", "Lcom/oplus/vfxsdk/common/TransformData;", "postProcessor", "", "Lcom/oplus/vfxsdk/common/PostProcessorData;", "render", "Lcom/oplus/vfxsdk/common/RendPass;", "params", "Ljava/util/HashMap;", "Lcom/oplus/vfxsdk/common/PassParams;", "Lkotlin/collections/HashMap;", "animParams", "Lcom/oplus/vfxsdk/common/AnimatorValue;", "enableBlend", "", "enable", "blendSfactor", "", "blendDfactor", "blendSfactorAlpha", "blendDfactorAlpha", "order", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/vfxsdk/common/TransformData;[Lcom/oplus/vfxsdk/common/PostProcessorData;[Lcom/oplus/vfxsdk/common/RendPass;Ljava/util/HashMap;Ljava/util/HashMap;ZZIIIII)V", "getAnimParams", "()Ljava/util/HashMap;", "setAnimParams", "(Ljava/util/HashMap;)V", "getBlendDfactor", "()I", "setBlendDfactor", "(I)V", "getBlendDfactorAlpha", "setBlendDfactorAlpha", "getBlendSfactor", "setBlendSfactor", "getBlendSfactorAlpha", "setBlendSfactorAlpha", "getEnable", "()Z", "setEnable", "(Z)V", "getEnableBlend", "setEnableBlend", "getId", "()Ljava/lang/String;", "getName", "getOrder", "setOrder", "getParams", "setParams", "getPostProcessor", "()[Lcom/oplus/vfxsdk/common/PostProcessorData;", "setPostProcessor", "([Lcom/oplus/vfxsdk/common/PostProcessorData;)V", "[Lcom/oplus/vfxsdk/common/PostProcessorData;", "getRender", "()[Lcom/oplus/vfxsdk/common/RendPass;", "setRender", "([Lcom/oplus/vfxsdk/common/RendPass;)V", "[Lcom/oplus/vfxsdk/common/RendPass;", "getTransform", "()Lcom/oplus/vfxsdk/common/TransformData;", "setTransform", "(Lcom/oplus/vfxsdk/common/TransformData;)V", "getType", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/vfxsdk/common/TransformData;[Lcom/oplus/vfxsdk/common/PostProcessorData;[Lcom/oplus/vfxsdk/common/RendPass;Ljava/util/HashMap;Ljava/util/HashMap;ZZIIIII)Lcom/oplus/vfxsdk/common/Layer;", "equals", "other", "hashCode", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Layer {
    private HashMap<String, AnimatorValue> animParams;
    private int blendDfactor;
    private int blendDfactorAlpha;
    private int blendSfactor;
    private int blendSfactorAlpha;
    private boolean enable;
    private boolean enableBlend;
    private final String id;
    private final String name;
    private int order;
    private HashMap<String, PassParams[]> params;
    private PostProcessorData[] postProcessor;
    private RendPass[] render;
    private TransformData transform;
    private final String type;

    public Layer(String str, String str2, String str3, TransformData transformData, PostProcessorData[] postProcessorDataArr, RendPass[] rendPassArr, HashMap<String, PassParams[]> hashMap, HashMap<String, AnimatorValue> hashMap2, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(rendPassArr, "render");
        this.id = str;
        this.name = str2;
        this.type = str3;
        this.transform = transformData;
        this.postProcessor = postProcessorDataArr;
        this.render = rendPassArr;
        this.params = hashMap;
        this.animParams = hashMap2;
        this.enableBlend = z;
        this.enable = z2;
        this.blendSfactor = i;
        this.blendDfactor = i2;
        this.blendSfactorAlpha = i3;
        this.blendDfactorAlpha = i4;
        this.order = i5;
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.enable;
    }

    public final int component11() {
        return this.blendSfactor;
    }

    public final int component12() {
        return this.blendDfactor;
    }

    public final int component13() {
        return this.blendSfactorAlpha;
    }

    public final int component14() {
        return this.blendDfactorAlpha;
    }

    public final int component15() {
        return this.order;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.type;
    }

    public final TransformData component4() {
        return this.transform;
    }

    public final PostProcessorData[] component5() {
        return this.postProcessor;
    }

    public final RendPass[] component6() {
        return this.render;
    }

    public final HashMap<String, PassParams[]> component7() {
        return this.params;
    }

    public final HashMap<String, AnimatorValue> component8() {
        return this.animParams;
    }

    public final boolean component9() {
        return this.enableBlend;
    }

    public final Layer copy(String str, String str2, String str3, TransformData transformData, PostProcessorData[] postProcessorDataArr, RendPass[] rendPassArr, HashMap<String, PassParams[]> hashMap, HashMap<String, AnimatorValue> hashMap2, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(rendPassArr, "render");
        return new Layer(str, str2, str3, transformData, postProcessorDataArr, rendPassArr, hashMap, hashMap2, z, z2, i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Layer)) {
            return false;
        }
        Layer layer = (Layer) obj;
        if (Intrinsics.areEqual(this.id, layer.id) && Intrinsics.areEqual(this.name, layer.name) && Intrinsics.areEqual(this.type, layer.type) && Intrinsics.areEqual(this.transform, layer.transform) && Intrinsics.areEqual(this.postProcessor, layer.postProcessor) && Intrinsics.areEqual(this.render, layer.render) && Intrinsics.areEqual(this.params, layer.params) && Intrinsics.areEqual(this.animParams, layer.animParams) && this.enableBlend == layer.enableBlend && this.enable == layer.enable && this.blendSfactor == layer.blendSfactor && this.blendDfactor == layer.blendDfactor && this.blendSfactorAlpha == layer.blendSfactorAlpha && this.blendDfactorAlpha == layer.blendDfactorAlpha && this.order == layer.order) {
            return true;
        }
        return false;
    }

    public final HashMap<String, AnimatorValue> getAnimParams() {
        return this.animParams;
    }

    public final int getBlendDfactor() {
        return this.blendDfactor;
    }

    public final int getBlendDfactorAlpha() {
        return this.blendDfactorAlpha;
    }

    public final int getBlendSfactor() {
        return this.blendSfactor;
    }

    public final int getBlendSfactorAlpha() {
        return this.blendSfactorAlpha;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableBlend() {
        return this.enableBlend;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public final HashMap<String, PassParams[]> getParams() {
        return this.params;
    }

    public final PostProcessorData[] getPostProcessor() {
        return this.postProcessor;
    }

    public final RendPass[] getRender() {
        return this.render;
    }

    public final TransformData getTransform() {
        return this.transform;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int b = nl.b(this.type, nl.b(this.name, this.id.hashCode() * 31, 31), 31);
        TransformData transformData = this.transform;
        int i4 = 0;
        if (transformData == null) {
            i = 0;
        } else {
            i = transformData.hashCode();
        }
        int i5 = (b + i) * 31;
        PostProcessorData[] postProcessorDataArr = this.postProcessor;
        if (postProcessorDataArr == null) {
            i2 = 0;
        } else {
            i2 = Arrays.hashCode(postProcessorDataArr);
        }
        int hashCode = (Arrays.hashCode(this.render) + ((i5 + i2) * 31)) * 31;
        HashMap<String, PassParams[]> hashMap = this.params;
        if (hashMap == null) {
            i3 = 0;
        } else {
            i3 = hashMap.hashCode();
        }
        int i6 = (hashCode + i3) * 31;
        HashMap<String, AnimatorValue> hashMap2 = this.animParams;
        if (hashMap2 != null) {
            i4 = hashMap2.hashCode();
        }
        int i7 = (i6 + i4) * 31;
        boolean z = this.enableBlend;
        int i8 = 1;
        if (z) {
            z = true;
        }
        int i9 = z ? 1 : 0;
        int i10 = z ? 1 : 0;
        int i11 = z ? 1 : 0;
        int i12 = (i7 + i9) * 31;
        boolean z2 = this.enable;
        if (!z2) {
            i8 = z2 ? 1 : 0;
        }
        return Integer.hashCode(this.order) + l65.a(this.blendDfactorAlpha, l65.a(this.blendSfactorAlpha, l65.a(this.blendDfactor, l65.a(this.blendSfactor, (i12 + i8) * 31, 31), 31), 31), 31);
    }

    public final void setAnimParams(HashMap<String, AnimatorValue> hashMap) {
        this.animParams = hashMap;
    }

    public final void setBlendDfactor(int i) {
        this.blendDfactor = i;
    }

    public final void setBlendDfactorAlpha(int i) {
        this.blendDfactorAlpha = i;
    }

    public final void setBlendSfactor(int i) {
        this.blendSfactor = i;
    }

    public final void setBlendSfactorAlpha(int i) {
        this.blendSfactorAlpha = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableBlend(boolean z) {
        this.enableBlend = z;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public final void setParams(HashMap<String, PassParams[]> hashMap) {
        this.params = hashMap;
    }

    public final void setPostProcessor(PostProcessorData[] postProcessorDataArr) {
        this.postProcessor = postProcessorDataArr;
    }

    public final void setRender(RendPass[] rendPassArr) {
        Intrinsics.checkNotNullParameter(rendPassArr, "<set-?>");
        this.render = rendPassArr;
    }

    public final void setTransform(TransformData transformData) {
        this.transform = transformData;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.type;
        TransformData transformData = this.transform;
        String arrays = Arrays.toString(this.postProcessor);
        String arrays2 = Arrays.toString(this.render);
        HashMap<String, PassParams[]> hashMap = this.params;
        HashMap<String, AnimatorValue> hashMap2 = this.animParams;
        boolean z = this.enableBlend;
        boolean z2 = this.enable;
        int i = this.blendSfactor;
        int i2 = this.blendDfactor;
        int i3 = this.blendSfactorAlpha;
        int i4 = this.blendDfactorAlpha;
        int i5 = this.order;
        StringBuilder a2 = xdo.a("Layer(id=", str, ", name=", str2, ", type=");
        a2.append(str3);
        a2.append(", transform=");
        a2.append(transformData);
        a2.append(", postProcessor=");
        ydo.a(a2, arrays, ", render=", arrays2, ", params=");
        a2.append(hashMap);
        a2.append(", animParams=");
        a2.append(hashMap2);
        a2.append(", enableBlend=");
        cm0.b(a2, z, ", enable=", z2, ", blendSfactor=");
        u61.b(a2, i, ", blendDfactor=", i2, ", blendSfactorAlpha=");
        u61.b(a2, i3, ", blendDfactorAlpha=", i4, ", order=");
        return cic.a(a2, i5, ")");
    }

    public /* synthetic */ Layer(String str, String str2, String str3, TransformData transformData, PostProcessorData[] postProcessorDataArr, RendPass[] rendPassArr, HashMap hashMap, HashMap hashMap2, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, transformData, postProcessorDataArr, rendPassArr, hashMap, hashMap2, z, (i6 & 512) != 0 ? true : z2, (i6 & 1024) != 0 ? 770 : i, (i6 & 2048) != 0 ? 771 : i2, (i6 & 4096) != 0 ? 770 : i3, (i6 & 8192) != 0 ? 771 : i4, (i6 & 16384) != 0 ? 0 : i5);
    }
}
