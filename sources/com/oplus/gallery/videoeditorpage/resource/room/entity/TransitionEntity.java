package com.oplus.gallery.videoeditorpage.resource.room.entity;

import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransitionEntity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 E2\u00020\u0001:\u0001EB}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0002\u0010\u0010J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\fHÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\fHÖ\u0001J\u0006\u0010>\u001a\u00020;J\u000e\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BJ\u000e\u0010?\u001a\u00020@2\u0006\u0010C\u001a\u00020\u0000J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u000e\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\n\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001a\u0010\r\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001a¨\u0006F"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/entity/TransitionEntity;", "", "id", "", "name", "nameId", "iconPath", "resourceId", "resourcePath", "resourceUrl", "md5", "downloadState", "", "progress", "builtin", "itemStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIII)V", "getBuiltin", "()I", "setBuiltin", "(I)V", "getDownloadState", "setDownloadState", "getIconPath", "()Ljava/lang/String;", "setIconPath", "(Ljava/lang/String;)V", "getId", "setId", "getItemStatus", "setItemStatus", "getMd5", "setMd5", "getName", "setName", "getNameId", "setNameId", "getProgress", "setProgress", "getResourceId", "setResourceId", "getResourcePath", "setResourcePath", "getResourceUrl", "setResourceUrl", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "isNeedDownloadFile", "mergeFrom", "", MapController.ITEM_LAYER_TAG, "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/TransitionItem;", Downloads.Impl.COLUMN_APP_DATA, "toString", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TransitionEntity {
    public static final Companion Companion = new Companion(null);
    public static final int ITEM_DOWNLOADING = 1;
    public static final int ITEM_WAIT_FOR_DOWNLOAD = 0;
    private int builtin;
    private int downloadState;
    private String iconPath;
    private String id;
    private int itemStatus;
    private String md5;
    private String name;
    private String nameId;
    private int progress;
    private String resourceId;
    private String resourcePath;
    private String resourceUrl;

    /* compiled from: TransitionEntity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/entity/TransitionEntity$Companion;", "", "()V", "ITEM_DOWNLOADING", "", "ITEM_WAIT_FOR_DOWNLOAD", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TransitionEntity() {
        this(null, null, null, null, null, null, null, null, 0, 0, 0, 0, GalleryOpenProvider.TYPE_RECOMMEND_ALL, null);
    }

    public final String component1() {
        return this.id;
    }

    public final int component10() {
        return this.progress;
    }

    public final int component11() {
        return this.builtin;
    }

    public final int component12() {
        return this.itemStatus;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.nameId;
    }

    public final String component4() {
        return this.iconPath;
    }

    public final String component5() {
        return this.resourceId;
    }

    public final String component6() {
        return this.resourcePath;
    }

    public final String component7() {
        return this.resourceUrl;
    }

    public final String component8() {
        return this.md5;
    }

    public final int component9() {
        return this.downloadState;
    }

    public final TransitionEntity copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "nameId");
        Intrinsics.checkNotNullParameter(str4, "iconPath");
        Intrinsics.checkNotNullParameter(str5, "resourceId");
        Intrinsics.checkNotNullParameter(str6, "resourcePath");
        Intrinsics.checkNotNullParameter(str7, "resourceUrl");
        Intrinsics.checkNotNullParameter(str8, "md5");
        return new TransitionEntity(str, str2, str3, str4, str5, str6, str7, str8, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransitionEntity)) {
            return false;
        }
        TransitionEntity transitionEntity = (TransitionEntity) obj;
        if (Intrinsics.areEqual(this.id, transitionEntity.id) && Intrinsics.areEqual(this.name, transitionEntity.name) && Intrinsics.areEqual(this.nameId, transitionEntity.nameId) && Intrinsics.areEqual(this.iconPath, transitionEntity.iconPath) && Intrinsics.areEqual(this.resourceId, transitionEntity.resourceId) && Intrinsics.areEqual(this.resourcePath, transitionEntity.resourcePath) && Intrinsics.areEqual(this.resourceUrl, transitionEntity.resourceUrl) && Intrinsics.areEqual(this.md5, transitionEntity.md5) && this.downloadState == transitionEntity.downloadState && this.progress == transitionEntity.progress && this.builtin == transitionEntity.builtin && this.itemStatus == transitionEntity.itemStatus) {
            return true;
        }
        return false;
    }

    public final int getBuiltin() {
        return this.builtin;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final String getIconPath() {
        return this.iconPath;
    }

    public final String getId() {
        return this.id;
    }

    public final int getItemStatus() {
        return this.itemStatus;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public int hashCode() {
        return Integer.hashCode(this.itemStatus) + l65.a(this.builtin, l65.a(this.progress, l65.a(this.downloadState, nl.b(this.md5, nl.b(this.resourceUrl, nl.b(this.resourcePath, nl.b(this.resourceId, nl.b(this.iconPath, nl.b(this.nameId, nl.b(this.name, this.id.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final boolean isNeedDownloadFile() {
        if ((this.downloadState & 2) != 2) {
            return true;
        }
        return false;
    }

    public final void mergeFrom(TransitionItem transitionItem) {
        Intrinsics.checkNotNullParameter(transitionItem, MapController.ITEM_LAYER_TAG);
        this.name = transitionItem.getNameText();
        this.nameId = transitionItem.getNameId();
        String iconPath = transitionItem.getIconPath();
        String str = "";
        if (iconPath == null) {
            iconPath = str;
        }
        this.iconPath = iconPath;
        String resourceId = transitionItem.getResourceId();
        if (resourceId == null) {
            resourceId = str;
        }
        this.resourceId = resourceId;
        String resourcePath = transitionItem.getResourcePath();
        if (resourcePath == null) {
            resourcePath = str;
        }
        this.resourcePath = resourcePath;
        String resourceUrl = transitionItem.getResourceUrl();
        if (resourceUrl == null) {
            resourceUrl = str;
        }
        this.resourceUrl = resourceUrl;
        String resourceMd5 = transitionItem.getResourceMd5();
        if (resourceMd5 != null) {
            str = resourceMd5;
        }
        this.md5 = str;
        this.downloadState = transitionItem.getDownloadState();
        this.progress = transitionItem.getProgress();
        this.builtin = transitionItem.getBuiltin();
    }

    public final void setBuiltin(int i) {
        this.builtin = i;
    }

    public final void setDownloadState(int i) {
        this.downloadState = i;
    }

    public final void setIconPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconPath = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setItemStatus(int i) {
        this.itemStatus = i;
    }

    public final void setMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.md5 = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setNameId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nameId = str;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setResourceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceId = str;
    }

    public final void setResourcePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourcePath = str;
    }

    public final void setResourceUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceUrl = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransitionEntity(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", nameId=");
        sb.append(this.nameId);
        sb.append(", iconPath=");
        sb.append(this.iconPath);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", resourcePath=");
        sb.append(this.resourcePath);
        sb.append(", resourceUrl=");
        sb.append(this.resourceUrl);
        sb.append(", md5=");
        sb.append(this.md5);
        sb.append(", downloadState=");
        sb.append(this.downloadState);
        sb.append(", progress=");
        sb.append(this.progress);
        sb.append(", builtin=");
        sb.append(this.builtin);
        sb.append(", itemStatus=");
        return kj1.a(sb, this.itemStatus, ')');
    }

    public TransitionEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "nameId");
        Intrinsics.checkNotNullParameter(str4, "iconPath");
        Intrinsics.checkNotNullParameter(str5, "resourceId");
        Intrinsics.checkNotNullParameter(str6, "resourcePath");
        Intrinsics.checkNotNullParameter(str7, "resourceUrl");
        Intrinsics.checkNotNullParameter(str8, "md5");
        this.id = str;
        this.name = str2;
        this.nameId = str3;
        this.iconPath = str4;
        this.resourceId = str5;
        this.resourcePath = str6;
        this.resourceUrl = str7;
        this.md5 = str8;
        this.downloadState = i;
        this.progress = i2;
        this.builtin = i3;
        this.itemStatus = i4;
    }

    public final void mergeFrom(TransitionEntity transitionEntity) {
        Intrinsics.checkNotNullParameter(transitionEntity, Downloads.Impl.COLUMN_APP_DATA);
        this.name = transitionEntity.name;
        this.nameId = transitionEntity.nameId;
        this.iconPath = transitionEntity.iconPath;
        this.resourceId = transitionEntity.resourceId;
        this.resourcePath = transitionEntity.resourcePath;
        this.resourceUrl = transitionEntity.resourceUrl;
        this.md5 = transitionEntity.md5;
        this.downloadState = transitionEntity.downloadState;
        this.progress = transitionEntity.progress;
        this.builtin = transitionEntity.builtin;
    }

    public /* synthetic */ TransitionEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? "" : str3, (i5 & 8) != 0 ? "" : str4, (i5 & 16) != 0 ? "" : str5, (i5 & 32) != 0 ? "" : str6, (i5 & 64) != 0 ? "" : str7, (i5 & 128) != 0 ? "" : str8, (i5 & 256) != 0 ? 0 : i, (i5 & 512) != 0 ? 0 : i2, (i5 & 1024) != 0 ? 0 : i3, (i5 & 2048) != 0 ? 0 : i4);
    }
}
