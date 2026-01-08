package com.oplus.gallery.framework.abilities.ocloudsync.metadatasync;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.ydb;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageFileMetaData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b3\n\u0002\u0010\u0006\n\u0002\b0\u0018\u0000 t2\u00020\u00012\u00020\u0002:\u0001uB\u0007¢\u0006\u0004\bq\u0010rB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bq\u0010sJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0006\u0010\n\u001a\u00020\tJ\b\u0010\u000b\u001a\u00020\u0005H\u0016R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\"\u0010\u001f\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R\"\u0010\"\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\"\u0010%\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0014\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\"\u0010(\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0014\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\"\u0010+\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0014\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R\"\u0010.\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010\r\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u0010\u0011R\"\u00101\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00107\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u0010\r\u001a\u0004\b8\u0010\u000f\"\u0004\b9\u0010\u0011R\"\u0010:\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b:\u0010\r\u001a\u0004\b;\u0010\u000f\"\u0004\b<\u0010\u0011R\"\u0010=\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u00102\u001a\u0004\b>\u00104\"\u0004\b?\u00106R\"\u0010@\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u00102\u001a\u0004\bA\u00104\"\u0004\bB\u00106R\"\u0010C\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u00102\u001a\u0004\bD\u00104\"\u0004\bE\u00106R\"\u0010G\u001a\u00020F8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR\"\u0010P\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bP\u0010\r\u001a\u0004\bQ\u0010\u000f\"\u0004\bR\u0010\u0011R\"\u0010S\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bS\u00102\u001a\u0004\bT\u00104\"\u0004\bU\u00106R\"\u0010V\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bV\u0010\r\u001a\u0004\bW\u0010\u000f\"\u0004\bX\u0010\u0011R\"\u0010Y\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bY\u00102\u001a\u0004\bZ\u00104\"\u0004\b[\u00106R\"\u0010\\\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\\\u00102\u001a\u0004\b]\u00104\"\u0004\b^\u00106R\"\u0010_\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b_\u0010\u0014\u001a\u0004\b`\u0010\u0016\"\u0004\ba\u0010\u0018R\"\u0010b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bb\u00102\u001a\u0004\bc\u00104\"\u0004\bd\u00106R\"\u0010e\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\be\u0010\u0014\u001a\u0004\bf\u0010\u0016\"\u0004\bg\u0010\u0018R\"\u0010h\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bh\u0010\r\u001a\u0004\bi\u0010\u000f\"\u0004\bj\u0010\u0011R\"\u0010k\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bk\u00102\u001a\u0004\bl\u00104\"\u0004\bm\u00106R\"\u0010n\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bn\u00102\u001a\u0004\bo\u00104\"\u0004\bp\u00106¨\u0006v"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/ImageFileMetaData;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "", "toMaskSensitiveInfoJson", "describeContents", "mBucketDisplayName", "Ljava/lang/String;", "getMBucketDisplayName", "()Ljava/lang/String;", "setMBucketDisplayName", "(Ljava/lang/String;)V", "", "mBucketId", "J", "getMBucketId", "()J", "setMBucketId", "(J)V", "mCshotId", "getMCshotId", "setMCshotId", "mRecycledDataP", "getMRecycledDataP", "setMRecycledDataP", "mOriginalData", "getMOriginalData", "setMOriginalData", "mDateAdded", "getMDateAdded", "setMDateAdded", "mDateModify", "getMDateModify", "setMDateModify", "mDateRecycled", "getMDateRecycled", "setMDateRecycled", "mDateTaken", "getMDateTaken", "setMDateTaken", "mDisplayName", "getMDisplayName", "setMDisplayName", "mDuration", "I", "getMDuration", "()I", "setMDuration", "(I)V", "mFileId", "getMFileId", "setMFileId", "mGlobalId", "getMGlobalId", "setMGlobalId", "mHeight", "getMHeight", "setMHeight", "fileMd5ChangedStatus", "getFileMd5ChangedStatus", "setFileMd5ChangedStatus", "mIsOnlyOriginal", "getMIsOnlyOriginal", "setMIsOnlyOriginal", "", "mLatitude", "D", "getMLatitude", "()D", "setMLatitude", "(D)V", "mLongitude", "getMLongitude", "setMLongitude", "mMd5", "getMMd5", "setMMd5", "mMediaType", "getMMediaType", "setMMediaType", "mMimeType", "getMMimeType", "setMMimeType", "mOrientation", "getMOrientation", "setMOrientation", "mRecycle", "getMRecycle", "setMRecycle", "mSize", "getMSize", "setMSize", "mTagFlags", "getMTagFlags", "setMTagFlags", "mTagFlags64", "getMTagFlags64", "setMTagFlags64", "mTitle", "getMTitle", "setMTitle", "mWidth", "getMWidth", "setMWidth", "mIsFavorite", "getMIsFavorite", "setMIsFavorite", "<init>", "()V", "(Landroid/os/Parcel;)V", "Companion", "b", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ImageFileMetaData implements Serializable, Parcelable {
    public static final int IS_FAVORITE_DEFAULT_VALUE = -1;
    private static final long serialVersionUID = 1;
    @SerializedName("is_filemd5_changed")
    private int fileMd5ChangedStatus;
    @SerializedName(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME)
    private String mBucketDisplayName;
    @SerializedName("bucket_id")
    private long mBucketId;
    @SerializedName("cshot_id")
    private long mCshotId;
    @SerializedName("data_added")
    private long mDateAdded;
    @SerializedName("date_modify")
    private long mDateModify;
    @SerializedName("date_recycled")
    private long mDateRecycled;
    @SerializedName("date_taken")
    private long mDateTaken;
    @SerializedName(GalleryOpenProvider.COLUMN_DISPLAY_NAME)
    private String mDisplayName;
    @SerializedName("duration")
    private int mDuration;
    @SerializedName("fileid")
    private String mFileId;
    @SerializedName("global_id")
    private String mGlobalId;
    @SerializedName("height")
    private int mHeight;
    @SerializedName("is_favorite")
    private int mIsFavorite;
    @SerializedName("only_origin")
    private int mIsOnlyOriginal;
    @SerializedName("latitude")
    private double mLatitude;
    @SerializedName("longitude")
    private double mLongitude;
    @SerializedName("md5")
    private String mMd5;
    @SerializedName("media_type")
    private int mMediaType;
    @SerializedName("mime_type")
    private String mMimeType;
    @SerializedName("orientation")
    private int mOrientation;
    @SerializedName("original_data")
    private String mOriginalData;
    @SerializedName("recycle")
    private int mRecycle;
    @SerializedName("data")
    private String mRecycledDataP;
    @SerializedName("size")
    private long mSize;
    @SerializedName("tagflags")
    private int mTagFlags;
    @SerializedName("tagflags64")
    private long mTagFlags64;
    @SerializedName("title")
    private String mTitle;
    @SerializedName("width")
    private int mWidth;
    public static final b Companion = new b();
    @JvmField
    public static final Parcelable.Creator<ImageFileMetaData> CREATOR = new a();

    /* compiled from: ImageFileMetaData.kt */
    /* loaded from: classes9.dex */
    public static final class a implements Parcelable.Creator<ImageFileMetaData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImageFileMetaData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageFileMetaData(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImageFileMetaData[] newArray(int i) {
            return new ImageFileMetaData[i];
        }
    }

    /* compiled from: ImageFileMetaData.kt */
    @SourceDebugExtension({"SMAP\nImageFileMetaData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFileMetaData.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/ImageFileMetaData$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b {
        public static ImageFileMetaData a(String str) {
            if (str != null) {
                return (ImageFileMetaData) ydb.c(str, ImageFileMetaData.class);
            }
            return null;
        }
    }

    public ImageFileMetaData() {
        this.mBucketDisplayName = "";
        this.mRecycledDataP = "";
        this.mOriginalData = "";
        this.mDisplayName = "";
        this.mFileId = "";
        this.mGlobalId = "";
        this.mMd5 = "";
        this.mMimeType = "";
        this.mTitle = "";
        this.mIsFavorite = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getFileMd5ChangedStatus() {
        return this.fileMd5ChangedStatus;
    }

    public final String getMBucketDisplayName() {
        return this.mBucketDisplayName;
    }

    public final long getMBucketId() {
        return this.mBucketId;
    }

    public final long getMCshotId() {
        return this.mCshotId;
    }

    public final long getMDateAdded() {
        return this.mDateAdded;
    }

    public final long getMDateModify() {
        return this.mDateModify;
    }

    public final long getMDateRecycled() {
        return this.mDateRecycled;
    }

    public final long getMDateTaken() {
        return this.mDateTaken;
    }

    public final String getMDisplayName() {
        return this.mDisplayName;
    }

    public final int getMDuration() {
        return this.mDuration;
    }

    public final String getMFileId() {
        return this.mFileId;
    }

    public final String getMGlobalId() {
        return this.mGlobalId;
    }

    public final int getMHeight() {
        return this.mHeight;
    }

    public final int getMIsFavorite() {
        return this.mIsFavorite;
    }

    public final int getMIsOnlyOriginal() {
        return this.mIsOnlyOriginal;
    }

    public final double getMLatitude() {
        return this.mLatitude;
    }

    public final double getMLongitude() {
        return this.mLongitude;
    }

    public final String getMMd5() {
        return this.mMd5;
    }

    public final int getMMediaType() {
        return this.mMediaType;
    }

    public final String getMMimeType() {
        return this.mMimeType;
    }

    public final int getMOrientation() {
        return this.mOrientation;
    }

    public final String getMOriginalData() {
        return this.mOriginalData;
    }

    public final int getMRecycle() {
        return this.mRecycle;
    }

    public final String getMRecycledDataP() {
        return this.mRecycledDataP;
    }

    public final long getMSize() {
        return this.mSize;
    }

    public final int getMTagFlags() {
        return this.mTagFlags;
    }

    public final long getMTagFlags64() {
        return this.mTagFlags64;
    }

    public final String getMTitle() {
        return this.mTitle;
    }

    public final int getMWidth() {
        return this.mWidth;
    }

    public final void setFileMd5ChangedStatus(int i) {
        this.fileMd5ChangedStatus = i;
    }

    public final void setMBucketDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mBucketDisplayName = str;
    }

    public final void setMBucketId(long j) {
        this.mBucketId = j;
    }

    public final void setMCshotId(long j) {
        this.mCshotId = j;
    }

    public final void setMDateAdded(long j) {
        this.mDateAdded = j;
    }

    public final void setMDateModify(long j) {
        this.mDateModify = j;
    }

    public final void setMDateRecycled(long j) {
        this.mDateRecycled = j;
    }

    public final void setMDateTaken(long j) {
        this.mDateTaken = j;
    }

    public final void setMDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mDisplayName = str;
    }

    public final void setMDuration(int i) {
        this.mDuration = i;
    }

    public final void setMFileId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mFileId = str;
    }

    public final void setMGlobalId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mGlobalId = str;
    }

    public final void setMHeight(int i) {
        this.mHeight = i;
    }

    public final void setMIsFavorite(int i) {
        this.mIsFavorite = i;
    }

    public final void setMIsOnlyOriginal(int i) {
        this.mIsOnlyOriginal = i;
    }

    public final void setMLatitude(double d) {
        this.mLatitude = d;
    }

    public final void setMLongitude(double d) {
        this.mLongitude = d;
    }

    public final void setMMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mMd5 = str;
    }

    public final void setMMediaType(int i) {
        this.mMediaType = i;
    }

    public final void setMMimeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mMimeType = str;
    }

    public final void setMOrientation(int i) {
        this.mOrientation = i;
    }

    public final void setMOriginalData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mOriginalData = str;
    }

    public final void setMRecycle(int i) {
        this.mRecycle = i;
    }

    public final void setMRecycledDataP(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mRecycledDataP = str;
    }

    public final void setMSize(long j) {
        this.mSize = j;
    }

    public final void setMTagFlags(int i) {
        this.mTagFlags = i;
    }

    public final void setMTagFlags64(long j) {
        this.mTagFlags64 = j;
    }

    public final void setMTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mTitle = str;
    }

    public final void setMWidth(int i) {
        this.mWidth = i;
    }

    public final String toMaskSensitiveInfoJson() {
        que que = que.b;
        String a2 = que.a(this.mBucketDisplayName);
        String str = "";
        if (a2 == null) {
            a2 = str;
        }
        this.mBucketDisplayName = a2;
        String a3 = que.a(this.mDisplayName);
        if (a3 == null) {
            a3 = str;
        }
        this.mDisplayName = a3;
        String a4 = que.a(this.mOriginalData);
        if (a4 == null) {
            a4 = str;
        }
        this.mOriginalData = a4;
        String a5 = que.a(this.mTitle);
        if (a5 != null) {
            str = a5;
        }
        this.mTitle = str;
        String h = ydb.h(this);
        Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
        return h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.mBucketDisplayName);
        parcel.writeLong(this.mBucketId);
        parcel.writeLong(this.mCshotId);
        parcel.writeString(this.mRecycledDataP);
        parcel.writeLong(this.mDateAdded);
        parcel.writeLong(this.mDateModify);
        parcel.writeLong(this.mDateRecycled);
        parcel.writeLong(this.mDateTaken);
        parcel.writeString(this.mDisplayName);
        parcel.writeInt(this.mDuration);
        parcel.writeString(this.mFileId);
        parcel.writeString(this.mGlobalId);
        parcel.writeInt(this.mHeight);
        parcel.writeInt(this.fileMd5ChangedStatus);
        parcel.writeInt(this.mIsOnlyOriginal);
        parcel.writeDouble(this.mLatitude);
        parcel.writeDouble(this.mLongitude);
        parcel.writeString(this.mMd5);
        parcel.writeInt(this.mMediaType);
        parcel.writeString(this.mMimeType);
        parcel.writeInt(this.mOrientation);
        parcel.writeInt(this.mRecycle);
        parcel.writeLong(this.mSize);
        parcel.writeInt(this.mTagFlags);
        parcel.writeLong(this.mTagFlags64);
        parcel.writeString(this.mTitle);
        parcel.writeInt(this.mWidth);
        parcel.writeInt(this.mIsFavorite);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ImageFileMetaData(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String readString = parcel.readString();
        String str = "";
        this.mBucketDisplayName = readString == null ? str : readString;
        this.mBucketId = parcel.readLong();
        this.mCshotId = parcel.readLong();
        String readString2 = parcel.readString();
        this.mRecycledDataP = readString2 == null ? str : readString2;
        this.mDateAdded = parcel.readLong();
        this.mDateModify = parcel.readLong();
        this.mDateRecycled = parcel.readLong();
        this.mDateTaken = parcel.readLong();
        String readString3 = parcel.readString();
        this.mDisplayName = readString3 == null ? str : readString3;
        this.mDuration = parcel.readInt();
        String readString4 = parcel.readString();
        this.mFileId = readString4 == null ? str : readString4;
        String readString5 = parcel.readString();
        this.mGlobalId = readString5 == null ? str : readString5;
        this.mHeight = parcel.readInt();
        this.fileMd5ChangedStatus = parcel.readInt();
        this.mIsOnlyOriginal = parcel.readInt();
        this.mLatitude = parcel.readDouble();
        this.mLongitude = parcel.readDouble();
        String readString6 = parcel.readString();
        this.mMd5 = readString6 == null ? str : readString6;
        this.mMediaType = parcel.readInt();
        String readString7 = parcel.readString();
        this.mMimeType = readString7 == null ? str : readString7;
        this.mOrientation = parcel.readInt();
        this.mRecycle = parcel.readInt();
        this.mSize = parcel.readLong();
        this.mTagFlags = parcel.readInt();
        this.mTagFlags64 = parcel.readLong();
        String readString8 = parcel.readString();
        this.mTitle = readString8 != null ? readString8 : str;
        this.mWidth = parcel.readInt();
        this.mIsFavorite = parcel.readInt();
    }
}
