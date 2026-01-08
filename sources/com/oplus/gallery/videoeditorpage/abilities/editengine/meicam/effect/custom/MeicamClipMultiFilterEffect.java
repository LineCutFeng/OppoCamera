package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom;

import com.meicam.sdk.NvsFxDescription;
import com.meicam.sdk.NvsVideoFx;
import com.oplus.aiunit.vision.by6;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MeicamClipMultiFilterEffect.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010(\u001a\u00020\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0016J\b\u0010\u0018\u001a\u00020\u0000H\u0016J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR2\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010&¨\u0006,"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiFilterEffect;", "Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/CustomClipEffect;", "", "getType", "", NvsFxDescription.ParamInfoObject.PARAM_NAME, "value", "", "setStringValue", "getStringValue", "", "strength", "setStrength", "getStrength", "fxName", "Lcom/meicam/sdk/NvsVideoFx;", "nvsVideoFx", "setMultiVideoFx", "filePath", "setMultiFilePath", "setMultiFilterStrength", "getMultiFilePath", "", "getMultiFxNameList", "clone", "Lcom/oplus/aiunit/vision/by6;", "pair", "copyClipEffect", "fxType", "I", "filterStrength", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "stringParams", "Ljava/util/HashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "multiVideoFx", "Ljava/util/concurrent/ConcurrentHashMap;", "multiVideoFxFilePath", "name", "<init>", "(Ljava/lang/String;I)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMeicamClipMultiFilterEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeicamClipMultiFilterEffect.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiFilterEffect\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1855#2,2:149\n*S KotlinDebug\n*F\n+ 1 MeicamClipMultiFilterEffect.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiFilterEffect\n*L\n93#1:149,2\n*E\n"})
/* loaded from: classes11.dex */
public final class MeicamClipMultiFilterEffect extends CustomClipEffect {
    public static final Companion Companion = new Companion(null);
    public static final String JSON_TYPE_NAME = "clip_multi_filter_effect";
    private static final String TAG = "MeicamClipMultiFilterEffect";
    private final int fxType;
    private float filterStrength = 1.0f;
    private HashMap<String, String> stringParams = new HashMap<>();
    private ConcurrentHashMap<String, NvsVideoFx> multiVideoFx = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, String> multiVideoFxFilePath = new ConcurrentHashMap<>();

    /* compiled from: MeicamClipMultiFilterEffect.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiFilterEffect$Companion;", "", "()V", "JSON_TYPE_NAME", "", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MeicamClipMultiFilterEffect(String str, int i) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.fxType = i;
        this.mClassType = JSON_TYPE_NAME;
    }

    public final MeicamClipMultiFilterEffect copyClipEffect(by6 by6) {
        Intrinsics.checkNotNullParameter(by6, "pair");
        MeicamClipMultiFilterEffect clone = clone();
        clone.setInTime(by6.f2583a);
        clone.setOutTime(by6.b);
        return clone;
    }

    public final String getMultiFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "fxName");
        return this.multiVideoFxFilePath.get(str);
    }

    public final List<String> getMultiFxNameList() {
        if (this.multiVideoFxFilePath.isEmpty()) {
            return new ArrayList();
        }
        Set<String> keySet = this.multiVideoFxFilePath.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        return CollectionsKt.toList(keySet);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getStrength() {
        return this.filterStrength;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public String getStringValue(String str) {
        Intrinsics.checkNotNullParameter(str, NvsFxDescription.ParamInfoObject.PARAM_NAME);
        return this.stringParams.get(str);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getType() {
        return this.fxType;
    }

    public final void setMultiFilePath(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "fxName");
        Intrinsics.checkNotNullParameter(str2, "filePath");
        this.multiVideoFxFilePath.put(str, str2);
        NvsVideoFx nvsVideoFx = this.multiVideoFx.get(str);
        if (nvsVideoFx != null) {
            nvsVideoFx.setStringVal(com.oplus.tbluniformeditor.plugins.filter.data.Const.NVE_KEY_LUT_PATH, str2);
        }
    }

    public final void setMultiFilterStrength(float f) {
        Collection<NvsVideoFx> values = this.multiVideoFx.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (NvsVideoFx nvsVideoFx : values) {
            nvsVideoFx.setFilterIntensity(f);
        }
        this.filterStrength = f;
    }

    public final void setMultiVideoFx(String str, NvsVideoFx nvsVideoFx) {
        Intrinsics.checkNotNullParameter(str, "fxName");
        Intrinsics.checkNotNullParameter(nvsVideoFx, "nvsVideoFx");
        this.multiVideoFx.put(str, nvsVideoFx);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setStrength(float f) {
        this.filterStrength = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setStringValue(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, NvsFxDescription.ParamInfoObject.PARAM_NAME);
        Intrinsics.checkNotNullParameter(str2, "value");
        this.stringParams.put(str, str2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0044 A[RETURN] */
    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, java.lang.Object
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: JsonSyntaxException -> 0x0017
            java.lang.Class<com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect> r3 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect.class
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: JsonSyntaxException -> 0x0015
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect) r0     // Catch: JsonSyntaxException -> 0x0015
            r1 = r0
            goto L_0x0031
        L_0x0015:
            r0 = move-exception
            goto L_0x0019
        L_0x0017:
            r0 = move-exception
            r2 = r1
        L_0x0019:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "clone, json = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", failed:"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MeicamClipMultiFilterEffect"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0031:
            if (r1 != 0) goto L_0x0044
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect
            java.lang.String r1 = r5.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r5 = r5.fxType
            r0.<init>(r1, r5)
            return r0
        L_0x0044:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect");
    }
}
