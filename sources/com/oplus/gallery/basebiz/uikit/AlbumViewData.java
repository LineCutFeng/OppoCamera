package com.oplus.gallery.basebiz.uikit;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.f2a;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.uln;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumViewData.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0016\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001QB\u0001\u0012\u0006\u0010J\u001a\u00020\r\u0012\u0006\u0010K\u001a\u00020\u000f\u0012\u0006\u0010L\u001a\u00020\r\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010$\u001a\u00020\u000f\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010=\u0012\b\b\u0002\u0010G\u001a\u00020\u000f¢\u0006\u0004\bM\u0010NB\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bM\u0010OJ\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u0000H\u0016R\"\u0010\u0018\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010*\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R$\u00103\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010D\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR\"\u0010G\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010%\u001a\u0004\bH\u0010'\"\u0004\bI\u0010)¨\u0006R"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "Lcom/oplus/aiunit/vision/uln;", "Landroid/os/Parcelable;", "Lcom/oplus/aiunit/vision/f2a;", "Landroid/graphics/Bitmap;", "getAdjustBitmap", "", "other", "", "equals", "isContentEquals", "needUpdateUI", "isThumbnailSame", "", "toString", "", "hashCode", "Landroid/os/Parcel;", "parcel", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "copy", "isMediaAlbum", "Z", "()Z", "setMediaAlbum", "(Z)V", "", "version", "J", "getVersion", "()J", "setVersion", "(J)V", "totalCount", "I", "getTotalCount", "()I", "setTotalCount", "(I)V", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subTitle", "getSubTitle", "setSubTitle", "description", "getDescription", "setDescription", "Lcom/oplus/aiunit/vision/ax1;", "thumbnail", "Lcom/oplus/aiunit/vision/ax1;", GalleryOpenProvider.GET_THUMBNAIL, "()Lcom/oplus/aiunit/vision/ax1;", "setThumbnail", "(Lcom/oplus/aiunit/vision/ax1;)V", "Landroid/os/Bundle;", "specifiedCount", "Landroid/os/Bundle;", "getSpecifiedCount", "()Landroid/os/Bundle;", "setSpecifiedCount", "(Landroid/os/Bundle;)V", "supportedAbilities", "getSupportedAbilities", "setSupportedAbilities", "albumId", "getAlbumId", "setAlbumId", "id", "position", "modelType", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ax1;Landroid/os/Bundle;Landroid/os/Bundle;I)V", "(Landroid/os/Parcel;)V", "Companion", "b", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class AlbumViewData extends uln implements Parcelable, f2a {
    public static final String SUPPORT_BLUR_BG = "support_blur_bg";
    public static final String SUPPORT_CAN_MOVE_OUT = "keyCanDeleted";
    public static final String SUPPORT_COVER_CROP_RECT = "cropRectKey";
    public static final String SUPPORT_COVER_DATE_MODIFIED_IN_SEC = "support_cover_date_modified_in_sec";
    public static final String SUPPORT_COVER_FILE_SIZE = "support_cover_file_size";
    public static final String SUPPORT_COVER_ID = "support_cover_id";
    public static final String SUPPORT_COVER_ROTATION = "support_cover_rotation";
    public static final String SUPPORT_EXTRA_NAMES = "support_extra_names";
    public static final String SUPPORT_GROUP_TYPE = "keyGroupType";
    public static final String SUPPORT_IS_ADDED = "keyIsAdded";
    public static final String SUPPORT_IS_SELF_ALBUM = "support_is_self_album";
    public static final String SUPPORT_IS_THIRD_APP_ALBUM = "support_is_third_app_album";
    public static final String SUPPORT_IS_VIRTUAL_ALBUM = "support_is_virtual_album";
    public static final String SUPPORT_RECYCLE_ALBUM_IS_NEED_VERIFY_PASSWORD = "support_recycle_album_is_need_verify_password";
    public static final String SUPPORT_SHOW_RED_DOT = "support_show_red_dot";
    private int albumId;
    private String description;
    private boolean isMediaAlbum;
    private Bundle specifiedCount;
    private String subTitle;
    private Bundle supportedAbilities;
    private ax1 thumbnail;
    private String title;
    private int totalCount;
    private long version;
    public static final b Companion = new b();
    @JvmField
    public static final Parcelable.Creator<AlbumViewData> CREATOR = new a();

    /* compiled from: AlbumViewData.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<AlbumViewData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AlbumViewData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AlbumViewData(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AlbumViewData[] newArray(int i) {
            return new AlbumViewData[i];
        }
    }

    /* compiled from: AlbumViewData.kt */
    /* loaded from: classes8.dex */
    public static final class b {
    }

    public /* synthetic */ AlbumViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, z, j, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? null : str3, (i4 & 128) != 0 ? null : str4, (i4 & 256) != 0 ? null : str5, (i4 & 512) != 0 ? null : ax1, (i4 & 1024) != 0 ? null : bundle, (i4 & 2048) != 0 ? null : bundle2, (i4 & 4096) != 0 ? -1 : i3);
    }

    public AlbumViewData copy() {
        return new AlbumViewData(getId(), getPosition(), getModelType(), this.isMediaAlbum, this.version, this.totalCount, this.title, this.subTitle, this.description, this.thumbnail, this.specifiedCount, this.supportedAbilities, this.albumId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (!(obj instanceof AlbumViewData)) {
            return false;
        }
        AlbumViewData albumViewData = (AlbumViewData) obj;
        if (!Intrinsics.areEqual(getId(), albumViewData.getId()) || getPosition() != albumViewData.getPosition() || this.totalCount != albumViewData.totalCount || !Intrinsics.areEqual(this.title, albumViewData.title) || !Intrinsics.areEqual(this.subTitle, albumViewData.subTitle) || !Intrinsics.areEqual(this.description, albumViewData.description)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.f2a
    public Bitmap getAdjustBitmap() {
        ax1 ax1 = this.thumbnail;
        if (ax1 != null) {
            return ax1.f;
        }
        return null;
    }

    public final int getAlbumId() {
        return this.albumId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Bundle getSpecifiedCount() {
        return this.specifiedCount;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final Bundle getSupportedAbilities() {
        return this.supportedAbilities;
    }

    public final ax1 getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final long getVersion() {
        return this.version;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int a2 = (u8b.a(this.version, Boolean.hashCode(this.isMediaAlbum) * 31, 31) + this.totalCount) * 31;
        String str = this.title;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = (a2 + i) * 31;
        String str2 = this.subTitle;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.description;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return i5 + i3;
    }

    @Override // com.oplus.aiunit.vision.uln
    public boolean isContentEquals(uln uln) {
        Object obj;
        if (!(uln instanceof AlbumViewData)) {
            return false;
        }
        AlbumViewData albumViewData = (AlbumViewData) uln;
        if (!Intrinsics.areEqual(getId(), albumViewData.getId()) || this.totalCount != albumViewData.totalCount || !Intrinsics.areEqual(this.title, albumViewData.title) || !Intrinsics.areEqual(this.subTitle, albumViewData.subTitle) || !Intrinsics.areEqual(this.description, albumViewData.description) || !Intrinsics.areEqual(this.thumbnail, albumViewData.thumbnail)) {
            return false;
        }
        Bundle bundle = this.supportedAbilities;
        Object obj2 = null;
        if (bundle != null) {
            obj = bundle.get(SUPPORT_SHOW_RED_DOT);
        } else {
            obj = null;
        }
        Bundle bundle2 = albumViewData.supportedAbilities;
        if (bundle2 != null) {
            obj2 = bundle2.get(SUPPORT_SHOW_RED_DOT);
        }
        if (Intrinsics.areEqual(obj, obj2)) {
            return true;
        }
        return false;
    }

    public final boolean isMediaAlbum() {
        return this.isMediaAlbum;
    }

    @Override // com.oplus.aiunit.vision.uln
    public boolean isThumbnailSame(uln uln) {
        if (!(uln instanceof AlbumViewData)) {
            return false;
        }
        return Intrinsics.areEqual(this.thumbnail, ((AlbumViewData) uln).thumbnail);
    }

    @Override // com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Boolean bool;
        if (!(uln instanceof AlbumViewData)) {
            return true;
        }
        AlbumViewData albumViewData = (AlbumViewData) uln;
        if (!Intrinsics.areEqual(getId(), albumViewData.getId()) || this.totalCount != albumViewData.totalCount || !Intrinsics.areEqual(this.title, albumViewData.title) || !Intrinsics.areEqual(this.subTitle, albumViewData.subTitle) || !Intrinsics.areEqual(this.description, albumViewData.description)) {
            return true;
        }
        Bundle bundle = this.supportedAbilities;
        Boolean bool2 = null;
        if (bundle != null) {
            obj = bundle.get(SUPPORT_COVER_ROTATION);
        } else {
            obj = null;
        }
        Bundle bundle2 = albumViewData.supportedAbilities;
        if (bundle2 != null) {
            obj2 = bundle2.get(SUPPORT_COVER_ROTATION);
        } else {
            obj2 = null;
        }
        if (!Intrinsics.areEqual(obj, obj2)) {
            return true;
        }
        Bundle bundle3 = this.supportedAbilities;
        if (bundle3 != null) {
            obj3 = bundle3.get(SUPPORT_COVER_CROP_RECT);
        } else {
            obj3 = null;
        }
        Bundle bundle4 = albumViewData.supportedAbilities;
        if (bundle4 != null) {
            obj4 = bundle4.get(SUPPORT_COVER_CROP_RECT);
        } else {
            obj4 = null;
        }
        if (!Intrinsics.areEqual(obj3, obj4)) {
            return true;
        }
        Bundle bundle5 = this.supportedAbilities;
        if (bundle5 != null) {
            obj5 = bundle5.get(SUPPORT_COVER_ID);
        } else {
            obj5 = null;
        }
        Bundle bundle6 = albumViewData.supportedAbilities;
        if (bundle6 != null) {
            obj6 = bundle6.get(SUPPORT_COVER_ID);
        } else {
            obj6 = null;
        }
        if (!Intrinsics.areEqual(obj5, obj6)) {
            return true;
        }
        Bundle bundle7 = this.supportedAbilities;
        if (bundle7 != null) {
            obj7 = bundle7.get(SUPPORT_COVER_DATE_MODIFIED_IN_SEC);
        } else {
            obj7 = null;
        }
        Bundle bundle8 = albumViewData.supportedAbilities;
        if (bundle8 != null) {
            obj8 = bundle8.get(SUPPORT_COVER_DATE_MODIFIED_IN_SEC);
        } else {
            obj8 = null;
        }
        if (!Intrinsics.areEqual(obj7, obj8)) {
            return true;
        }
        Bundle bundle9 = this.supportedAbilities;
        if (bundle9 != null) {
            obj9 = bundle9.get(SUPPORT_COVER_FILE_SIZE);
        } else {
            obj9 = null;
        }
        Bundle bundle10 = albumViewData.supportedAbilities;
        if (bundle10 != null) {
            obj10 = bundle10.get(SUPPORT_COVER_FILE_SIZE);
        } else {
            obj10 = null;
        }
        if (!Intrinsics.areEqual(obj9, obj10)) {
            return true;
        }
        Bundle bundle11 = this.supportedAbilities;
        if (bundle11 != null) {
            obj11 = bundle11.get(SUPPORT_SHOW_RED_DOT);
        } else {
            obj11 = null;
        }
        Bundle bundle12 = albumViewData.supportedAbilities;
        if (bundle12 != null) {
            obj12 = bundle12.get(SUPPORT_SHOW_RED_DOT);
        } else {
            obj12 = null;
        }
        if (!Intrinsics.areEqual(obj11, obj12)) {
            return true;
        }
        Bundle bundle13 = this.supportedAbilities;
        if (bundle13 != null) {
            bool = Boolean.valueOf(bundle13.getBoolean(SUPPORT_IS_ADDED));
        } else {
            bool = null;
        }
        Bundle bundle14 = albumViewData.supportedAbilities;
        if (bundle14 != null) {
            bool2 = Boolean.valueOf(bundle14.getBoolean(SUPPORT_IS_ADDED));
        }
        if (!Intrinsics.areEqual(bool, bool2)) {
            return true;
        }
        return false;
    }

    public final void setAlbumId(int i) {
        this.albumId = i;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setMediaAlbum(boolean z) {
        this.isMediaAlbum = z;
    }

    public final void setSpecifiedCount(Bundle bundle) {
        this.specifiedCount = bundle;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setSupportedAbilities(Bundle bundle) {
        this.supportedAbilities = bundle;
    }

    public final void setThumbnail(ax1 ax1) {
        this.thumbnail = ax1;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTotalCount(int i) {
        this.totalCount = i;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    @Override // java.lang.Object
    public String toString() {
        return "v:" + this.version + ",pos:" + getPosition() + FileHighlighter.PARAMS_DIVIDER + hma.l(this.title) + ",count:" + this.totalCount + ",type:" + getModelType() + ",id:" + getId() + FileHighlighter.PARAMS_DIVIDER + this.thumbnail;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(getId());
        parcel.writeInt(getPosition());
        parcel.writeString(getModelType());
        parcel.writeBoolean(this.isMediaAlbum);
        parcel.writeLong(this.version);
        parcel.writeInt(this.totalCount);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.description);
        parcel.writeBundle(this.specifiedCount);
        parcel.writeBundle(this.supportedAbilities);
        parcel.writeInt(this.albumId);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, int i3) {
        super(str, i, str2);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        this.isMediaAlbum = z;
        this.version = j;
        this.totalCount = i2;
        this.title = str3;
        this.subTitle = str4;
        this.description = str5;
        this.thumbnail = ax1;
        this.specifiedCount = bundle;
        this.supportedAbilities = bundle2;
        this.albumId = i3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AlbumViewData(android.os.Parcel r19) {
        /*
            r18 = this;
            r0 = r19
            java.lang.String r1 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = r19.readString()
            java.lang.String r2 = ""
            if (r1 != 0) goto L_0x0012
            r4 = r2
            goto L_0x0013
        L_0x0012:
            r4 = r1
        L_0x0013:
            int r5 = r19.readInt()
            java.lang.String r1 = r19.readString()
            if (r1 != 0) goto L_0x001f
            r6 = r2
            goto L_0x0020
        L_0x001f:
            r6 = r1
        L_0x0020:
            boolean r7 = r19.readBoolean()
            long r8 = r19.readLong()
            int r10 = r19.readInt()
            java.lang.String r11 = r19.readString()
            java.lang.String r12 = r19.readString()
            java.lang.String r13 = r19.readString()
            r14 = 0
            java.lang.Class<android.os.Bundle> r1 = android.os.Bundle.class
            java.lang.ClassLoader r2 = r1.getClassLoader()
            android.os.Bundle r15 = r0.readBundle(r2)
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Bundle r16 = r0.readBundle(r1)
            int r17 = r19.readInt()
            r3 = r18
            r3.<init>(r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.uikit.AlbumViewData.<init>(android.os.Parcel):void");
    }
}
