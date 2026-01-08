package com.oplus.tbluniformeditor.meicam.editor;

import android.content.Context;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.meicam.bean.NveRational;
import com.oplus.tbluniformeditor.meicam.bean.NveSize;
import com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonItem;
import com.oplus.tbluniformeditor.meicam.core.NveSDKHolder;
import com.oplus.tbluniformeditor.meicam.data.NveRenderInput;
import com.oplus.tbluniformeditor.meicam.data.NveRenderOutput;
import com.oplus.tbluniformeditor.meicam.effect.NveContainer;
import com.oplus.tbluniformeditor.meicam.effect.NveFx;
import com.oplus.tbluniformeditor.meicam.render.NveRender;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class NveEditor {
    private static final String TAG = e93.c("NveEditor");
    private NveContainer mContainer;
    private NveRender mRender;
    private NveSDKHolder mSdk;

    private boolean checkRenderInput(NveRenderInput nveRenderInput) {
        if (nveRenderInput.getTextureId() < 0) {
            cj0.f(TAG, "[checkRenderInput] fail: texture id is invalid", null);
            return false;
        } else if (nveRenderInput.getSize() != null) {
            return true;
        } else {
            cj0.f(TAG, "[checkRenderInput] fail: size is null", null);
            return false;
        }
    }

    public NveFx addBuiltInEffect(String str, NveRational nveRational) {
        NveContainer nveContainer = this.mContainer;
        if (nveContainer != null) {
            return nveContainer.addBuiltInEffect(str, nveRational);
        }
        cj0.f(TAG, "[addBuiltInEffect] fail: mContainer is null", null);
        return null;
    }

    public void addEffect(NveFx nveFx) {
        NveContainer nveContainer = this.mContainer;
        if (nveContainer == null) {
            cj0.f(TAG, "[addEffect] fail: mContainer is null", null);
        } else if (nveFx == null) {
            cj0.f(TAG, "[addEffect] fail: effectFx is null", null);
        } else {
            nveContainer.addToEffectsList(nveFx);
        }
    }

    public NveFx addPackageEffect(String str, NveRational nveRational) {
        NveContainer nveContainer = this.mContainer;
        if (nveContainer != null) {
            return nveContainer.addPackageEffect(str, nveRational);
        }
        cj0.f(TAG, "[addPackageEffect] fail: mContainer is null", null);
        return null;
    }

    public boolean containEffectFx(NveFx nveFx) {
        NveContainer nveContainer = this.mContainer;
        if (nveContainer != null) {
            return nveContainer.containEffect(nveFx);
        }
        cj0.f(TAG, "[containEffect] fail: mContainer is null", null);
        return false;
    }

    public NveFx createEffect(String str, boolean z, NveRational nveRational) {
        NveContainer nveContainer = this.mContainer;
        if (nveContainer != null) {
            return nveContainer.createEffect(str, z, nveRational);
        }
        cj0.f(TAG, "[createEffect] fail: mContainer is null", null);
        return null;
    }

    public NveFx getEffectFx(String str) {
        NveContainer nveContainer = this.mContainer;
        if (nveContainer != null) {
            return nveContainer.getEffectByIndex(str);
        }
        cj0.f(TAG, "[getEffectFx] fail: mContainer is null", null);
        return null;
    }

    public boolean initEditor(Context context, String str) {
        if (this.mSdk == null) {
            NveSDKHolder nveSDKHolder = new NveSDKHolder();
            this.mSdk = nveSDKHolder;
            nveSDKHolder.init(context, str, 0);
        }
        NveRender nveRender = this.mRender;
        if (nveRender == null) {
            this.mRender = new NveRender(this.mSdk);
        } else {
            nveRender.setSdkHolder(this.mSdk);
        }
        NveContainer nveContainer = this.mContainer;
        if (nveContainer == null) {
            this.mContainer = new NveContainer(this.mSdk);
        } else {
            nveContainer.setSdkHolder(this.mSdk);
        }
        if (this.mSdk.getEffectSdk() != null) {
            return true;
        }
        return false;
    }

    public ArrayList<NveAssetJsonItem> initGetAssetItems(Context context, String str, String str2) {
        if (this.mSdk != null) {
            return NveEffectUtil.getAssetJsonItems(context, str, str2);
        }
        cj0.f(TAG, "[initGetAssetItems] fail: please init editor firstly", null);
        return null;
    }

    public void release() {
        releaseEffectResource(false);
        NveRender nveRender = this.mRender;
        if (nveRender != null) {
            nveRender.release();
            this.mRender = null;
        }
        this.mSdk = null;
        this.mContainer = null;
    }

    public void releaseEffectResource(boolean z) {
        NveContainer nveContainer;
        NveRender nveRender = this.mRender;
        if (nveRender != null && (nveContainer = this.mContainer) != null) {
            nveRender.addToReleaseEffectList(nveContainer.getEffectsList());
            this.mRender.addToReleaseEffectList(this.mContainer.getRemoveEffectsList());
            if (z) {
                this.mRender.releaseEffectResource();
            }
            this.mContainer.clearEffectsList();
        }
    }

    public void removeAllEffects() {
        NveContainer nveContainer = this.mContainer;
        if (nveContainer == null) {
            cj0.f(TAG, "[removeAllEffects] fail: mContainer is null", null);
        } else {
            nveContainer.clearEffectsList();
        }
    }

    public void removeEffect(NveFx nveFx) {
        NveRender nveRender;
        NveContainer nveContainer = this.mContainer;
        if (nveContainer == null) {
            cj0.f(TAG, "[removeEffect] fail: mContainer is null", null);
        } else if (nveContainer.removeEffect(nveFx) && (nveRender = this.mRender) != null) {
            nveRender.addToClearCacheEffectList(nveFx);
        }
    }

    public NveRenderOutput renderEffects(NveRenderInput nveRenderInput, int i, long j) {
        NveRenderOutput nveRenderOutput = null;
        if (this.mRender != null) {
            if (!checkRenderInput(nveRenderInput)) {
                return null;
            }
            nveRenderOutput = this.mRender.renderEffects(nveRenderInput, NveEffectUtil.getRemoveEffectList(this.mContainer), NveEffectUtil.getSortEffectList(this.mContainer), i, j);
            NveSize size = nveRenderOutput.getSize();
            NveContainer nveContainer = this.mContainer;
            if (nveContainer != null) {
                nveContainer.updateEffectResolution(size);
            }
        }
        return nveRenderOutput;
    }

    public void removeEffect(String str) {
        NveContainer nveContainer = this.mContainer;
        if (nveContainer == null) {
            cj0.f(TAG, "[removeEffect] fail: mContainer is null", null);
            return;
        }
        List<NveFx> removeEffect = nveContainer.removeEffect(str);
        if (removeEffect != null) {
            for (NveFx nveFx : removeEffect) {
                NveRender nveRender = this.mRender;
                if (nveRender != null) {
                    nveRender.addToClearCacheEffectList(nveFx);
                }
            }
        }
    }
}
