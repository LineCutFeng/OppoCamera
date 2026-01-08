package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.u8b;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryItemBean.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\b\b\u0018\u00002\u00020\u0001:\u0001-BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JM\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u0006."}, d2 = {"Lcom/oplus/sharealbum/bean/QueryItemResponse;", "", "pageSize", "", "allCount", "complete", "", "pageSession", "", "index", "items", "", "Lcom/oplus/sharealbum/bean/QueryItemResponse$Item;", "(IIZLjava/lang/String;ILjava/util/List;)V", "getAllCount", "()I", "setAllCount", "(I)V", "getComplete", "()Z", "setComplete", "(Z)V", "getIndex", "setIndex", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getPageSession", "()Ljava/lang/String;", "setPageSession", "(Ljava/lang/String;)V", "getPageSize", "setPageSize", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "Item", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QueryItemResponse {
    private int allCount;
    private boolean complete;
    private int index;
    private List<Item> items;
    private String pageSession;
    private int pageSize;

    /* compiled from: QueryItemBean.kt */
    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\bC\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B½\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0016J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\t\u0010@\u001a\u00020\rHÆ\u0003J\t\u0010A\u001a\u00020\u000bHÆ\u0003J\t\u0010B\u001a\u00020\u000bHÆ\u0003J\t\u0010C\u001a\u00020\rHÆ\u0003J\t\u0010D\u001a\u00020\rHÆ\u0003J\t\u0010E\u001a\u00020\u000bHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u000bHÆ\u0003J\t\u0010N\u001a\u00020\rHÆ\u0003JÁ\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010P\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010S\u001a\u00020\u000bHÖ\u0001J\t\u0010T\u001a\u00020\u0003HÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0011\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u001a\u0010\u0012\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0018\"\u0004\b1\u0010\u001aR\u001a\u0010\u0014\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u0010\u001eR\u001a\u0010\u0010\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010\u001eR\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001c\"\u0004\b7\u0010\u001eR\u001a\u0010\u0013\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010!\"\u0004\b9\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010!\"\u0004\b=\u0010#¨\u0006U"}, d2 = {"Lcom/oplus/sharealbum/bean/QueryItemResponse$Item;", "", "itemId", "", "globalId", "albumId", "userId", "md5", "fileId", "filePath", "type", "", "duration", "", "height", "width", "size", "check", IndexProtocol.INFO_CREATE_TIME, "uploadTime", "orientation", "checkPayload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJJIIJJILjava/lang/String;)V", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "(Ljava/lang/String;)V", "getCheck", "()I", "setCheck", "(I)V", "getCheckPayload", "getCreateTime", "()J", "setCreateTime", "(J)V", "getDuration", "setDuration", "getFileId", "setFileId", "getFilePath", "setFilePath", "getGlobalId", "setGlobalId", "getHeight", "setHeight", "getItemId", "setItemId", "getMd5", "setMd5", "getOrientation", "setOrientation", "getSize", "setSize", "getType", "setType", "getUploadTime", "setUploadTime", "getUserId", "setUserId", "getWidth", "setWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Item {
        @SerializedName("atlasId")
        private String albumId;
        private int check;
        private final String checkPayload;
        private long createTime;
        private long duration;
        private String fileId;
        private String filePath;
        private String globalId;
        private long height;
        private String itemId;
        private String md5;
        private int orientation;
        private int size;
        private int type;
        private long uploadTime;
        private String userId;
        private long width;

        public Item() {
            this(null, null, null, null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 131071, null);
        }

        public final String component1() {
            return this.itemId;
        }

        public final long component10() {
            return this.height;
        }

        public final long component11() {
            return this.width;
        }

        public final int component12() {
            return this.size;
        }

        public final int component13() {
            return this.check;
        }

        public final long component14() {
            return this.createTime;
        }

        public final long component15() {
            return this.uploadTime;
        }

        public final int component16() {
            return this.orientation;
        }

        public final String component17() {
            return this.checkPayload;
        }

        public final String component2() {
            return this.globalId;
        }

        public final String component3() {
            return this.albumId;
        }

        public final String component4() {
            return this.userId;
        }

        public final String component5() {
            return this.md5;
        }

        public final String component6() {
            return this.fileId;
        }

        public final String component7() {
            return this.filePath;
        }

        public final int component8() {
            return this.type;
        }

        public final long component9() {
            return this.duration;
        }

        public final Item copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j, long j2, long j3, int i2, int i3, long j4, long j5, int i4, String str8) {
            Intrinsics.checkNotNullParameter(str, "itemId");
            return new Item(str, str2, str3, str4, str5, str6, str7, i, j, j2, j3, i2, i3, j4, j5, i4, str8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Item)) {
                return false;
            }
            Item item = (Item) obj;
            if (Intrinsics.areEqual(this.itemId, item.itemId) && Intrinsics.areEqual(this.globalId, item.globalId) && Intrinsics.areEqual(this.albumId, item.albumId) && Intrinsics.areEqual(this.userId, item.userId) && Intrinsics.areEqual(this.md5, item.md5) && Intrinsics.areEqual(this.fileId, item.fileId) && Intrinsics.areEqual(this.filePath, item.filePath) && this.type == item.type && this.duration == item.duration && this.height == item.height && this.width == item.width && this.size == item.size && this.check == item.check && this.createTime == item.createTime && this.uploadTime == item.uploadTime && this.orientation == item.orientation && Intrinsics.areEqual(this.checkPayload, item.checkPayload)) {
                return true;
            }
            return false;
        }

        public final String getAlbumId() {
            return this.albumId;
        }

        public final int getCheck() {
            return this.check;
        }

        public final String getCheckPayload() {
            return this.checkPayload;
        }

        public final long getCreateTime() {
            return this.createTime;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final String getFileId() {
            return this.fileId;
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final String getGlobalId() {
            return this.globalId;
        }

        public final long getHeight() {
            return this.height;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final String getMd5() {
            return this.md5;
        }

        public final int getOrientation() {
            return this.orientation;
        }

        public final int getSize() {
            return this.size;
        }

        public final int getType() {
            return this.type;
        }

        public final long getUploadTime() {
            return this.uploadTime;
        }

        public final String getUserId() {
            return this.userId;
        }

        public final long getWidth() {
            return this.width;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int hashCode = this.itemId.hashCode() * 31;
            String str = this.globalId;
            int i7 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i8 = (hashCode + i) * 31;
            String str2 = this.albumId;
            if (str2 == null) {
                i2 = 0;
            } else {
                i2 = str2.hashCode();
            }
            int i9 = (i8 + i2) * 31;
            String str3 = this.userId;
            if (str3 == null) {
                i3 = 0;
            } else {
                i3 = str3.hashCode();
            }
            int i10 = (i9 + i3) * 31;
            String str4 = this.md5;
            if (str4 == null) {
                i4 = 0;
            } else {
                i4 = str4.hashCode();
            }
            int i11 = (i10 + i4) * 31;
            String str5 = this.fileId;
            if (str5 == null) {
                i5 = 0;
            } else {
                i5 = str5.hashCode();
            }
            int i12 = (i11 + i5) * 31;
            String str6 = this.filePath;
            if (str6 == null) {
                i6 = 0;
            } else {
                i6 = str6.hashCode();
            }
            int a2 = l65.a(this.orientation, u8b.a(this.uploadTime, u8b.a(this.createTime, l65.a(this.check, l65.a(this.size, u8b.a(this.width, u8b.a(this.height, u8b.a(this.duration, l65.a(this.type, (i12 + i6) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
            String str7 = this.checkPayload;
            if (str7 != null) {
                i7 = str7.hashCode();
            }
            return a2 + i7;
        }

        public final void setAlbumId(String str) {
            this.albumId = str;
        }

        public final void setCheck(int i) {
            this.check = i;
        }

        public final void setCreateTime(long j) {
            this.createTime = j;
        }

        public final void setDuration(long j) {
            this.duration = j;
        }

        public final void setFileId(String str) {
            this.fileId = str;
        }

        public final void setFilePath(String str) {
            this.filePath = str;
        }

        public final void setGlobalId(String str) {
            this.globalId = str;
        }

        public final void setHeight(long j) {
            this.height = j;
        }

        public final void setItemId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.itemId = str;
        }

        public final void setMd5(String str) {
            this.md5 = str;
        }

        public final void setOrientation(int i) {
            this.orientation = i;
        }

        public final void setSize(int i) {
            this.size = i;
        }

        public final void setType(int i) {
            this.type = i;
        }

        public final void setUploadTime(long j) {
            this.uploadTime = j;
        }

        public final void setUserId(String str) {
            this.userId = str;
        }

        public final void setWidth(long j) {
            this.width = j;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Item(itemId=");
            sb.append(this.itemId);
            sb.append(", globalId=");
            sb.append(this.globalId);
            sb.append(", albumId=");
            sb.append(this.albumId);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", md5=");
            sb.append(this.md5);
            sb.append(", fileId=");
            sb.append(this.fileId);
            sb.append(", filePath=");
            sb.append(this.filePath);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", duration=");
            sb.append(this.duration);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(", width=");
            sb.append(this.width);
            sb.append(", size=");
            sb.append(this.size);
            sb.append(", check=");
            sb.append(this.check);
            sb.append(", createTime=");
            sb.append(this.createTime);
            sb.append(", uploadTime=");
            sb.append(this.uploadTime);
            sb.append(", orientation=");
            sb.append(this.orientation);
            sb.append(", checkPayload=");
            return q15.a(sb, this.checkPayload, ')');
        }

        public Item(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j, long j2, long j3, int i2, int i3, long j4, long j5, int i4, String str8) {
            Intrinsics.checkNotNullParameter(str, "itemId");
            this.itemId = str;
            this.globalId = str2;
            this.albumId = str3;
            this.userId = str4;
            this.md5 = str5;
            this.fileId = str6;
            this.filePath = str7;
            this.type = i;
            this.duration = j;
            this.height = j2;
            this.width = j3;
            this.size = i2;
            this.check = i3;
            this.createTime = j4;
            this.uploadTime = j5;
            this.orientation = i4;
            this.checkPayload = str8;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ Item(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, int r29, long r30, long r32, long r34, int r36, int r37, long r38, long r40, int r42, java.lang.String r43, int r44, kotlin.jvm.internal.DefaultConstructorMarker r45) {
            /*
            // Method dump skipped, instructions count: 188
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.sharealbum.bean.QueryItemResponse.Item.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, long, long, long, int, int, long, long, int, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    public QueryItemResponse() {
        this(0, 0, false, null, 0, null, 63, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.sharealbum.bean.QueryItemResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryItemResponse copy$default(QueryItemResponse queryItemResponse, int i, int i2, boolean z, String str, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = queryItemResponse.pageSize;
        }
        if ((i4 & 2) != 0) {
            i2 = queryItemResponse.allCount;
        }
        if ((i4 & 4) != 0) {
            z = queryItemResponse.complete;
        }
        if ((i4 & 8) != 0) {
            str = queryItemResponse.pageSession;
        }
        if ((i4 & 16) != 0) {
            i3 = queryItemResponse.index;
        }
        if ((i4 & 32) != 0) {
            list = queryItemResponse.items;
        }
        return queryItemResponse.copy(i, i2, z, str, i3, list);
    }

    public final int component1() {
        return this.pageSize;
    }

    public final int component2() {
        return this.allCount;
    }

    public final boolean component3() {
        return this.complete;
    }

    public final String component4() {
        return this.pageSession;
    }

    public final int component5() {
        return this.index;
    }

    public final List<Item> component6() {
        return this.items;
    }

    public final QueryItemResponse copy(int i, int i2, boolean z, String str, int i3, List<Item> list) {
        Intrinsics.checkNotNullParameter(str, "pageSession");
        return new QueryItemResponse(i, i2, z, str, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryItemResponse)) {
            return false;
        }
        QueryItemResponse queryItemResponse = (QueryItemResponse) obj;
        if (this.pageSize == queryItemResponse.pageSize && this.allCount == queryItemResponse.allCount && this.complete == queryItemResponse.complete && Intrinsics.areEqual(this.pageSession, queryItemResponse.pageSession) && this.index == queryItemResponse.index && Intrinsics.areEqual(this.items, queryItemResponse.items)) {
            return true;
        }
        return false;
    }

    public final int getAllCount() {
        return this.allCount;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    public final int getIndex() {
        return this.index;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final String getPageSession() {
        return this.pageSession;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        int i;
        int a2 = l65.a(this.index, nl.b(this.pageSession, rd5.a(this.complete, l65.a(this.allCount, Integer.hashCode(this.pageSize) * 31, 31), 31), 31), 31);
        List<Item> list = this.items;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return a2 + i;
    }

    public final void setAllCount(int i) {
        this.allCount = i;
    }

    public final void setComplete(boolean z) {
        this.complete = z;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setItems(List<Item> list) {
        this.items = list;
    }

    public final void setPageSession(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageSession = str;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QueryItemResponse(pageSize=");
        sb.append(this.pageSize);
        sb.append(", allCount=");
        sb.append(this.allCount);
        sb.append(", complete=");
        sb.append(this.complete);
        sb.append(", pageSession=");
        sb.append(this.pageSession);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", items=");
        return irl.a(sb, this.items, ')');
    }

    public QueryItemResponse(int i, int i2, boolean z, String str, int i3, List<Item> list) {
        Intrinsics.checkNotNullParameter(str, "pageSession");
        this.pageSize = i;
        this.allCount = i2;
        this.complete = z;
        this.pageSession = str;
        this.index = i3;
        this.items = list;
    }

    public /* synthetic */ QueryItemResponse(int i, int i2, boolean z, String str, int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? "" : str, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? CollectionsKt.emptyList() : list);
    }
}
