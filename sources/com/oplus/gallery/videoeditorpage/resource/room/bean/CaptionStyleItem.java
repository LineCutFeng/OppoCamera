package com.oplus.gallery.videoeditorpage.resource.room.bean;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.tmc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionStyleItem.kt */
@Entity(indices = {@Index(name = "index_caption_styles_style_id", unique = true, value = {"style_id"})}, tableName = "caption_styles")
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010E\u001a\u00020\u0004H\u0016J\b\u0010F\u001a\u00020\u0013H\u0016J\b\u0010G\u001a\u00020\u0013H\u0016J\b\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020\u0013H\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R \u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001e\u0010*\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001e\u0010-\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001e\u00100\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010\u0017R\u001e\u00103\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017R\u001e\u00106\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u0010\u0017R\u001e\u00109\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010$\"\u0004\b;\u0010&R\u001e\u0010<\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u0010\u0017R\u001e\u0010?\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0015\"\u0004\bA\u0010\u0017R\u001e\u0010B\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0015\"\u0004\bD\u0010\u0017¨\u0006K"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionStyleItem;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/Item;", "()V", "builtin", "", "getBuiltin", "()I", "setBuiltin", "(I)V", "downloadFinishedType", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionDownloadFinishedType;", "getDownloadFinishedType", "()Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionDownloadFinishedType;", "setDownloadFinishedType", "(Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionDownloadFinishedType;)V", "downloadState", "getDownloadState", "setDownloadState", "enIconUrl", "", "getEnIconUrl", "()Ljava/lang/String;", "setEnIconUrl", "(Ljava/lang/String;)V", "fontId", "getFontId", "setFontId", "fontItem", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;", "getFontItem", "()Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;", "setFontItem", "(Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;)V", "id", "", "getId", "()J", "setId", "(J)V", "localPath", "getLocalPath", "setLocalPath", "orderNum", "getOrderNum", "setOrderNum", "progress", "getProgress", "setProgress", "resourceId", "getResourceId", "setResourceId", "resourceMd5", "getResourceMd5", "setResourceMd5", "resourceUrl", "getResourceUrl", "setResourceUrl", "updatedDate", "getUpdatedDate", "setUpdatedDate", "version", "getVersion", "setVersion", "zhIconUrl", "getZhIconUrl", "setZhIconUrl", "zipLocalPath", "getZipLocalPath", "setZipLocalPath", "getItemDownloadState", "getItemUniqueId", "getItemVersion", "isBuiltin", "", "toString", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CaptionStyleItem extends Item {
    @ColumnInfo(name = "builtin")
    private int builtin;
    @ColumnInfo(name = "download_state")
    private int downloadState;
    @Ignore
    private CaptionFontItem fontItem;
    @PrimaryKey(autoGenerate = true)
    private long id;
    @ColumnInfo(name = "order_num")
    private int orderNum;
    @Ignore
    private int progress;
    @ColumnInfo(name = MapBundleKey.MapObjKey.OBJ_STYLE_ID)
    private String resourceId = "";
    @ColumnInfo(name = "style_url")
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
    @ColumnInfo(name = "font_id")
    private String fontId = "";
    @ColumnInfo(name = "version")
    private String version = "";
    @Ignore
    private String zipLocalPath = "";
    @Ignore
    private CaptionDownloadFinishedType downloadFinishedType = CaptionDownloadFinishedType.NOT_DOWNLOAD;

    public final int getBuiltin() {
        return this.builtin;
    }

    public final CaptionDownloadFinishedType getDownloadFinishedType() {
        return this.downloadFinishedType;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final String getEnIconUrl() {
        return this.enIconUrl;
    }

    public final String getFontId() {
        return this.fontId;
    }

    public final CaptionFontItem getFontItem() {
        return this.fontItem;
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

    public final void setDownloadFinishedType(CaptionDownloadFinishedType captionDownloadFinishedType) {
        Intrinsics.checkNotNullParameter(captionDownloadFinishedType, "<set-?>");
        this.downloadFinishedType = captionDownloadFinishedType;
    }

    public final void setDownloadState(int i) {
        this.downloadState = i;
    }

    public final void setEnIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enIconUrl = str;
    }

    public final void setFontId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontId = str;
    }

    public final void setFontItem(CaptionFontItem captionFontItem) {
        this.fontItem = captionFontItem;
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
        StringBuilder sb = new StringBuilder("CaptionStyleItem{id='");
        sb.append(this.id);
        sb.append("', styleId='");
        sb.append(this.resourceId);
        sb.append("', styleUrl='");
        sb.append(hma.l(this.resourceUrl));
        sb.append("', zhIconUrl='");
        sb.append(hma.l(this.zhIconUrl));
        sb.append("', enIconUrl='");
        sb.append(hma.l(this.enIconUrl));
        sb.append("', downloadState='");
        sb.append(this.downloadState);
        sb.append("', localPath='");
        sb.append(hma.l(this.localPath));
        sb.append("', version='");
        sb.append(this.version);
        sb.append("', fontId='");
        sb.append(this.fontId);
        sb.append("', orderNum='");
        sb.append(this.orderNum);
        sb.append("', resourceMd5='");
        sb.append(this.resourceMd5);
        sb.append("', updatedDate='");
        return tmc.a(sb, this.updatedDate, "'}");
    }
}
