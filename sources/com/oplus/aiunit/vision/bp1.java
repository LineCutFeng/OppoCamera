package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.business.trim.OperatorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EffectClipResponder.kt */
@SourceDebugExtension({"SMAP\nEffectClipResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectClipResponder.kt\ncom/oplus/gallery/videoeditorpage/video/business/trim/BaseEffectClipResponder\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n46#2,3:152\n1855#3:155\n766#3:156\n857#3,2:157\n1855#3,2:159\n766#3:161\n857#3,2:162\n1855#3,2:164\n1856#3:166\n1855#3,2:167\n1855#3,2:169\n*S KotlinDebug\n*F\n+ 1 EffectClipResponder.kt\ncom/oplus/gallery/videoeditorpage/video/business/trim/BaseEffectClipResponder\n*L\n36#1:152,3\n38#1:155\n39#1:156\n39#1:157,2\n39#1:159,2\n44#1:161\n44#1:162,2\n44#1:164,2\n38#1:166\n74#1:167,2\n88#1:169,2\n*E\n"})
/* loaded from: classes11.dex */
public final class bp1 implements i9a {

    /* compiled from: EffectClipResponder.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2459a;

        static {
            int[] iArr = new int[OperatorType.values().length];
            try {
                iArr[OperatorType.SPEED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperatorType.SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperatorType.ADJUST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OperatorType.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OperatorType.SORT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OperatorType.ADD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f2459a = iArr;
        }
    }

    @Override // com.oplus.aiunit.vision.i9a
    public final void a(ITimeline iTimeline, OperatorType operatorType) {
        List<ipa> s;
        boolean z;
        if (iTimeline != null) {
            spa videoTrack = iTimeline.getVideoTrack(0);
            if (!(videoTrack == null || (s = videoTrack.s()) == null)) {
                Intrinsics.checkNotNull(s);
                for (ipa ipa : s) {
                    List<BaseVideoClipEffect> U0 = ipa.U0();
                    Intrinsics.checkNotNullExpressionValue(U0, "getEffectList(...)");
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = U0.iterator();
                    while (true) {
                        boolean z2 = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((BaseVideoClipEffect) next).getEffectType() == 1) {
                            z2 = false;
                        }
                        if (z2) {
                            arrayList.add(next);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        BaseVideoClipEffect baseVideoClipEffect = (BaseVideoClipEffect) it2.next();
                        baseVideoClipEffect.setInTime(ipa.getInPoint());
                        baseVideoClipEffect.setOutTime(ipa.getOutPoint());
                        baseVideoClipEffect.setEffectPlayDuration(ipa.getDuration());
                    }
                    List<BaseVideoClipEffect> x0 = ipa.x0();
                    Intrinsics.checkNotNullExpressionValue(x0, "getRawEffectList(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : x0) {
                        if (((BaseVideoClipEffect) obj).getEffectType() != 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        BaseVideoClipEffect baseVideoClipEffect2 = (BaseVideoClipEffect) it3.next();
                        baseVideoClipEffect2.setInTime(ipa.getInPoint());
                        baseVideoClipEffect2.setOutTime(ipa.getOutPoint());
                        baseVideoClipEffect2.setEffectPlayDuration(ipa.getDuration());
                    }
                }
            }
            if (operatorType != null) {
                switch (a.f2459a[operatorType.ordinal()]) {
                    case 1:
                        kg8.b("BaseAdaptiveEffectClip", 3, "[updateEffectByOperator]: start SPEED");
                        spa videoTrack2 = iTimeline.getVideoTrack(0);
                        if (videoTrack2 != null) {
                            List<BaseCaption> captionList = iTimeline.getCaptionList();
                            Intrinsics.checkNotNullExpressionValue(captionList, "getCaptionList(...)");
                            for (BaseCaption baseCaption : captionList) {
                                if (baseCaption.getHeadTailTimeRange() == null) {
                                    kg8.l("BaseAdaptiveEffectClip", 3, "[doCaptionSpeed]: captionTrimTimeInVideoClip is null", null);
                                } else {
                                    List<Integer> videoClipIndexList = baseCaption.getVideoClipIndexList();
                                    if (videoClipIndexList != null) {
                                        Intrinsics.checkNotNull(videoClipIndexList);
                                        if (videoClipIndexList.isEmpty()) {
                                            kg8.l("BaseAdaptiveEffectClip", 3, "[doCaptionSpeed]: videoClipIndexList is empty", null);
                                        } else {
                                            int size = videoTrack2.s().size();
                                            Object last = CollectionsKt.last((List<? extends Object>) videoClipIndexList);
                                            Intrinsics.checkNotNullExpressionValue(last, "last(...)");
                                            if (size >= ((Number) last).intValue()) {
                                                int size2 = videoTrack2.s().size();
                                                Object first = CollectionsKt.first((List<? extends Object>) videoClipIndexList);
                                                Intrinsics.checkNotNullExpressionValue(first, "first(...)");
                                                if (size2 >= ((Number) first).intValue()) {
                                                    List<ipa> s2 = videoTrack2.s();
                                                    Object first2 = CollectionsKt.first((List<? extends Object>) videoClipIndexList);
                                                    Intrinsics.checkNotNullExpressionValue(first2, "first(...)");
                                                    long p = s2.get(((Number) first2).intValue()).p(baseCaption.getHeadTailTimeRange().f2583a);
                                                    List<ipa> s3 = videoTrack2.s();
                                                    Object last2 = CollectionsKt.last((List<? extends Object>) videoClipIndexList);
                                                    Intrinsics.checkNotNullExpressionValue(last2, "last(...)");
                                                    by6 by6 = new by6(p, s3.get(((Number) last2).intValue()).p(baseCaption.getHeadTailTimeRange().b));
                                                    if (by6.a()) {
                                                        baseCaption.setInTime(by6.f2583a);
                                                        baseCaption.setOutTime(by6.b);
                                                    } else {
                                                        kg8.l("BaseAdaptiveEffectClip", 3, "[doCaptionSpeed]: captionSpeedResultRange is invalid: " + by6, null);
                                                    }
                                                }
                                            }
                                            kg8.l("BaseAdaptiveEffectClip", 3, "[doCaptionSpeed]: videoClipIndexList is out of range", null);
                                        }
                                    }
                                }
                            }
                        }
                        kg8.b("BaseAdaptiveEffectClip", 3, "[updateEffectByOperator]: end SPEED");
                        return;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        List<BaseCaption> captionList2 = iTimeline.getCaptionList();
                        Intrinsics.checkNotNullExpressionValue(captionList2, "getCaptionList(...)");
                        for (BaseCaption baseCaption2 : captionList2) {
                            baseCaption2.updateCaptionSpeedParams(iTimeline.getVideoTrack(0));
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }
}
