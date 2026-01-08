package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.oca;
import com.oplus.aiunit.vision.v93;
import com.oplus.aiunit.vision.wia;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zoa;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bD\u0010EJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jh\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\n2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\u0013\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0016\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0017\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010/\u001a\u0004\b0\u0010\u000fR$\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/oplus/vfxsdk/common/AnimLine;", "", "", "component1", "component2", "component3", "Lcom/oplus/vfxsdk/common/UniformType;", "component4", "", "component5", "", "component6", "", "Lcom/oplus/aiunit/vision/oca;", "component7", "()[Lcom/oplus/aiunit/vision/oca;", "Lcom/oplus/aiunit/vision/v93;", "component8", "nodeId", "key", "name", "type", "index", "lastTime", "animKeys", "channelData", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/vfxsdk/common/UniformType;IF[Lcom/oplus/aiunit/vision/oca;Lcom/oplus/aiunit/vision/v93;)Lcom/oplus/vfxsdk/common/AnimLine;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getNodeId", "()Ljava/lang/String;", "getKey", "getName", "Lcom/oplus/vfxsdk/common/UniformType;", "getType", "()Lcom/oplus/vfxsdk/common/UniformType;", "I", "getIndex", "()I", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getLastTime", "()F", "[Lcom/oplus/aiunit/vision/oca;", "getAnimKeys", "Lcom/oplus/aiunit/vision/v93;", "getChannelData", "()Lcom/oplus/aiunit/vision/v93;", "setChannelData", "(Lcom/oplus/aiunit/vision/v93;)V", "Lcom/oplus/aiunit/vision/zoa;", IndexProtocol.METHOD_UPDATE, "Lcom/oplus/aiunit/vision/zoa;", "getUpdate", "()Lcom/oplus/aiunit/vision/zoa;", "setUpdate", "(Lcom/oplus/aiunit/vision/zoa;)V", "Lcom/oplus/aiunit/vision/wia;", "pop", "Lcom/oplus/aiunit/vision/wia;", "getPop", "()Lcom/oplus/aiunit/vision/wia;", "setPop", "(Lcom/oplus/aiunit/vision/wia;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/vfxsdk/common/UniformType;IF[Lcom/oplus/aiunit/vision/oca;Lcom/oplus/aiunit/vision/v93;)V", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AnimLine {
    private final oca[] animKeys;
    private v93 channelData;
    private final int index;
    private final String key;
    private final float lastTime;
    private final String name;
    private final String nodeId;
    private wia pop;
    private final UniformType type;
    private zoa update;

    public AnimLine(String str, String str2, String str3, UniformType uniformType, int i, float f, oca[] ocaArr, v93 v93) {
        Intrinsics.checkNotNullParameter(str, "nodeId");
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(uniformType, "type");
        Intrinsics.checkNotNullParameter(ocaArr, "animKeys");
        this.nodeId = str;
        this.key = str2;
        this.name = str3;
        this.type = uniformType;
        this.index = i;
        this.lastTime = f;
        this.animKeys = ocaArr;
        this.channelData = v93;
    }

    public final String component1() {
        return this.nodeId;
    }

    public final String component2() {
        return this.key;
    }

    public final String component3() {
        return this.name;
    }

    public final UniformType component4() {
        return this.type;
    }

    public final int component5() {
        return this.index;
    }

    public final float component6() {
        return this.lastTime;
    }

    public final oca[] component7() {
        return this.animKeys;
    }

    public final v93 component8() {
        return this.channelData;
    }

    public final AnimLine copy(String str, String str2, String str3, UniformType uniformType, int i, float f, oca[] ocaArr, v93 v93) {
        Intrinsics.checkNotNullParameter(str, "nodeId");
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(uniformType, "type");
        Intrinsics.checkNotNullParameter(ocaArr, "animKeys");
        return new AnimLine(str, str2, str3, uniformType, i, f, ocaArr, v93);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimLine)) {
            return false;
        }
        AnimLine animLine = (AnimLine) obj;
        if (Intrinsics.areEqual(this.nodeId, animLine.nodeId) && Intrinsics.areEqual(this.key, animLine.key) && Intrinsics.areEqual(this.name, animLine.name) && this.type == animLine.type && this.index == animLine.index && Float.compare(this.lastTime, animLine.lastTime) == 0 && Intrinsics.areEqual(this.animKeys, animLine.animKeys) && Intrinsics.areEqual(this.channelData, animLine.channelData)) {
            return true;
        }
        return false;
    }

    public final oca[] getAnimKeys() {
        return this.animKeys;
    }

    public final v93 getChannelData() {
        return this.channelData;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getKey() {
        return this.key;
    }

    public final float getLastTime() {
        return this.lastTime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final wia getPop() {
        return this.pop;
    }

    public final UniformType getType() {
        return this.type;
    }

    public final zoa getUpdate() {
        return this.update;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.name, nl.b(this.key, this.nodeId.hashCode() * 31, 31), 31);
        int a2 = (ym4.a(this.lastTime, l65.a(this.index, (this.type.hashCode() + b) * 31, 31), 31) + Arrays.hashCode(this.animKeys)) * 31;
        v93 v93 = this.channelData;
        if (v93 == null) {
            i = 0;
        } else {
            i = v93.hashCode();
        }
        return a2 + i;
    }

    public final void setChannelData(v93 v93) {
        this.channelData = v93;
    }

    public final void setPop(wia wia) {
        this.pop = wia;
    }

    public final void setUpdate(zoa zoa) {
        this.update = zoa;
    }

    public String toString() {
        String str = this.nodeId;
        String str2 = this.key;
        String str3 = this.name;
        UniformType uniformType = this.type;
        int i = this.index;
        float f = this.lastTime;
        String arrays = Arrays.toString(this.animKeys);
        v93 v93 = this.channelData;
        StringBuilder a2 = xdo.a("AnimLine(nodeId=", str, ", key=", str2, ", name=");
        a2.append(str3);
        a2.append(", type=");
        a2.append(uniformType);
        a2.append(", index=");
        a2.append(i);
        a2.append(", lastTime=");
        a2.append(f);
        a2.append(", animKeys=");
        a2.append(arrays);
        a2.append(", channelData=");
        a2.append(v93);
        a2.append(")");
        return a2.toString();
    }
}
