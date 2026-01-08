package com.oplus.gallery.photoeditor.editingvvm.beauty.ipu;

import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nl;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceBeautyBean.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006'"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/beauty/ipu/FaceBeautyBean;", "", "imageName", "", "textName", "defaultValueName", "type", "hintTextName", IndexProtocol.CONFIG_DFT_VAL, "", "itemValues", "", "isSingleItem", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I[IZ)V", "getDefaultValue", "()I", "getDefaultValueName", "()Ljava/lang/String;", "getHintTextName", "getImageName", "()Z", "getItemValues", "()[I", "getTextName", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FaceBeautyBean {
    private final int defaultValue;
    private final String defaultValueName;
    private final String hintTextName;
    private final String imageName;
    private final boolean isSingleItem;
    private final int[] itemValues;
    private final String textName;
    private final String type;

    public FaceBeautyBean(String str, String str2, String str3, String str4, String str5, int i, int[] iArr, boolean z) {
        Intrinsics.checkNotNullParameter(str, "imageName");
        Intrinsics.checkNotNullParameter(str2, "textName");
        Intrinsics.checkNotNullParameter(str3, "defaultValueName");
        Intrinsics.checkNotNullParameter(str4, "type");
        Intrinsics.checkNotNullParameter(str5, "hintTextName");
        Intrinsics.checkNotNullParameter(iArr, "itemValues");
        this.imageName = str;
        this.textName = str2;
        this.defaultValueName = str3;
        this.type = str4;
        this.hintTextName = str5;
        this.defaultValue = i;
        this.itemValues = iArr;
        this.isSingleItem = z;
    }

    public static /* synthetic */ FaceBeautyBean copy$default(FaceBeautyBean faceBeautyBean, String str, String str2, String str3, String str4, String str5, int i, int[] iArr, boolean z, int i2, Object obj) {
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int i3;
        int[] iArr2;
        boolean z2;
        if ((i2 & 1) != 0) {
            str6 = faceBeautyBean.imageName;
        } else {
            str6 = str;
        }
        if ((i2 & 2) != 0) {
            str7 = faceBeautyBean.textName;
        } else {
            str7 = str2;
        }
        if ((i2 & 4) != 0) {
            str8 = faceBeautyBean.defaultValueName;
        } else {
            str8 = str3;
        }
        if ((i2 & 8) != 0) {
            str9 = faceBeautyBean.type;
        } else {
            str9 = str4;
        }
        if ((i2 & 16) != 0) {
            str10 = faceBeautyBean.hintTextName;
        } else {
            str10 = str5;
        }
        if ((i2 & 32) != 0) {
            i3 = faceBeautyBean.defaultValue;
        } else {
            i3 = i;
        }
        if ((i2 & 64) != 0) {
            iArr2 = faceBeautyBean.itemValues;
        } else {
            iArr2 = iArr;
        }
        if ((i2 & 128) != 0) {
            z2 = faceBeautyBean.isSingleItem;
        } else {
            z2 = z;
        }
        return faceBeautyBean.copy(str6, str7, str8, str9, str10, i3, iArr2, z2);
    }

    public final String component1() {
        return this.imageName;
    }

    public final String component2() {
        return this.textName;
    }

    public final String component3() {
        return this.defaultValueName;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.hintTextName;
    }

    public final int component6() {
        return this.defaultValue;
    }

    public final int[] component7() {
        return this.itemValues;
    }

    public final boolean component8() {
        return this.isSingleItem;
    }

    public final FaceBeautyBean copy(String str, String str2, String str3, String str4, String str5, int i, int[] iArr, boolean z) {
        Intrinsics.checkNotNullParameter(str, "imageName");
        Intrinsics.checkNotNullParameter(str2, "textName");
        Intrinsics.checkNotNullParameter(str3, "defaultValueName");
        Intrinsics.checkNotNullParameter(str4, "type");
        Intrinsics.checkNotNullParameter(str5, "hintTextName");
        Intrinsics.checkNotNullParameter(iArr, "itemValues");
        return new FaceBeautyBean(str, str2, str3, str4, str5, i, iArr, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceBeautyBean)) {
            return false;
        }
        FaceBeautyBean faceBeautyBean = (FaceBeautyBean) obj;
        if (Intrinsics.areEqual(this.imageName, faceBeautyBean.imageName) && Intrinsics.areEqual(this.textName, faceBeautyBean.textName) && Intrinsics.areEqual(this.defaultValueName, faceBeautyBean.defaultValueName) && Intrinsics.areEqual(this.type, faceBeautyBean.type) && Intrinsics.areEqual(this.hintTextName, faceBeautyBean.hintTextName) && this.defaultValue == faceBeautyBean.defaultValue && Intrinsics.areEqual(this.itemValues, faceBeautyBean.itemValues) && this.isSingleItem == faceBeautyBean.isSingleItem) {
            return true;
        }
        return false;
    }

    public final int getDefaultValue() {
        return this.defaultValue;
    }

    public final String getDefaultValueName() {
        return this.defaultValueName;
    }

    public final String getHintTextName() {
        return this.hintTextName;
    }

    public final String getImageName() {
        return this.imageName;
    }

    public final int[] getItemValues() {
        return this.itemValues;
    }

    public final String getTextName() {
        return this.textName;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int a2 = l65.a(this.defaultValue, nl.b(this.hintTextName, nl.b(this.type, nl.b(this.defaultValueName, nl.b(this.textName, this.imageName.hashCode() * 31, 31), 31), 31), 31), 31);
        return Boolean.hashCode(this.isSingleItem) + ((Arrays.hashCode(this.itemValues) + a2) * 31);
    }

    public final boolean isSingleItem() {
        return this.isSingleItem;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FaceBeautyBean(imageName=");
        sb.append(this.imageName);
        sb.append(", textName=");
        sb.append(this.textName);
        sb.append(", defaultValueName=");
        sb.append(this.defaultValueName);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", hintTextName=");
        sb.append(this.hintTextName);
        sb.append(", defaultValue=");
        sb.append(this.defaultValue);
        sb.append(", itemValues=");
        dl2.b(this.itemValues, sb, ", isSingleItem=");
        return lg2.c(sb, this.isSingleItem, ')');
    }

    public /* synthetic */ FaceBeautyBean(String str, String str2, String str3, String str4, String str5, int i, int[] iArr, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? 0 : i, iArr, (i2 & 128) != 0 ? true : z);
    }
}
