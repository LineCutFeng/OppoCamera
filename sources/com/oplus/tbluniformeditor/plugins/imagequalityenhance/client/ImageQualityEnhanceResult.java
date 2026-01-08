package com.oplus.tbluniformeditor.plugins.imagequalityenhance.client;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageQualityEnhanceResult.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/client/ImageQualityEnhanceResult;", "", "outBitmap", "Landroid/graphics/Bitmap;", "code", "", "specificCode", NotificationCompat.CATEGORY_MESSAGE, "", "jsonStr", "(Landroid/graphics/Bitmap;IILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getJsonStr", "()Ljava/lang/String;", "getMsg", "getOutBitmap", "()Landroid/graphics/Bitmap;", "getSpecificCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "libimagequalityenhanceplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ImageQualityEnhanceResult {
    private final int code;
    private final String jsonStr;
    private final String msg;
    private final Bitmap outBitmap;
    private final int specificCode;

    public ImageQualityEnhanceResult() {
        this(null, 0, 0, null, null, 31, null);
    }

    public static /* synthetic */ ImageQualityEnhanceResult copy$default(ImageQualityEnhanceResult imageQualityEnhanceResult, Bitmap bitmap, int i, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bitmap = imageQualityEnhanceResult.outBitmap;
        }
        if ((i3 & 2) != 0) {
            i = imageQualityEnhanceResult.code;
        }
        if ((i3 & 4) != 0) {
            i2 = imageQualityEnhanceResult.specificCode;
        }
        if ((i3 & 8) != 0) {
            str = imageQualityEnhanceResult.msg;
        }
        if ((i3 & 16) != 0) {
            str2 = imageQualityEnhanceResult.jsonStr;
        }
        return imageQualityEnhanceResult.copy(bitmap, i, i2, str, str2);
    }

    public final Bitmap component1() {
        return this.outBitmap;
    }

    public final int component2() {
        return this.code;
    }

    public final int component3() {
        return this.specificCode;
    }

    public final String component4() {
        return this.msg;
    }

    public final String component5() {
        return this.jsonStr;
    }

    public final ImageQualityEnhanceResult copy(Bitmap bitmap, int i, int i2, String str, String str2) {
        return new ImageQualityEnhanceResult(bitmap, i, i2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageQualityEnhanceResult)) {
            return false;
        }
        ImageQualityEnhanceResult imageQualityEnhanceResult = (ImageQualityEnhanceResult) obj;
        if (Intrinsics.areEqual(this.outBitmap, imageQualityEnhanceResult.outBitmap) && this.code == imageQualityEnhanceResult.code && this.specificCode == imageQualityEnhanceResult.specificCode && Intrinsics.areEqual(this.msg, imageQualityEnhanceResult.msg) && Intrinsics.areEqual(this.jsonStr, imageQualityEnhanceResult.jsonStr)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getJsonStr() {
        return this.jsonStr;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Bitmap getOutBitmap() {
        return this.outBitmap;
    }

    public final int getSpecificCode() {
        return this.specificCode;
    }

    public int hashCode() {
        int i;
        int i2;
        Bitmap bitmap = this.outBitmap;
        int i3 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int a2 = l65.a(this.specificCode, l65.a(this.code, i * 31, 31), 31);
        String str = this.msg;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        String str2 = this.jsonStr;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return i4 + i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImageQualityEnhanceResult(outBitmap=");
        sb.append(this.outBitmap);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", specificCode=");
        sb.append(this.specificCode);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", jsonStr=");
        return q15.a(sb, this.jsonStr, ')');
    }

    public ImageQualityEnhanceResult(Bitmap bitmap, int i, int i2, String str, String str2) {
        this.outBitmap = bitmap;
        this.code = i;
        this.specificCode = i2;
        this.msg = str;
        this.jsonStr = str2;
    }

    public /* synthetic */ ImageQualityEnhanceResult(Bitmap bitmap, int i, int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : bitmap, (i3 & 2) != 0 ? -1 : i, (i3 & 4) != 0 ? -1 : i2, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? null : str2);
    }
}
