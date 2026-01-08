package com.oplus.tbluniformeditor.plugins.portraitblur.node.transform;

import android.graphics.RectF;
import com.oplus.aiunit.vision.wr3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformParam.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ>\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/transform/TransformParam;", "", "shouldMirror", "", "photoRotation", "", "clipRectF", "Landroid/graphics/RectF;", "configRotation", "(Ljava/lang/Boolean;Ljava/lang/Integer;Landroid/graphics/RectF;Ljava/lang/Integer;)V", "getClipRectF", "()Landroid/graphics/RectF;", "getConfigRotation", "()Ljava/lang/Integer;", "setConfigRotation", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPhotoRotation", "setPhotoRotation", "getShouldMirror", "()Ljava/lang/Boolean;", "setShouldMirror", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Landroid/graphics/RectF;Ljava/lang/Integer;)Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/transform/TransformParam;", "equals", "other", "hashCode", "toString", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TransformParam {
    private final RectF clipRectF;
    private Integer configRotation;
    private Integer photoRotation;
    private Boolean shouldMirror;

    public TransformParam() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ TransformParam copy$default(TransformParam transformParam, Boolean bool, Integer num, RectF rectF, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = transformParam.shouldMirror;
        }
        if ((i & 2) != 0) {
            num = transformParam.photoRotation;
        }
        if ((i & 4) != 0) {
            rectF = transformParam.clipRectF;
        }
        if ((i & 8) != 0) {
            num2 = transformParam.configRotation;
        }
        return transformParam.copy(bool, num, rectF, num2);
    }

    public final Boolean component1() {
        return this.shouldMirror;
    }

    public final Integer component2() {
        return this.photoRotation;
    }

    public final RectF component3() {
        return this.clipRectF;
    }

    public final Integer component4() {
        return this.configRotation;
    }

    public final TransformParam copy(Boolean bool, Integer num, RectF rectF, Integer num2) {
        return new TransformParam(bool, num, rectF, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformParam)) {
            return false;
        }
        TransformParam transformParam = (TransformParam) obj;
        if (Intrinsics.areEqual(this.shouldMirror, transformParam.shouldMirror) && Intrinsics.areEqual(this.photoRotation, transformParam.photoRotation) && Intrinsics.areEqual(this.clipRectF, transformParam.clipRectF) && Intrinsics.areEqual(this.configRotation, transformParam.configRotation)) {
            return true;
        }
        return false;
    }

    public final RectF getClipRectF() {
        return this.clipRectF;
    }

    public final Integer getConfigRotation() {
        return this.configRotation;
    }

    public final Integer getPhotoRotation() {
        return this.photoRotation;
    }

    public final Boolean getShouldMirror() {
        return this.shouldMirror;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        Boolean bool = this.shouldMirror;
        int i4 = 0;
        if (bool == null) {
            i = 0;
        } else {
            i = bool.hashCode();
        }
        int i5 = i * 31;
        Integer num = this.photoRotation;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        RectF rectF = this.clipRectF;
        if (rectF == null) {
            i3 = 0;
        } else {
            i3 = rectF.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Integer num2 = this.configRotation;
        if (num2 != null) {
            i4 = num2.hashCode();
        }
        return i7 + i4;
    }

    public final void setConfigRotation(Integer num) {
        this.configRotation = num;
    }

    public final void setPhotoRotation(Integer num) {
        this.photoRotation = num;
    }

    public final void setShouldMirror(Boolean bool) {
        this.shouldMirror = bool;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransformParam(shouldMirror=");
        sb.append(this.shouldMirror);
        sb.append(", photoRotation=");
        sb.append(this.photoRotation);
        sb.append(", clipRectF=");
        sb.append(this.clipRectF);
        sb.append(", configRotation=");
        return wr3.b(sb, this.configRotation, ')');
    }

    public TransformParam(Boolean bool, Integer num, RectF rectF, Integer num2) {
        this.shouldMirror = bool;
        this.photoRotation = num;
        this.clipRectF = rectF;
        this.configRotation = num2;
    }

    public /* synthetic */ TransformParam(Boolean bool, Integer num, RectF rectF, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? 0 : num, (i & 4) != 0 ? null : rectF, (i & 8) != 0 ? 0 : num2);
    }
}
