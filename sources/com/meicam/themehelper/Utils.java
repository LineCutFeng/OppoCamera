package com.meicam.themehelper;

import android.content.res.AssetManager;
import android.graphics.RectF;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsVideoClip;
import com.oplus.aiunit.vision.vp1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

/* loaded from: classes6.dex */
public class Utils {
    private static int[] motionIdxList = {0, 0, 0, 0};

    private static void LtToRb(RectF rectF, RectF rectF2, float[] fArr, float f) {
        rectF.left = Math.max(-1.0f, fArr[0] - 0.25f);
        float min = Math.min(1.0f, fArr[0] + fArr[2] + 0.35f);
        rectF.right = min;
        float f2 = rectF.left;
        float f3 = (((((min - f2) / 9.0f) * 16.0f) * f) / 2.0f) - 0.05f;
        rectF.top = f3;
        rectF.bottom = (-f3) - 0.1f;
        rectF2.left = Math.max(-1.0f, f2 - 0.1f);
        float min2 = Math.min(1.0f, rectF.top + 0.1f);
        rectF2.top = min2;
        float f4 = rectF.right - 0.1f;
        rectF2.right = f4;
        rectF2.bottom = min2 - ((((f4 - rectF2.left) / 9.0f) * 16.0f) * f);
    }

    private static void RtToLb(RectF rectF, RectF rectF2, float[] fArr, float f) {
        rectF.right = Math.min(1.0f, fArr[0] + fArr[2] + 0.25f);
        float max = Math.max(-1.0f, fArr[0] - 0.35f);
        rectF.left = max;
        float f2 = rectF.right;
        float f3 = (((((f2 - max) / 9.0f) * 16.0f) * f) / 2.0f) - 0.05f;
        rectF.top = f3;
        rectF.bottom = (-f3) - 0.1f;
        rectF2.right = Math.min(1.0f, f2 + 0.1f);
        float min = Math.min(1.0f, rectF.top + 0.1f);
        rectF2.top = min;
        float f4 = rectF.left + 0.1f;
        rectF2.left = f4;
        rectF2.bottom = min - ((((rectF2.right - f4) / 9.0f) * 16.0f) * f);
    }

    private static RectF calcLandscapeLeftRec(float f) {
        RectF rectF = new RectF();
        rectF.left = -1.0f;
        rectF.right = 0.8f;
        float f2 = (f * 3.1999998f) / 2.0f;
        rectF.top = f2;
        rectF.bottom = -f2;
        return rectF;
    }

    private static RectF calcLandscapeRightRec(float f) {
        RectF rectF = new RectF();
        rectF.left = -0.8f;
        rectF.right = 1.0f;
        float f2 = (f * 3.1999998f) / 2.0f;
        rectF.top = f2;
        rectF.bottom = -f2;
        return rectF;
    }

    private static float changeROTBottom(RectF rectF, float f) {
        return vp1.a(rectF.top, rectF.bottom, f, rectF.left);
    }

    private static int getMotionIdx(int i, int i2) {
        int nextInt = new Random().nextInt(i);
        int[] iArr = motionIdxList;
        if (i2 >= iArr.length) {
            return nextInt;
        }
        if (nextInt == iArr[i2] && (nextInt = nextInt + 1) >= i) {
            nextInt = 0;
        }
        iArr[i2] = nextInt;
        return nextInt;
    }

    private static void leftToRight(RectF rectF, RectF rectF2, float[] fArr, float f) {
        rectF.left = Math.max(-1.0f, fArr[0] - 0.3f);
        float min = Math.min(1.0f, fArr[0] + fArr[2] + 0.25f);
        rectF.right = min;
        float f2 = ((((min - rectF.left) / 9.0f) * 16.0f) * f) / 2.0f;
        rectF.top = f2;
        float f3 = -f2;
        rectF.bottom = f3;
        rectF2.top = f2;
        rectF2.bottom = f3;
        float min2 = Math.min(1.0f, min + 0.1f);
        rectF2.right = min2;
        rectF2.left = (rectF.left + min2) - rectF.right;
    }

    private static void normalLbToRt(RectF rectF, RectF rectF2, float f) {
        rectF.left = -0.9f;
        rectF.top = 0.9f;
        rectF.right = 0.85f;
        float width = 0.9f - (rectF.width() * f);
        rectF.bottom = width;
        if (width < -1.0f) {
            rectF.bottom = -1.0f;
            rectF.right = changeROTBottom(rectF, f);
        }
        rectF2.left = -0.75f;
        rectF2.top = 1.0f;
        rectF2.right = 1.0f;
        float width2 = 1.0f - (rectF2.width() * f);
        rectF2.bottom = width2;
        if (width2 < -1.0f) {
            rectF2.bottom = -1.0f;
            rectF2.right = changeROTBottom(rectF2, f);
        }
    }

    private static void normalLeftToRight(RectF rectF, RectF rectF2, float f) {
        rectF.left = -1.0f;
        rectF.top = 1.0f;
        rectF.right = 0.85f;
        float width = 1.0f - (rectF.width() * f);
        rectF.bottom = width;
        if (width < -1.0f) {
            rectF.bottom = -1.0f;
            rectF.right = changeROTBottom(rectF, f);
        }
        rectF2.left = -0.85f;
        rectF2.top = 1.0f;
        rectF2.right = 1.0f;
        float width2 = 1.0f - (rectF2.width() * f);
        rectF2.bottom = width2;
        if (width2 < -1.0f) {
            rectF2.bottom = -1.0f;
            rectF2.right = changeROTBottom(rectF2, f);
        }
    }

    private static void normalLtToRb(RectF rectF, RectF rectF2, float f) {
        rectF.left = -1.0f;
        rectF.top = 1.0f;
        rectF.right = 0.8f;
        float width = 1.0f - (rectF.width() * f);
        rectF.bottom = width;
        if (width < -1.0f) {
            rectF.bottom = -1.0f;
            rectF.right = changeROTBottom(rectF, f);
        }
        rectF2.left = -0.85f;
        rectF2.top = 0.9f;
        rectF2.right = 1.0f;
        float width2 = 0.9f - (rectF2.width() * f);
        rectF2.bottom = width2;
        if (width2 < -1.0f) {
            rectF2.bottom = -1.0f;
            rectF2.right = changeROTBottom(rectF2, f);
        }
    }

    public static String readJson(String str, AssetManager assetManager) {
        InputStream inputStream;
        try {
            if (assetManager == null) {
                inputStream = new FileInputStream(new File(str));
            } else {
                inputStream = assetManager.open(str);
            }
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            inputStream.close();
            return new String(bArr, "UTF-8");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void setImageMotion(NvsVideoClip nvsVideoClip, NvsSize nvsSize, int i, RectF rectF) {
        boolean z;
        NvsSize nvsSize2 = new NvsSize(nvsSize.width, nvsSize.height);
        int i2 = nvsSize.height;
        if (((float) nvsSize.width) / ((float) i2) < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (i == 1 || i == 3) {
            z = !z;
            nvsSize2.width = i2;
            nvsSize2.height = nvsSize.width;
        }
        if (rectF != null) {
            float[] fArr = {rectF.left, rectF.top, rectF.width(), rectF.height()};
            if (z) {
                setPortraitFaceImgMotion(nvsVideoClip, nvsSize2, fArr);
            } else {
                setLandscapeFaceImgMotion(nvsVideoClip, nvsSize2, fArr);
            }
        } else if (z) {
            setPortraitImgMotion(nvsVideoClip);
        } else {
            setLandscapeImgMotion(nvsVideoClip, getMotionIdx(4, 3), ((float) nvsSize2.width) / ((float) nvsSize2.height));
        }
    }

    private static void setLandscapeFaceImgMotion(NvsVideoClip nvsVideoClip, NvsSize nvsSize, float[] fArr) {
        int motionIdx = getMotionIdx(2, 1);
        float f = ((float) nvsSize.width) / ((float) nvsSize.height);
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        if (motionIdx == 0) {
            leftToRight(rectF, rectF2, fArr, f);
        } else if (motionIdx == 1) {
            leftToRight(rectF2, rectF, fArr, f);
        }
        nvsVideoClip.setImageMotionROI(rectF, rectF2);
    }

    private static void setLandscapeImgMotion(NvsVideoClip nvsVideoClip, int i, float f) {
        RectF rectF;
        RectF rectF2;
        if (i == 2) {
            nvsVideoClip.setImageMotionMode(0);
        } else if (i != 3) {
            if (i == 0) {
                rectF = calcLandscapeLeftRec(f);
            } else {
                rectF = calcLandscapeRightRec(f);
            }
            if (i == 0) {
                rectF2 = calcLandscapeRightRec(f);
            } else {
                rectF2 = calcLandscapeLeftRec(f);
            }
            nvsVideoClip.setImageMotionROI(rectF, rectF2);
        } else {
            nvsVideoClip.setImageMotionMode(1);
        }
    }

    private static void setPortraitFaceImgMotion(NvsVideoClip nvsVideoClip, NvsSize nvsSize, float[] fArr) {
        int motionIdx = getMotionIdx(2, 0);
        float f = ((float) nvsSize.width) / ((float) nvsSize.height);
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        if (motionIdx == 0) {
            upToBottom(rectF, rectF2, fArr, f);
        } else if (motionIdx == 1) {
            upToBottom(rectF2, rectF, fArr, f);
        }
        nvsVideoClip.setImageMotionROI(rectF, rectF2);
    }

    private static void setPortraitImgMotion(NvsVideoClip nvsVideoClip) {
        int motionIdx = getMotionIdx(8, 2);
        if (motionIdx == 6) {
            nvsVideoClip.setImageMotionMode(0);
        } else if (motionIdx == 7) {
            nvsVideoClip.setImageMotionMode(1);
        } else {
            RectF startROI = nvsVideoClip.getStartROI();
            float height = startROI.height() / startROI.width();
            if (height < 0.0f) {
                height = -height;
            }
            RectF rectF = new RectF();
            RectF rectF2 = new RectF();
            if (motionIdx == 0) {
                normalLtToRb(rectF, rectF2, height);
            } else if (motionIdx == 1) {
                normalLtToRb(rectF2, rectF, height);
            } else if (motionIdx == 2) {
                normalLbToRt(rectF, rectF2, height);
            } else if (motionIdx == 3) {
                normalLbToRt(rectF2, rectF, height);
            } else if (motionIdx == 4) {
                normalLeftToRight(rectF, rectF2, height);
            } else if (motionIdx == 5) {
                normalLeftToRight(rectF2, rectF, height);
            }
            nvsVideoClip.setImageMotionROI(rectF, rectF2);
        }
    }

    private static void upToBottom(RectF rectF, RectF rectF2, float[] fArr, float f) {
        rectF.left = Math.max(-1.0f, fArr[0] - 0.4f);
        rectF.right = Math.min(1.0f, fArr[0] + fArr[2] + 0.4f);
        float min = Math.min(1.0f, fArr[1] + 0.5f);
        rectF.top = min;
        float f2 = rectF.right;
        float f3 = rectF.left;
        float f4 = min - ((((f2 - f3) / 9.0f) * 16.0f) * f);
        rectF.bottom = f4;
        if (f4 < -1.0f) {
            rectF.bottom = -1.0f;
            float f5 = min + (-1.0f - f4);
            rectF.top = f5;
            if (f5 > 1.0f) {
                float f6 = (f5 - 1.0f) / 2.0f;
                float f7 = f5 - f6;
                rectF.top = f7;
                float f8 = -1.0f - f6;
                rectF.bottom = f8;
                float f9 = f7 - 0.15f;
                rectF2.top = f9;
                float f10 = f8 + 0.15f;
                rectF2.bottom = f10;
                float f11 = ((((f9 - f10) / 16.0f) * 9.0f) / f) / 2.0f;
                rectF2.right = f11;
                rectF2.left = -f11;
                return;
            }
            float f12 = 1.0f - f5;
            rectF2.top = f5 + f12;
            rectF2.bottom = -1.0f + f12;
        } else {
            float f13 = f4 - 0.1f;
            rectF2.bottom = f13;
            float f14 = min - 0.1f;
            rectF2.top = f14;
            if (f13 < -1.0f) {
                rectF2.bottom = -1.0f;
                rectF2.top = f14 + (-1.0f - f13);
            }
        }
        rectF2.left = f3;
        rectF2.right = f2;
    }
}
