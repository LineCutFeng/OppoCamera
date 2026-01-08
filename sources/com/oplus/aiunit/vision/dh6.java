package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsAssetPackageManager;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter.BaseCaptionAdapter;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter.BaseVideoFxAdapter;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter.BaseWaterMarkAdapter;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter.NumberDeserializer;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter.TimelineEffectAdapter;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter.TimelineInterfaceAdapter;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter.VideoClipEffectAdapter;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.MeicamEffectManager;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;

/* compiled from: EditorEngineGlobalContext.java */
/* loaded from: classes11.dex */
public final class dh6 {
    public static volatile dh6 h;
    public hpc b;
    public int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public NvsStreamingContext f3268a = rpc.f9565a.a(zt4.f13129a, "EditorEngineGlobalContext");
    public final MeicamEffectManager c = new MeicamEffectManager();
    public final irc d = new irc();
    public final lqc e = new lqc();
    public final Gson f = new GsonBuilder().registerTypeAdapter(ITimeline.class, new TimelineInterfaceAdapter()).registerTypeAdapter(BaseVideoTimelineEffect.class, new TimelineEffectAdapter()).registerTypeAdapter(BaseCaption.class, new BaseCaptionAdapter()).registerTypeAdapter(BaseVideoFx.class, new BaseVideoFxAdapter()).registerTypeAdapter(BaseVideoClipEffect.class, new VideoClipEffectAdapter()).registerTypeAdapter(BaseWaterMark.class, new BaseWaterMarkAdapter()).registerTypeAdapter(Number.class, new NumberDeserializer()).serializeNulls().setPrettyPrinting().serializeSpecialFloatingPointValues().create();

    public static dh6 b() {
        if (h == null) {
            synchronized (dh6.class) {
                if (h == null) {
                    h = new dh6();
                }
            }
        }
        return h;
    }

    public static void c() {
        int i;
        int i2;
        if (h != null) {
            dh6 dh6 = h;
            synchronized (dh6) {
                i = dh6.g;
            }
            if (i != 0) {
                StringBuilder sb = new StringBuilder("releaseInstance, mActivityRefCount:");
                dh6 dh62 = h;
                synchronized (dh62) {
                    i2 = dh62.g;
                }
                d3c.a(sb, i2, "EditorEngineGlobalContext", null);
                return;
            }
            h.f3268a = null;
            dh6 dh63 = h;
            synchronized (dh63) {
                hpc hpc = dh63.b;
                if (hpc != null) {
                    NvsAssetPackageManager nvsAssetPackageManager = hpc.c;
                    if (nvsAssetPackageManager != null) {
                        nvsAssetPackageManager.setCallbackInterface(null);
                        hpc.b = null;
                        hpc.c = null;
                    }
                    synchronized (hpc.f5168a) {
                        hpc.f5168a.clear();
                    }
                    dh63.b = null;
                }
            }
            rpc.f9565a.b("EditorEngineGlobalContext");
            dh63.e.f6876a.clear();
        }
        h = null;
    }

    @WorkerThread
    public final long a(String str) {
        NvsAVFileInfo a2 = this.e.a(str);
        if (a2 == null) {
            return 0;
        }
        return a2.getDuration();
    }
}
