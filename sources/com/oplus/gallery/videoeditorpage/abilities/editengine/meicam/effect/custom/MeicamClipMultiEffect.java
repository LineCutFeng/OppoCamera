package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom;

import com.meicam.sdk.NvsVideoFx;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MeicamClipMultiEffect.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J4\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u00032\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\nH\u0002J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0003J\b\u0010\u0019\u001a\u00020\u0000H\u0016J\u001a\u0010\u001a\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u001bJ\u001e\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u00120\u001bJ\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eJ\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eH\u0016J\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u001bJ\b\u0010!\u001a\u00020\u0005H\u0016J\u000e\u0010\"\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003JC\u0010#\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u00032\"\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\n2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010&J \u0010'\u001a\u00020\u00162\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0)J\u0016\u0010*\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0014Rb\u0010\u0007\u001aV\u0012\u0004\u0012\u00020\u0003\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\n0\bj*\u0012\u0004\u0012\u00020\u0003\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\n`\nX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010RB\u0010\u0011\u001a6\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u00120\bj\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u0012`\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R*\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0014`\nX\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiEffect;", "Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/CustomClipEffect;", "name", "", "fxType", "", "(Ljava/lang/String;I)V", "algoDataMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "autoSwitch", "", "getAutoSwitch", "()Z", "setAutoSwitch", "(Z)V", "effectDataMap", "Lkotlin/Pair;", "nvsVideoFxMap", "Lcom/meicam/sdk/NvsVideoFx;", "applyAlgoDataMap", "", "map", "applyData", "clone", "copy", "", "getEffectDataMap", "getNameList", "", "getNvsVideoFxList", "getNvsVideoFxMap", "getType", "isContainAlgo", "setAlgoData", "algoData", "keepData", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/Boolean;)V", "setEffectValue", "effectData", "Lkotlin/Triple;", "setVideoFx", "nvsVideoFx", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeicamClipMultiEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeicamClipMultiEffect.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiEffect\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,220:1\n215#2,2:221\n215#2,2:223\n1855#3,2:225\n*S KotlinDebug\n*F\n+ 1 MeicamClipMultiEffect.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiEffect\n*L\n72#1:221,2\n75#1:223,2\n143#1:225,2\n*E\n"})
/* loaded from: classes11.dex */
public final class MeicamClipMultiEffect extends CustomClipEffect {
    public static final Companion Companion = new Companion(null);
    public static final String JSON_TYPE_NAME = "clip_multi_effect";
    private static final String TAG = "MeicamClipMultiEffect";
    private boolean autoSwitch;
    private final int fxType;
    private final HashMap<String, NvsVideoFx> nvsVideoFxMap = new HashMap<>();
    private final HashMap<Integer, Pair<Number, Boolean>> effectDataMap = new HashMap<>();
    private final HashMap<String, HashMap<String, Number>> algoDataMap = new HashMap<>();

    /* compiled from: MeicamClipMultiEffect.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiEffect$Companion;", "", "()V", "JSON_TYPE_NAME", "", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MeicamClipMultiEffect(String str, int i) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.fxType = i;
        this.mClassType = JSON_TYPE_NAME;
    }

    private final void applyAlgoDataMap(String str, HashMap<String, Number> hashMap) {
        this.algoDataMap.put(str, hashMap);
    }

    public static /* synthetic */ void setAlgoData$default(MeicamClipMultiEffect meicamClipMultiEffect, String str, HashMap hashMap, Boolean bool, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = Boolean.TRUE;
        }
        meicamClipMultiEffect.setAlgoData(str, hashMap, bool);
    }

    public final void applyData(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        HashMap<String, Number> hashMap = this.algoDataMap.get(str);
        if (hashMap != null) {
            setAlgoData(str, hashMap, Boolean.FALSE);
        }
    }

    public final MeicamClipMultiEffect copy(Map<String, ? extends NvsVideoFx> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String name = getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        MeicamClipMultiEffect meicamClipMultiEffect = new MeicamClipMultiEffect(name, this.fxType);
        meicamClipMultiEffect.nvsVideoFxMap.putAll(map);
        for (Map.Entry<Integer, Pair<Number, Boolean>> entry : this.effectDataMap.entrySet()) {
            int intValue = entry.getKey().intValue();
            Pair<Number, Boolean> value = entry.getValue();
            meicamClipMultiEffect.setEffectValue(new Triple<>(Integer.valueOf(intValue), value.getFirst(), value.getSecond()));
        }
        for (Map.Entry<String, HashMap<String, Number>> entry2 : this.algoDataMap.entrySet()) {
            meicamClipMultiEffect.applyAlgoDataMap(entry2.getKey(), new HashMap<>(entry2.getValue()));
        }
        setEffectType(10);
        setEffectPlayDuration(getOutTime() - getInTime());
        meicamClipMultiEffect.setInTime(getInTime());
        meicamClipMultiEffect.setOutTime(getOutTime());
        meicamClipMultiEffect.setChName(getChName());
        meicamClipMultiEffect.setZhName(getZhName());
        meicamClipMultiEffect.setEnName(getEnName());
        setTrackIndex(0);
        return meicamClipMultiEffect;
    }

    public final boolean getAutoSwitch() {
        return this.autoSwitch;
    }

    public final Map<Integer, Pair<Number, Boolean>> getEffectDataMap() {
        return this.effectDataMap;
    }

    public final List<String> getNameList() {
        Set<String> keySet = this.nvsVideoFxMap.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        return CollectionsKt.toList(keySet);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect
    public List<NvsVideoFx> getNvsVideoFxList() {
        Collection<NvsVideoFx> values = this.nvsVideoFxMap.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        return CollectionsKt.toList(values);
    }

    public final Map<String, NvsVideoFx> getNvsVideoFxMap() {
        return this.nvsVideoFxMap;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getType() {
        return this.fxType;
    }

    public final boolean isContainAlgo(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return this.nvsVideoFxMap.keySet().contains(str);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setAlgoData(java.lang.String r10, java.util.HashMap<java.lang.String, java.lang.Number> r11, java.lang.Boolean r12) {
        /*
            r9 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "algoData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.HashMap<java.lang.String, com.meicam.sdk.NvsVideoFx> r0 = r9.nvsVideoFxMap
            java.lang.Object r0 = r0.get(r10)
            com.meicam.sdk.NvsVideoFx r0 = (com.meicam.sdk.NvsVideoFx) r0
            if (r0 == 0) goto L_0x00b3
            java.util.Set r1 = r11.entrySet()
            java.lang.String r2 = "<get-entries>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L_0x0021:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00b3
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r3)
            java.lang.String r4 = "<get-value>(...)"
            if (r3 == 0) goto L_0x005f
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.Number>> r3 = r9.algoDataMap
            java.lang.Object r3 = r3.get(r10)
            java.util.HashMap r3 = (java.util.HashMap) r3
            if (r3 == 0) goto L_0x0055
            java.lang.Object r5 = r2.getKey()
            java.lang.String r6 = "<get-key>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            java.lang.Object r6 = r2.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            r3.put(r5, r6)
            goto L_0x005f
        L_0x0055:
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.Number>> r3 = r9.algoDataMap
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>(r11)
            r3.put(r10, r5)
        L_0x005f:
            java.lang.Object r3 = r2.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            java.lang.Number r3 = (java.lang.Number) r3
            boolean r4 = r3 instanceof java.lang.Float
            r5 = 3
            java.lang.String r6 = "MeicamClipMultiEffect"
            if (r4 == 0) goto L_0x0085
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            double r7 = r3.doubleValue()
            r0.setFloatVal(r4, r7)
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect$setAlgoData$1$1$1 r4 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect$setAlgoData$1$1$1
            r4.<init>(r2, r3)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r4)
            goto L_0x009e
        L_0x0085:
            boolean r4 = r3 instanceof java.lang.Integer
            if (r4 == 0) goto L_0x009e
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            int r7 = r3.intValue()
            r0.setIntVal(r4, r7)
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect$setAlgoData$1$1$2 r4 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect$setAlgoData$1$1$2
            r4.<init>(r2, r3)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r4)
        L_0x009e:
            java.lang.String r2 = "BasicImageAdjust"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r2)
            if (r2 == 0) goto L_0x0021
            java.lang.String r2 = "Video Mode"
            r3 = 1
            r0.setBooleanVal(r2, r3)
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect$setAlgoData$1$1$3 r2 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect$setAlgoData$1$1$3.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r6, r5, r2)
            goto L_0x0021
        L_0x00b3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect.setAlgoData(java.lang.String, java.util.HashMap, java.lang.Boolean):void");
    }

    public final void setAutoSwitch(boolean z) {
        this.autoSwitch = z;
    }

    public final void setEffectValue(Triple<Integer, ? extends Number, Boolean> triple) {
        Intrinsics.checkNotNullParameter(triple, "effectData");
        this.effectDataMap.put(triple.getFirst(), new Pair<>(triple.getSecond(), triple.getThird()));
    }

    public final void setVideoFx(String str, NvsVideoFx nvsVideoFx) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(nvsVideoFx, "nvsVideoFx");
        this.nvsVideoFxMap.put(str, nvsVideoFx);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0044 A[RETURN] */
    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, java.lang.Object
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: JsonSyntaxException -> 0x0017
            java.lang.Class<com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect> r3 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect.class
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: JsonSyntaxException -> 0x0015
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect) r0     // Catch: JsonSyntaxException -> 0x0015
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
            java.lang.String r3 = "MeicamClipMultiEffect"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0031:
            if (r1 != 0) goto L_0x0044
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect
            java.lang.String r1 = r5.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r5 = r5.fxType
            r0.<init>(r1, r5)
            return r0
        L_0x0044:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect");
    }
}
