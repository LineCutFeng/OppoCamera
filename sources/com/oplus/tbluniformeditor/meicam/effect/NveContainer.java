package com.oplus.tbluniformeditor.meicam.effect;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.meicam.effect.sdk.NvsEffect;
import com.meicam.themehelper.NvsEffectSdkManager;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.meicam.bean.NveRational;
import com.oplus.tbluniformeditor.meicam.bean.NveResolution;
import com.oplus.tbluniformeditor.meicam.bean.NveSize;
import com.oplus.tbluniformeditor.meicam.core.NveSDKHolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes12.dex */
public class NveContainer {
    private static final int DEFAULT_DEN = 1;
    private static final int DEFAULT_NUM = 1;
    private static final String TAG = e93.c("NveContainer");
    private List<NveFx> mEffectsList = new ArrayList();
    private List<NveFx> mRemovedEffectsList = new ArrayList();
    private NveResolution mRenderEffectResolution;
    private NveSDKHolder mSdk;

    public NveContainer() {
    }

    private NveFx create(NvsEffectSdkManager.NvsEffectSdk nvsEffectSdk, String str, boolean z, NveRational nveRational) {
        NveFx nveFx = new NveFx(str, z, nveRational);
        nveFx.setUuid(UUID.randomUUID().toString());
        return create(nvsEffectSdk, nveFx);
    }

    public NveFx addBuiltInEffect(String str, NveRational nveRational) {
        NveFx createEffect = createEffect(str, true, nveRational);
        if (createEffect != null) {
            addToEffectsList(createEffect);
        }
        return createEffect;
    }

    public NveFx addEffectFx(NveFx nveFx) {
        NveFx checkAndCreateEffect = checkAndCreateEffect(nveFx);
        if (checkAndCreateEffect != null) {
            addToEffectsList(checkAndCreateEffect);
        }
        return checkAndCreateEffect;
    }

    public NveFx addPackageEffect(String str, NveRational nveRational) {
        NveFx createEffect = createEffect(str, false, nveRational);
        if (createEffect != null) {
            addToEffectsList(createEffect);
        }
        return createEffect;
    }

    public void addToEffectsList(NveFx nveFx) {
        if (nveFx != null) {
            this.mEffectsList.add(nveFx);
        }
    }

    public void addToRemoveEffectsList(NveFx nveFx) {
        if (nveFx != null && nveFx.getEffect() != null) {
            this.mRemovedEffectsList.add(nveFx);
        }
    }

    public NveFx checkAndCreateEffect(NveFx nveFx) {
        NveSDKHolder nveSDKHolder = this.mSdk;
        if (nveSDKHolder == null || nveFx == null) {
            return nveFx;
        }
        return create(nveSDKHolder.getEffectSdk(), nveFx);
    }

    public void clearEffectsList() {
        this.mEffectsList.clear();
    }

    public boolean containEffect(NveFx nveFx) {
        return this.mEffectsList.contains(nveFx);
    }

    public NveFx createEffect(String str, boolean z, NveRational nveRational) {
        if (this.mSdk == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return create(this.mSdk.getEffectSdk(), str, z, nveRational);
    }

    public NveFx getEffect(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NveFx nveFx : this.mEffectsList) {
            if (TextUtils.equals(str, nveFx.getUuid())) {
                return nveFx;
            }
        }
        return null;
    }

    public NveFx getEffectByIndex(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NveFx nveFx : this.mEffectsList) {
            if (TextUtils.equals(str, nveFx.getEffectIndex())) {
                return nveFx;
            }
        }
        return null;
    }

    public NveFx getEffectByPosition(int i) {
        if (i < 0 || i >= this.mEffectsList.size()) {
            return null;
        }
        return this.mEffectsList.get(i);
    }

    public List<NveFx> getEffectListByIndex(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (NveFx nveFx : this.mEffectsList) {
            if (TextUtils.equals(str, nveFx.getEffectIndex())) {
                arrayList.add(nveFx);
            }
        }
        return arrayList;
    }

    public int getEffectsCount() {
        return this.mEffectsList.size();
    }

    public List<NveFx> getEffectsList() {
        return new ArrayList(this.mEffectsList);
    }

    public List<NveFx> getRemoveEffectsList() {
        return this.mRemovedEffectsList;
    }

    public NveSDKHolder getSdkHolder() {
        return this.mSdk;
    }

    public List<NveFx> getSortEffectsList() {
        List<NveFx> effectsList = getEffectsList();
        Collections.sort(effectsList, new Comparator<NveFx>() { // from class: com.oplus.tbluniformeditor.meicam.effect.NveContainer.1
            public int compare(NveFx nveFx, NveFx nveFx2) {
                if (nveFx == null || nveFx2 == null) {
                    return -1;
                }
                return nveFx.getEffectIndex().compareTo(nveFx2.getEffectIndex());
            }
        });
        return effectsList;
    }

    public void reloadContainer(NveContainer nveContainer) {
        if (nveContainer != null) {
            reloadEffects(nveContainer);
        }
    }

    public void reloadEffects(NveContainer nveContainer) {
        if (nveContainer != null) {
            this.mRemovedEffectsList.addAll(this.mEffectsList);
            this.mEffectsList.clear();
            for (NveFx nveFx : nveContainer.mEffectsList) {
                NveFx addEffectFx = addEffectFx(nveFx);
                if (addEffectFx != null) {
                    addEffectFx.bindToEffect();
                }
            }
        }
    }

    public boolean removeEffect(NveFx nveFx) {
        if (nveFx != null) {
            for (int i = 0; i < this.mEffectsList.size(); i++) {
                if (TextUtils.equals(nveFx.getUuid(), this.mEffectsList.get(i).getUuid())) {
                    addToRemoveEffectsList(this.mEffectsList.remove(i));
                    return true;
                }
            }
        }
        return false;
    }

    public void setSdkHolder(NveSDKHolder nveSDKHolder) {
        this.mSdk = nveSDKHolder;
    }

    public void updateEffectResolution(NveSize nveSize) {
        if (nveSize != null) {
            if (this.mRenderEffectResolution == null) {
                NveResolution nveResolution = new NveResolution();
                this.mRenderEffectResolution = nveResolution;
                nveResolution.setImageRational(new NveRational(1, 1));
            }
            this.mRenderEffectResolution.setWidth(nveSize.getWidth());
            this.mRenderEffectResolution.setHeight(nveSize.getHeight());
        }
    }

    public NveContainer(@NonNull NveSDKHolder nveSDKHolder) {
        this.mSdk = nveSDKHolder;
    }

    private NveFx create(NvsEffectSdkManager.NvsEffectSdk nvsEffectSdk, NveFx nveFx) {
        if (nveFx == null) {
            return null;
        }
        NvsEffect createVideoEffect = nvsEffectSdk.createVideoEffect(nveFx.getEffectIndex(), nveFx.getRational().getNvsRational(), true);
        if (createVideoEffect == null) {
            cj0.f(TAG, "[create] fail: nvsVideoFx is null", null);
            return null;
        } else if (nveFx.getEffect() == null) {
            nveFx.setEffect(createVideoEffect);
            return nveFx;
        } else {
            nveFx.setEffect(createVideoEffect);
            nveFx.setUuid(UUID.randomUUID().toString());
            nveFx.bindToEffect();
            return nveFx;
        }
    }

    public List<NveFx> removeEffect(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (int i = 0; i < this.mEffectsList.size(); i++) {
                NveFx nveFx = this.mEffectsList.get(i);
                if (TextUtils.equals(str, nveFx.getUuid()) || TextUtils.equals(str, nveFx.getEffectIndex())) {
                    addToRemoveEffectsList(this.mEffectsList.remove(i));
                    arrayList.add(nveFx);
                }
            }
        }
        return arrayList;
    }
}
