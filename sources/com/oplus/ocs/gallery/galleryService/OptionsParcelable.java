package com.oplus.ocs.gallery.galleryService;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OptionsParcelable.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0012\n\u0002\b\r\u0018\u0000 U2\u00020\u0001:\u0001VB\t\b\u0016¢\u0006\u0004\bQ\u0010RB\u0011\b\u0016\u0012\u0006\u0010S\u001a\u00020\u0004¢\u0006\u0004\bQ\u0010TJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0014\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\"\u0010,\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0014\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\"\u0010/\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001d\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\"\u00102\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001d\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010!R\"\u00105\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001d\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010!R\"\u00108\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0014\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u0010\u0018R\"\u0010;\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001d\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010!R\"\u0010>\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001d\u001a\u0004\b?\u0010\u001f\"\u0004\b@\u0010!R$\u0010A\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010$\u001a\u0004\bH\u0010&\"\u0004\bI\u0010(R$\u0010K\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006W"}, d2 = {"Lcom/oplus/ocs/gallery/galleryService/OptionsParcelable;", "Landroid/os/Parcelable;", "", "describeContents", "Landroid/os/Parcel;", "dest", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "", "toString", "Landroid/graphics/Bitmap;", "inBitmap", "Landroid/graphics/Bitmap;", "getInBitmap", "()Landroid/graphics/Bitmap;", "setInBitmap", "(Landroid/graphics/Bitmap;)V", "", "inMutable", "Z", "getInMutable", "()Z", "setInMutable", "(Z)V", "inJustDecodeBounds", "getInJustDecodeBounds", "setInJustDecodeBounds", "inSampleSize", "I", "getInSampleSize", "()I", "setInSampleSize", "(I)V", "Landroid/graphics/Bitmap$Config;", "inPreferredConfig", "Landroid/graphics/Bitmap$Config;", "getInPreferredConfig", "()Landroid/graphics/Bitmap$Config;", "setInPreferredConfig", "(Landroid/graphics/Bitmap$Config;)V", "inPremultiplied", "getInPremultiplied", "setInPremultiplied", "inDither", "getInDither", "setInDither", "inDensity", "getInDensity", "setInDensity", "inTargetDensity", "getInTargetDensity", "setInTargetDensity", "inScreenDensity", "getInScreenDensity", "setInScreenDensity", "inScaled", "getInScaled", "setInScaled", "outWidth", "getOutWidth", "setOutWidth", "outHeight", "getOutHeight", "setOutHeight", "outMimeType", "Ljava/lang/String;", "getOutMimeType", "()Ljava/lang/String;", "setOutMimeType", "(Ljava/lang/String;)V", "outConfig", "getOutConfig", "setOutConfig", "", "inTempStorage", "[B", "getInTempStorage", "()[B", "setInTempStorage", "([B)V", "<init>", "()V", "parcel", "(Landroid/os/Parcel;)V", "Companion", "b", "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class OptionsParcelable implements Parcelable {
    private Bitmap inBitmap;
    private int inDensity;
    private boolean inDither;
    private boolean inJustDecodeBounds;
    private boolean inMutable;
    private Bitmap.Config inPreferredConfig;
    private boolean inPremultiplied;
    private int inSampleSize;
    private boolean inScaled;
    private int inScreenDensity;
    private int inTargetDensity;
    private byte[] inTempStorage;
    private Bitmap.Config outConfig;
    private int outHeight;
    private String outMimeType;
    private int outWidth;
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
        this.inPreferredConfig = Bitmap.Config.ARGB_8888;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Bitmap getInBitmap() {
        return this.inBitmap;
    }

    public final int getInDensity() {
        return this.inDensity;
    }

    public final boolean getInDither() {
        return this.inDither;
    }

    public final boolean getInJustDecodeBounds() {
        return this.inJustDecodeBounds;
    }

    public final boolean getInMutable() {
        return this.inMutable;
    }

    public final Bitmap.Config getInPreferredConfig() {
        return this.inPreferredConfig;
    }

    public final boolean getInPremultiplied() {
        return this.inPremultiplied;
    }

    public final int getInSampleSize() {
        return this.inSampleSize;
    }

    public final boolean getInScaled() {
        return this.inScaled;
    }

    public final int getInScreenDensity() {
        return this.inScreenDensity;
    }

    public final int getInTargetDensity() {
        return this.inTargetDensity;
    }

    public final byte[] getInTempStorage() {
        return this.inTempStorage;
    }

    public final Bitmap.Config getOutConfig() {
        return this.outConfig;
    }

    public final int getOutHeight() {
        return this.outHeight;
    }

    public final String getOutMimeType() {
        return this.outMimeType;
    }

    public final int getOutWidth() {
        return this.outWidth;
    }

    public final void setInBitmap(Bitmap bitmap) {
        this.inBitmap = bitmap;
    }

    public final void setInDensity(int i) {
        this.inDensity = i;
    }

    public final void setInDither(boolean z) {
        this.inDither = z;
    }

    public final void setInJustDecodeBounds(boolean z) {
        this.inJustDecodeBounds = z;
    }

    public final void setInMutable(boolean z) {
        this.inMutable = z;
    }

    public final void setInPreferredConfig(Bitmap.Config config) {
        this.inPreferredConfig = config;
    }

    public final void setInPremultiplied(boolean z) {
        this.inPremultiplied = z;
    }

    public final void setInSampleSize(int i) {
        this.inSampleSize = i;
    }

    public final void setInScaled(boolean z) {
        this.inScaled = z;
    }

    public final void setInScreenDensity(int i) {
        this.inScreenDensity = i;
    }

    public final void setInTargetDensity(int i) {
        this.inTargetDensity = i;
    }

    public final void setInTempStorage(byte[] bArr) {
        this.inTempStorage = bArr;
    }

    public final void setOutConfig(Bitmap.Config config) {
        this.outConfig = config;
    }

    public final void setOutHeight(int i) {
        this.outHeight = i;
    }

    public final void setOutMimeType(String str) {
        this.outMimeType = str;
    }

    public final void setOutWidth(int i) {
        this.outWidth = i;
    }

    @Override // java.lang.Object
    public String toString() {
        return "OptionsParcelable{mInBitmap=" + this.inBitmap + ", mInMutable=" + this.inMutable + ", mInJustDecodeBounds=" + this.inJustDecodeBounds + ", mInSampleSize=" + this.inSampleSize + ", mInPreferredConfig=" + this.inPreferredConfig + ", mInPremultiplied=" + this.inPremultiplied + ", mInDither=" + this.inDither + ", mInDensity=" + this.inDensity + ", mInTargetDensity=" + this.inTargetDensity + ", mInScreenDensity=" + this.inScreenDensity + ", mInScaled=" + this.inScaled + ", mOutWidth=" + this.outWidth + ", mOutHeight=" + this.outHeight + ", mOutMimeType='" + this.outMimeType + ", mOutConfig=" + this.outConfig + ", mInTempStorage=" + Arrays.toString(this.inTempStorage) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeParcelable(this.inBitmap, i);
        parcel.writeByte(this.inMutable ? (byte) 1 : 0);
        parcel.writeByte(this.inJustDecodeBounds ? (byte) 1 : 0);
        parcel.writeInt(this.inSampleSize);
        Bitmap.Config config = this.inPreferredConfig;
        int i3 = -1;
        if (config != null) {
            i2 = config.ordinal();
        } else {
            i2 = -1;
        }
        parcel.writeInt(i2);
        parcel.writeByte(this.inPremultiplied ? (byte) 1 : 0);
        parcel.writeByte(this.inDither ? (byte) 1 : 0);
        parcel.writeInt(this.inDensity);
        parcel.writeInt(this.inTargetDensity);
        parcel.writeInt(this.inScreenDensity);
        parcel.writeByte(this.inScaled ? (byte) 1 : 0);
        parcel.writeInt(this.outWidth);
        parcel.writeInt(this.outHeight);
        parcel.writeString(this.outMimeType);
        Bitmap.Config config2 = this.outConfig;
        if (config2 != null) {
            i3 = config2.ordinal();
        }
        parcel.writeInt(i3);
        parcel.writeByteArray(this.inTempStorage);
    }

    public OptionsParcelable(Parcel parcel) {
        Bitmap.Config config;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.inPreferredConfig = Bitmap.Config.ARGB_8888;
        this.inBitmap = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        boolean z = true;
        this.inMutable = parcel.readByte() != 0;
        this.inJustDecodeBounds = parcel.readByte() != 0;
        this.inSampleSize = parcel.readInt();
        int readInt = parcel.readInt();
        Bitmap.Config config2 = null;
        if (readInt == -1) {
            config = null;
        } else {
            config = Bitmap.Config.values()[readInt];
        }
        this.inPreferredConfig = config;
        this.inPremultiplied = parcel.readByte() != 0;
        this.inDither = parcel.readByte() != 0;
        this.inDensity = parcel.readInt();
        this.inTargetDensity = parcel.readInt();
        this.inScreenDensity = parcel.readInt();
        this.inScaled = parcel.readByte() == 0 ? false : z;
        this.outWidth = parcel.readInt();
        this.outHeight = parcel.readInt();
        this.outMimeType = parcel.readString();
        int readInt2 = parcel.readInt();
        this.outConfig = readInt2 != -1 ? Bitmap.Config.values()[readInt2] : config2;
        this.inTempStorage = parcel.createByteArray();
    }
}
