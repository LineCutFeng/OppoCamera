package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkBitmap;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkTrackHelper.kt */
@SourceDebugExtension({"SMAP\nWatermarkTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkTrackHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/track/WatermarkTrackHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,344:1\n1855#2:345\n1855#2,2:346\n1856#2:348\n*S KotlinDebug\n*F\n+ 1 WatermarkTrackHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/track/WatermarkTrackHelper\n*L\n174#1:345\n179#1:346,2\n174#1:348\n*E\n"})
/* loaded from: classes10.dex */
public final class c0o {

    /* compiled from: WatermarkTrackHelper.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2614a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_AI_MASTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2614a = iArr;
            int[] iArr2 = new int[PrivacyWatermarkStyle.values().length];
            try {
                iArr2[PrivacyWatermarkStyle.REGISTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PrivacyWatermarkStyle.APPLY_CERTIFICATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PrivacyWatermarkStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    @WorkerThread
    public static void a(String str, @WorkerThread Function1 function1) {
        ynm.c(kom.b, str, "2006025", null, false, function1, 12);
    }

    @JvmStatic
    public static final void b(int i, jsn jsn, int i2, String str) {
        Unit unit;
        c4i c4i;
        nwn nwn;
        v90 v90;
        WatermarkMasterStyle watermarkMasterStyle;
        Integer num;
        int i3;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(str, "filePath");
        if (jsn == null || (nwn = jsn.b) == null) {
            unit = null;
        } else {
            int i4 = a.f2614a[nwn.f7819a.ordinal()];
            int i5 = 0;
            if (i4 == 1) {
                if (jsn.c != null) {
                    i5 = 1;
                }
                a("2006025011", new h0o(i, i2, i5, nwn.b ? 1 : 0, nwn.c ? 1 : 0, nwn.d ? 1 : 0, nwn.e.ordinal(), nwn.f.ordinal()));
            } else if (i4 == 2) {
                a("2006025011", new e0o(i, i2, jsn));
            } else if (i4 == 3) {
                a("2006025011", new n0o(i, i2, jsn));
            } else if (!(i4 != 4 || i == 1 || (v90 = jsn.k) == null || (watermarkMasterStyle = v90.d) == null)) {
                WatermarkMasterStyle.Background background = watermarkMasterStyle.getBackground();
                if (background != null) {
                    num = Integer.valueOf(background.getBackgroundType());
                } else {
                    num = null;
                }
                if (num != null && num.intValue() == 1) {
                    i5 = 3;
                } else if (num != null && num.intValue() == 0) {
                    WatermarkMasterStyle.Background background2 = watermarkMasterStyle.getBackground();
                    if (background2 != null) {
                        str2 = background2.getColor();
                    } else {
                        str2 = null;
                    }
                    if (!Intrinsics.areEqual(str2, "#FFFFFF")) {
                        WatermarkMasterStyle.Background background3 = watermarkMasterStyle.getBackground();
                        if (background3 != null) {
                            str3 = background3.getColor();
                        } else {
                            str3 = null;
                        }
                        if (!Intrinsics.areEqual(str3, "#FFFFFF")) {
                            i5 = 2;
                        }
                    }
                    i5 = 1;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (WatermarkBitmap watermarkBitmap : watermarkMasterStyle.getBitmaps()) {
                    for (WatermarkElement watermarkElement : CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) watermarkBitmap.findSpecificTypeElements("text"), (Iterable) watermarkBitmap.findSpecificTypeElements("image")), (Iterable) watermarkBitmap.findGroupElements())) {
                        WatermarkElement.ElementContent content = watermarkElement.getContent();
                        if (content != null) {
                            Integer textSource = content.getTextSource();
                            if (textSource != null) {
                                i3 = textSource.intValue();
                            } else {
                                i3 = -1;
                            }
                            arrayList.add(Integer.valueOf(i3));
                            String bitmapResName = content.getBitmapResName();
                            if (bitmapResName != null) {
                                arrayList2.add(bitmapResName);
                            }
                        }
                    }
                }
                Pair pair = new Pair(CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null));
                a("2006025011", new o0o(watermarkMasterStyle, i5, (String) pair.component1(), (String) pair.component2()));
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            a("2006025011", f0o.INSTANCE);
        }
        if (!(jsn == null || (c4i = jsn.f) == null)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new j0o(c4i, str, i, null), 2, null);
        }
    }
}
