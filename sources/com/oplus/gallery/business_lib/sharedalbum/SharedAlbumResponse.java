package com.oplus.gallery.business_lib.sharedalbum;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.gm5;
import com.oplus.aiunit.vision.lg2;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumResponse.kt */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u0012\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\bP\u0010QJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0004\u001a\u00020\u0000R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\nR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0018\u00010*8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001e\u001a\u0004\b2\u0010 \"\u0004\b3\u0010\"R\"\u00104\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R\"\u00107\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u0010 \"\u0004\b9\u0010\"R\"\u0010:\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001e\u001a\u0004\b;\u0010 \"\u0004\b<\u0010\"R\"\u0010=\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u0010\u001e\u001a\u0004\b>\u0010 \"\u0004\b?\u0010\"R\"\u0010@\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u0010\u0014\u001a\u0004\b@\u0010\u0016\"\u0004\bA\u0010\u0018R$\u0010C\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0011\u0010J\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\bI\u0010 R\u0011\u0010L\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\bK\u0010 R\u0011\u0010N\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\bM\u0010 R\u0011\u0010O\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\bO\u0010\u0016¨\u0006T"}, d2 = {"Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "Ljava/io/Serializable;", "", "toString", "clone", "albumId", "Ljava/lang/String;", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "(Ljava/lang/String;)V", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumUserResponse;", "owner", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumUserResponse;", "getOwner", "()Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumUserResponse;", "setOwner", "(Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumUserResponse;)V", "", "master", "Z", "getMaster", "()Z", "setMaster", "(Z)V", SmartOpenProvider.COLUMN_ALBUM_NAME, "getAlbumName", "setAlbumName", "", "type", "I", "getType", "()I", "setType", "(I)V", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumFileResponse;", "coverFile", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumFileResponse;", "getCoverFile", "()Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumFileResponse;", "setCoverFile", "(Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumFileResponse;)V", "", "counts", "Ljava/util/Map;", "getCounts", "()Ljava/util/Map;", "setCounts", "(Ljava/util/Map;)V", "allCount", "getAllCount", "setAllCount", "changeName", "getChangeName", "setChangeName", "changeCover", "getChangeCover", "setChangeCover", "inviteOther", "getInviteOther", "setInviteOther", "uploadFile", "getUploadFile", "setUploadFile", "isCoverThumbnailDownloaded", "setCoverThumbnailDownloaded", "", "extSaveTime", "Ljava/lang/Long;", "getExtSaveTime", "()Ljava/lang/Long;", "setExtSaveTime", "(Ljava/lang/Long;)V", "getTotalFileCount", "totalFileCount", "getImageCount", "imageCount", "getVideoCount", "videoCount", "isFamilyAtlas", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumResponse.kt\ncom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,156:1\n215#2,2:157\n*S KotlinDebug\n*F\n+ 1 SharedAlbumResponse.kt\ncom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse\n*L\n99#1:157,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SharedAlbumResponse implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    @SerializedName("atlasId")
    private String albumId;
    @SerializedName("atlasName")
    private String albumName;
    private int allCount;
    private int changeCover;
    private int changeName;
    private Map<Integer, Integer> counts;
    private SharedAlbumFileResponse coverFile;
    private Long extSaveTime;
    private int inviteOther;
    private boolean isCoverThumbnailDownloaded;
    private boolean master;
    private SharedAlbumUserResponse owner;
    private int type;
    private int uploadFile;

    /* compiled from: SharedAlbumResponse.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    @Override // java.lang.Object
    public final SharedAlbumResponse clone() {
        SharedAlbumResponse sharedAlbumResponse = new SharedAlbumResponse();
        sharedAlbumResponse.albumId = this.albumId;
        sharedAlbumResponse.owner = this.owner;
        sharedAlbumResponse.master = this.master;
        sharedAlbumResponse.albumName = this.albumName;
        sharedAlbumResponse.type = this.type;
        sharedAlbumResponse.coverFile = this.coverFile;
        sharedAlbumResponse.counts = this.counts;
        sharedAlbumResponse.allCount = this.allCount;
        sharedAlbumResponse.changeName = this.changeName;
        sharedAlbumResponse.changeCover = this.changeCover;
        sharedAlbumResponse.inviteOther = this.inviteOther;
        sharedAlbumResponse.uploadFile = this.uploadFile;
        sharedAlbumResponse.isCoverThumbnailDownloaded = this.isCoverThumbnailDownloaded;
        sharedAlbumResponse.extSaveTime = this.extSaveTime;
        return sharedAlbumResponse;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public final int getAllCount() {
        return this.allCount;
    }

    public final int getChangeCover() {
        return this.changeCover;
    }

    public final int getChangeName() {
        return this.changeName;
    }

    public final Map<Integer, Integer> getCounts() {
        return this.counts;
    }

    public final SharedAlbumFileResponse getCoverFile() {
        return this.coverFile;
    }

    public final Long getExtSaveTime() {
        return this.extSaveTime;
    }

    public final int getImageCount() {
        Integer num;
        Map<Integer, Integer> map = this.counts;
        if (map == null || (num = map.get(101)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int getInviteOther() {
        return this.inviteOther;
    }

    public final boolean getMaster() {
        return this.master;
    }

    public final SharedAlbumUserResponse getOwner() {
        return this.owner;
    }

    public final int getTotalFileCount() {
        Map<Integer, Integer> map = this.counts;
        int i = 0;
        if (map != null) {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                i += entry.getValue().intValue();
            }
        }
        return i;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUploadFile() {
        return this.uploadFile;
    }

    public final int getVideoCount() {
        Integer num;
        Map<Integer, Integer> map = this.counts;
        if (map == null || (num = map.get(103)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean isCoverThumbnailDownloaded() {
        return this.isCoverThumbnailDownloaded;
    }

    public final boolean isFamilyAtlas() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setAlbumName(String str) {
        this.albumName = str;
    }

    public final void setAllCount(int i) {
        this.allCount = i;
    }

    public final void setChangeCover(int i) {
        this.changeCover = i;
    }

    public final void setChangeName(int i) {
        this.changeName = i;
    }

    public final void setCounts(Map<Integer, Integer> map) {
        this.counts = map;
    }

    public final void setCoverFile(SharedAlbumFileResponse sharedAlbumFileResponse) {
        this.coverFile = sharedAlbumFileResponse;
    }

    public final void setCoverThumbnailDownloaded(boolean z) {
        this.isCoverThumbnailDownloaded = z;
    }

    public final void setExtSaveTime(Long l) {
        this.extSaveTime = l;
    }

    public final void setInviteOther(int i) {
        this.inviteOther = i;
    }

    public final void setMaster(boolean z) {
        this.master = z;
    }

    public final void setOwner(SharedAlbumUserResponse sharedAlbumUserResponse) {
        this.owner = sharedAlbumUserResponse;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUploadFile(int i) {
        this.uploadFile = i;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumResponse{albumId='");
        sb.append(this.albumId);
        sb.append("', owner=");
        sb.append(this.owner);
        sb.append(", master=");
        sb.append(this.master);
        sb.append(", albumName='");
        sb.append(gm5.f4648a.a(this.albumName));
        sb.append("', type=");
        sb.append(this.type);
        sb.append(", coverFile=");
        sb.append(this.coverFile);
        sb.append(", counts=");
        sb.append(this.counts);
        sb.append(", changeName=");
        sb.append(this.changeName);
        sb.append(", changeCover=");
        sb.append(this.changeCover);
        sb.append(", inviteOther=");
        sb.append(this.inviteOther);
        sb.append(", uploadFile=");
        sb.append(this.uploadFile);
        sb.append(", isCoverThumbnailDownloaded=");
        return lg2.c(sb, this.isCoverThumbnailDownloaded, '}');
    }
}
