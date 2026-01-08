package com.oplus.tbluniformeditor.plugins.aibesttake.data;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.l65;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIFaceBestFaceInfoMirror.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0010J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0016\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003Jz\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\u000bHÖ\u0001R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR \u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r8\u0006X\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001d¨\u00062"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceBestFaceInfoMirror;", "", "id", "", "faceId", "rect", "Landroid/graphics/Rect;", "dstImg", "Landroid/graphics/Bitmap;", "error", "dstImgTag", "", GalleryOpenProvider.COLUMN_TAGS, "", "messages", "unionRect", "(IILandroid/graphics/Rect;Landroid/graphics/Bitmap;ILjava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Rect;)V", "getDstImg", "()Landroid/graphics/Bitmap;", "setDstImg", "(Landroid/graphics/Bitmap;)V", "getDstImgTag", "()Ljava/lang/String;", "getError", "()I", "getFaceId", "getId", "getMessages", "getRect", "()Landroid/graphics/Rect;", "getTags", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getUnionRect", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILandroid/graphics/Rect;Landroid/graphics/Bitmap;ILjava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Rect;)Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceBestFaceInfoMirror;", "equals", "", "other", "hashCode", "toString", "libaibesttakeplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AIFaceBestFaceInfoMirror {
    @SerializedName("dstImg")
    private Bitmap dstImg;
    @SerializedName("dstImgTag")
    private final String dstImgTag;
    @SerializedName("error")
    private final int error;
    @SerializedName("faceId")
    private final int faceId;
    @SerializedName("id")
    private final int id;
    @SerializedName("messages")
    private final String messages;
    @SerializedName("rect")
    private final Rect rect;
    @SerializedName(GalleryOpenProvider.COLUMN_TAGS)
    private final String[] tags;
    @SerializedName("unionRect")
    private final Rect unionRect;

    public AIFaceBestFaceInfoMirror(int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr, String str2, Rect rect2) {
        this.id = i;
        this.faceId = i2;
        this.rect = rect;
        this.dstImg = bitmap;
        this.error = i3;
        this.dstImgTag = str;
        this.tags = strArr;
        this.messages = str2;
        this.unionRect = rect2;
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
        return this.messages;
    }

    public final Rect component9() {
        return this.unionRect;
    }

    public final AIFaceBestFaceInfoMirror copy(int i, int i2, Rect rect, Bitmap bitmap, int i3, String str, String[] strArr, String str2, Rect rect2) {
        return new AIFaceBestFaceInfoMirror(i, i2, rect, bitmap, i3, str, strArr, str2, rect2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIFaceBestFaceInfoMirror)) {
            return false;
        }
        AIFaceBestFaceInfoMirror aIFaceBestFaceInfoMirror = (AIFaceBestFaceInfoMirror) obj;
        if (this.id == aIFaceBestFaceInfoMirror.id && this.faceId == aIFaceBestFaceInfoMirror.faceId && Intrinsics.areEqual(this.rect, aIFaceBestFaceInfoMirror.rect) && Intrinsics.areEqual(this.dstImg, aIFaceBestFaceInfoMirror.dstImg) && this.error == aIFaceBestFaceInfoMirror.error && Intrinsics.areEqual(this.dstImgTag, aIFaceBestFaceInfoMirror.dstImgTag) && Intrinsics.areEqual(this.tags, aIFaceBestFaceInfoMirror.tags) && Intrinsics.areEqual(this.messages, aIFaceBestFaceInfoMirror.messages) && Intrinsics.areEqual(this.unionRect, aIFaceBestFaceInfoMirror.unionRect)) {
            return true;
        }
        return false;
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

    public final String getMessages() {
        return this.messages;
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
        int i3;
        int i4;
        int i5;
        int a2 = l65.a(this.faceId, Integer.hashCode(this.id) * 31, 31);
        Rect rect = this.rect;
        int i6 = 0;
        if (rect == null) {
            i = 0;
        } else {
            i = rect.hashCode();
        }
        int i7 = (a2 + i) * 31;
        Bitmap bitmap = this.dstImg;
        if (bitmap == null) {
            i2 = 0;
        } else {
            i2 = bitmap.hashCode();
        }
        int a3 = l65.a(this.error, (i7 + i2) * 31, 31);
        String str = this.dstImgTag;
        if (str == null) {
            i3 = 0;
        } else {
            i3 = str.hashCode();
        }
        int i8 = (a3 + i3) * 31;
        String[] strArr = this.tags;
        if (strArr == null) {
            i4 = 0;
        } else {
            i4 = Arrays.hashCode(strArr);
        }
        int i9 = (i8 + i4) * 31;
        String str2 = this.messages;
        if (str2 == null) {
            i5 = 0;
        } else {
            i5 = str2.hashCode();
        }
        int i10 = (i9 + i5) * 31;
        Rect rect2 = this.unionRect;
        if (rect2 != null) {
            i6 = rect2.hashCode();
        }
        return i10 + i6;
    }

    public final void setDstImg(Bitmap bitmap) {
        this.dstImg = bitmap;
    }

    public String toString() {
        return "AIFaceBestFaceInfoMirror(id=" + this.id + ", faceId=" + this.faceId + ", rect=" + this.rect + ", dstImg=" + this.dstImg + ", error=" + this.error + ", dstImgTag=" + this.dstImgTag + ", tags=" + Arrays.toString(this.tags) + ", messages=" + this.messages + ", unionRect=" + this.unionRect + ')';
    }
}
