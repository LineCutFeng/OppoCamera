package com.oplus.gallery.framework.abilities.watermark.util;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.e81;
import com.oplus.aiunit.vision.iqa;
import com.oplus.aiunit.vision.iw7;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n2j;
import com.oplus.aiunit.vision.p2j;
import com.oplus.aiunit.vision.szn;
import com.oplus.aiunit.vision.t90;
import com.oplus.aiunit.vision.zt4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.framework.abilities.watermark.FrameBackgroundColor;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkBitmap;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyleKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: WatermarkStyleDataProcessor.kt */
@SourceDebugExtension({"SMAP\nWatermarkStyleDataProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkStyleDataProcessor.kt\ncom/oplus/gallery/framework/abilities/watermark/util/WatermarkStyleDataProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,621:1\n1#2:622\n1855#3:623\n1855#3:624\n1855#3,2:625\n1856#3:627\n1856#3:628\n*S KotlinDebug\n*F\n+ 1 WatermarkStyleDataProcessor.kt\ncom/oplus/gallery/framework/abilities/watermark/util/WatermarkStyleDataProcessor\n*L\n316#1:623\n333#1:624\n369#1:625,2\n333#1:627\n316#1:628\n*E\n"})
/* loaded from: classes9.dex */
public final class WatermarkStyleDataProcessor {

    /* renamed from: a  reason: collision with root package name */
    public static final WatermarkStyleDataProcessor f14241a = new WatermarkStyleDataProcessor();

    /* compiled from: WatermarkStyleDataProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $extendGradientColorsInfo;
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<String> list, Throwable th) {
            super(0);
            this.$extendGradientColorsInfo = list;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateStyleGradientBg]: " + this.$extendGradientColorsInfo + " gradient colors failed, " + this.$it;
        }
    }

    @JvmStatic
    public static final void a(iqa iqa, String str) {
        WatermarkMasterStyle q;
        WatermarkElement defaultModelTextElements;
        WatermarkElement.ElementContent content;
        WatermarkMasterStyle q2;
        WatermarkElement extendModelElements;
        boolean z;
        if (!(iqa == null || (q2 = iqa.q()) == null || (extendModelElements = q2.getExtendModelElements()) == null)) {
            WatermarkElement.ElementContent content2 = extendModelElements.getContent();
            if (content2 != null) {
                content2.setModelSuffix(str);
            }
            if (StringsKt.isBlank(str)) {
                z = true;
            } else {
                z = false;
            }
            extendModelElements.setVisible(!z);
        }
        if (iqa != null && (q = iqa.q()) != null && (defaultModelTextElements = q.getDefaultModelTextElements()) != null && (content = defaultModelTextElements.getContent()) != null) {
            content.setModelSuffix(str);
        }
    }

    @JvmStatic
    public static final WatermarkMasterStyle b(iqa iqa, t90 t90, boolean z) {
        if (iqa != null) {
            iqa.s(t90, z);
        }
        if (iqa != null) {
            iqa.l(t90, z);
        }
        if (iqa != null) {
            iqa.r();
        }
        if (iqa != null) {
            return iqa.q();
        }
        return null;
    }

    @JvmStatic
    public static final void c(String str, int i, String str2, iqa.a aVar) {
        int i2;
        float f;
        boolean z;
        int i3;
        float f2 = 0.0f;
        int i4 = 0;
        int i5 = 1;
        if (str != null) {
            if (str2 == null || !(StringsKt__StringsJVMKt.endsWith$default(str2, "1", false, 2, null))) {
                z = false;
            } else {
                z = true;
            }
            f = 12.0f;
            float f3 = 62.0f;
            if (!z) {
                int hashCode = str.hashCode();
                if (hashCode != -1955356736) {
                    if (hashCode != -939491095) {
                        if (hashCode == 1287434647 && str.equals("color_card_inspiration")) {
                            f = 14.0f;
                            f3 = 72.0f;
                            i3 = 23;
                            i4 = 24;
                            f2 = f3;
                            i2 = i4;
                            i4 = i3;
                        }
                    } else if (str.equals("color_card_perspective")) {
                        f = 24.0f;
                        f2 = 48.0f;
                        i3 = 17;
                        i4 = 20;
                        i5 = 2;
                        i2 = i4;
                        i4 = i3;
                    }
                    f = 0.0f;
                    i3 = 0;
                    i2 = i4;
                    i4 = i3;
                } else {
                    if (str.equals("color_card_explore")) {
                        i5 = 3;
                        i3 = 23;
                        i4 = 24;
                        f2 = f3;
                        i2 = i4;
                        i4 = i3;
                    }
                    f = 0.0f;
                    i3 = 0;
                    i2 = i4;
                    i4 = i3;
                }
            } else if (Intrinsics.areEqual(str, "color_card_inspiration")) {
                i3 = 0;
                f = 14.0f;
                f2 = 72.0f;
                i2 = i4;
                i4 = i3;
            } else {
                if (Intrinsics.areEqual(str, "color_card_explore")) {
                    i3 = 0;
                    i5 = 3;
                    f2 = f3;
                    i2 = i4;
                    i4 = i3;
                }
                f = 0.0f;
                i3 = 0;
                i2 = i4;
                i4 = i3;
            }
        } else {
            f = 0.0f;
            i2 = 0;
        }
        if (aVar != null) {
            aVar.c(f2, i, "width");
        }
        if (aVar != null) {
            aVar.c(f, i, "height");
        }
        if (aVar != null) {
            aVar.c((float) i4, i, "rightMargin");
        }
        if (aVar != null) {
            aVar.c((float) i2, i, "topMargin");
        }
        if (aVar != null) {
            aVar.b(i, i5, i4, i2);
        }
    }

    @JvmStatic
    public static final FrameBackgroundColor d(Integer num, String str) {
        if (num != null && num.intValue() == 2) {
            return FrameBackgroundColor.BLUR;
        }
        if (num != null && num.intValue() == 0 && Intrinsics.areEqual(str, WatermarkMasterStyleKt.PURE_FRAME_BLACK)) {
            return FrameBackgroundColor.BLACK;
        }
        return FrameBackgroundColor.WHITE;
    }

    @JvmStatic
    public static final szn e(String str) {
        Object obj;
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "styleId");
        WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
        Context context = null;
        if (companion.isRemoteRestrictStyle(str)) {
            Iterator<T> it = n2j.f7416a.e(str).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((p2j) obj).h.length() > 0) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            p2j p2j = (p2j) obj;
            if (p2j != null) {
                str2 = p2j.h;
            } else {
                str2 = null;
            }
            if (str2 != null) {
                return new iw7(str2);
            }
            kg8.l("WatermarkStyleDataProcessor", 3, "[getStyleSource] remote restrict style not download, not find download file path.", null);
            return null;
        }
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return new e81(context, companion.getStyleFileNameById(str));
    }

    /* JADX WARNING: Removed duplicated region for block: B:251:0x036d  */
    /* JADX WARNING: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void f(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle r12, com.oplus.aiunit.vision.iqa r13, com.oplus.aiunit.vision.iqa.a r14, com.oplus.aiunit.vision.t90 r15) {
        /*
        // Method dump skipped, instructions count: 897
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermark.util.WatermarkStyleDataProcessor.f(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle, com.oplus.aiunit.vision.iqa, com.oplus.aiunit.vision.iqa$a, com.oplus.aiunit.vision.t90):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:246:0x0356, code lost:
        if (r8 != false) goto L_0x0358;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x035c, code lost:
        if (r7.getEditable() == false) goto L_0x036b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x035e, code lost:
        if (r13 == null) goto L_0x036b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0360, code lost:
        r13.e(r6.getId(), "visible", r6.getVisible());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x036b, code lost:
        if (r11 == null) goto L_0x01f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x036d, code lost:
        r6 = r11.getContainsElementIdTextElements(r6.getId());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x0375, code lost:
        if (r6 == null) goto L_0x01f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x0377, code lost:
        r6 = r6.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0381, code lost:
        if (r6.hasNext() == false) goto L_0x01f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x0383, code lost:
        r7 = (com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement) r6.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x0389, code lost:
        if (r13 == null) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x038b, code lost:
        r13.e(r7.getId(), "visible", r7.getVisible());
     */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x02a8  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x033e  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00e2 A[ADDED_TO_REGION] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void g(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle r11, com.oplus.aiunit.vision.iqa r12, com.oplus.aiunit.vision.iqa.a r13, boolean r14) {
        /*
        // Method dump skipped, instructions count: 944
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermark.util.WatermarkStyleDataProcessor.g(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle, com.oplus.aiunit.vision.iqa, com.oplus.aiunit.vision.iqa$a, boolean):void");
    }

    public static void h(WatermarkMasterStyle watermarkMasterStyle, String str) {
        WatermarkBitmap gradientColorsBitmap;
        List list;
        Object obj;
        Unit unit;
        if (watermarkMasterStyle != null && (gradientColorsBitmap = watermarkMasterStyle.getGradientColorsBitmap()) != null && str != null && (list = StringsKt__StringsKt.split$default(str, new String[]{Constants.DataMigration.SPLIT_TAG}, false, 0, 6, (Object) null)) != null) {
            if (watermarkMasterStyle.getBackground() == null) {
                watermarkMasterStyle.createBackgroundIfNull();
            }
            WatermarkMasterStyle.Background background = watermarkMasterStyle.getBackground();
            if (background != null) {
                background.setBackgroundType(4);
            }
            WatermarkMasterStyle.Background background2 = watermarkMasterStyle.getBackground();
            if (background2 != null) {
                background2.setBackgroundPath(str);
            }
            if (list.size() == 2 && (!watermarkMasterStyle.getSupportBg().isEmpty())) {
                try {
                    Result.Companion companion = Result.Companion;
                    Object fromJson = new Gson().fromJson((String) list.get(0), new TypeToken<List<? extends String>>() { // from class: com.oplus.gallery.framework.abilities.watermark.util.WatermarkStyleDataProcessor$updateStyleGradientBitmapData$1$colors$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
                    List<String> list2 = (List) fromJson;
                    int parseInt = Integer.parseInt((String) list.get(1));
                    Pair<WatermarkMasterStyle.SupportBackground, Integer> bgItemAndIndexByGradientInfo = watermarkMasterStyle.getBgItemAndIndexByGradientInfo(list2, Integer.valueOf(parseInt));
                    if (bgItemAndIndexByGradientInfo != null) {
                        gradientColorsBitmap.setColors(list2);
                        gradientColorsBitmap.setGradientOrientation(Integer.valueOf(parseInt));
                        gradientColorsBitmap.setColorsP3(bgItemAndIndexByGradientInfo.getFirst().getColorsP3());
                        gradientColorsBitmap.setColorsNormal(bgItemAndIndexByGradientInfo.getFirst().getColorsNormal());
                        gradientColorsBitmap.setColorPositions(bgItemAndIndexByGradientInfo.getFirst().getColorPositions());
                        gradientColorsBitmap.setCoordinateArray(bgItemAndIndexByGradientInfo.getFirst().getCoordinateArray());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.m99constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r7 = Result.m102exceptionOrNullimpl(obj);
                if (r7 != null) {
                    kg8.s("WatermarkStyleDataProcessor", 3, null, new a(list, r7), 4);
                }
            }
        }
    }
}
