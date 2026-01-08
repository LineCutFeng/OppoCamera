package com.oplus.vfxsdk.magicediteffect;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.gb5;
import com.oplus.aiunit.vision.jsb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n42;
import com.oplus.aiunit.vision.vi7;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceEffectView;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class VFXInstance {
    static final String TAG = "VFX:VFXInstance";
    static final String VERSION = "1.1.2";
    private VFXTextureView.a mAnimationListener;
    private VFXTextureView.b mDetectListener;
    private VFXTextureView.c mEliminateListener;
    private VFXTextureView.d mQualityEnhanceListener;
    private VFXTextureView.e mRepairListener;
    private long mHandle = 0;
    private boolean mIsPlayingAnimation = false;
    private boolean mIsLayerInfoSet = false;

    public VFXInstance() {
        Log.d(TAG, "version: 1.1.2");
    }

    public boolean checkBitmap(Bitmap bitmap) {
        return VFXNative.checkBitmap(bitmap);
    }

    public void clearCanvas() {
        VFXNative.nativeClearCanvas(this.mHandle);
    }

    public void clearContent() {
        this.mIsPlayingAnimation = false;
        this.mIsLayerInfoSet = false;
        VFXNative.nativeClearContent(this.mHandle);
    }

    public void destroySurface() {
        VFXNative.nativeDestroySurface(this.mHandle);
    }

    public void enterLowEndMode() {
        VFXNative.nativeEnterLowEndMode(this.mHandle);
    }

    public void exit() {
        VFXNative.nativeExit(this.mHandle);
        this.mHandle = 0;
    }

    public void hide(int[] iArr) {
        VFXNative.nativeHideSubImageByID(this.mHandle, iArr);
    }

    public void hideAllLayersOutline() {
        VFXNative.nativeSetOutLineVisibility(this.mHandle, false);
    }

    public void init(float f, int i, boolean z) {
        if (this.mHandle != 0) {
            Log.e(TAG, "A render thread exist.");
        } else {
            this.mHandle = VFXNative.nativeInit(this, f, i, z);
        }
    }

    public void onCompleteAnimationEnd() {
        VFXTextureView.c cVar = this.mEliminateListener;
        if (cVar != null) {
            cVar.a();
        }
        this.mIsPlayingAnimation = false;
    }

    public void onFaceHighlightAnimationEnd() {
        VFXTextureView.a aVar = this.mAnimationListener;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void onGroupPhotoAnimationEnd() {
        VFXTextureView.a aVar = this.mAnimationListener;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void onLayerDetectedAnimationEnd() {
        VFXTextureView.b bVar = this.mDetectListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void onPreCompleteLayerShow() {
        VFXTextureView.c cVar = this.mEliminateListener;
        if (cVar != null) {
            cVar.c();
        }
    }

    public void onRepairFinish() {
        VFXTextureView.e eVar = this.mRepairListener;
        if (eVar != null) {
            eVar.f();
        }
        VFXTextureView.d dVar = this.mQualityEnhanceListener;
        if (dVar != null) {
            ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = (ImageQualityEnhanceEffectView) ((vi7) dVar).b;
            int i = ImageQualityEnhanceEffectView.g;
            Intrinsics.checkNotNullParameter(imageQualityEnhanceEffectView, "this$0");
            kg8.e("ImageQualityEnhanceEffectView", "[init] onImageQualityEnhanceEffectFinish", null);
            Function0<Unit> function0 = imageQualityEnhanceEffectView.f;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public void returnToWaitEliminateStatus(int[] iArr) {
        VFXNative.nativeReturnToWaitEliminateStatus(this.mHandle, iArr);
    }

    public void serDetectListener(VFXTextureView.b bVar) {
        this.mDetectListener = bVar;
    }

    public void setAnimationStatusListener(VFXTextureView.a aVar) {
        this.mAnimationListener = aVar;
    }

    public void setAnimationTime(float[] fArr) {
        VFXNative.nativeSetAnimationTime(this.mHandle, fArr);
    }

    public void setBlueColorStyle() {
        VFXNative.nativeSetBlueColorStyle(this.mHandle);
    }

    public void setCleanFaceBitmap(Bitmap bitmap) {
        VFXNative.nativeSetCleanFaceBitmap(this.mHandle, bitmap);
    }

    public void setDisplayRect(int i, int i2, int i3, int i4) {
        VFXNative.nativeSetDisplayRect(this.mHandle, i, i2, i3, i4);
    }

    public void setEliminateListener(VFXTextureView.c cVar) {
        this.mEliminateListener = cVar;
    }

    public void setEliminateType(int i) {
        VFXNative.nativeSetEliminateType(this.mHandle, i);
    }

    public void setFirstStageBitmap(List<n42> list) {
        for (n42 n42 : list) {
            if (checkBitmap(n42.f7428a)) {
                VFXNative.nativeStartFirstStage(this.mHandle, n42.b, n42.f7428a);
            } else {
                Log.e(TAG, "the first stage bitmap info is error!");
                this.mEliminateListener.b(2);
            }
        }
        VFXNative.nativeSetResultFinish(this.mHandle);
    }

    public void setImageBitmap(Bitmap bitmap) {
        if (checkBitmap(bitmap)) {
            VFXNative.nativeSetImageBitmap(this.mHandle, bitmap);
            return;
        }
        Log.e(TAG, "the origin bitmap info is error!");
        this.mEliminateListener.b(3);
    }

    public void setImageQualityEnhanceProgressListener(VFXTextureView.d dVar) {
        this.mQualityEnhanceListener = dVar;
    }

    public void setLightBitmap(Bitmap bitmap) {
        VFXNative.nativeSetLightBitmap(this.mHandle, bitmap);
    }

    public void setLnsLayerInfo(List<jsb> list) {
        VFXNative.nativeClearSubData(this.mHandle);
        for (jsb jsb : list) {
            int i = jsb.e;
            if (!checkBitmap(jsb.b)) {
                this.mEliminateListener.b(1);
                Log.e(TAG, "the mask bitmap info is error!");
                return;
            }
            VFXNative.nativeSetMaskBitmap(this.mHandle, i, jsb.b);
            if (!checkBitmap(jsb.f6023a)) {
                this.mEliminateListener.b(0);
                Log.e(TAG, "the lns bitmap info is error");
                return;
            }
            VFXNative.nativeSetLnsBitmap(this.mHandle, i, jsb.f6023a);
            RectF rectF = jsb.d;
            VFXNative.nativeSetAnimationRect(this.mHandle, i, rectF.left, rectF.top);
            for (float[] fArr : jsb.c) {
                if (fArr.length % 2 != 0) {
                    gb5.a(new StringBuilder("the border points info is error["), fArr.length, "]", TAG);
                } else {
                    float f = -1.0f;
                    float f2 = 9999.0f;
                    float f3 = 9999.0f;
                    float f4 = -1.0f;
                    for (int i2 = 0; i2 < fArr.length; i2 += 2) {
                        float f5 = fArr[i2];
                        if (f2 > f5) {
                            f2 = f5;
                        }
                        if (f < f5) {
                            f = f5;
                        }
                        float f6 = fArr[i2 + 1];
                        if (f3 > f6) {
                            f3 = f6;
                        }
                        if (f4 < f6) {
                            f4 = f6;
                        }
                    }
                    StringBuilder sb = new StringBuilder("rect: ");
                    int i3 = (int) f2;
                    sb.append(i3);
                    sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                    int i4 = (int) f3;
                    sb.append(i4);
                    sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                    int i5 = (int) (f - f2);
                    sb.append(i5);
                    sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                    int i6 = (int) (f4 - f3);
                    ci5.a(sb, i6, TAG);
                    VFXNative.nativeSetLnsBorderPoints(this.mHandle, i, fArr, i3, i4, i5, i6);
                }
            }
        }
        this.mIsLayerInfoSet = true;
    }

    public void setLnsShowInfo(int i, int i2, int i3, int i4) {
        StringBuilder a2 = bl2.a("show rect: ", i, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, i2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        a2.append(i3);
        a2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        a2.append(i4);
        Log.d(TAG, a2.toString());
        VFXNative.nativeSetLnsShowInfo(this.mHandle, i, i2, i3, i4);
    }

    public void setNoiseBitmap(Bitmap bitmap) {
        VFXNative.nativeSetNoiseBitmap(this.mHandle, bitmap);
    }

    public void setOriginImageSize(int i, int i2) {
        VFXNative.nativeSetImageSize(this.mHandle, i, i2);
    }

    public void setPointBitmap(Bitmap bitmap) {
        VFXNative.nativeSetPointBitmap(this.mHandle, bitmap);
    }

    public void setReflectiveMask(Bitmap bitmap) {
        VFXNative.nativeSetReflectiveMask(this.mHandle, bitmap);
    }

    public void setRepairProgressListener(VFXTextureView.e eVar) {
        this.mRepairListener = eVar;
    }

    public void setStrokeSize(float f) {
        VFXNative.nativeSetStrokeSize(this.mHandle, f);
    }

    public void setSurface(Surface surface) {
        VFXNative.nativeSetSurface(this.mHandle, surface);
    }

    public void setUnRepairedImage(Bitmap bitmap) {
        VFXNative.nativeSetUnRepairedImage(this.mHandle, bitmap);
    }

    public void show(int[] iArr, boolean z) {
        VFXNative.nativeShowSubImageByID(this.mHandle, iArr, z);
    }

    public void showAllLayersOutline() {
        VFXNative.nativeSetOutLineVisibility(this.mHandle, true);
    }

    public void startDeBlurAnimation(float f) {
        VFXNative.nativeStartDeBlurAnimation(this.mHandle, f);
    }

    public void startEliminate(int[] iArr, float f) {
        VFXNative.nativeStartEliminate(this.mHandle, iArr, f);
    }

    public void startFaceFocusHighlightAnimation(float[] fArr, float f) {
        VFXNative.nativeStartFaceFocusAnimation(this.mHandle, fArr, f);
    }

    public void startFaceRepairAnimation(float f) {
        VFXNative.nativeStartFaceRepairAnimation(this.mHandle, f);
    }

    public void startFaceScanHighlightAnimation(float[] fArr, float f) {
        VFXNative.nativeStartFaceScanAnimation(this.mHandle, fArr, f);
    }

    public void startGoReflectiveAnimation(float f) {
        VFXNative.nativeStartGoReflectiveAnimation(this.mHandle, f);
    }

    public void startGridsAnimation() {
        VFXNative.nativeStartGridsAnimation(this.mHandle);
    }

    public void startLayerDetectedAnimation() {
        if (this.mIsLayerInfoSet) {
            VFXNative.nativeSetLnsCompleted(this.mHandle);
        } else {
            Log.e(TAG, "lns layers info is not set");
        }
    }

    public void startPhotoDetectAnimation() {
        VFXNative.nativeStartDetectAnimation(this.mHandle);
    }

    public void startQualityEnhanceAnimation(float f) {
        VFXNative.nativeStartQualityEnhanceAnimation(this.mHandle, f);
    }

    public void startSecondStage() {
        VFXNative.nativeStartSecondStage(this.mHandle);
    }

    public void touchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (!this.mIsPlayingAnimation) {
            if (action != 0) {
                if (action == 1) {
                    VFXNative.nativeTouchEvent(this.mHandle, action, motionEvent.getX(), motionEvent.getY());
                    this.mIsPlayingAnimation = true;
                    return;
                } else if (action != 2) {
                    VFXNative.nativeTouchEvent(this.mHandle, 3, 0.0f, 0.0f);
                    return;
                }
            }
            VFXNative.nativeTouchEvent(this.mHandle, action, motionEvent.getX(), motionEvent.getY());
        }
    }
}
