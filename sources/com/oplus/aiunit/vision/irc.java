package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.BaseTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.util.HashMap;

/* compiled from: MeicamVideoFilterManager.java */
/* loaded from: classes11.dex */
public final class irc implements npa {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, BaseVideoClipEffect> f5613a;
    public final HashMap<String, BaseTransition> b;

    public irc() {
        HashMap<String, BaseVideoClipEffect> hashMap = new HashMap<>();
        this.f5613a = hashMap;
        HashMap<String, BaseTransition> hashMap2 = new HashMap<>();
        this.b = hashMap2;
        hashMap.put("Color Property", new MeicamVideoClipEffect("Color Property", 1));
        hashMap.put("Vignette", new MeicamVideoClipEffect("Vignette", 1));
        hashMap.put(Const.NVE_INDEX_FX_SHARPEN, new MeicamVideoClipEffect(Const.NVE_INDEX_FX_SHARPEN, 1));
        hashMap.put(com.oplus.tbluniformeditor.plugins.filter.data.Const.NVE_INDEX_FX_LUT, new MeicamVideoClipEffect(com.oplus.tbluniformeditor.plugins.filter.data.Const.NVE_INDEX_FX_LUT, 1));
        hashMap2.put("Fade", new MeicamVideoTransition("Fade", 1));
        hashMap2.put("Dip To White", new MeicamVideoTransition("Dip To White", 1));
        hashMap2.put("Dip To Black", new MeicamVideoTransition("Dip To Black", 1));
    }
}
