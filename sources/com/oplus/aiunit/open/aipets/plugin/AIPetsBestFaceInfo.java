package com.oplus.aiunit.open.aipets.plugin;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.y8b;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AIPetsBestFaceInfo {
    private Bitmap dstImg;
    private final String dstImgTag;
    private final int error;
    private final int faceId;
    private final int id;
    private final Rect rect;
    private final String[] tags;

    public AIPetsBestFaceInfo(int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "dstImgTag");
        this.id = i;
        this.faceId = i2;
        this.rect = rect;
        this.dstImg = bitmap;
        this.error = i3;
        this.dstImgTag = str;
        this.tags = strArr;
    }

    public static /* synthetic */ AIPetsBestFaceInfo copy$default(AIPetsBestFaceInfo aIPetsBestFaceInfo, int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = aIPetsBestFaceInfo.id;
        }
        if ((i4 & 2) != 0) {
            i2 = aIPetsBestFaceInfo.faceId;
        }
        if ((i4 & 4) != 0) {
            rect = aIPetsBestFaceInfo.rect;
        }
        if ((i4 & 8) != 0) {
            bitmap = aIPetsBestFaceInfo.dstImg;
        }
        if ((i4 & 16) != 0) {
            i3 = aIPetsBestFaceInfo.error;
        }
        if ((i4 & 32) != 0) {
            str = aIPetsBestFaceInfo.dstImgTag;
        }
        if ((i4 & 64) != 0) {
            strArr = aIPetsBestFaceInfo.tags;
        }
        return aIPetsBestFaceInfo.copy(i, i2, rect, bitmap, i3, str, strArr);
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

    public final AIPetsBestFaceInfo copy(int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "dstImgTag");
        return new AIPetsBestFaceInfo(i, i2, rect, bitmap, i3, str, strArr);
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
        if (!Intrinsics.areEqual(AIPetsBestFaceInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiunit.open.aipets.plugin.AIPetsBestFaceInfo");
        AIPetsBestFaceInfo aIPetsBestFaceInfo = (AIPetsBestFaceInfo) obj;
        if (this.id != aIPetsBestFaceInfo.id || this.faceId != aIPetsBestFaceInfo.faceId || !Intrinsics.areEqual(this.rect, aIPetsBestFaceInfo.rect) || !Intrinsics.areEqual(this.dstImg, aIPetsBestFaceInfo.dstImg) || this.error != aIPetsBestFaceInfo.error || !Intrinsics.areEqual(this.dstImgTag, aIPetsBestFaceInfo.dstImgTag)) {
            return false;
        }
        String[] strArr = this.tags;
        if (strArr != null) {
            String[] strArr2 = aIPetsBestFaceInfo.tags;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (aIPetsBestFaceInfo.tags != null) {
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

    public final Rect getRect() {
        return this.rect;
    }

    public final String[] getTags() {
        return this.tags;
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
        StringBuilder a2 = bl2.a("AIPetsBestFaceInfo(id=", i, ", faceId=", i2, ", rect=");
        a2.append(rect);
        a2.append(", dstImg=");
        a2.append(bitmap);
        a2.append(", error=");
        y8b.a(a2, i3, ", dstImgTag=", str, ", tags=");
        return vdo.a(a2, arrays, ")");
    }
}
