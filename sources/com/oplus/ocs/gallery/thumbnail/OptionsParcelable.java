package com.oplus.ocs.gallery.thumbnail;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OptionsParcelable.kt */
@Deprecated(message = "过时了, 该类已搬移至com.oplus.ocs.gallery.galleryService", replaceWith = @ReplaceWith(expression = "com.oplus.ocs.gallery.galleryService.OptionsParcelable", imports = {}))
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0012\n\u0002\b\r\b\u0007\u0018\u0000 U2\u00020\u0001:\u0001VB\t\b\u0016¢\u0006\u0004\bQ\u0010RB\u0011\b\u0016\u0012\u0006\u0010S\u001a\u00020\u0004¢\u0006\u0004\bQ\u0010TJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0014\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\"\u0010,\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0014\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\"\u0010/\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001d\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\"\u00102\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001d\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010!R\"\u00105\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001d\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010!R\"\u00108\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0014\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u0010\u0018R\"\u0010;\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001d\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010!R\"\u0010>\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001d\u001a\u0004\b?\u0010\u001f\"\u0004\b@\u0010!R$\u0010A\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010$\u001a\u0004\bH\u0010&\"\u0004\bI\u0010(R$\u0010K\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006W"}, d2 = {"Lcom/oplus/ocs/gallery/thumbnail/OptionsParcelable;", "Landroid/os/Parcelable;", "", "describeContents", "Landroid/os/Parcel;", "dest", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "", "toString", "Landroid/graphics/Bitmap;", "mInBitmap", "Landroid/graphics/Bitmap;", "getMInBitmap", "()Landroid/graphics/Bitmap;", "setMInBitmap", "(Landroid/graphics/Bitmap;)V", "", "mInMutable", "Z", "getMInMutable", "()Z", "setMInMutable", "(Z)V", "mInJustDecodeBounds", "getMInJustDecodeBounds", "setMInJustDecodeBounds", "mInSampleSize", "I", "getMInSampleSize", "()I", "setMInSampleSize", "(I)V", "Landroid/graphics/Bitmap$Config;", "mInPreferredConfig", "Landroid/graphics/Bitmap$Config;", "getMInPreferredConfig", "()Landroid/graphics/Bitmap$Config;", "setMInPreferredConfig", "(Landroid/graphics/Bitmap$Config;)V", "mInPremultiplied", "getMInPremultiplied", "setMInPremultiplied", "mInDither", "getMInDither", "setMInDither", "mInDensity", "getMInDensity", "setMInDensity", "mInTargetDensity", "getMInTargetDensity", "setMInTargetDensity", "mInScreenDensity", "getMInScreenDensity", "setMInScreenDensity", "mInScaled", "getMInScaled", "setMInScaled", "mOutWidth", "getMOutWidth", "setMOutWidth", "mOutHeight", "getMOutHeight", "setMOutHeight", "mOutMimeType", "Ljava/lang/String;", "getMOutMimeType", "()Ljava/lang/String;", "setMOutMimeType", "(Ljava/lang/String;)V", "mOutConfig", "getMOutConfig", "setMOutConfig", "", "mInTempStorage", "[B", "getMInTempStorage", "()[B", "setMInTempStorage", "([B)V", "<init>", "()V", "parcel", "(Landroid/os/Parcel;)V", "Companion", "b", "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class OptionsParcelable implements Parcelable {
    private Bitmap mInBitmap;
    private int mInDensity;
    private boolean mInDither;
    private boolean mInJustDecodeBounds;
    private boolean mInMutable;
    private Bitmap.Config mInPreferredConfig;
    private boolean mInPremultiplied;
    private int mInSampleSize;
    private boolean mInScaled;
    private int mInScreenDensity;
    private int mInTargetDensity;
    private byte[] mInTempStorage;
    private Bitmap.Config mOutConfig;
    private int mOutHeight;
    private String mOutMimeType;
    private int mOutWidth;
    public static final b Companion = new b();
    @JvmField
    public static final Parcelable.Creator<OptionsParcelable> CREATOR = new a();

    /* compiled from: OptionsParcelable.kt */
    /* loaded from: classes11.dex */
    public static final class a implements Parcelable.Creator<OptionsParcelable> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final OptionsParcelable createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new OptionsParcelable(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final OptionsParcelable[] newArray(int i) {
            return new OptionsParcelable[i];
        }
    }

    /* compiled from: OptionsParcelable.kt */
    /* loaded from: classes11.dex */
    public static final class b {
    }

    public OptionsParcelable() {
        this.mInPreferredConfig = Bitmap.Config.ARGB_8888;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Bitmap getMInBitmap() {
        return this.mInBitmap;
    }

    public final int getMInDensity() {
        return this.mInDensity;
    }

    public final boolean getMInDither() {
        return this.mInDither;
    }

    public final boolean getMInJustDecodeBounds() {
        return this.mInJustDecodeBounds;
    }

    public final boolean getMInMutable() {
        return this.mInMutable;
    }

    public final Bitmap.Config getMInPreferredConfig() {
        return this.mInPreferredConfig;
    }

    public final boolean getMInPremultiplied() {
        return this.mInPremultiplied;
    }

    public final int getMInSampleSize() {
        return this.mInSampleSize;
    }

    public final boolean getMInScaled() {
        return this.mInScaled;
    }

    public final int getMInScreenDensity() {
        return this.mInScreenDensity;
    }

    public final int getMInTargetDensity() {
        return this.mInTargetDensity;
    }

    public final byte[] getMInTempStorage() {
        return this.mInTempStorage;
    }

    public final Bitmap.Config getMOutConfig() {
        return this.mOutConfig;
    }

    public final int getMOutHeight() {
        return this.mOutHeight;
    }

    public final String getMOutMimeType() {
        return this.mOutMimeType;
    }

    public final int getMOutWidth() {
        return this.mOutWidth;
    }

    public final void setMInBitmap(Bitmap bitmap) {
        this.mInBitmap = bitmap;
    }

    public final void setMInDensity(int i) {
        this.mInDensity = i;
    }

    public final void setMInDither(boolean z) {
        this.mInDither = z;
    }

    public final void setMInJustDecodeBounds(boolean z) {
        this.mInJustDecodeBounds = z;
    }

    public final void setMInMutable(boolean z) {
        this.mInMutable = z;
    }

    public final void setMInPreferredConfig(Bitmap.Config config) {
        this.mInPreferredConfig = config;
    }

    public final void setMInPremultiplied(boolean z) {
        this.mInPremultiplied = z;
    }

    public final void setMInSampleSize(int i) {
        this.mInSampleSize = i;
    }

    public final void setMInScaled(boolean z) {
        this.mInScaled = z;
    }

    public final void setMInScreenDensity(int i) {
        this.mInScreenDensity = i;
    }

    public final void setMInTargetDensity(int i) {
        this.mInTargetDensity = i;
    }

    public final void setMInTempStorage(byte[] bArr) {
        this.mInTempStorage = bArr;
    }

    public final void setMOutConfig(Bitmap.Config config) {
        this.mOutConfig = config;
    }

    public final void setMOutHeight(int i) {
        this.mOutHeight = i;
    }

    public final void setMOutMimeType(String str) {
        this.mOutMimeType = str;
    }

    public final void setMOutWidth(int i) {
        this.mOutWidth = i;
    }

    @Override // java.lang.Object
    public String toString() {
        return "OptionsParcelable{mInBitmap=" + this.mInBitmap + ", mInMutable=" + this.mInMutable + ", mInJustDecodeBounds=" + this.mInJustDecodeBounds + ", mInSampleSize=" + this.mInSampleSize + ", mInPreferredConfig=" + this.mInPreferredConfig + ", mInPremultiplied=" + this.mInPremultiplied + ", mInDither=" + this.mInDither + ", mInDensity=" + this.mInDensity + ", mInTargetDensity=" + this.mInTargetDensity + ", mInScreenDensity=" + this.mInScreenDensity + ", mInScaled=" + this.mInScaled + ", mOutWidth=" + this.mOutWidth + ", mOutHeight=" + this.mOutHeight + ", mOutMimeType='" + this.mOutMimeType + ", mOutConfig=" + this.mOutConfig + ", mInTempStorage=" + Arrays.toString(this.mInTempStorage) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeParcelable(this.mInBitmap, i);
        parcel.writeByte(this.mInMutable ? (byte) 1 : 0);
        parcel.writeByte(this.mInJustDecodeBounds ? (byte) 1 : 0);
        parcel.writeInt(this.mInSampleSize);
        Bitmap.Config config = this.mInPreferredConfig;
        int i3 = -1;
        if (config == null) {
            i2 = -1;
        } else {
            Intrinsics.checkNotNull(config);
            i2 = config.ordinal();
        }
        parcel.writeInt(i2);
        parcel.writeByte(this.mInPremultiplied ? (byte) 1 : 0);
        parcel.writeByte(this.mInDither ? (byte) 1 : 0);
        parcel.writeInt(this.mInDensity);
        parcel.writeInt(this.mInTargetDensity);
        parcel.writeInt(this.mInScreenDensity);
        parcel.writeByte(this.mInScaled ? (byte) 1 : 0);
        parcel.writeInt(this.mOutWidth);
        parcel.writeInt(this.mOutHeight);
        parcel.writeString(this.mOutMimeType);
        Bitmap.Config config2 = this.mOutConfig;
        if (config2 != null) {
            Intrinsics.checkNotNull(config2);
            i3 = config2.ordinal();
        }
        parcel.writeInt(i3);
        parcel.writeByteArray(this.mInTempStorage);
    }

    public OptionsParcelable(Parcel parcel) {
        Bitmap.Config config;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.mInPreferredConfig = Bitmap.Config.ARGB_8888;
        this.mInBitmap = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        boolean z = true;
        this.mInMutable = parcel.readByte() != 0;
        this.mInJustDecodeBounds = parcel.readByte() != 0;
        this.mInSampleSize = parcel.readInt();
        int readInt = parcel.readInt();
        Bitmap.Config config2 = null;
        if (readInt == -1) {
            config = null;
        } else {
            config = Bitmap.Config.values()[readInt];
        }
        this.mInPreferredConfig = config;
        this.mInPremultiplied = parcel.readByte() != 0;
        this.mInDither = parcel.readByte() != 0;
        this.mInDensity = parcel.readInt();
        this.mInTargetDensity = parcel.readInt();
        this.mInScreenDensity = parcel.readInt();
        this.mInScaled = parcel.readByte() == 0 ? false : z;
        this.mOutWidth = parcel.readInt();
        this.mOutHeight = parcel.readInt();
        this.mOutMimeType = parcel.readString();
        int readInt2 = parcel.readInt();
        this.mOutConfig = readInt2 != -1 ? Bitmap.Config.values()[readInt2] : config2;
        this.mInTempStorage = parcel.createByteArray();
    }
}
