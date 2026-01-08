package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.ym4;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003JH\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/oplus/vfxsdk/common/AnimatorValue;", "", "id", "", "name", "", "currentTime", "", "animLines", "", "Lcom/oplus/vfxsdk/common/AnimLine;", "eventLine", "(ILjava/lang/String;F[Lcom/oplus/vfxsdk/common/AnimLine;Lcom/oplus/vfxsdk/common/AnimLine;)V", "getAnimLines", "()[Lcom/oplus/vfxsdk/common/AnimLine;", "[Lcom/oplus/vfxsdk/common/AnimLine;", "getCurrentTime", "()F", "getEventLine", "()Lcom/oplus/vfxsdk/common/AnimLine;", "getId", "()I", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;F[Lcom/oplus/vfxsdk/common/AnimLine;Lcom/oplus/vfxsdk/common/AnimLine;)Lcom/oplus/vfxsdk/common/AnimatorValue;", "equals", "", "other", "hashCode", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AnimatorValue {
    private final AnimLine[] animLines;
    private final float currentTime;
    private final AnimLine eventLine;
    private final int id;
    private final String name;

    public AnimatorValue(int i, String str, float f, AnimLine[] animLineArr, AnimLine animLine) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(animLineArr, "animLines");
        this.id = i;
        this.name = str;
        this.currentTime = f;
        this.animLines = animLineArr;
        this.eventLine = animLine;
    }

    public static /* synthetic */ AnimatorValue copy$default(AnimatorValue animatorValue, int i, String str, float f, AnimLine[] animLineArr, AnimLine animLine, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = animatorValue.id;
        }
        if ((i2 & 2) != 0) {
            str = animatorValue.name;
        }
        if ((i2 & 4) != 0) {
            f = animatorValue.currentTime;
        }
        if ((i2 & 8) != 0) {
            animLineArr = animatorValue.animLines;
        }
        if ((i2 & 16) != 0) {
            animLine = animatorValue.eventLine;
        }
        return animatorValue.copy(i, str, f, animLineArr, animLine);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final float component3() {
        return this.currentTime;
    }

    public final AnimLine[] component4() {
        return this.animLines;
    }

    public final AnimLine component5() {
        return this.eventLine;
    }

    public final AnimatorValue copy(int i, String str, float f, AnimLine[] animLineArr, AnimLine animLine) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(animLineArr, "animLines");
        return new AnimatorValue(i, str, f, animLineArr, animLine);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimatorValue)) {
            return false;
        }
        AnimatorValue animatorValue = (AnimatorValue) obj;
        if (this.id == animatorValue.id && Intrinsics.areEqual(this.name, animatorValue.name) && Float.compare(this.currentTime, animatorValue.currentTime) == 0 && Intrinsics.areEqual(this.animLines, animatorValue.animLines) && Intrinsics.areEqual(this.eventLine, animatorValue.eventLine)) {
            return true;
        }
        return false;
    }

    public final AnimLine[] getAnimLines() {
        return this.animLines;
    }

    public final float getCurrentTime() {
        return this.currentTime;
    }

    public final AnimLine getEventLine() {
        return this.eventLine;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int i;
        int hashCode = (Arrays.hashCode(this.animLines) + ym4.a(this.currentTime, nl.b(this.name, Integer.hashCode(this.id) * 31, 31), 31)) * 31;
        AnimLine animLine = this.eventLine;
        if (animLine == null) {
            i = 0;
        } else {
            i = animLine.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        int i = this.id;
        String str = this.name;
        float f = this.currentTime;
        String arrays = Arrays.toString(this.animLines);
        AnimLine animLine = this.eventLine;
        StringBuilder b = s13.b("AnimatorValue(id=", i, ", name=", str, ", currentTime=");
        b.append(f);
        b.append(", animLines=");
        b.append(arrays);
        b.append(", eventLine=");
        b.append(animLine);
        b.append(")");
        return b.toString();
    }

    public /* synthetic */ AnimatorValue(int i, String str, float f, AnimLine[] animLineArr, AnimLine animLine, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, f, animLineArr, (i2 & 16) != 0 ? null : animLine);
    }
}
