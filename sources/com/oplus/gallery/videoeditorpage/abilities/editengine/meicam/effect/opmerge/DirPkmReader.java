package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge;

import android.content.Context;
import android.content.res.AssetManager;
import android.opengl.ETC1;
import android.opengl.ETC1Util;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;

/* loaded from: classes11.dex */
public class DirPkmReader {
    private static final String FILE_ALPHA_END = "_alpha.pkm";
    private static final String FILE_END = ".pkm";
    private static final String FILE_INDEX_START = "00000";
    private static final long FRAME_SHOW_TIME = 33333;
    private static final int REPEAT_TYPE_LAST_FRAME = 2;
    private static final int REPEAT_TYPE_NONE = 0;
    private static final int REPEAT_TYPE_REPEAT = 1;
    private static final String TAG = "DirPkmReader";
    private AssetManager mAssetManager;
    private Context mContext;
    private ByteBuffer mDataBuffer;
    private String mDir;
    private int mFrameCount;
    private int mFramePkmNumber;
    private ByteBuffer mHeaderBuffer;
    private int mHeight;
    private boolean mIsSameSize;
    private int mWidth;
    private boolean mIsInAssets = false;
    private int mEtcTextureSize = 0;
    private byte[] mIoBuffer = new byte[4096];

    public DirPkmReader(Context context, String str, boolean z, int i) {
        String[] pkmFileNameList = getPkmFileNameList(context, str);
        this.mFramePkmNumber = i;
        if (pkmFileNameList == null) {
            kg8.n(TAG, "DirPkmReader,the dir is null !");
            return;
        }
        this.mFrameCount = pkmFileNameList.length / i;
        this.mContext = context;
        this.mIsSameSize = z;
        getDir(str);
        if (this.mIsSameSize) {
            getPkmSize(getPkmInputStream(0, false));
        }
    }

    private ETC1Util.ETC1Texture createTexture(InputStream inputStream) {
        try {
            byte[] bArr = new byte[4096];
            try {
                if (inputStream.read(bArr, 0, 16) == 16) {
                    if (this.mHeaderBuffer == null) {
                        this.mHeaderBuffer = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());
                    }
                    this.mHeaderBuffer.put(bArr, 0, 16).position(0);
                    if (ETC1.isValid(this.mHeaderBuffer)) {
                        int width = ETC1.getWidth(this.mHeaderBuffer);
                        int height = ETC1.getHeight(this.mHeaderBuffer);
                        ByteBuffer order = ByteBuffer.allocateDirect(ETC1.getEncodedDataSize(width, height)).order(ByteOrder.nativeOrder());
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            order.put(bArr, 0, read);
                        }
                        order.position(0);
                        ETC1Util.ETC1Texture eTC1Texture = new ETC1Util.ETC1Texture(width, height, order);
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            kg8.j(3, TAG, "createTexture, fail:" + e.getMessage());
                        }
                        return eTC1Texture;
                    }
                    throw new IOException("Not a PKM file.");
                }
                throw new IOException("Unable to read PKM file header.");
            } catch (IOException e2) {
                kg8.j(3, TAG, "createTexture, fail:" + e2.getMessage());
                if (inputStream == null) {
                    return null;
                }
                try {
                    inputStream.close();
                    return null;
                } catch (IOException e3) {
                    kg8.j(3, TAG, "createTexture, fail:" + e3.getMessage());
                    return null;
                }
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    kg8.j(3, TAG, "createTexture, fail:" + e4.getMessage());
                }
            }
            throw th;
        }
    }

    private String getFilePath(int i, boolean z) {
        String valueOf = String.valueOf(i);
        int length = valueOf.length();
        if (z) {
            return this.mDir + FILE_INDEX_START.substring(0, 5 - length) + valueOf + FILE_ALPHA_END;
        }
        return this.mDir + FILE_INDEX_START.substring(0, 5 - length) + valueOf + FILE_END;
    }

    public static String[] getPkmFileNameList(Context context, String str) {
        if (!str.startsWith(StoryBoardUtils.ASSETS_PATH_HEAD)) {
            return new File(str).list();
        }
        try {
            return context.getAssets().list(str.substring(8));
        } catch (IOException e) {
            kg8.j(3, TAG, "getPkmFileNameList, fail:" + e.getMessage());
            return null;
        }
    }

    private InputStream getPkmInputStream(int i, boolean z) {
        try {
            if (this.mIsInAssets) {
                return this.mAssetManager.open(getFilePath(i, z));
            }
            return Files.newInputStream(Paths.get(getFilePath(i, z), new String[0]), new OpenOption[0]);
        } catch (IOException e) {
            kg8.j(3, TAG, "getPkmInputStream, fail:" + e.getMessage());
            return null;
        }
    }

    private void getPkmSize(InputStream inputStream) {
        if (inputStream == null) {
            kg8.n(TAG, "getPkmSize,failed the inputStream is null");
            return;
        }
        byte[] bArr = new byte[4096];
        try {
            if (inputStream.read(bArr, 0, 16) != 16) {
                kg8.n(TAG, "getPkmSize, Unable to read PKM file header.");
            }
            if (this.mHeaderBuffer == null) {
                this.mHeaderBuffer = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());
            }
            this.mHeaderBuffer.put(bArr, 0, 16).position(0);
            if (ETC1.isValid(this.mHeaderBuffer)) {
                this.mWidth = ETC1.getWidth(this.mHeaderBuffer);
                int height = ETC1.getHeight(this.mHeaderBuffer);
                this.mHeight = height;
                this.mEtcTextureSize = ETC1.getEncodedDataSize(this.mWidth, height);
                inputStream.close();
                return;
            }
            kg8.n(TAG, "getPkmSize,mHeaderBuffer is not valid");
            throw new IOException("Not a PKM file.");
        } catch (Exception e) {
            kg8.j(3, TAG, "getPkmSize, fail:" + e.getMessage());
        }
    }

    private ETC1Util.ETC1Texture readTexture(InputStream inputStream) {
        StringBuilder sb;
        int i = this.mEtcTextureSize;
        if (i == 0) {
            kg8.n(TAG, "readTexture,the mEtcTextureSize is 0 , please getPkmSize first !");
            return null;
        }
        if (this.mDataBuffer == null) {
            this.mDataBuffer = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        try {
            try {
                if (inputStream.read(this.mIoBuffer, 0, 16) != 16) {
                    kg8.n(TAG, "readTexture,Unable to read PKM file header.");
                }
                while (true) {
                    int read = inputStream.read(this.mIoBuffer);
                    if (read != -1) {
                        this.mDataBuffer.put(this.mIoBuffer, 0, read);
                    } else {
                        try {
                            break;
                        } catch (IOException e) {
                            e = e;
                            sb = new StringBuilder("readTexture, fail:");
                            sb.append(e.getMessage());
                            kg8.j(3, TAG, sb.toString());
                            this.mDataBuffer.position(0);
                            return new ETC1Util.ETC1Texture(this.mWidth, this.mHeight, this.mDataBuffer);
                        }
                    }
                }
                inputStream.close();
            } catch (Exception e2) {
                kg8.j(3, TAG, "readTexture, fail:" + e2.getMessage());
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e3) {
                        e = e3;
                        sb = new StringBuilder("readTexture, fail:");
                        sb.append(e.getMessage());
                        kg8.j(3, TAG, sb.toString());
                        this.mDataBuffer.position(0);
                        return new ETC1Util.ETC1Texture(this.mWidth, this.mHeight, this.mDataBuffer);
                    }
                }
            }
            this.mDataBuffer.position(0);
            return new ETC1Util.ETC1Texture(this.mWidth, this.mHeight, this.mDataBuffer);
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    kg8.j(3, TAG, "readTexture, fail:" + e4.getMessage());
                }
            }
            throw th;
        }
    }

    public void getDir(String str) {
        if (str.startsWith(StoryBoardUtils.ASSETS_PATH_HEAD)) {
            this.mDir = str.substring(8);
            this.mIsInAssets = true;
            this.mAssetManager = this.mContext.getAssets();
            return;
        }
        this.mDir = str;
    }

    public ETC1Util.ETC1Texture getETC1Texture(long j, int i) {
        int i2 = this.mFrameCount;
        int i3 = (int) (j / FRAME_SHOW_TIME);
        if (i == 0) {
            if (i3 >= i2) {
                return null;
            }
        } else if (i == 1) {
            i3 %= i2;
        } else if (i == 2 && i3 >= i2) {
            i3 = i2 - 1;
        }
        InputStream pkmInputStream = getPkmInputStream(i3, false);
        if (this.mIsSameSize) {
            return readTexture(pkmInputStream);
        }
        return createTexture(pkmInputStream);
    }

    public ETC1Util.ETC1Texture[] getETC1Textures(long j, int i) {
        ETC1Util.ETC1Texture eTC1Texture;
        ETC1Util.ETC1Texture eTC1Texture2;
        int i2 = this.mFrameCount;
        int i3 = (int) (j / FRAME_SHOW_TIME);
        if (i == 0) {
            if (i3 >= i2) {
                return null;
            }
        } else if (i == 1) {
            i3 %= i2;
        } else if (i == 2 && i3 >= i2) {
            i3 = i2 - 1;
        }
        InputStream pkmInputStream = getPkmInputStream(i3, false);
        InputStream pkmInputStream2 = getPkmInputStream(i3, true);
        if (this.mIsSameSize) {
            eTC1Texture2 = readTexture(pkmInputStream);
            eTC1Texture = readTexture(pkmInputStream2);
        } else {
            eTC1Texture2 = createTexture(pkmInputStream);
            eTC1Texture = createTexture(pkmInputStream2);
        }
        return new ETC1Util.ETC1Texture[]{eTC1Texture2, eTC1Texture};
    }
}
