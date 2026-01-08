package com.oplus.aiunit.open.aiface.plugin;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.y8b;
import com.oplus.aiunit.vision.ydo;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AIFaceBestFaceInfo {
    private Bitmap dstImg;
    private final String dstImgTag;
    private final int error;
    private final int faceId;
    private final int id;
    private final String message;
    private final Rect rect;
    private final String[] tags;
    private final Rect unionRect;

    public AIFaceBestFaceInfo(int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr, String str2, Rect rect2) {
        Intrinsics.checkNotNullParameter(str, "dstImgTag");
        this.id = i;
        this.faceId = i2;
        this.rect = rect;
        this.dstImg = bitmap;
        this.error = i3;
        this.dstImgTag = str;
        this.tags = strArr;
        this.message = str2;
        this.unionRect = rect2;
    }

    public static /* synthetic */ AIFaceBestFaceInfo copy$default(AIFaceBestFaceInfo aIFaceBestFaceInfo, int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr, String str2, Rect rect2, int i4, Object obj) {
        int i5;
        int i6;
        Rect rect3;
        Bitmap bitmap2;
        int i7;
        String str3;
        String[] strArr2;
        String str4;
        Rect rect4;
        if ((i4 & 1) != 0) {
            i5 = aIFaceBestFaceInfo.id;
        } else {
            i5 = i;
        }
        if ((i4 & 2) != 0) {
            i6 = aIFaceBestFaceInfo.faceId;
        } else {
            i6 = i2;
        }
        if ((i4 & 4) != 0) {
            rect3 = aIFaceBestFaceInfo.rect;
        } else {
            rect3 = rect;
        }
        if ((i4 & 8) != 0) {
            bitmap2 = aIFaceBestFaceInfo.dstImg;
        } else {
            bitmap2 = bitmap;
        }
        if ((i4 & 16) != 0) {
            i7 = aIFaceBestFaceInfo.error;
        } else {
            i7 = i3;
        }
        if ((i4 & 32) != 0) {
            str3 = aIFaceBestFaceInfo.dstImgTag;
        } else {
            str3 = str;
        }
        if ((i4 & 64) != 0) {
            strArr2 = aIFaceBestFaceInfo.tags;
        } else {
            strArr2 = strArr;
        }
        if ((i4 & 128) != 0) {
            str4 = aIFaceBestFaceInfo.message;
        } else {
            str4 = str2;
        }
        if ((i4 & 256) != 0) {
            rect4 = aIFaceBestFaceInfo.unionRect;
        } else {
            rect4 = rect2;
        }
        return aIFaceBestFaceInfo.copy(i5, i6, rect3, bitmap2, i7, str3, strArr2, str4, rect4);
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.faceId;
    }

    public final Rect component3() {
        return this.rect;
    }

    public final Bitmap component4() {
        return this.dstImg;
    }

    public final int component5() {
        return this.error;
    }

    public final String component6() {
        return this.dstImgTag;
    }

    public final String[] component7() {
        return this.tags;
    }

    public final String component8() {
        return this.message;
    }

    public final Rect component9() {
        return this.unionRect;
    }

    public final AIFaceBestFaceInfo copy(int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr, String str2, Rect rect2) {
        Intrinsics.checkNotNullParameter(str, "dstImgTag");
        return new AIFaceBestFaceInfo(i, i2, rect, bitmap, i3, str, strArr, str2, rect2);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AIFaceBestFaceInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.plugin.AIFaceBestFaceInfo");
        AIFaceBestFaceInfo aIFaceBestFaceInfo = (AIFaceBestFaceInfo) obj;
        if (this.id != aIFaceBestFaceInfo.id || this.faceId != aIFaceBestFaceInfo.faceId || !Intrinsics.areEqual(this.rect, aIFaceBestFaceInfo.rect) || !Intrinsics.areEqual(this.dstImg, aIFaceBestFaceInfo.dstImg) || this.error != aIFaceBestFaceInfo.error || !Intrinsics.areEqual(this.dstImgTag, aIFaceBestFaceInfo.dstImgTag)) {
            return false;
        }
        String[] strArr = this.tags;
        if (strArr != null) {
            String[] strArr2 = aIFaceBestFaceInfo.tags;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (aIFaceBestFaceInfo.tags != null) {
            return false;
        }
        return true;
    }

    public final Bitmap getDstImg() {
        return this.dstImg;
    }

    public final String getDstImgTag() {
        return this.dstImgTag;
    }

    public final int getError() {
        return this.error;
    }

    public final int getFaceId() {
        return this.faceId;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final String[] getTags() {
        return this.tags;
    }

    public final Rect getUnionRect() {
        return this.unionRect;
    }

    public int hashCode() {
        int i;
        int i2;
        int a2 = l65.a(this.id, this.faceId * 31, 31);
        Rect rect = this.rect;
        int i3 = 0;
        if (rect != null) {
            i = rect.hashCode();
        } else {
            i = 0;
        }
        int i4 = (a2 + i) * 31;
        Bitmap bitmap = this.dstImg;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        } else {
            i2 = 0;
        }
        int b = nl.b(this.dstImgTag, (((i4 + i2) * 31) + this.error) * 31, 31);
        String[] strArr = this.tags;
        if (strArr != null) {
            i3 = Arrays.hashCode(strArr);
        }
        return b + i3;
    }

    public final void setDstImg(Bitmap bitmap) {
        this.dstImg = bitmap;
    }

    public String toString() {
        int i = this.id;
        int i2 = this.faceId;
        Rect rect = this.rect;
        Bitmap bitmap = this.dstImg;
        int i3 = this.error;
        String str = this.dstImgTag;
        String arrays = Arrays.toString(this.tags);
        String str2 = this.message;
        Rect rect2 = this.unionRect;
        StringBuilder a2 = bl2.a("AIFaceBestFaceInfo(id=", i, ", faceId=", i2, ", rect=");
        a2.append(rect);
        a2.append(", dstImg=");
        a2.append(bitmap);
        a2.append(", error=");
        y8b.a(a2, i3, ", dstImgTag=", str, ", tags=");
        ydo.a(a2, arrays, ", message=", str2, ", unionRect=");
        a2.append(rect2);
        a2.append(")");
        return a2.toString();
    }

    public /* synthetic */ AIFaceBestFaceInfo(int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr, String str2, Rect rect2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, rect, bitmap, i3, str, strArr, (i4 & 128) != 0 ? null : str2, rect2);
    }
}
