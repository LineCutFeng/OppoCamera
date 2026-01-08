package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.ydo;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J%\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\nHÆ\u0003J\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0006HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR-\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u0006."}, d2 = {"Lcom/oplus/vfxsdk/common/RendPass;", "", "vs", "", "fs", "order", "", "uniforms", "Ljava/util/HashMap;", "Lcom/oplus/vfxsdk/common/Uniform;", "Lkotlin/collections/HashMap;", "status", "", "Lcom/oplus/vfxsdk/common/StatusAnim;", "cs", "effects", "Lcom/oplus/vfxsdk/common/Effect;", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/HashMap;[Lcom/oplus/vfxsdk/common/StatusAnim;Ljava/lang/String;[Lcom/oplus/vfxsdk/common/Effect;)V", "getCs", "()Ljava/lang/String;", "getEffects", "()[Lcom/oplus/vfxsdk/common/Effect;", "[Lcom/oplus/vfxsdk/common/Effect;", "getFs", "getOrder", "()I", "getStatus", "()[Lcom/oplus/vfxsdk/common/StatusAnim;", "[Lcom/oplus/vfxsdk/common/StatusAnim;", "getUniforms", "()Ljava/util/HashMap;", "getVs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/HashMap;[Lcom/oplus/vfxsdk/common/StatusAnim;Ljava/lang/String;[Lcom/oplus/vfxsdk/common/Effect;)Lcom/oplus/vfxsdk/common/RendPass;", "equals", "", "other", "hashCode", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RendPass {
    private final String cs;
    private final Effect[] effects;
    private final String fs;
    private final int order;
    private final StatusAnim[] status;
    private final HashMap<String, Uniform> uniforms;
    private final String vs;

    public RendPass(String str, String str2, int i, HashMap<String, Uniform> hashMap, StatusAnim[] statusAnimArr, String str3, Effect[] effectArr) {
        Intrinsics.checkNotNullParameter(str, "vs");
        Intrinsics.checkNotNullParameter(str2, "fs");
        Intrinsics.checkNotNullParameter(hashMap, "uniforms");
        this.vs = str;
        this.fs = str2;
        this.order = i;
        this.uniforms = hashMap;
        this.status = statusAnimArr;
        this.cs = str3;
        this.effects = effectArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.vfxsdk.common.RendPass */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RendPass copy$default(RendPass rendPass, String str, String str2, int i, HashMap hashMap, StatusAnim[] statusAnimArr, String str3, Effect[] effectArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rendPass.vs;
        }
        if ((i2 & 2) != 0) {
            str2 = rendPass.fs;
        }
        if ((i2 & 4) != 0) {
            i = rendPass.order;
        }
        if ((i2 & 8) != 0) {
            hashMap = rendPass.uniforms;
        }
        if ((i2 & 16) != 0) {
            statusAnimArr = rendPass.status;
        }
        if ((i2 & 32) != 0) {
            str3 = rendPass.cs;
        }
        if ((i2 & 64) != 0) {
            effectArr = rendPass.effects;
        }
        return rendPass.copy(str, str2, i, hashMap, statusAnimArr, str3, effectArr);
    }

    public final String component1() {
        return this.vs;
    }

    public final String component2() {
        return this.fs;
    }

    public final int component3() {
        return this.order;
    }

    public final HashMap<String, Uniform> component4() {
        return this.uniforms;
    }

    public final StatusAnim[] component5() {
        return this.status;
    }

    public final String component6() {
        return this.cs;
    }

    public final Effect[] component7() {
        return this.effects;
    }

    public final RendPass copy(String str, String str2, int i, HashMap<String, Uniform> hashMap, StatusAnim[] statusAnimArr, String str3, Effect[] effectArr) {
        Intrinsics.checkNotNullParameter(str, "vs");
        Intrinsics.checkNotNullParameter(str2, "fs");
        Intrinsics.checkNotNullParameter(hashMap, "uniforms");
        return new RendPass(str, str2, i, hashMap, statusAnimArr, str3, effectArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RendPass)) {
            return false;
        }
        RendPass rendPass = (RendPass) obj;
        if (Intrinsics.areEqual(this.vs, rendPass.vs) && Intrinsics.areEqual(this.fs, rendPass.fs) && this.order == rendPass.order && Intrinsics.areEqual(this.uniforms, rendPass.uniforms) && Intrinsics.areEqual(this.status, rendPass.status) && Intrinsics.areEqual(this.cs, rendPass.cs) && Intrinsics.areEqual(this.effects, rendPass.effects)) {
            return true;
        }
        return false;
    }

    public final String getCs() {
        return this.cs;
    }

    public final Effect[] getEffects() {
        return this.effects;
    }

    public final String getFs() {
        return this.fs;
    }

    public final int getOrder() {
        return this.order;
    }

    public final StatusAnim[] getStatus() {
        return this.status;
    }

    public final HashMap<String, Uniform> getUniforms() {
        return this.uniforms;
    }

    public final String getVs() {
        return this.vs;
    }

    public int hashCode() {
        int i;
        int i2;
        int hashCode = (this.uniforms.hashCode() + l65.a(this.order, nl.b(this.fs, this.vs.hashCode() * 31, 31), 31)) * 31;
        StatusAnim[] statusAnimArr = this.status;
        int i3 = 0;
        if (statusAnimArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(statusAnimArr);
        }
        int i4 = (hashCode + i) * 31;
        String str = this.cs;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Effect[] effectArr = this.effects;
        if (effectArr != null) {
            i3 = Arrays.hashCode(effectArr);
        }
        return i5 + i3;
    }

    public String toString() {
        String str = this.vs;
        String str2 = this.fs;
        int i = this.order;
        HashMap<String, Uniform> hashMap = this.uniforms;
        String arrays = Arrays.toString(this.status);
        String str3 = this.cs;
        String arrays2 = Arrays.toString(this.effects);
        StringBuilder a2 = xdo.a("RendPass(vs=", str, ", fs=", str2, ", order=");
        a2.append(i);
        a2.append(", uniforms=");
        a2.append(hashMap);
        a2.append(", status=");
        ydo.a(a2, arrays, ", cs=", str3, ", effects=");
        return vdo.a(a2, arrays2, ")");
    }

    public /* synthetic */ RendPass(String str, String str2, int i, HashMap hashMap, StatusAnim[] statusAnimArr, String str3, Effect[] effectArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, hashMap, statusAnimArr, (i2 & 32) != 0 ? null : str3, effectArr);
    }
}
