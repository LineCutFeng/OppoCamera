package com.oplus.tbluniformeditor.plugins.ipubeauty.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceBeautyBean.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0005\b\b\u0018\u0000 %2\u00020\u0001:\u0001%BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\t\u0010#\u001a\u00020!HÖ\u0001J\b\u0010$\u001a\u00020\u0003H\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/FaceBeautyBean;", "", "type", "", "imageName", "textName", "hintTextName", "defaultValueName", "itemValues", "", "isSingleItem", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[IZ)V", "getDefaultValueName", "()Ljava/lang/String;", "getHintTextName", "getImageName", "()Z", "getItemValues", "()[I", "getTextName", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "getMax", "", "getMin", "hashCode", "toString", "Companion", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FaceBeautyBean {
    private static final int INDEX_MAX = 1;
    private static final int INDEX_MIN = 0;
    private static final int INVALID_VALUE = -1;
    private static final String TAG = "FaceBeautyBean";
    private final String defaultValueName;
    private final String hintTextName;
    private final String imageName;
    private final boolean isSingleItem;
    private final int[] itemValues;
    private final String textName;
    private final String type;
    public static final Companion Companion = new Companion(null);
    private static final List<String> MULTIPLE_ITEM = CollectionsKt.listOf((Object[]) new String[]{FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.NATIVE.name(), FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.CLASSICAL.name(), FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.DEFAULT.name()});
    private static final int[] INVALID_ITEM_VALUES = {0, 0};

    /* compiled from: FaceBeautyBean.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rXT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/FaceBeautyBean$Companion;", "", "()V", "INDEX_MAX", "", "INDEX_MIN", "INVALID_ITEM_VALUES", "", "getINVALID_ITEM_VALUES", "()[I", "INVALID_VALUE", "MULTIPLE_ITEM", "", "", "TAG", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int[] getINVALID_ITEM_VALUES() {
            return FaceBeautyBean.INVALID_ITEM_VALUES;
        }

        private Companion() {
        }
    }

    public FaceBeautyBean(String str, String str2, String str3, String str4, String str5, int[] iArr, boolean z) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "imageName");
        Intrinsics.checkNotNullParameter(str3, "textName");
        Intrinsics.checkNotNullParameter(str4, "hintTextName");
        Intrinsics.checkNotNullParameter(str5, "defaultValueName");
        Intrinsics.checkNotNullParameter(iArr, "itemValues");
        this.type = str;
        this.imageName = str2;
        this.textName = str3;
        this.hintTextName = str4;
        this.defaultValueName = str5;
        this.itemValues = iArr;
        this.isSingleItem = z;
    }

    public static /* synthetic */ FaceBeautyBean copy$default(FaceBeautyBean faceBeautyBean, String str, String str2, String str3, String str4, String str5, int[] iArr, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = faceBeautyBean.type;
        }
        if ((i & 2) != 0) {
            str2 = faceBeautyBean.imageName;
        }
        if ((i & 4) != 0) {
            str3 = faceBeautyBean.textName;
        }
        if ((i & 8) != 0) {
            str4 = faceBeautyBean.hintTextName;
        }
        if ((i & 16) != 0) {
            str5 = faceBeautyBean.defaultValueName;
        }
        if ((i & 32) != 0) {
            iArr = faceBeautyBean.itemValues;
        }
        if ((i & 64) != 0) {
            z = faceBeautyBean.isSingleItem;
        }
        return faceBeautyBean.copy(str, str2, str3, str4, str5, iArr, z);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.imageName;
    }

    public final String component3() {
        return this.textName;
    }

    public final String component4() {
        return this.hintTextName;
    }

    public final String component5() {
        return this.defaultValueName;
    }

    public final int[] component6() {
        return this.itemValues;
    }

    public final boolean component7() {
        return this.isSingleItem;
    }

    public final FaceBeautyBean copy(String str, String str2, String str3, String str4, String str5, int[] iArr, boolean z) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "imageName");
        Intrinsics.checkNotNullParameter(str3, "textName");
        Intrinsics.checkNotNullParameter(str4, "hintTextName");
        Intrinsics.checkNotNullParameter(str5, "defaultValueName");
        Intrinsics.checkNotNullParameter(iArr, "itemValues");
        return new FaceBeautyBean(str, str2, str3, str4, str5, iArr, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceBeautyBean)) {
            return false;
        }
        FaceBeautyBean faceBeautyBean = (FaceBeautyBean) obj;
        if (Intrinsics.areEqual(this.type, faceBeautyBean.type) && Intrinsics.areEqual(this.imageName, faceBeautyBean.imageName) && Intrinsics.areEqual(this.textName, faceBeautyBean.textName) && Intrinsics.areEqual(this.hintTextName, faceBeautyBean.hintTextName) && Intrinsics.areEqual(this.defaultValueName, faceBeautyBean.defaultValueName) && Intrinsics.areEqual(this.itemValues, faceBeautyBean.itemValues) && this.isSingleItem == faceBeautyBean.isSingleItem) {
            return true;
        }
        return false;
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

    public final int getMax() {
        if (this.isSingleItem) {
            return this.itemValues[1];
        }
        return -1;
    }

    public final int getMin() {
        if (this.isSingleItem) {
            return this.itemValues[0];
        }
        return -1;
    }

    public final String getTextName() {
        return this.textName;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = (Arrays.hashCode(this.itemValues) + nl.b(this.defaultValueName, nl.b(this.hintTextName, nl.b(this.textName, nl.b(this.imageName, this.type.hashCode() * 31, 31), 31), 31), 31)) * 31;
        boolean z = this.isSingleItem;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        return hashCode + i;
    }

    public final boolean isSingleItem() {
        return this.isSingleItem;
    }

    public String toString() {
        return "FaceBeautyBean {imageName: " + this.imageName + ", textName: " + this.textName + " ,type: " + this.type + ",  hintTextId: " + this.hintTextName + ", hintTextName: " + this.hintTextName + ", defaultValueName: " + this.defaultValueName + ", itemValues: " + this.itemValues + ",}";
    }

    public /* synthetic */ FaceBeautyBean(String str, String str2, String str3, String str4, String str5, int[] iArr, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? "" : str4, str5, (i & 32) != 0 ? INVALID_ITEM_VALUES : iArr, (i & 64) != 0 ? !MULTIPLE_ITEM.contains(str) : z);
    }
}
