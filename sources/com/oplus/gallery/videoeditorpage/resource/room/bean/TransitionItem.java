package com.oplus.gallery.videoeditorpage.resource.room.bean;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import com.oplus.aiunit.vision.kj1;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: TransitionItem.kt */
@Entity(tableName = "transition")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010:\u001a\u00020\u0004H\u0016J\b\u0010;\u001a\u00020\rH\u0016J\b\u0010<\u001a\u00020\rH\u0016J\b\u0010=\u001a\u00020>H\u0016J\u0006\u0010?\u001a\u00020@J\b\u0010A\u001a\u00020\rH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R \u0010\u001b\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001e\u0010\u001e\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R \u0010!\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001e\u0010$\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR \u0010*\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R \u0010-\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010\u0011R*\u00101\u001a\u0004\u0018\u00010\r2\b\u00100\u001a\u0004\u0018\u00010\r8\u0006@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010\u0011R \u00104\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u000f\"\u0004\b6\u0010\u0011R\u001e\u00107\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u000f\"\u0004\b9\u0010\u0011¨\u0006B"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/TransitionItem;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/Item;", "()V", "builtin", "", "getBuiltin", "()I", "setBuiltin", "(I)V", "downloadState", "getDownloadState", "setDownloadState", "iconPath", "", "getIconPath", "()Ljava/lang/String;", "setIconPath", "(Ljava/lang/String;)V", "iconUrl", "getIconUrl", "setIconUrl", "id", "getId", "setId", "nameId", "getNameId", "setNameId", "namePath", "getNamePath", "setNamePath", "nameText", "getNameText", "setNameText", "nameUrl", "getNameUrl", "setNameUrl", "orderNum", "getOrderNum", "setOrderNum", "progress", "getProgress", "setProgress", "resourceId", "getResourceId", "setResourceId", "resourceMd5", "getResourceMd5", "setResourceMd5", "value", "resourcePath", "getResourcePath", "setResourcePath", "resourceUrl", "getResourceUrl", "setResourceUrl", "version", "getVersion", "setVersion", "getItemDownloadState", "getItemUniqueId", "getItemVersion", "isBuiltin", "", "toEntity", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/TransitionEntity;", "toString", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TransitionItem extends Item {
    @ColumnInfo(name = "builtin")
    private int builtin;
    @ColumnInfo(name = "download_state")
    private int downloadState;
    @ColumnInfo(name = "icon_path")
    private String iconPath;
    @ColumnInfo(name = "icon_url")
    private String iconUrl;
    @Ignore
    private String namePath;
    @ColumnInfo(name = "name_url")
    private String nameUrl;
    @ColumnInfo(name = "order_num")
    private int orderNum;
    @Ignore
    private int progress;
    @Ignore
    private String resourceId;
    @ColumnInfo(name = "resource_md5")
    private String resourceMd5;
    @ColumnInfo(name = "resource_path")
    private String resourcePath;
    @ColumnInfo(name = "resource_url")
    private String resourceUrl;
    @PrimaryKey
    @ColumnInfo(name = "_id")
    private String id = "";
    @Ignore
    private String nameText = "";
    @ColumnInfo(name = "name_id")
    private String nameId = "";
    @ColumnInfo
    private String version = "";

    public final int getBuiltin() {
        return this.builtin;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final String getIconPath() {
        return this.iconPath;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public int getItemDownloadState() {
        return this.downloadState;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemUniqueId() {
        return this.id;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemVersion() {
        String str = this.version;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final String getNamePath() {
        return this.namePath;
    }

    public final String getNameText() {
        return this.nameText;
    }

    public final String getNameUrl() {
        return this.nameUrl;
    }

    public final int getOrderNum() {
        return this.orderNum;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getResourceMd5() {
        return this.resourceMd5;
    }

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public final String getVersion() {
        return this.version;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public boolean isBuiltin() {
        if (this.builtin == 1) {
            return true;
        }
        return false;
    }

    public final void setBuiltin(int i) {
        this.builtin = i;
    }

    public final void setDownloadState(int i) {
        this.downloadState = i;
    }

    public final void setIconPath(String str) {
        this.iconPath = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setNameId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nameId = str;
    }

    public final void setNamePath(String str) {
        this.namePath = str;
    }

    public final void setNameText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nameText = str;
    }

    public final void setNameUrl(String str) {
        this.nameUrl = str;
    }

    public final void setOrderNum(int i) {
        this.orderNum = i;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setResourceMd5(String str) {
        this.resourceMd5 = str;
    }

    public final void setResourcePath(String str) {
        boolean z;
        String str2;
        if (str == null || !(StringsKt__StringsJVMKt.endsWith$default(str, "videotransition", false, 2, null))) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            str2 = str;
        } else if (str.endsWith("videotransition")) {
            String substring = str.substring(str.lastIndexOf("/") + 1);
            str2 = substring.substring(0, substring.indexOf(46));
        } else {
            str2 = "";
        }
        this.resourceId = str2;
        this.resourcePath = str;
    }

    public final void setResourceUrl(String str) {
        this.resourceUrl = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public final TransitionEntity toEntity() {
        String str = this.id;
        String str2 = this.nameText;
        String str3 = this.nameId;
        String str4 = this.iconPath;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = this.resourceId;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = this.resourcePath;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = this.resourceUrl;
        if (str7 == null) {
            str7 = "";
        }
        String str8 = this.resourceMd5;
        if (str8 == null) {
            str8 = "";
        }
        return new TransitionEntity(str, str2, str3, str4, str5, str6, str7, str8, this.downloadState, this.progress, this.builtin, 0, 2048, null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransitionItem(id='");
        sb.append(this.id);
        sb.append("', nameText='");
        sb.append(this.nameText);
        sb.append("', nameId='");
        sb.append(this.nameId);
        sb.append("', nameUrl=");
        sb.append(this.nameUrl);
        sb.append(", namePath=");
        sb.append(this.namePath);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", iconPath=");
        sb.append(this.iconPath);
        sb.append(", resourceUrl=");
        sb.append(this.resourceUrl);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", resourcePath=");
        sb.append(this.resourcePath);
        sb.append(", resourceMd5=");
        sb.append(this.resourceMd5);
        sb.append(", downloadState=");
        sb.append(this.downloadState);
        sb.append(", builtin=");
        sb.append(this.builtin);
        sb.append(", orderNum=");
        sb.append(this.orderNum);
        sb.append(", version='");
        sb.append(this.version);
        sb.append("', progress=");
        return kj1.a(sb, this.progress, ')');
    }
}
