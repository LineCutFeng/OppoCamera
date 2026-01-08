package com.oplus.gallery.videoeditorpage.resource.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransitionResponseBean.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u00108\u001a\u00020\u0004H\u0016R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\bR \u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR\u001e\u0010&\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\u0011R \u0010)\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR \u0010,\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\bR \u0010/\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0006\"\u0004\b1\u0010\bR \u00102\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010\bR\u001e\u00105\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\b¨\u00069"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/TransitionResponseBean;", "", "()V", "category", "", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "filePath", "getFilePath", "setFilePath", "fileSize", "", "getFileSize", "()I", "setFileSize", "(I)V", "iconPath", "getIconPath", "setIconPath", "iconUrl", "getIconUrl", "setIconUrl", "id", "getId", "setId", "isPreset", "", "()Z", "setPreset", "(Z)V", "nameId", "getNameId", "setNameId", "nameUrl", "getNameUrl", "setNameUrl", "position", "getPosition", "setPosition", "resourceMd5", "getResourceMd5", "setResourceMd5", "resourceUrl", "getResourceUrl", "setResourceUrl", "source", "getSource", "setSource", "updateTime", "getUpdateTime", "setUpdateTime", "version", "getVersion", "setVersion", "toString", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TransitionResponseBean {
    @SerializedName("category")
    private String category;
    @SerializedName("filePath")
    private String filePath;
    @SerializedName("fileSize")
    private int fileSize;
    @SerializedName("iconPath")
    private String iconPath;
    @SerializedName("transitionThumbnailMaterialUrl")
    private String iconUrl;
    @SerializedName("isPreset")
    private boolean isPreset;
    @SerializedName("nameEntryId")
    private String nameId;
    @SerializedName("nameEntryUrl")
    private String nameUrl;
    @SerializedName("transitionMaterialMd5")
    private String resourceMd5;
    @SerializedName("transitionMaterialUrl")
    private String resourceUrl;
    @SerializedName("source")
    private String source;
    @SerializedName("updateTime")
    private String updateTime;
    @SerializedName("transitionId")
    private String id = "";
    @SerializedName("position")
    private int position = -1;
    @SerializedName("version")
    private String version = "";

    public final String getCategory() {
        return this.category;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getFileSize() {
        return this.fileSize;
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

    public final String getNameId() {
        return this.nameId;
    }

    public final String getNameUrl() {
        return this.nameUrl;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getResourceMd5() {
        return this.resourceMd5;
    }

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final String getVersion() {
        return this.version;
    }

    public final boolean isPreset() {
        return this.isPreset;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFileSize(int i) {
        this.fileSize = i;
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
        this.nameId = str;
    }

    public final void setNameUrl(String str) {
        this.nameUrl = str;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setPreset(boolean z) {
        this.isPreset = z;
    }

    public final void setResourceMd5(String str) {
        this.resourceMd5 = str;
    }

    public final void setResourceUrl(String str) {
        this.resourceUrl = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransitionResponseBean(id=");
        sb.append(this.id);
        sb.append(", resourceUrl=");
        sb.append(this.resourceUrl);
        sb.append(", resourceMd5=");
        sb.append(this.resourceMd5);
        sb.append(", nameId=");
        sb.append(this.nameId);
        sb.append(", nameUrl=");
        sb.append(this.nameUrl);
        sb.append(", iconUri=");
        sb.append(this.iconUrl);
        sb.append(", iconPath=");
        sb.append(this.iconPath);
        sb.append(", filePath=");
        sb.append(this.filePath);
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", isPreset=");
        sb.append(this.isPreset);
        sb.append(", category=");
        sb.append(this.category);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", updateTime=");
        sb.append(this.updateTime);
        sb.append(", version=");
        return q15.a(sb, this.version, ')');
    }
}
