package com.oplus.gallery.videoeditorpage.resource.room.bean;

import android.text.TextUtils;
import androidx.room.ColumnInfo;
import androidx.room.Ignore;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: BaseItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0005¢\u0006\u0002\u0010\u0002J\b\u00109\u001a\u00020\u0004H\u0016J\b\u0010:\u001a\u00020\nH\u0016J\n\u0010;\u001a\u0004\u0018\u00010\nH\u0017J\b\u0010<\u001a\u00020=H\u0017J\b\u0010>\u001a\u00020=H\u0007R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR \u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR \u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR \u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010'\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010\u000eR \u0010*\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000eR \u0010-\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000eR \u00100\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000eR\u001e\u00103\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010$\"\u0004\b5\u0010&R \u00106\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\f\"\u0004\b8\u0010\u000e¨\u0006@"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/BaseItem;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/Item;", "()V", "builtin", "", "getBuiltin", "()I", "setBuiltin", "(I)V", "category", "", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "chName", "getChName", "setChName", "downloadState", "getDownloadState", "setDownloadState", "enName", "getEnName", "setEnName", "newResource", "getNewResource", "setNewResource", "resourceHash", "getResourceHash", "setResourceHash", "resourcePath", "getResourcePath", "setResourcePath", "resourceSize", "", "getResourceSize", "()J", "setResourceSize", "(J)V", "resourceUrl", "getResourceUrl", "setResourceUrl", "thumbnailPath", "getThumbnailPath", "setThumbnailPath", "thumbnailUrl", "getThumbnailUrl", "setThumbnailUrl", "updateTime", "getUpdateTime", "setUpdateTime", "version", "getVersion", "setVersion", "zhName", "getZhName", "setZhName", "getItemDownloadState", "getItemVersion", "getName", "isBuiltin", "", "isNew", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class BaseItem extends Item {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_NEW = 1;
    public static final int DEFAULT_NORMAL = 0;
    @ColumnInfo(name = "builtin")
    private int builtin;
    @ColumnInfo(name = "category")
    private String category;
    @ColumnInfo(name = "ch_name")
    private String chName;
    @ColumnInfo(name = "download_state")
    private int downloadState;
    @ColumnInfo(name = "en_name")
    private String enName;
    @ColumnInfo(name = "new_resource")
    private int newResource;
    @ColumnInfo(name = "resource_hash")
    private String resourceHash;
    @ColumnInfo(name = "resource_path")
    private String resourcePath;
    @ColumnInfo(name = "resource_size")
    private long resourceSize;
    @ColumnInfo(name = "resource_url")
    private String resourceUrl;
    @ColumnInfo(name = "thumbnail_path")
    private String thumbnailPath;
    @ColumnInfo(name = "thumbnail_url")
    private String thumbnailUrl;
    @ColumnInfo(name = AppIds.UPDATE_TIME)
    private String updateTime;
    @ColumnInfo(name = "version")
    private long version;
    @ColumnInfo(name = "zh_name")
    private String zhName;

    /* compiled from: BaseItem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/BaseItem$Companion;", "", "()V", "DEFAULT_NEW", "", "DEFAULT_NORMAL", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final int getBuiltin() {
        return this.builtin;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getChName() {
        return this.chName;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final String getEnName() {
        return this.enName;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public int getItemDownloadState() {
        return this.downloadState;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemVersion() {
        return String.valueOf(this.version);
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item, com.oplus.aiunit.vision.sl6
    @Ignore
    public String getName() {
        if (ResourceUtils.c()) {
            if (!TextUtils.isEmpty(this.zhName)) {
                return this.zhName;
            }
        } else if (!ResourceUtils.d()) {
            return this.enName;
        } else {
            if (!TextUtils.isEmpty(this.chName)) {
                return this.chName;
            }
        }
        return this.enName;
    }

    public final int getNewResource() {
        return this.newResource;
    }

    public final String getResourceHash() {
        return this.resourceHash;
    }

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public final long getResourceSize() {
        return this.resourceSize;
    }

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final long getVersion() {
        return this.version;
    }

    public final String getZhName() {
        return this.zhName;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    @Ignore
    public boolean isBuiltin() {
        if (this.builtin == 1) {
            return true;
        }
        return false;
    }

    @Ignore
    public final boolean isNew() {
        if (this.newResource == 1) {
            return true;
        }
        return false;
    }

    public final void setBuiltin(int i) {
        this.builtin = i;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setChName(String str) {
        this.chName = str;
    }

    public final void setDownloadState(int i) {
        this.downloadState = i;
    }

    public final void setEnName(String str) {
        this.enName = str;
    }

    public final void setNewResource(int i) {
        this.newResource = i;
    }

    public final void setResourceHash(String str) {
        this.resourceHash = str;
    }

    public final void setResourcePath(String str) {
        this.resourcePath = str;
    }

    public final void setResourceSize(long j) {
        this.resourceSize = j;
    }

    public final void setResourceUrl(String str) {
        this.resourceUrl = str;
    }

    public final void setThumbnailPath(String str) {
        this.thumbnailPath = str;
    }

    public final void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    public final void setZhName(String str) {
        this.zhName = str;
    }
}
