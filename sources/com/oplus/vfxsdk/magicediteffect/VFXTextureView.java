package com.oplus.vfxsdk.magicediteffect;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jsb;
import com.oplus.aiunit.vision.l9m;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class VFXTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public final VFXInstance f16220a;
    public int b;
    public int c;

    /* loaded from: classes4.dex */
    public enum SceneType {
        ELIMINATE_SCENE(1),
        GROUP_PHOTO_SCENE(2),
        REPAIR_IMAGE_SCENE(3);
        
        public final int id;

        SceneType(int i) {
            this.id = i;
        }
    }

    /* loaded from: classes4.dex */
    public interface a {
        void a();

        void b();
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a();
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a();

        void b(int i);

        void c();
    }

    /* loaded from: classes4.dex */
    public interface d {
    }

    /* loaded from: classes4.dex */
    public interface e {
        void f();
    }

    public VFXTextureView(Context context) {
        this(context, null);
    }

    public void A() {
        float f = getResources().getDisplayMetrics().density;
        int i = SceneType.REPAIR_IMAGE_SCENE.id;
        VFXInstance vFXInstance = this.f16220a;
        vFXInstance.init(f, i, false);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 3;
        vFXInstance.setNoiseBitmap(BitmapFactory.decodeResource(getResources(), R$drawable.noise, options));
        vFXInstance.setLightBitmap(BitmapFactory.decodeResource(getResources(), R$drawable.light, options));
        vFXInstance.setPointBitmap(BitmapFactory.decodeResource(getResources(), R$drawable.point, options));
    }

    public final void B() {
        this.f16220a.startLayerDetectedAnimation();
    }

    public final void C() {
        this.f16220a.startGridsAnimation();
    }

    public final void D() {
        this.f16220a.startPhotoDetectAnimation();
    }

    public final void E(ArrayList arrayList) {
        this.f16220a.setFirstStageBitmap(arrayList);
    }

    public final void F() {
        this.f16220a.startQualityEnhanceAnimation(1600.0f);
    }

    public void G() {
        this.f16220a.init(getResources().getDisplayMetrics().density, SceneType.ELIMINATE_SCENE.id, false);
    }

    public final void H(MotionEvent motionEvent) {
        this.f16220a.touchEvent(motionEvent);
    }

    public final void a(List<Integer> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = list.get(i).intValue();
        }
        this.f16220a.returnToWaitEliminateStatus(iArr);
    }

    public final void b() {
        this.f16220a.enterLowEndMode();
    }

    public final void e() {
        this.f16220a.exit();
    }

    public final void f() {
        this.f16220a.hideAllLayersOutline();
    }

    public final void h(List<Integer> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = list.get(i).intValue();
        }
        this.f16220a.hide(iArr);
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void k() {
        this.f16220a.clearContent();
    }

    public final void l(int i, int i2, int i3, int i4) {
        this.f16220a.setDisplayRect(i, i2, i3, i4);
    }

    public final void m(int i, int i2, int i3, int i4) {
        this.f16220a.setLnsShowInfo(i, i2, i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        Log.d("VFX:MAGIC:VFXTextureView", "onSurfaceTextureAvailable");
        this.f16220a.setSurface(new Surface(surfaceTexture));
        this.b = i;
        this.c = i2;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
        Log.d("VFX:MAGIC:VFXTextureView", "onSurfaceTextureDestroyed");
        this.f16220a.destroySurface();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        Log.d("VFX:MAGIC:VFXTextureView", "onSurfaceTextureSizeChanged");
        if (this.b != i || this.c != i2) {
            this.b = i;
            this.c = i2;
            this.f16220a.setSurface(new Surface(surfaceTexture));
        }
    }

    public void p(int i, int i2) {
        this.f16220a.setOriginImageSize(i, i2);
    }

    public final void q() {
        this.f16220a.showAllLayersOutline();
    }

    public final void r(List<Integer> list, boolean z) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = list.get(i).intValue();
        }
        this.f16220a.show(iArr, z);
    }

    public final void s() {
        this.f16220a.startSecondStage();
    }

    public void setAllLayerMask(Bitmap bitmap) {
        this.f16220a.setImageBitmap(bitmap);
    }

    public void setAnimationStatusListener(a aVar) {
        this.f16220a.setAnimationStatusListener(aVar);
    }

    public void setAnimationTime(l9m l9m) {
        throw null;
    }

    public void setCleanFaceBitmap(Bitmap bitmap) {
        this.f16220a.setCleanFaceBitmap(bitmap);
    }

    public void setDetectListener(b bVar) {
        this.f16220a.serDetectListener(bVar);
    }

    public void setEliminateListener(c cVar) {
        this.f16220a.setEliminateListener(cVar);
    }

    public void setEliminateType(int i) {
        this.f16220a.setEliminateType(i);
    }

    public void setImageQualityEnhanceProgressListener(d dVar) {
        this.f16220a.setImageQualityEnhanceProgressListener(dVar);
    }

    public void setLnsInfo(List<jsb> list) {
        this.f16220a.setLnsLayerInfo(list);
    }

    public void setQualityUnEnhancedImage(Bitmap bitmap) {
        this.f16220a.setUnRepairedImage(bitmap);
    }

    public void setReflectiveMask(Bitmap bitmap) {
        this.f16220a.setReflectiveMask(bitmap);
    }

    public void setRepairProgressListener(e eVar) {
        this.f16220a.setRepairProgressListener(eVar);
    }

    public void setStrokeSize(float f) {
        this.f16220a.setStrokeSize(f);
    }

    public void setUnRepairedImage(Bitmap bitmap) {
        this.f16220a.setUnRepairedImage(bitmap);
    }

    public final void t() {
        this.f16220a.startDeBlurAnimation(1600.0f);
    }

    public final void u(ArrayList arrayList, float f) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = ((Integer) arrayList.get(i)).intValue();
        }
        this.f16220a.startEliminate(iArr, f);
    }

    public final void v(float[] fArr) {
        this.f16220a.startFaceFocusHighlightAnimation(fArr, 700.0f);
    }

    public final void w() {
        this.f16220a.startFaceRepairAnimation(350.0f);
    }

    public final void x(float[] fArr) {
        this.f16220a.startFaceScanHighlightAnimation(fArr, 1600.0f);
    }

    public final void y() {
        this.f16220a.startGoReflectiveAnimation(1600.0f);
    }

    public final void z() {
        float f = getResources().getDisplayMetrics().density;
        int i = SceneType.GROUP_PHOTO_SCENE.id;
        VFXInstance vFXInstance = this.f16220a;
        vFXInstance.init(f, i, false);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 3;
        vFXInstance.setNoiseBitmap(BitmapFactory.decodeResource(getResources(), R$drawable.noise, options));
    }

    public VFXTextureView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VFXTextureView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        this.f16220a = new VFXInstance();
        this.b = 0;
        this.c = 0;
        setSurfaceTextureListener(this);
        setOpaque(false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }
}
