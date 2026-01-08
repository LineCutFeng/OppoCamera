package com.oplus.gallery.videoeditorpage.resource.room.bean;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.tmc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionFontItem.kt */
@Entity(indices = {@Index(name = "index_caption_fonts_font_id", unique = true, value = {"font_id"})}, tableName = "caption_fonts")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010?\u001a\u00020\u0004H\u0016J\b\u0010@\u001a\u00020\rH\u0016J\b\u0010A\u001a\u00020\rH\u0016J\b\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020\rH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001e\u0010$\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001e\u0010*\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R\u001e\u0010-\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010\u0011R\u001e\u00100\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u0010\u0011R\u001e\u00103\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u0010 R\u001e\u00106\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u000f\"\u0004\b8\u0010\u0011R\u001e\u00109\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u000f\"\u0004\b;\u0010\u0011R\u001e\u0010<\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u000f\"\u0004\b>\u0010\u0011¨\u0006E"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/Item;", "()V", "builtin", "", "getBuiltin", "()I", "setBuiltin", "(I)V", "downloadState", "getDownloadState", "setDownloadState", "enIconUrl", "", "getEnIconUrl", "()Ljava/lang/String;", "setEnIconUrl", "(Ljava/lang/String;)V", "fontNameId", "getFontNameId", "setFontNameId", "fontNameResourceLocalPath", "getFontNameResourceLocalPath", "setFontNameResourceLocalPath", "fontNameResourceUrl", "getFontNameResourceUrl", "setFontNameResourceUrl", "id", "", "getId", "()J", "setId", "(J)V", "localPath", "getLocalPath", "setLocalPath", "orderNum", "getOrderNum", "setOrderNum", "progress", "getProgress", "setProgress", "resourceId", "getResourceId", "setResourceId", "resourceMd5", "getResourceMd5", "setResourceMd5", "resourceUrl", "getResourceUrl", "setResourceUrl", "updatedDate", "getUpdatedDate", "setUpdatedDate", "version", "getVersion", "setVersion", "zhIconUrl", "getZhIconUrl", "setZhIconUrl", "zipLocalPath", "getZipLocalPath", "setZipLocalPath", "getItemDownloadState", "getItemUniqueId", "getItemVersion", "isBuiltin", "", "toString", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CaptionFontItem extends Item {
    @ColumnInfo(name = "builtin")
    private int builtin;
    @ColumnInfo(name = "download_state")
    private int downloadState;
    @PrimaryKey(autoGenerate = true)
    private long id;
    @ColumnInfo(name = "order_num")
    private int orderNum;
    @Ignore
    private int progress;
    @ColumnInfo(name = "font_id")
    private String resourceId = "";
    @ColumnInfo(name = "font_name_id")
    private String fontNameId = "";
    @ColumnInfo(name = "font_name_resource_url")
    private String fontNameResourceUrl = "";
    @ColumnInfo(name = "font_name_resource_local_path")
    private String fontNameResourceLocalPath = "";
    @ColumnInfo(name = "font_url")
    private String resourceUrl = "";
    @ColumnInfo(name = "zh_icon_url")
    private String zhIconUrl = "";
    @ColumnInfo(name = "en_icon_url")
    private String enIconUrl = "";
    @ColumnInfo(name = "local_path")
    private String localPath = "";
    @ColumnInfo(name = "updated_date")
    private long updatedDate = System.currentTimeMillis();
    @ColumnInfo(name = "resource_md5")
    private String resourceMd5 = "";
    @ColumnInfo(name = "version")
    private String version = "";
    @Ignore
    private String zipLocalPath = "";

    public final int getBuiltin() {
        return this.builtin;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final String getEnIconUrl() {
        return this.enIconUrl;
    }

    public final String getFontNameId() {
        return this.fontNameId;
    }

    public final String getFontNameResourceLocalPath() {
        return this.fontNameResourceLocalPath;
    }

    public final String getFontNameResourceUrl() {
        return this.fontNameResourceUrl;
    }

    public final long getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public int getItemDownloadState() {
        return this.downloadState;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemUniqueId() {
        return this.resourceId;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemVersion() {
        return this.version;
    }

    public final String getLocalPath() {
        return this.localPath;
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

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public final long getUpdatedDate() {
        return this.updatedDate;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getZhIconUrl() {
        return this.zhIconUrl;
    }

    public final String getZipLocalPath() {
        return this.zipLocalPath;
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

    public final void setEnIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enIconUrl = str;
    }

    public final void setFontNameId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontNameId = str;
    }

    public final void setFontNameResourceLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontNameResourceLocalPath = str;
    }

    public final void setFontNameResourceUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontNameResourceUrl = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localPath = str;
    }

    public final void setOrderNum(int i) {
        this.orderNum = i;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setResourceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceId = str;
    }

    public final void setResourceMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceMd5 = str;
    }

    public final void setResourceUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceUrl = str;
    }

    public final void setUpdatedDate(long j) {
        this.updatedDate = j;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public final void setZhIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zhIconUrl = str;
    }

    public final void setZipLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zipLocalPath = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CaptionFontItem{id='");
        sb.append(this.id);
        sb.append("', fontId='");
        sb.append(this.resourceId);
        sb.append("', fontNameId='");
        sb.append(this.fontNameId);
        sb.append("', fontNameResourceUrl='");
        sb.append(hma.l(this.fontNameResourceUrl));
        sb.append("', fontNameResourceLocalPath='");
        sb.append(hma.l(this.fontNameResourceLocalPath));
        sb.append("', fontUrl='");
        sb.append(hma.l(this.resourceUrl));
        sb.append("', zhIconUrl='");
        sb.append(hma.l(this.zhIconUrl));
        sb.append("', enIconUrl='");
        sb.append(hma.l(this.enIconUrl));
        sb.append("', downloadState='");
        sb.append(this.downloadState);
        sb.append("', orderNum='");
        sb.append(this.orderNum);
        sb.append("', resourceMd5='");
        sb.append(this.resourceMd5);
        sb.append("', version='");
        sb.append(this.version);
        sb.append("', localPath='");
        sb.append(hma.l(this.localPath));
        sb.append("', updatedDate='");
        return tmc.a(sb, this.updatedDate, "'}");
    }
}
