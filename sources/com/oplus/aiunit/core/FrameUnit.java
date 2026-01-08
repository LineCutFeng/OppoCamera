package com.oplus.aiunit.core;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SharedMemory;
import android.system.ErrnoException;
import android.system.OsConstants;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.FrameTag;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.nx9;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class FrameUnit implements Parcelable {
    public static final Parcelable.Creator<FrameUnit> CREATOR = new Parcelable.Creator<FrameUnit>() { // from class: com.oplus.aiunit.core.FrameUnit.2
        @Override // android.os.Parcelable.Creator
        public FrameUnit createFromParcel(Parcel parcel) {
            return new FrameUnit(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public FrameUnit[] newArray(int i) {
            return new FrameUnit[i];
        }
    };
    public static final int FLAG_AUTO_CLEAN = 1;
    public static final int FLAG_FRAGMENT = 2;
    public static final int FLAG_FRAGMENT_PARENT = 4;
    private static final int FLAG_READ_BUFFER_FROM_BITMAP = 8;
    private static final String TAG = "FrameUnit";
    private IBinder mBitmap;
    private ByteBuffer mByteBuffer;
    private int mChannel;
    private int mFlag;
    private int mHeight;
    private int mImageFormat;
    private SharedMemory mSharedMemory;
    private String mStrUuid;
    private String mTag;
    private int mWidth;
    private Bitmap originBitmap;

    /* renamed from: com.oplus.aiunit.core.FrameUnit$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat;

        static {
            int[] iArr = new int[ImageFormat.values().length];
            $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat = iArr;
            try {
                iArr[ImageFormat.YUV_NV12.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.YUV_NV21.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.YUV_YU12.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.YUV_NV12_10B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.YUV_NV21_10B.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.YUV_YU12_10B.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.GRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.RGB565.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.BGR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.RGB.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.BGR_10B.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.RGB_10B.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.YUV_444.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.RGBA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.RGBA_10B.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.HARDWARE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.IGNORED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    static {
        try {
            System.loadLibrary("aiunit_sdk_core");
        } catch (Throwable th) {
            AILog.e(TAG, "FrameUnit load err. " + th.getMessage());
        }
    }

    public FrameUnit(FrameUnit frameUnit, Bitmap bitmap) {
        this.mWidth = -1;
        this.mHeight = -1;
        this.mChannel = -1;
        this.mImageFormat = ImageFormat.IGNORED.value();
        this.mBitmap = null;
        this.originBitmap = null;
        this.mSharedMemory = null;
        this.mFlag = 0;
        this.mTag = "";
        this.mStrUuid = frameUnit.getUUID();
        setFlag(2);
        frameUnit.setFlag(4);
        this.mByteBuffer = ByteBuffer.allocateDirect(bitmap.getByteCount());
        receiveBitmap(bitmap);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$new$0(ByteBuffer byteBuffer, FrameTag.FrameFragment frameFragment, int i) {
        return "limit is " + byteBuffer.limit() + " pos is " + byteBuffer.position() + " start is " + frameFragment.getStart() + "format is " + frameFragment.getImageFormat() + " buffer size is " + i;
    }

    private ImageFormat transform(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888) {
            return ImageFormat.RGBA;
        }
        if (config == Bitmap.Config.RGB_565) {
            return ImageFormat.RGB565;
        }
        if (config == Bitmap.Config.HARDWARE) {
            return ImageFormat.HARDWARE;
        }
        if (config == Bitmap.Config.ALPHA_8) {
            return ImageFormat.GRAY;
        }
        return ImageFormat.RGBA;
    }

    public static native byte[] yuv2RGB(int i, int i2, int[] iArr, byte[] bArr, byte[] bArr2, byte[] bArr3, int i3, int i4, int i5);

    public static native byte[] yuv2RGB2(int i, int i2, int[] iArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i3, int i4, int i5);

    public void cleanFlag() {
        this.mFlag = 0;
    }

    public void clear(Boolean bool) {
        Bitmap bitmap;
        AILog.d(TAG, "clear recycle = " + bool + ", binder = " + this.mBitmap);
        if (bool.booleanValue() && (bitmap = this.originBitmap) != null) {
            bitmap.recycle();
        }
        this.originBitmap = null;
        this.mBitmap = null;
    }

    public void close() {
        SharedMemory sharedMemory = this.mSharedMemory;
        if (sharedMemory != null) {
            sharedMemory.close();
        }
    }

    public void closeBuffer() {
        ByteBuffer byteBuffer;
        if (!isFragment() && (byteBuffer = this.mByteBuffer) != null) {
            SharedMemory.unmap(byteBuffer);
            this.mByteBuffer = null;
        }
    }

    public Bitmap createBitmap() {
        int i = AnonymousClass3.$SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[ImageFormat.find(getImageFormat()).ordinal()];
        if (i == 7) {
            Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ALPHA_8);
            ByteBuffer openBuffer = openBuffer();
            if (openBuffer == null) {
                return null;
            }
            createBitmap.copyPixelsFromBuffer(openBuffer);
            closeBuffer();
            return createBitmap;
        } else if (i == 10) {
            Bitmap createBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            ByteBuffer openBuffer2 = openBuffer();
            if (openBuffer2 == null) {
                return null;
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((getChannel() * (getHeight() * getWidth())) / 3) * 4);
            for (int i2 = 0; i2 < allocateDirect.capacity(); i2++) {
                if (i2 % 4 != 3) {
                    allocateDirect.put(openBuffer2.get());
                } else {
                    allocateDirect.put((byte) -1);
                }
            }
            allocateDirect.rewind();
            createBitmap2.copyPixelsFromBuffer(allocateDirect);
            closeBuffer();
            return createBitmap2;
        } else if (i != 14) {
            AILog.e(TAG, "invalid image format in createBitmap: " + getImageFormat());
            return null;
        } else {
            Bitmap createBitmap3 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            ByteBuffer openBuffer3 = openBuffer();
            if (openBuffer3 == null) {
                return null;
            }
            createBitmap3.copyPixelsFromBuffer(openBuffer3);
            closeBuffer();
            return createBitmap3;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bitmap getBinderBitmap() {
        return this.originBitmap;
    }

    public IBinder getBitmap() {
        return this.mBitmap;
    }

    public int getBufferSize() {
        ByteBuffer byteBuffer;
        if (isFragment() && (byteBuffer = this.mByteBuffer) != null) {
            return byteBuffer.capacity();
        }
        SharedMemory sharedMemory = this.mSharedMemory;
        if (sharedMemory == null) {
            AILog.e(TAG, "shared memory is null buffer size get failed.");
            return 0;
        }
        try {
            return sharedMemory.getSize();
        } catch (IllegalStateException e) {
            AILog.e(TAG, "getBufferSize failed. " + e.getMessage());
            return 0;
        }
    }

    public int getChannel() {
        return this.mChannel;
    }

    public byte[] getData() {
        AILog.i(TAG, "getData");
        byte[] bArr = new byte[getFrameSize()];
        ByteBuffer openBuffer = openBuffer();
        if (openBuffer == null) {
            return null;
        }
        openBuffer.rewind();
        openBuffer.get(bArr);
        closeBuffer();
        return bArr;
    }

    public double[] getDataDoubleArray() {
        ByteBuffer openBuffer = openBuffer(getFrameSize());
        double[] dArr = new double[this.mWidth * this.mHeight];
        if (openBuffer != null) {
            for (int i = 0; i < this.mWidth; i++) {
                dArr[i] = openBuffer.getDouble(i * 8);
            }
            closeBuffer();
            return dArr;
        }
        AILog.e(TAG, "getSpecialDataDoubleArray null");
        return null;
    }

    public double[][] getDataDoubleArray2D() {
        ByteBuffer openBuffer = openBuffer(getFrameSize());
        double[][] dArr = (double[][]) Array.newInstance(Double.TYPE, this.mWidth, this.mHeight);
        if (openBuffer != null) {
            for (int i = 0; i < this.mWidth; i++) {
                int i2 = 0;
                while (true) {
                    int i3 = this.mHeight;
                    if (i2 < i3) {
                        dArr[i][i2] = openBuffer.getDouble(((i3 * i) + i2) * 8);
                        i2++;
                    }
                }
            }
            closeBuffer();
            return dArr;
        }
        AILog.e(TAG, "getSpecialDataIntArray null");
        return null;
    }

    public float[] getDataFloatArray() {
        ByteBuffer openBuffer = openBuffer(getFrameSize());
        float[] fArr = new float[this.mWidth * this.mHeight];
        if (openBuffer != null) {
            for (int i = 0; i < this.mWidth; i++) {
                fArr[i] = openBuffer.getFloat(i * 4);
            }
            closeBuffer();
            return fArr;
        }
        AILog.e(TAG, "getSpecialDataFloatArray null");
        return null;
    }

    public float[][] getDataFloatArray2D() {
        ByteBuffer openBuffer = openBuffer(getFrameSize());
        float[][] fArr = (float[][]) Array.newInstance(Float.TYPE, this.mWidth, this.mHeight);
        if (openBuffer != null) {
            for (int i = 0; i < this.mWidth; i++) {
                int i2 = 0;
                while (true) {
                    int i3 = this.mHeight;
                    if (i2 < i3) {
                        fArr[i][i2] = openBuffer.getFloat(((i3 * i) + i2) * 4);
                        i2++;
                    }
                }
            }
            closeBuffer();
            return fArr;
        }
        AILog.e(TAG, "getSpecialDataIntArray null");
        return null;
    }

    public int[] getDataIntArray() {
        ByteBuffer openBuffer = openBuffer(getFrameSize());
        int[] iArr = new int[this.mWidth * this.mHeight];
        if (openBuffer != null) {
            for (int i = 0; i < this.mWidth; i++) {
                iArr[i] = openBuffer.getInt(i * 4);
            }
            closeBuffer();
            return iArr;
        }
        AILog.e(TAG, "getSpecialDataIntArray null");
        return null;
    }

    public int[][] getDataIntArray2D() {
        ByteBuffer openBuffer = openBuffer(getFrameSize());
        int[][] iArr = (int[][]) Array.newInstance(Integer.TYPE, this.mWidth, this.mHeight);
        if (openBuffer != null) {
            for (int i = 0; i < this.mWidth; i++) {
                int i2 = 0;
                while (true) {
                    int i3 = this.mHeight;
                    if (i2 < i3) {
                        iArr[i][i2] = openBuffer.getInt(((i3 * i) + i2) * 4);
                        i2++;
                    }
                }
            }
            closeBuffer();
            return iArr;
        }
        AILog.e(TAG, "getSpecialDataIntArray null");
        return null;
    }

    public int getFlag() {
        return this.mFlag;
    }

    public int getFrameSize() {
        return this.mWidth * this.mHeight * this.mChannel;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getImageFormat() {
        return this.mImageFormat;
    }

    public native byte getNativeByte(int i);

    public native double getNativeDouble(int i);

    public native float getNativeFloat(int i);

    public native int getNativeInt(int i);

    public native long getNativeLong(int i);

    public SharedMemory getSharedMemory() {
        return this.mSharedMemory;
    }

    public String getTag() {
        return this.mTag;
    }

    public String getUUID() {
        return this.mStrUuid;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean is10BitFormat() {
        if (this.mImageFormat < ImageFormat.YUV_NV21_10B.value() || this.mImageFormat >= ImageFormat.END.value()) {
            return false;
        }
        return true;
    }

    public boolean isAutoClean() {
        if ((this.mFlag & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean isFragment() {
        if ((this.mFlag & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean isFragmentParent() {
        if ((this.mFlag & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean isReadFromBitmap() {
        if ((this.mFlag & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean match(int i, int i2, int i3) {
        if (i == this.mWidth && i2 == this.mHeight && i3 == this.mChannel) {
            return true;
        }
        return false;
    }

    public void move(FrameUnit frameUnit) {
        if (!this.mStrUuid.equals(frameUnit.mStrUuid)) {
            AILog.e(TAG, "move uuid not match!");
            return;
        }
        this.mWidth = frameUnit.mWidth;
        this.mHeight = frameUnit.mHeight;
        this.mChannel = frameUnit.mChannel;
        this.mImageFormat = frameUnit.mImageFormat;
    }

    public ByteBuffer openBuffer(int i) {
        ByteBuffer byteBuffer = this.mByteBuffer;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        SharedMemory sharedMemory = this.mSharedMemory;
        if (sharedMemory != null) {
            try {
                sharedMemory.setProtect(OsConstants.PROT_READ | OsConstants.PROT_WRITE);
                this.mByteBuffer = this.mSharedMemory.mapReadWrite();
            } catch (ErrnoException | IllegalStateException e) {
                it1.b(e, new StringBuilder("set protect or map read write failed."), TAG);
            }
        } else {
            AILog.w(TAG, "shared memory is empty");
        }
        try {
            if (this.mByteBuffer == null) {
                this.mByteBuffer = ByteBuffer.allocate(i);
            }
        } catch (Throwable th) {
            AILog.e(TAG, "openBuffer from bitmap failed! " + th);
        }
        AILog.d(TAG, "openBuffer mByteBuffer = " + this.mByteBuffer);
        return this.mByteBuffer;
    }

    public void readFromParcel(Parcel parcel) {
        this.mStrUuid = parcel.readString();
        this.mWidth = parcel.readInt();
        this.mHeight = parcel.readInt();
        this.mChannel = parcel.readInt();
        this.mImageFormat = parcel.readInt();
        IBinder readStrongBinder = parcel.readStrongBinder();
        this.mBitmap = readStrongBinder;
        if (readStrongBinder != null) {
            try {
                this.originBitmap = IBitmap.Stub.asInterface(readStrongBinder).getBitmap();
                AILog.i(TAG, "readFromParcel: originBitmap = $originBitmap");
                if (this.originBitmap != null && this.mImageFormat == ImageFormat.HARDWARE.value()) {
                    setFlag(8);
                    this.mImageFormat = ImageFormat.RGBA.value();
                }
            } catch (Throwable th) {
                AILog.w(TAG, "readFromParcel getBitmap err. " + th);
            }
        }
    }

    public void receiveBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            AILog.e(TAG, "receiveBitmap, bitmap status error");
            return;
        }
        int bufferSize = getBufferSize();
        int byteCount = bitmap.getByteCount();
        if (bufferSize < byteCount) {
            AILog.e(TAG, nx9.a("bitmap size ", byteCount, ", more than buffer size ", bufferSize, " not supported. "));
            return;
        }
        setWidth(bitmap.getWidth());
        setHeight(bitmap.getHeight());
        ByteBuffer openBuffer = openBuffer();
        setImageFormatDirectly(transform(bitmap.getConfig()));
        if (openBuffer != null) {
            if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
                bitmap.copyPixelsToBuffer(openBuffer);
            }
            closeBuffer();
        }
    }

    public void restoreFrameUnit(FrameUnit frameUnit) {
        setSharedMemory(frameUnit.getSharedMemory());
        setFlag(frameUnit.getFlag());
        setTag(frameUnit.getTag());
    }

    public void setBinderBitmap(Bitmap bitmap) {
        this.originBitmap = bitmap;
        setBitmap(new IBitmap.Stub() { // from class: com.oplus.aiunit.core.FrameUnit.1
            @Override // com.oplus.aiunit.core.data.IBitmap
            public Bitmap getBitmap() {
                return FrameUnit.this.originBitmap;
            }
        });
    }

    public void setBitmap(IBinder iBinder) {
        this.mBitmap = iBinder;
    }

    public void setChannel(int i) {
        this.mChannel = i;
    }

    public void setData(byte[] bArr) {
        setData(bArr, 0);
    }

    public void setFlag(int i) {
        this.mFlag = i | this.mFlag;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setImageFormat(int i) {
        setImageFormatDirectly(ImageFormat.find(i));
    }

    public void setImageFormatDirectly(ImageFormat imageFormat) {
        switch (AnonymousClass3.$SwitchMap$com$oplus$aiunit$core$protocol$common$ImageFormat[imageFormat.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                this.mChannel = 1;
                break;
            case 8:
                this.mChannel = 2;
                break;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                this.mChannel = 3;
                break;
            case 14:
            case 15:
            case 16:
                this.mChannel = 4;
                break;
        }
        this.mImageFormat = imageFormat.value();
    }

    public native void setNativeByteArray(byte[] bArr, int i);

    public native void setNativeDoubleArray(double[] dArr, int i);

    public native void setNativeFloatArray(float[] fArr, int i);

    public native void setNativeIntArray(int[] iArr, int i);

    public native void setNativeLongArray(long[] jArr, int i);

    public void setSharedMemory(SharedMemory sharedMemory) {
        this.mSharedMemory = sharedMemory;
    }

    public void setSpecialDataDoubleArray(double[] dArr) {
        if (dArr == null) {
            AILog.e(TAG, "data is null.");
            return;
        }
        ByteBuffer openBuffer = openBuffer(dArr.length * 8);
        if (openBuffer != null) {
            for (int i = 0; i < dArr.length; i++) {
                openBuffer.putDouble(i * 8, dArr[i]);
            }
            closeBuffer();
        }
    }

    public void setSpecialDataDoubleArray2D(double[][] dArr) {
        if (dArr == null) {
            AILog.e(TAG, "data is null.");
            return;
        }
        ByteBuffer byteBuffer = this.mByteBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer openBuffer = openBuffer(this.mWidth * this.mHeight * 8);
        if (openBuffer != null) {
            for (double[] dArr2 : dArr) {
                for (double d : dArr2) {
                    openBuffer.putDouble(d);
                }
            }
            closeBuffer();
        }
    }

    public void setSpecialDataFloatArray(float[] fArr) {
        if (fArr == null) {
            AILog.e(TAG, "data is null.");
            return;
        }
        ByteBuffer openBuffer = openBuffer(fArr.length * 4);
        if (openBuffer != null) {
            for (int i = 0; i < fArr.length; i++) {
                openBuffer.putFloat(i * 4, fArr[i]);
            }
            closeBuffer();
        }
    }

    public void setSpecialDataFloatArray2D(float[][] fArr) {
        if (fArr == null) {
            AILog.e(TAG, "data is null.");
            return;
        }
        ByteBuffer openBuffer = openBuffer(this.mWidth * this.mHeight * 4);
        if (openBuffer != null) {
            for (float[] fArr2 : fArr) {
                for (float f : fArr2) {
                    openBuffer.putFloat(f);
                }
            }
            closeBuffer();
        }
    }

    public void setSpecialDataIntArray(int[] iArr) {
        if (iArr == null) {
            AILog.e(TAG, "data is null.");
            return;
        }
        ByteBuffer openBuffer = openBuffer(iArr.length * 4);
        if (openBuffer != null) {
            for (int i = 0; i < iArr.length; i++) {
                openBuffer.putInt(i * 4, iArr[i]);
            }
            closeBuffer();
        }
    }

    public void setSpecialDataIntArray2D(int[][] iArr) {
        if (iArr == null) {
            AILog.e(TAG, "data is null.");
            return;
        }
        ByteBuffer openBuffer = openBuffer(this.mWidth * this.mHeight * 4);
        if (openBuffer != null) {
            for (int[] iArr2 : iArr) {
                for (int i : iArr2) {
                    openBuffer.putInt(i);
                }
            }
            closeBuffer();
        }
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mStrUuid);
        parcel.writeInt(this.mWidth);
        parcel.writeInt(this.mHeight);
        parcel.writeInt(this.mChannel);
        parcel.writeInt(this.mImageFormat);
        parcel.writeStrongBinder(this.mBitmap);
    }

    public void setData(byte[] bArr, int i) {
        if (bArr == null) {
            AILog.d(TAG, "data is null.");
            return;
        }
        ByteBuffer openBuffer = openBuffer();
        if (openBuffer != null) {
            openBuffer.position(i);
            openBuffer.put(bArr);
            closeBuffer();
        }
    }

    public FrameUnit(FrameUnit frameUnit, FrameTag.FrameFragment frameFragment) {
        this.mWidth = -1;
        this.mHeight = -1;
        this.mChannel = -1;
        this.mImageFormat = ImageFormat.IGNORED.value();
        this.mBitmap = null;
        this.originBitmap = null;
        this.mSharedMemory = null;
        this.mFlag = 0;
        this.mTag = "";
        this.mStrUuid = frameUnit.mStrUuid;
        this.mFlag = frameUnit.mFlag;
        this.mWidth = frameFragment.getWidth().intValue();
        this.mHeight = frameFragment.getHeight().intValue();
        this.mChannel = frameFragment.getChannel().intValue();
        this.mImageFormat = frameFragment.getImageFormat().intValue();
        this.mTag = frameFragment.getTag();
        int i = this.mWidth * this.mHeight * this.mChannel;
        byte[] bArr = new byte[i];
        ByteBuffer openBuffer = frameUnit.openBuffer();
        if (openBuffer != null) {
            AILog.d(TAG, new Function0(openBuffer, frameFragment, i) { // from class: com.oplus.aiunit.vision.qb8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ByteBuffer f8901a;
                public final /* synthetic */ FrameTag.FrameFragment b;
                public final /* synthetic */ int c;

                {
                    this.f8901a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FrameUnit.lambda$new$0(this.f8901a, this.b, this.c);
                }
            });
            openBuffer.position((int) frameFragment.getStart());
            openBuffer.get(bArr, 0, i);
        }
        frameUnit.closeBuffer();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i);
        this.mByteBuffer = allocateDirect;
        allocateDirect.put(bArr, 0, i);
        this.mByteBuffer.rewind();
        setFlag(2);
    }

    public ByteBuffer openBuffer() {
        ByteBuffer byteBuffer;
        if (isFragment() && (byteBuffer = this.mByteBuffer) != null) {
            return byteBuffer;
        }
        ByteBuffer byteBuffer2 = this.mByteBuffer;
        if (byteBuffer2 != null) {
            return byteBuffer2;
        }
        SharedMemory sharedMemory = this.mSharedMemory;
        if (sharedMemory != null) {
            try {
                sharedMemory.setProtect(OsConstants.PROT_READ | OsConstants.PROT_WRITE);
                this.mByteBuffer = this.mSharedMemory.mapReadWrite();
            } catch (ErrnoException | IllegalStateException e) {
                it1.b(e, new StringBuilder("set protect or map read write failed."), TAG);
            }
        } else {
            AILog.w(TAG, "shared memory is empty");
        }
        try {
            Bitmap bitmap = this.originBitmap;
            if (isReadFromBitmap() && bitmap != null) {
                if (bitmap.isRecycled() || bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                    AILog.w(TAG, "openBuffer from bitmap invalid! ");
                } else {
                    ByteBuffer byteBuffer3 = this.mByteBuffer;
                    if (byteBuffer3 == null) {
                        this.mByteBuffer = ByteBuffer.allocate(bitmap.getByteCount());
                    } else {
                        byteBuffer3.clear();
                    }
                    bitmap.copyPixelsToBuffer(this.mByteBuffer);
                    AILog.i(TAG, "openBuffer from bitmap " + bitmap.getByteCount());
                    return this.mByteBuffer;
                }
            }
        } catch (Throwable th) {
            AILog.e(TAG, "openBuffer from bitmap failed! " + th);
        }
        AILog.d(TAG, "openBuffer mByteBuffer = " + this.mByteBuffer);
        return this.mByteBuffer;
    }

    public FrameUnit(ShareMemoryHolder shareMemoryHolder) {
        this.mWidth = -1;
        this.mHeight = -1;
        this.mChannel = -1;
        this.mImageFormat = ImageFormat.IGNORED.value();
        this.mBitmap = null;
        this.originBitmap = null;
        this.mSharedMemory = null;
        this.mFlag = 0;
        this.mTag = "";
        this.mSharedMemory = shareMemoryHolder.getSharedMemory();
        this.mStrUuid = shareMemoryHolder.getUUID();
    }

    public FrameUnit(Bitmap bitmap, String str) {
        this.mWidth = -1;
        this.mHeight = -1;
        this.mChannel = -1;
        this.mImageFormat = ImageFormat.IGNORED.value();
        this.mBitmap = null;
        this.originBitmap = null;
        this.mSharedMemory = null;
        this.mFlag = 0;
        this.mTag = "";
        setTag(str);
        setFlag(1);
        setWidth(bitmap.getWidth());
        setHeight(bitmap.getHeight());
        setImageFormatDirectly(transform(bitmap.getConfig()));
        setBinderBitmap(bitmap);
    }

    public FrameUnit(Parcel parcel) {
        this.mWidth = -1;
        this.mHeight = -1;
        this.mChannel = -1;
        this.mImageFormat = ImageFormat.IGNORED.value();
        this.mBitmap = null;
        this.originBitmap = null;
        this.mSharedMemory = null;
        this.mFlag = 0;
        this.mTag = "";
        readFromParcel(parcel);
    }
}
