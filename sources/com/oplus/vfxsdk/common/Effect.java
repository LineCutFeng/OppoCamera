package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.s13;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J%\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\tHÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR-\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/oplus/vfxsdk/common/Effect;", "", "value", "", "cs", "", "uniforms", "Ljava/util/HashMap;", "Lcom/oplus/vfxsdk/common/Uniform;", "Lkotlin/collections/HashMap;", "(ILjava/lang/String;Ljava/util/HashMap;)V", "getCs", "()Ljava/lang/String;", "getUniforms", "()Ljava/util/HashMap;", "getValue", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Effect {
    private final String cs;
    private final HashMap<String, Uniform> uniforms;
    private final int value;

    public Effect(int i, String str, HashMap<String, Uniform> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "uniforms");
        this.value = i;
        this.cs = str;
        this.uniforms = hashMap;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.vfxsdk.common.Effect */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Effect copy$default(Effect effect, int i, String str, HashMap hashMap, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = effect.value;
        }
        if ((i2 & 2) != 0) {
            str = effect.cs;
        }
        if ((i2 & 4) != 0) {
            hashMap = effect.uniforms;
        }
        return effect.copy(i, str, hashMap);
    }

    public final int component1() {
        return this.value;
    }

    public final String component2() {
        return this.cs;
    }

    public final HashMap<String, Uniform> component3() {
        return this.uniforms;
    }

    public final Effect copy(int i, String str, HashMap<String, Uniform> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "uniforms");
        return new Effect(i, str, hashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Effect)) {
            return false;
        }
        Effect effect = (Effect) obj;
        if (this.value == effect.value && Intrinsics.areEqual(this.cs, effect.cs) && Intrinsics.areEqual(this.uniforms, effect.uniforms)) {
            return true;
        }
        return false;
    }

    public final String getCs() {
        return this.cs;
    }

    public final HashMap<String, Uniform> getUniforms() {
        return this.uniforms;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.value) * 31;
        String str = this.cs;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.uniforms.hashCode() + ((hashCode + i) * 31);
    }

    public String toString() {
        int i = this.value;
        String str = this.cs;
        HashMap<String, Uniform> hashMap = this.uniforms;
        StringBuilder b = s13.b("Effect(value=", i, ", cs=", str, ", uniforms=");
        b.append(hashMap);
        b.append(")");
        return b.toString();
    }
}
