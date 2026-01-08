package com.oplus.gallery.framework.abilities.watermarkmaster;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.atn;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.f3j;
import com.oplus.aiunit.vision.h2j;
import com.oplus.aiunit.vision.iqa;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.opn;
import com.oplus.aiunit.vision.p90;
import com.oplus.aiunit.vision.pjk;
import com.oplus.aiunit.vision.szn;
import com.oplus.aiunit.vision.t90;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.watermark.FrameBackgroundColor;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.JsonMapDeserializer;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkBitmap;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElementKt;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyleKt;
import com.oplus.gallery.framework.abilities.watermarkmaster.a;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: WatermarkStyleOperatorImpl.kt */
@SourceDebugExtension({"SMAP\nWatermarkStyleOperatorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkStyleOperatorImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkStyleOperatorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1355:1\n1#2:1356\n766#3:1357\n857#3,2:1358\n1855#3,2:1360\n1855#3,2:1362\n288#3,2:1364\n1855#3,2:1366\n1855#3:1368\n1855#3:1369\n288#3,2:1370\n1856#3:1372\n1856#3:1373\n1855#3,2:1374\n1855#3,2:1376\n1855#3,2:1378\n1855#3,2:1380\n1855#3,2:1382\n1855#3,2:1384\n1855#3,2:1386\n1855#3,2:1388\n1855#3,2:1390\n1855#3,2:1392\n1855#3,2:1394\n1855#3,2:1396\n288#3,2:1398\n1855#3,2:1400\n288#3,2:1402\n1549#3:1404\n1620#3,3:1405\n288#3,2:1408\n288#3,2:1410\n1855#3,2:1412\n1855#3,2:1414\n1855#3,2:1416\n1855#3,2:1418\n1855#3,2:1420\n1855#3,2:1422\n1855#3,2:1424\n1855#3,2:1426\n1855#3,2:1428\n1855#3,2:1430\n1855#3,2:1432\n1855#3,2:1434\n1855#3,2:1436\n1855#3,2:1438\n*S KotlinDebug\n*F\n+ 1 WatermarkStyleOperatorImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkStyleOperatorImpl\n*L\n189#1:1357\n189#1:1358,2\n189#1:1360,2\n196#1:1362,2\n296#1:1364,2\n368#1:1366,2\n376#1:1368\n377#1:1369\n390#1:1370,2\n377#1:1372\n376#1:1373\n412#1:1374,2\n459#1:1376,2\n475#1:1378,2\n479#1:1380,2\n489#1:1382,2\n493#1:1384,2\n506#1:1386,2\n510#1:1388,2\n520#1:1390,2\n524#1:1392,2\n605#1:1394,2\n694#1:1396,2\n714#1:1398,2\n727#1:1400,2\n751#1:1402,2\n787#1:1404\n787#1:1405,3\n795#1:1408,2\n799#1:1410,2\n824#1:1412,2\n838#1:1414,2\n852#1:1416,2\n863#1:1418,2\n893#1:1420,2\n902#1:1422,2\n923#1:1424,2\n938#1:1426,2\n953#1:1428,2\n967#1:1430,2\n981#1:1432,2\n998#1:1434,2\n1017#1:1436,2\n1028#1:1438,2\n*E\n"})
/* loaded from: classes9.dex */
public final class WatermarkStyleOperatorImpl implements iqa {

    /* renamed from: a  reason: collision with root package name */
    public final szn f14242a;
    public boolean b;
    public WatermarkMasterStyle c;
    public final Gson d;

    /* compiled from: WatermarkStyleOperatorImpl.kt */
    @SourceDebugExtension({"SMAP\nWatermarkStyleOperatorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkStyleOperatorImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkStyleOperatorImpl$EditorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1355:1\n1855#2,2:1356\n1855#2,2:1358\n*S KotlinDebug\n*F\n+ 1 WatermarkStyleOperatorImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkStyleOperatorImpl$EditorImpl\n*L\n1209#1:1356,2\n1216#1:1358,2\n*E\n"})
    /* loaded from: classes9.dex */
    public final class a implements iqa.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.iqa.a
        public final a a(int i, int i2, String str) {
            WatermarkElement watermarkElement;
            Intrinsics.checkNotNullParameter(str, "attr");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            WatermarkElement.ElementPaint elementPaint = null;
            WatermarkElement.ElementContent elementContent = null;
            WatermarkElement.ElementContent elementContent2 = null;
            WatermarkElement.ElementPaint elementPaint2 = null;
            if (watermarkMasterStyle != null) {
                watermarkElement = watermarkMasterStyle.findElementById(i);
            } else {
                watermarkElement = null;
            }
            switch (str.hashCode()) {
                case 365645865:
                    if (str.equals(MasterWatermarkJsonReader.ElementPaintChild.FONT_TYPE)) {
                        if (watermarkElement != null) {
                            elementPaint = watermarkElement.getPaint();
                        }
                        if (elementPaint != null) {
                            elementPaint.setFontType(i2);
                            break;
                        }
                    }
                    break;
                case 491840138:
                    if (str.equals(MasterWatermarkJsonReader.ElementPaintChild.GRADIENT_TYPE)) {
                        if (watermarkElement != null) {
                            elementPaint2 = watermarkElement.getPaint();
                        }
                        if (elementPaint2 != null) {
                            elementPaint2.setGradientType(i2);
                            break;
                        }
                    }
                    break;
                case 1578058884:
                    if (str.equals(MasterWatermarkJsonReader.ElementContentChild.BITMAP_SOURCE_TYPE)) {
                        if (watermarkElement != null) {
                            elementContent2 = watermarkElement.getContent();
                        }
                        if (elementContent2 != null) {
                            elementContent2.setBitmapSourceType(Integer.valueOf(i2));
                            break;
                        }
                    }
                    break;
                case 1847346088:
                    if (str.equals(MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE)) {
                        if (watermarkElement != null) {
                            elementContent = watermarkElement.getContent();
                        }
                        if (elementContent != null) {
                            elementContent.setTextSource(Integer.valueOf(i2));
                            break;
                        }
                    }
                    break;
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        @Override // com.oplus.aiunit.vision.iqa.a
        public final a b(int i, int i2, int i3, int i4) {
            WatermarkElement watermarkElement;
            WatermarkElement.ElementContent content;
            WatermarkElement.ContentColorCard contentColorCard;
            WatermarkElement.ContentColorCard contentColorCard2;
            WatermarkElement.ContentColorCard contentColorCard3;
            WatermarkElement.ElementContent content2;
            WatermarkElement.ElementContent content3;
            WatermarkElement.ElementContent content4;
            WatermarkElement.ContentColorCard contentColorCard4;
            WatermarkElement.ContentColorCard contentColorCard5;
            WatermarkElement.ContentColorCard contentColorCard6;
            WatermarkElement.ElementContent content5;
            WatermarkElement.ElementContent content6;
            WatermarkElement.ElementContent content7;
            WatermarkElement.ContentColorCard contentColorCard7;
            WatermarkElement.ContentColorCard contentColorCard8;
            WatermarkElement.ContentColorCard contentColorCard9;
            WatermarkElement.ElementContent content8;
            WatermarkElement.ElementContent content9;
            WatermarkElement.ElementContent content10;
            Intrinsics.checkNotNullParameter(MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "attr");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            WatermarkElement.ContentColorCard contentColorCard10 = null;
            if (watermarkMasterStyle != null) {
                watermarkElement = watermarkMasterStyle.findElementById(i);
            } else {
                watermarkElement = null;
            }
            if (i2 == 1) {
                if (watermarkElement == null || (content4 = watermarkElement.getContent()) == null) {
                    contentColorCard = null;
                } else {
                    contentColorCard = content4.getColorCard();
                }
                if (contentColorCard != null) {
                    contentColorCard.setColorRadius(5);
                }
                if (!(i3 == 0 || i4 == 0)) {
                    if (watermarkElement == null || (content3 = watermarkElement.getContent()) == null) {
                        contentColorCard2 = null;
                    } else {
                        contentColorCard2 = content3.getColorCard();
                    }
                    if (contentColorCard2 != null) {
                        contentColorCard2.setColorX(Integer.valueOf(i3));
                    }
                    if (watermarkElement == null || (content2 = watermarkElement.getContent()) == null) {
                        contentColorCard3 = null;
                    } else {
                        contentColorCard3 = content2.getColorCard();
                    }
                    if (contentColorCard3 != null) {
                        contentColorCard3.setColorY(Integer.valueOf(i4));
                    }
                }
            } else if (i2 == 2) {
                if (watermarkElement == null || (content7 = watermarkElement.getContent()) == null) {
                    contentColorCard4 = null;
                } else {
                    contentColorCard4 = content7.getColorCard();
                }
                if (contentColorCard4 != null) {
                    contentColorCard4.setColorRadius(7);
                }
                if (!(i3 == 0 || i4 == 0)) {
                    if (watermarkElement == null || (content6 = watermarkElement.getContent()) == null) {
                        contentColorCard5 = null;
                    } else {
                        contentColorCard5 = content6.getColorCard();
                    }
                    if (contentColorCard5 != null) {
                        contentColorCard5.setColorX(Integer.valueOf(i3));
                    }
                    if (watermarkElement == null || (content5 = watermarkElement.getContent()) == null) {
                        contentColorCard6 = null;
                    } else {
                        contentColorCard6 = content5.getColorCard();
                    }
                    if (contentColorCard6 != null) {
                        contentColorCard6.setColorY(Integer.valueOf(i4));
                    }
                }
            } else if (i2 == 3) {
                if (watermarkElement == null || (content10 = watermarkElement.getContent()) == null) {
                    contentColorCard7 = null;
                } else {
                    contentColorCard7 = content10.getColorCard();
                }
                if (contentColorCard7 != null) {
                    contentColorCard7.setColorRadius(6);
                }
                if (!(i3 == 0 || i4 == 0)) {
                    if (watermarkElement == null || (content9 = watermarkElement.getContent()) == null) {
                        contentColorCard8 = null;
                    } else {
                        contentColorCard8 = content9.getColorCard();
                    }
                    if (contentColorCard8 != null) {
                        contentColorCard8.setColorX(Integer.valueOf(i3));
                    }
                    if (watermarkElement == null || (content8 = watermarkElement.getContent()) == null) {
                        contentColorCard9 = null;
                    } else {
                        contentColorCard9 = content8.getColorCard();
                    }
                    if (contentColorCard9 != null) {
                        contentColorCard9.setColorY(Integer.valueOf(i4));
                    }
                }
            }
            if (!(watermarkElement == null || (content = watermarkElement.getContent()) == null)) {
                contentColorCard10 = content.getColorCard();
            }
            if (contentColorCard10 != null) {
                contentColorCard10.setColorType(i2 - 1);
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        @Override // com.oplus.aiunit.vision.iqa.a
        public final a c(float f, int i, String str) {
            WatermarkElement watermarkElement;
            Intrinsics.checkNotNullParameter(str, "attr");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            WatermarkElement.ElementContent elementContent = null;
            WatermarkElement.ElementPaint elementPaint = null;
            WatermarkElement.ElementPosition elementPosition = null;
            WatermarkElement.ElementPosition elementPosition2 = null;
            WatermarkElement.ElementContent elementContent2 = null;
            WatermarkElement.ElementPosition elementPosition3 = null;
            WatermarkElement.ElementPosition elementPosition4 = null;
            WatermarkElement.ElementPaint elementPaint2 = null;
            if (watermarkMasterStyle != null) {
                watermarkElement = watermarkMasterStyle.findElementById(i);
            } else {
                watermarkElement = null;
            }
            switch (str.hashCode()) {
                case -1221029593:
                    if (str.equals("height")) {
                        if (watermarkElement != null) {
                            elementContent = watermarkElement.getContent();
                        }
                        if (elementContent != null) {
                            elementContent.setHeight(Float.valueOf(f));
                            break;
                        }
                    }
                    break;
                case -901119510:
                    if (str.equals("elementTextSize")) {
                        if (watermarkElement != null) {
                            elementPaint2 = watermarkElement.getPaint();
                        }
                        if (elementPaint2 != null) {
                            elementPaint2.setTextSize(f);
                            break;
                        }
                    }
                    break;
                case -599904534:
                    if (str.equals("rightMargin")) {
                        if (watermarkElement != null) {
                            elementPosition4 = watermarkElement.getPosition();
                        }
                        if (elementPosition4 != null) {
                            elementPosition4.setRightMargin(f);
                            break;
                        }
                    }
                    break;
                case -414179485:
                    if (str.equals("topMargin")) {
                        if (watermarkElement != null) {
                            elementPosition3 = watermarkElement.getPosition();
                        }
                        if (elementPosition3 != null) {
                            elementPosition3.setTopMargin(f);
                            break;
                        }
                    }
                    break;
                case 113126854:
                    if (str.equals("width")) {
                        if (watermarkElement != null) {
                            elementContent2 = watermarkElement.getContent();
                        }
                        if (elementContent2 != null) {
                            elementContent2.setWidth(Float.valueOf(f));
                            break;
                        }
                    }
                    break;
                case 1928835221:
                    if (str.equals("leftMargin")) {
                        if (watermarkElement != null) {
                            elementPosition2 = watermarkElement.getPosition();
                        }
                        if (elementPosition2 != null) {
                            elementPosition2.setLeftMargin(f);
                            break;
                        }
                    }
                    break;
                case 2064613305:
                    if (str.equals("bottomMargin")) {
                        if (watermarkElement != null) {
                            elementPosition = watermarkElement.getPosition();
                        }
                        if (elementPosition != null) {
                            elementPosition.setBottomMargin(f);
                            break;
                        }
                    }
                    break;
                case 2113522837:
                    if (str.equals("elementTextAlpha")) {
                        if (watermarkElement != null) {
                            elementPaint = watermarkElement.getPaint();
                        }
                        if (elementPaint != null) {
                            elementPaint.setAlpha(f);
                            break;
                        }
                    }
                    break;
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        @Override // com.oplus.aiunit.vision.iqa.a
        public final a d(String str, String str2) {
            WatermarkMasterStyle.Background background;
            WatermarkMasterStyle.Background background2;
            WatermarkMasterStyle.Thumbnail thumbnail;
            WatermarkMasterStyle.Background background3;
            Intrinsics.checkNotNullParameter(str, "attr");
            Intrinsics.checkNotNullParameter(str2, "value");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            if (watermarkMasterStyle != null) {
                switch (str.hashCode()) {
                    case 94842723:
                        if (str.equals("color") && (background = watermarkMasterStyle.getBackground()) != null) {
                            background.setColor(str2);
                            break;
                        }
                        break;
                    case 123079229:
                        if (str.equals("backgroundResName") && (background2 = watermarkMasterStyle.getBackground()) != null) {
                            background2.setBackgroundResName(str2);
                            break;
                        }
                        break;
                    case 1244581179:
                        if (str.equals("thumbnailBitmap") && (thumbnail = watermarkMasterStyle.getThumbnail()) != null) {
                            thumbnail.setBitmap(str2);
                            break;
                        }
                        break;
                    case 1427367539:
                        if (str.equals(MasterWatermarkJsonReader.Background.BACKGROUND_PATH) && (background3 = watermarkMasterStyle.getBackground()) != null) {
                            background3.setBackgroundPath(str2);
                            break;
                        }
                        break;
                }
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:113:0x0096 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:111:0x00c0 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:118:0x00cd */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:116:0x00f7 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:114:0x0096 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:119:0x00cd */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r10v5. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX DEBUG: Type inference failed for r10v7. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r4v14 */
        /* JADX WARN: Type inference failed for: r4v16 */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v21 */
        /* JADX WARN: Type inference failed for: r4v22 */
        /* JADX WARN: Type inference failed for: r4v24 */
        /* JADX WARNING: Unknown variable types count: 6 */
        @Override // com.oplus.aiunit.vision.iqa.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl.a e(int r8, java.lang.String r9, boolean r10) {
            /*
            // Method dump skipped, instructions count: 418
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl.a.e(int, java.lang.String, boolean):com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl$a");
        }

        @Override // com.oplus.aiunit.vision.iqa.a
        public final a f(int i, String str, String str2) {
            WatermarkElement watermarkElement;
            Intrinsics.checkNotNullParameter(str, "attr");
            Intrinsics.checkNotNullParameter(str2, "value");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            WatermarkElement.ElementContent elementContent = null;
            WatermarkElement.ElementContent elementContent2 = null;
            WatermarkElement.ElementContent elementContent3 = null;
            WatermarkElement.ElementContent elementContent4 = null;
            WatermarkElement.ElementContent elementContent5 = null;
            WatermarkElement.ElementPaint elementPaint = null;
            if (watermarkMasterStyle != null) {
                watermarkElement = watermarkMasterStyle.findElementById(i);
            } else {
                watermarkElement = null;
            }
            switch (str.hashCode()) {
                case -1388777169:
                    if (str.equals("bitmap")) {
                        if (watermarkElement != null) {
                            elementContent = watermarkElement.getContent();
                        }
                        if (elementContent != null) {
                            elementContent.setBitmap(str2);
                            break;
                        }
                    }
                    break;
                case 3148879:
                    if (str.equals(MasterWatermarkJsonReader.ElementPaintChild.FONT)) {
                        if (watermarkElement != null) {
                            elementPaint = watermarkElement.getPaint();
                        }
                        if (elementPaint != null) {
                            elementPaint.setFont(str2);
                            break;
                        }
                    }
                    break;
                case 489561050:
                    if (str.equals(MasterWatermarkJsonReader.ElementContentChild.MODEL_SUFFIX)) {
                        if (watermarkElement != null) {
                            elementContent5 = watermarkElement.getContent();
                        }
                        if (elementContent5 != null) {
                            elementContent5.setModelSuffix(str2);
                            break;
                        }
                    }
                    break;
                case 904862492:
                    if (str.equals(MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME)) {
                        if (watermarkElement != null) {
                            elementContent4 = watermarkElement.getContent();
                        }
                        if (elementContent4 != null) {
                            elementContent4.setBitmapResName(str2);
                            break;
                        }
                    }
                    break;
                case 951530617:
                    if (str.equals("content")) {
                        if (watermarkElement != null) {
                            elementContent3 = watermarkElement.getContent();
                        }
                        if (elementContent3 != null) {
                            elementContent3.setContent(str2);
                            break;
                        }
                    }
                    break;
                case 1698251569:
                    if (str.equals(MasterWatermarkJsonReader.ElementContentChild.AI_CONTENT)) {
                        if (watermarkElement != null) {
                            elementContent2 = watermarkElement.getContent();
                        }
                        if (elementContent2 != null) {
                            elementContent2.setAiContent(str2);
                            break;
                        }
                    }
                    break;
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        @Override // com.oplus.aiunit.vision.iqa.a
        public final a g(int i) {
            WatermarkMasterStyle.Thumbnail thumbnail;
            Intrinsics.checkNotNullParameter(MasterWatermarkJsonReader.Background.BACKGROUND_TYPE, "attr");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            if (watermarkMasterStyle != null) {
                if (Intrinsics.areEqual(MasterWatermarkJsonReader.Background.BACKGROUND_TYPE, MasterWatermarkJsonReader.Background.BACKGROUND_TYPE)) {
                    WatermarkMasterStyle.Background background = watermarkMasterStyle.getBackground();
                    if (background != null) {
                        background.setBackgroundType(i);
                    }
                } else if (Intrinsics.areEqual(MasterWatermarkJsonReader.Background.BACKGROUND_TYPE, "thumbnailSourceType") && (thumbnail = watermarkMasterStyle.getThumbnail()) != null) {
                    thumbnail.setSourceType(Integer.valueOf(i));
                }
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        public final a h(String str) {
            WatermarkBitmap watermarkBitmap;
            WatermarkBitmap.Position position;
            Intrinsics.checkNotNullParameter(str, "attr");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            if (watermarkMasterStyle != null) {
                watermarkBitmap = watermarkMasterStyle.findBitmapByDirection(4);
            } else {
                watermarkBitmap = null;
            }
            if (watermarkBitmap != null) {
                if (Intrinsics.areEqual(str, MasterWatermarkJsonReader.PositionChild.BORDER_Y)) {
                    WatermarkBitmap.Position position2 = watermarkBitmap.getPosition();
                    if (position2 != null) {
                        position2.setBorderY(20.0f);
                    }
                } else if (Intrinsics.areEqual(str, MasterWatermarkJsonReader.PositionChild.BORDER_X) && (position = watermarkBitmap.getPosition()) != null) {
                    position.setBorderX(20.0f);
                }
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        public final a i(String str) {
            WatermarkBitmap watermarkBitmap;
            WatermarkBitmap.Position position;
            Intrinsics.checkNotNullParameter("gravity", "attr");
            Intrinsics.checkNotNullParameter(str, "value");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            if (watermarkMasterStyle != null) {
                watermarkBitmap = watermarkMasterStyle.findBitmapByDirection(4);
            } else {
                watermarkBitmap = null;
            }
            if (!(watermarkBitmap == null || !Intrinsics.areEqual("gravity", "gravity") || (position = watermarkBitmap.getPosition()) == null)) {
                position.setGravity(str);
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        public final a j(int i, List list) {
            WatermarkElement watermarkElement;
            Intrinsics.checkNotNullParameter("colors", "attr");
            Intrinsics.checkNotNullParameter(list, "value");
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = WatermarkStyleOperatorImpl.this;
            WatermarkMasterStyle watermarkMasterStyle = watermarkStyleOperatorImpl.c;
            WatermarkElement.ElementPaint elementPaint = null;
            if (watermarkMasterStyle != null) {
                watermarkElement = watermarkMasterStyle.findElementById(i);
            } else {
                watermarkElement = null;
            }
            if (Intrinsics.areEqual("colors", "colors")) {
                if (watermarkElement != null) {
                    elementPaint = watermarkElement.getPaint();
                }
                if (elementPaint != null) {
                    elementPaint.setColors(list);
                }
            }
            watermarkStyleOperatorImpl.D();
            return this;
        }

        public final JSONObject k() {
            WatermarkMasterStyle watermarkMasterStyle = WatermarkStyleOperatorImpl.this.c;
            if (watermarkMasterStyle != null) {
                return watermarkMasterStyle.toJsonObject();
            }
            return null;
        }
    }

    /* compiled from: WatermarkStyleOperatorImpl.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14244a;

        static {
            int[] iArr = new int[FrameBackgroundColor.values().length];
            try {
                iArr[FrameBackgroundColor.WHITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FrameBackgroundColor.BLACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FrameBackgroundColor.BLUR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14244a = iArr;
        }
    }

    /* compiled from: WatermarkStyleOperatorImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<WatermarkBitmap, Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final Boolean invoke(WatermarkBitmap watermarkBitmap) {
            Intrinsics.checkNotNullParameter(watermarkBitmap, "it");
            return Boolean.valueOf(watermarkBitmap.getDirection() == 5);
        }
    }

    /* compiled from: WatermarkStyleOperatorImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $resPathByQueryId;
        final /* synthetic */ String $resPathByQueryName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2) {
            super(0);
            this.$resPathByQueryId = str;
            this.$resPathByQueryName = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateAllUrlImagePath resPathByQueryId = " + this.$resPathByQueryId + " resPathByQueryName=" + this.$resPathByQueryName;
        }
    }

    public WatermarkStyleOperatorImpl() {
        Gson create = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(new TypeToken<HashMap<String, String>>() { // from class: com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl$gson$1
        }.getType(), new JsonMapDeserializer()).serializeNulls().create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        this.d = create;
    }

    public static String B(String str, boolean z) {
        boolean z2;
        if (str != null) {
            f3j f = h2j.f(h2j.f4894a, str, null, z, 2);
            if (f == null) {
                return null;
            }
            String str2 = f.f;
            if (str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return null;
            }
            return str2;
        }
        kg8.l("WatermarkStyleOperator", 3, "[queryPathByMd5] url is null", null);
        return null;
    }

    public static String C(String str, boolean z) {
        if (str != null) {
            f3j l = h2j.f4894a.l(str, z);
            if (l == null) {
                return null;
            }
            return l.f;
        }
        kg8.l("WatermarkStyleOperator", 3, "[queryPathByUrl] url is null", null);
        return null;
    }

    public static void w(WatermarkElement.ElementPaint elementPaint, String str) {
        int i;
        Integer longTextLengthThreshold = elementPaint.getLongTextLengthThreshold();
        Float longContentTextSize = elementPaint.getLongContentTextSize();
        if (!(longTextLengthThreshold == null || longContentTextSize == null)) {
            if (str != null) {
                i = str.length();
            } else {
                i = 0;
            }
            if (i > longTextLengthThreshold.intValue() && longContentTextSize.floatValue() > 0.0f) {
                elementPaint.setTextSize(longContentTextSize.floatValue());
                kg8.w("WatermarkStyleOperator", 3, "[checkIsNeedChangeTextSize] longTextLengthThreshold:" + longTextLengthThreshold + ", longContentTextSize:" + longContentTextSize + ", textSize:" + elementPaint.getTextSize() + ", defaultTextSize:" + elementPaint.getDefaultTextSize());
            }
        }
        if (elementPaint.getDefaultTextSize() != null) {
            Float defaultTextSize = elementPaint.getDefaultTextSize();
            Intrinsics.checkNotNull(defaultTextSize);
            elementPaint.setTextSize(defaultTextSize.floatValue());
        }
        kg8.w("WatermarkStyleOperator", 3, "[checkIsNeedChangeTextSize] longTextLengthThreshold:" + longTextLengthThreshold + ", longContentTextSize:" + longContentTextSize + ", textSize:" + elementPaint.getTextSize() + ", defaultTextSize:" + elementPaint.getDefaultTextSize());
    }

    public static String y(WatermarkElement watermarkElement, FrameBackgroundColor frameBackgroundColor) {
        if (frameBackgroundColor == FrameBackgroundColor.WHITE) {
            WatermarkElement.ElementPaint paint = watermarkElement.getPaint();
            if (paint != null) {
                return paint.getLightColor();
            }
        } else {
            WatermarkElement.ElementPaint paint2 = watermarkElement.getPaint();
            if (paint2 != null) {
                return paint2.getDarkColor();
            }
        }
        return null;
    }

    public static float z(WatermarkElement watermarkElement, FrameBackgroundColor frameBackgroundColor) {
        Float lightAlpha;
        WatermarkElement.ElementPaint paint;
        Float f;
        WatermarkElement.ElementPaint paint2;
        int i = b.f14244a[frameBackgroundColor.ordinal()];
        if (i == 1) {
            WatermarkElement.ElementPaint paint3 = watermarkElement.getPaint();
            if (!(paint3 == null || (lightAlpha = paint3.getLightAlpha()) == null)) {
                return lightAlpha.floatValue();
            }
        } else if (i == 2 && !(((paint = watermarkElement.getPaint()) == null || (f = paint.getDarkAlpha()) == null) && ((paint2 = watermarkElement.getPaint()) == null || (f = paint2.getLightAlpha()) == null))) {
            return f.floatValue();
        }
        return 1.0f;
    }

    public final WatermarkMasterStyle A() {
        InputStream inputStream;
        BufferedReader bufferedReader;
        String str;
        String str2;
        szn szn = this.f14242a;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            if (szn != null) {
                inputStream = szn.a();
            } else {
                inputStream = null;
            }
            if (inputStream != null) {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                if (inputStreamReader instanceof BufferedReader) {
                    bufferedReader = (BufferedReader) inputStreamReader;
                } else {
                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                }
            } else {
                bufferedReader = null;
            }
            if (bufferedReader != null) {
                str = TextStreamsKt.readText(bufferedReader);
            } else {
                str = null;
            }
            CloseableKt.closeFinally(bufferedReader, null);
            this.c = (WatermarkMasterStyle) this.d.fromJson(str, (Class<Object>) WatermarkMasterStyle.class);
            kg8.b("WatermarkStyleOperator", 3, "[parseStyle] costTime:" + (System.currentTimeMillis() - currentTimeMillis));
            StringBuilder sb = new StringBuilder("[parseStyle] gson is:");
            WatermarkMasterStyle watermarkMasterStyle = this.c;
            if (watermarkMasterStyle != null) {
                str2 = WatermarkMasterStyleKt.toJsonString(watermarkMasterStyle);
            } else {
                str2 = null;
            }
            sb.append(str2);
            kg8.b("WatermarkStyleOperator", 3, sb.toString());
            return this.c;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.l("WatermarkStyleOperator", 3, "[parseStyle] styleSource:" + szn + " onFailure:", c2);
            }
            return null;
        }
    }

    public final void D() {
        WatermarkMasterStyle watermarkMasterStyle;
        szn szn = this.f14242a;
        if (szn != null && (watermarkMasterStyle = this.c) != null) {
            LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache = a.f14245a;
            a.b(new a.C0825a(szn, this.b), new Pair(watermarkMasterStyle, this));
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void a(int i, int i2) {
        WatermarkBitmap watermarkBitmap;
        WatermarkBitmap.Composite composite;
        List<WatermarkElement> textElements;
        if (i != i2) {
            WatermarkMasterStyle watermarkMasterStyle = this.c;
            if (!(watermarkMasterStyle == null || (textElements = watermarkMasterStyle.getTextElements()) == null)) {
                for (WatermarkElement watermarkElement : textElements) {
                    WatermarkElement.ElementPaint paint = watermarkElement.getPaint();
                    if (paint != null) {
                        float textSize = paint.getTextSize() + ((float) (i2 - i));
                        WatermarkElement.ElementPaint paint2 = watermarkElement.getPaint();
                        if (paint2 != null) {
                            paint2.setTextSize(textSize);
                        }
                    } else {
                        return;
                    }
                }
            }
            Intrinsics.checkNotNullParameter("textSize", "attr");
            WatermarkMasterStyle watermarkMasterStyle2 = this.c;
            if (watermarkMasterStyle2 != null) {
                watermarkBitmap = watermarkMasterStyle2.findBitmapByDirection(4);
            } else {
                watermarkBitmap = null;
            }
            if (watermarkBitmap == null) {
                return;
            }
            if (Intrinsics.areEqual("textSize", "textSize")) {
                WatermarkBitmap.Composite composite2 = watermarkBitmap.getComposite();
                if (composite2 != null) {
                    composite2.setTextSize(i2);
                }
            } else if (Intrinsics.areEqual("textSize", "textPosition") && (composite = watermarkBitmap.getComposite()) != null) {
                composite.setPosition(i2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void b(int i, String str) {
        WatermarkMasterStyle watermarkMasterStyle;
        WatermarkElement findElementById;
        WatermarkElement.ElementPaint paint;
        if (str != null && (watermarkMasterStyle = this.c) != null && (findElementById = watermarkMasterStyle.findElementById(i)) != null && (paint = findElementById.getPaint()) != null) {
            w(paint, str);
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void c(int i, List list, List list2, List list3) {
        List<WatermarkBitmap> bitmaps;
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(list, "colors");
        Intrinsics.checkNotNullParameter(list2, "gradientPositions");
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (watermarkMasterStyle != null && (bitmaps = watermarkMasterStyle.getBitmaps()) != null) {
            Iterator<T> it = bitmaps.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((WatermarkBitmap) obj).getDirection() == 5) {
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
            WatermarkBitmap watermarkBitmap = (WatermarkBitmap) obj;
            if (watermarkBitmap != null) {
                watermarkBitmap.setColors(list);
                watermarkBitmap.setColorPositions(list2);
                watermarkBitmap.setGradientOrientation(Integer.valueOf(i));
                watermarkBitmap.setCoordinateArray(list3);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void d(String str) {
        WatermarkMasterStyle watermarkMasterStyle;
        WatermarkElement firstModelTextElements;
        WatermarkElement.ElementPaint paint;
        if (str != null && (watermarkMasterStyle = this.c) != null && (firstModelTextElements = watermarkMasterStyle.getFirstModelTextElements()) != null && (paint = firstModelTextElements.getPaint()) != null) {
            Integer largeModelLength = paint.getLargeModelLength();
            Float largeModelTextSize = paint.getLargeModelTextSize();
            if (largeModelLength != null && largeModelTextSize != null && str.length() > largeModelLength.intValue() && largeModelTextSize.floatValue() > 0.0f) {
                paint.setTextSize(largeModelTextSize.floatValue());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void e(boolean z) {
        String str;
        WatermarkElement defaultModelTextElements;
        Float noLogoBottomMargin;
        Float noLogoTextSize;
        Float withLogoBottomMargin;
        Float withLogoTextSize;
        WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (watermarkMasterStyle != null) {
            str = watermarkMasterStyle.getStyleId();
        } else {
            str = null;
        }
        if (companion.isNeedToAdjustTextSizeAndMargin(str)) {
            a aVar = new a();
            WatermarkMasterStyle watermarkMasterStyle2 = this.c;
            if (watermarkMasterStyle2 != null && (defaultModelTextElements = watermarkMasterStyle2.getDefaultModelTextElements()) != null) {
                if (z) {
                    WatermarkElement.ElementPaint paint = defaultModelTextElements.getPaint();
                    if (!(paint == null || (withLogoTextSize = paint.getWithLogoTextSize()) == null)) {
                        aVar.c(withLogoTextSize.floatValue(), defaultModelTextElements.getId(), "elementTextSize");
                    }
                    WatermarkElement.ElementPosition position = defaultModelTextElements.getPosition();
                    if (position != null && (withLogoBottomMargin = position.getWithLogoBottomMargin()) != null) {
                        aVar.c(withLogoBottomMargin.floatValue(), defaultModelTextElements.getId(), "bottomMargin");
                        return;
                    }
                    return;
                }
                WatermarkElement.ElementPaint paint2 = defaultModelTextElements.getPaint();
                if (!(paint2 == null || (noLogoTextSize = paint2.getNoLogoTextSize()) == null)) {
                    aVar.c(noLogoTextSize.floatValue(), defaultModelTextElements.getId(), "elementTextSize");
                }
                WatermarkElement.ElementPosition position2 = defaultModelTextElements.getPosition();
                if (position2 != null && (noLogoBottomMargin = position2.getNoLogoBottomMargin()) != null) {
                    aVar.c(noLogoBottomMargin.floatValue(), defaultModelTextElements.getId(), "bottomMargin");
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final a edit() {
        return new a();
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void f() {
        String str;
        List<WatermarkElement> shapeElements;
        List<WatermarkElement> textElements;
        Integer num;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (watermarkMasterStyle != null) {
            str = watermarkMasterStyle.getStyleId();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "text_style_2")) {
            a aVar = new a();
            WatermarkMasterStyle watermarkMasterStyle2 = this.c;
            if (!(watermarkMasterStyle2 == null || (textElements = watermarkMasterStyle2.getTextElements()) == null)) {
                for (WatermarkElement watermarkElement : textElements) {
                    WatermarkElement.ElementContent content = watermarkElement.getContent();
                    if (content != null) {
                        num = content.getTextSource();
                    } else {
                        num = null;
                    }
                    if (num != null && num.intValue() == 4) {
                        aVar.a(watermarkElement.getId(), 1, MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE);
                        aVar.e(watermarkElement.getId(), "visible", true);
                    } else if (num != null && num.intValue() == 3) {
                        aVar.a(watermarkElement.getId(), -1, MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE);
                        aVar.e(watermarkElement.getId(), "visible", false);
                    }
                }
            }
            WatermarkMasterStyle watermarkMasterStyle3 = this.c;
            if (!(watermarkMasterStyle3 == null || (shapeElements = watermarkMasterStyle3.getShapeElements()) == null)) {
                for (WatermarkElement watermarkElement2 : shapeElements) {
                    if (watermarkElement2.getId() == 5) {
                        aVar.e(watermarkElement2.getId(), "visible", false);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void g(int i, List<String> list) {
        List<WatermarkElement> textElements;
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(list, "colors");
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        WatermarkElement.ElementPaint elementPaint = null;
        if (!(watermarkMasterStyle == null || (textElements = watermarkMasterStyle.getTextElements()) == null)) {
            Iterator<T> it = textElements.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((WatermarkElement) obj).getId() == i) {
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
            WatermarkElement watermarkElement = (WatermarkElement) obj;
            if (watermarkElement != null) {
                elementPaint = watermarkElement.getPaint();
            }
        }
        if (elementPaint != null) {
            elementPaint.setColors(list);
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void h(jsn jsn) {
        List<WatermarkElement> textElements;
        Float f;
        Integer num;
        WatermarkElement.ElementContent content;
        opn opn;
        String str;
        opn opn2;
        opn opn3;
        opn opn4;
        opn opn5;
        pjk pjk;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (!(watermarkMasterStyle == null || (textElements = watermarkMasterStyle.getTextElements()) == null)) {
            for (WatermarkElement watermarkElement : textElements) {
                WatermarkElement.ElementPaint paint = watermarkElement.getPaint();
                String str2 = null;
                if (paint != null) {
                    f = paint.getLongContentTextSize();
                } else {
                    f = null;
                }
                if (!(f == null || paint.getLongTextLengthThreshold() == null)) {
                    WatermarkElement.ElementContent content2 = watermarkElement.getContent();
                    if (content2 != null) {
                        num = content2.getTextSource();
                    } else {
                        num = null;
                    }
                    if (num != null && num.intValue() == 1) {
                        if (!(jsn == null || (opn5 = jsn.e) == null || (pjk = opn5.e) == null)) {
                            str2 = pjk.a();
                        }
                    } else if (num != null && num.intValue() == 3) {
                        if (!(jsn == null || (opn4 = jsn.e) == null)) {
                            str2 = opn4.d;
                        }
                    } else if (num != null && num.intValue() == 2) {
                        StringBuilder sb = new StringBuilder();
                        if (jsn == null || (opn3 = jsn.e) == null) {
                            str = null;
                        } else {
                            str = opn3.d;
                        }
                        sb.append(str);
                        sb.append("  ");
                        if (!(jsn == null || (opn2 = jsn.e) == null)) {
                            str2 = opn2.c;
                        }
                        sb.append(str2);
                        str2 = sb.toString();
                    } else if (num != null && num.intValue() == 4) {
                        if (!(jsn == null || (opn = jsn.e) == null)) {
                            str2 = opn.c;
                        }
                    } else if (num != null && num.intValue() == 6) {
                        WatermarkElement.ElementContent content3 = watermarkElement.getContent();
                        if (content3 != null) {
                            str2 = content3.getContent();
                        }
                    } else if (!(num == null || num.intValue() != 5 || (content = watermarkElement.getContent()) == null)) {
                        str2 = content.getAiContent();
                    }
                    w(paint, str2);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r7v18, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002e, code lost:
        if (r3 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0251, code lost:
        if (r5 == null) goto L_0x0253;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x026a, code lost:
        if (r5 == null) goto L_0x026c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004f, code lost:
        if (r3 == null) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a4, code lost:
        if (r3 == null) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00c5, code lost:
        if (r3 == null) goto L_0x00c7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x023d  */
    @Override // com.oplus.aiunit.vision.iqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(boolean r10) {
        /*
        // Method dump skipped, instructions count: 630
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl.i(boolean):void");
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void j() {
        List<WatermarkElement> textElements;
        Integer textSource;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (watermarkMasterStyle != null && (textElements = watermarkMasterStyle.getTextElements()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = textElements.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                WatermarkElement.ElementContent content = ((WatermarkElement) next).getContent();
                if (!(content == null || (textSource = content.getTextSource()) == null || textSource.intValue() != 0)) {
                    z = true;
                }
                if (z) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((WatermarkElement) it2.next()).setVisible(false);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void k(boolean z) {
        List<WatermarkBitmap> bitmaps;
        List<WatermarkBitmap> bitmaps2;
        if (z) {
            WatermarkMasterStyle watermarkMasterStyle = this.c;
            if (watermarkMasterStyle == null || watermarkMasterStyle.getGradientColorsBitmap() == null) {
                WatermarkBitmap watermarkBitmap = new WatermarkBitmap();
                watermarkBitmap.setDirection(5);
                WatermarkMasterStyle watermarkMasterStyle2 = this.c;
                if (watermarkMasterStyle2 != null && (bitmaps2 = watermarkMasterStyle2.getBitmaps()) != null) {
                    bitmaps2.add(0, watermarkBitmap);
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
            }
            return;
        }
        WatermarkMasterStyle watermarkMasterStyle3 = this.c;
        if (watermarkMasterStyle3 != null && (bitmaps = watermarkMasterStyle3.getBitmaps()) != null) {
            bitmaps.removeIf(new Predicate(c.INSTANCE) { // from class: com.oplus.aiunit.vision.qzn

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function1 f9222a;

                {
                    this.f9222a = r1;
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    Function1 function1 = this.f9222a;
                    Intrinsics.checkNotNullParameter(function1, "$tmp0");
                    return ((Boolean) function1.invoke(obj)).booleanValue();
                }
            });
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.iqa
    public final void l(t90 t90, boolean z) {
        p90 p90;
        boolean z2;
        String str;
        String str2;
        WatermarkMasterStyle.Background background;
        WatermarkMasterStyle.Background background2;
        WatermarkMasterStyle.Background background3;
        WatermarkMasterStyle.Background background4;
        WatermarkMasterStyle.Background background5;
        WatermarkMasterStyle.Background background6;
        List<WatermarkMasterStyle.SupportBackground> supportBg;
        String str3;
        WatermarkMasterStyle.Background background7;
        a aVar = new a();
        String str4 = null;
        if (t90 != null) {
            p90 = t90.c;
        } else {
            p90 = null;
        }
        boolean z3 = true;
        boolean z4 = false;
        if (p90 == null || p90.f8388a != 0) {
            WatermarkMasterStyle watermarkMasterStyle = this.c;
            if (watermarkMasterStyle == null || (background4 = watermarkMasterStyle.getBackground()) == null || background4.getBackgroundType() != 3) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                WatermarkMasterStyle watermarkMasterStyle2 = this.c;
                if (watermarkMasterStyle2 == null || (background3 = watermarkMasterStyle2.getBackground()) == null) {
                    str = null;
                } else {
                    str = background3.getBackgroundPath();
                }
                String C = C(str, z);
                WatermarkMasterStyle watermarkMasterStyle3 = this.c;
                if (!(watermarkMasterStyle3 == null || (background2 = watermarkMasterStyle3.getBackground()) == null || background2.getBackgroundType() != 1)) {
                    z4 = true;
                }
                if (z4 && str != null && d61.c(str)) {
                    aVar.g(1);
                    aVar.d(MasterWatermarkJsonReader.Background.BACKGROUND_PATH, str);
                } else if (C == null || !d61.c(C)) {
                    WatermarkMasterStyle watermarkMasterStyle4 = this.c;
                    if (watermarkMasterStyle4 == null || (background = watermarkMasterStyle4.getBackground()) == null) {
                        str2 = null;
                    } else {
                        str2 = background.getMd5();
                    }
                    String B = B(str2, z);
                    if (B == null || !d61.c(B)) {
                        kg8.l("WatermarkStyleOperator", 3, "[updateUrlBackgroundPath] styleSource:" + this.f14242a + ", filePath is null", null);
                        return;
                    }
                    aVar.g(1);
                    aVar.d(MasterWatermarkJsonReader.Background.BACKGROUND_PATH, B);
                } else {
                    aVar.g(1);
                    aVar.d(MasterWatermarkJsonReader.Background.BACKGROUND_PATH, C);
                }
            }
        } else {
            kg8.w("WatermarkStyleOperator", 3, "updateUrlBackgroundPath return");
            aVar.g(0);
            WatermarkMasterStyle watermarkMasterStyle5 = this.c;
            if (watermarkMasterStyle5 == null || (background7 = watermarkMasterStyle5.getBackground()) == null || background7.isColorMatched(p90.b)) {
                z3 = false;
            }
            if (z3) {
                WatermarkMasterStyle watermarkMasterStyle6 = this.c;
                if (watermarkMasterStyle6 != null && (supportBg = watermarkMasterStyle6.getSupportBg()) != null) {
                    Iterator<T> it = supportBg.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((WatermarkMasterStyle.SupportBackground) next).isColorMatched(p90.b)) {
                            str4 = next;
                            break;
                        }
                    }
                    WatermarkMasterStyle.SupportBackground supportBackground = (WatermarkMasterStyle.SupportBackground) str4;
                    if (supportBackground != null && supportBackground.isColorMatched(p90.b)) {
                        if (z) {
                            str3 = supportBackground.getColorP3();
                        } else {
                            str3 = supportBackground.getColorNormal();
                        }
                        if (str3 == null) {
                            str3 = p90.b;
                        }
                        aVar.d("color", str3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z) {
                WatermarkMasterStyle watermarkMasterStyle7 = this.c;
                if (!(watermarkMasterStyle7 == null || (background6 = watermarkMasterStyle7.getBackground()) == null)) {
                    str4 = background6.getColorP3();
                }
            } else {
                WatermarkMasterStyle watermarkMasterStyle8 = this.c;
                if (!(watermarkMasterStyle8 == null || (background5 = watermarkMasterStyle8.getBackground()) == null)) {
                    str4 = background5.getColorNormal();
                }
            }
            if (str4 == null) {
                str4 = p90.b;
            }
            aVar.d("color", str4);
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void m() {
        String str;
        String str2;
        boolean z;
        Integer bitmapSourceType;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (watermarkMasterStyle != null) {
            str = watermarkMasterStyle.getStyleId();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "text_style_2")) {
            a aVar = new a();
            WatermarkMasterStyle watermarkMasterStyle2 = this.c;
            if (watermarkMasterStyle2 != null) {
                for (WatermarkElement watermarkElement : watermarkMasterStyle2.getImageElements()) {
                    WatermarkElement.ElementContent content = watermarkElement.getContent();
                    if (content != null) {
                        str2 = content.getBitmap();
                    } else {
                        str2 = null;
                    }
                    boolean z2 = false;
                    if (str2 == null || str2.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (!(content == null || (bitmapSourceType = content.getBitmapSourceType()) == null || bitmapSourceType.intValue() != 0)) {
                            z2 = true;
                        }
                        if (z2) {
                            aVar.e(watermarkElement.getId(), "visible", true);
                            aVar.f(watermarkElement.getId(), MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "picture3d_ic_text_4k_live");
                            aVar.f(watermarkElement.getId(), "bitmap", "picture3d_ic_text_4k_live");
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final int n(int i, int i2) {
        WatermarkElement watermarkElement;
        Integer num;
        boolean z;
        boolean z2;
        a aVar = new a();
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        WatermarkElement watermarkElement2 = null;
        if (watermarkMasterStyle != null) {
            watermarkElement = watermarkMasterStyle.findElementById(i);
        } else {
            watermarkElement = null;
        }
        if (watermarkElement != null) {
            num = watermarkElement.getReplaceId();
        } else {
            num = null;
        }
        if (num == null || num.intValue() <= 0) {
            return -1;
        }
        WatermarkMasterStyle watermarkMasterStyle2 = this.c;
        if (watermarkMasterStyle2 != null) {
            watermarkElement2 = watermarkMasterStyle2.findElementById(num.intValue());
        }
        if (watermarkElement.isAsGroupElements()) {
            if (watermarkElement2 == null || watermarkElement2.isAsGroupElements()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                if (i2 == 1) {
                    return -1;
                }
                watermarkElement.setVisible(false);
                aVar.e(num.intValue(), "visible", true);
                return num.intValue();
            }
        }
        if (watermarkElement.isAsGroupElements()) {
            return -1;
        }
        if (watermarkElement2 == null || !watermarkElement2.isAsGroupElements()) {
            z = false;
        } else {
            z = true;
        }
        if (!z || i2 != 1) {
            return -1;
        }
        watermarkElement.setVisible(false);
        aVar.e(num.intValue(), "visible", true);
        return num.intValue();
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void o(FrameBackgroundColor frameBackgroundColor, String str) {
        String str2;
        List<WatermarkElement> shapeElements;
        List<WatermarkElement> textElements;
        String styleId;
        List<WatermarkElement> shapeElements2;
        List<WatermarkElement> textElements2;
        List<WatermarkElement> shapeElements3;
        List<WatermarkElement> textElements3;
        List<WatermarkElement> shapeElements4;
        List<WatermarkElement> textElements4;
        List<WatermarkElement> imageElements;
        String bitmapResName;
        Intrinsics.checkNotNullParameter(frameBackgroundColor, "bgColor");
        Intrinsics.checkNotNullParameter(str, "defaultColor");
        WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (watermarkMasterStyle != null) {
            str2 = watermarkMasterStyle.getStyleId();
        } else {
            str2 = null;
        }
        if (!companion.isRestrictStyle(str2)) {
            a aVar = new a();
            WatermarkMasterStyle watermarkMasterStyle2 = this.c;
            if (!(watermarkMasterStyle2 == null || (imageElements = watermarkMasterStyle2.getImageElements()) == null)) {
                for (WatermarkElement watermarkElement : imageElements) {
                    WatermarkElement.ElementContent content = watermarkElement.getContent();
                    if (!(content == null || (bitmapResName = content.getBitmapResName()) == null)) {
                        if (frameBackgroundColor == FrameBackgroundColor.WHITE) {
                            if (!(StringsKt__StringsKt.contains$default(bitmapResName, "_dark", false, 2, (Object) null))) {
                                bitmapResName = bitmapResName.concat("_dark");
                            }
                        } else if ((frameBackgroundColor == FrameBackgroundColor.BLACK || frameBackgroundColor == FrameBackgroundColor.BLUR) && (StringsKt__StringsKt.contains$default(bitmapResName, "_dark", false, 2, (Object) null))) {
                            bitmapResName = StringsKt__StringsJVMKt.replace$default(bitmapResName, "_dark", "", false, 4, (Object) null);
                        }
                        aVar.f(watermarkElement.getId(), MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, bitmapResName);
                        aVar.f(watermarkElement.getId(), "bitmap", bitmapResName);
                    }
                }
            }
            int i = b.f14244a[frameBackgroundColor.ordinal()];
            boolean z = false;
            if (i == 1) {
                aVar.g(0);
                WatermarkMasterStyle watermarkMasterStyle3 = this.c;
                if (!(watermarkMasterStyle3 == null || (styleId = watermarkMasterStyle3.getStyleId()) == null || !WatermarkMasterStyle.Companion.isFilmSeriesStyle(styleId))) {
                    z = true;
                }
                if (z) {
                    aVar.d("color", "#FFFFFF");
                } else {
                    aVar.d("color", "#FFFFFF");
                }
                WatermarkMasterStyle watermarkMasterStyle4 = this.c;
                if (!(watermarkMasterStyle4 == null || (textElements = watermarkMasterStyle4.getTextElements()) == null)) {
                    for (WatermarkElement watermarkElement2 : textElements) {
                        aVar.j(watermarkElement2.getId(), CollectionsKt.listOf(WatermarkMasterStyleKt.PURE_COLOR_BLACK));
                        aVar.c(z(watermarkElement2, frameBackgroundColor), watermarkElement2.getId(), "elementTextAlpha");
                    }
                }
                WatermarkMasterStyle watermarkMasterStyle5 = this.c;
                if (!(watermarkMasterStyle5 == null || (shapeElements = watermarkMasterStyle5.getShapeElements()) == null)) {
                    for (WatermarkElement watermarkElement3 : shapeElements) {
                        String y = y(watermarkElement3, frameBackgroundColor);
                        if (y != null) {
                            aVar.j(watermarkElement3.getId(), CollectionsKt.listOf(y));
                        }
                    }
                }
            } else if (i == 2) {
                aVar.g(0);
                aVar.d("color", WatermarkMasterStyleKt.PURE_FRAME_BLACK);
                WatermarkMasterStyle watermarkMasterStyle6 = this.c;
                if (!(watermarkMasterStyle6 == null || (textElements2 = watermarkMasterStyle6.getTextElements()) == null)) {
                    for (WatermarkElement watermarkElement4 : textElements2) {
                        aVar.j(watermarkElement4.getId(), CollectionsKt.listOf("#FFFFFF"));
                        aVar.c(z(watermarkElement4, frameBackgroundColor), watermarkElement4.getId(), "elementTextAlpha");
                    }
                }
                WatermarkMasterStyle watermarkMasterStyle7 = this.c;
                if (!(watermarkMasterStyle7 == null || (shapeElements2 = watermarkMasterStyle7.getShapeElements()) == null)) {
                    for (WatermarkElement watermarkElement5 : shapeElements2) {
                        String y2 = y(watermarkElement5, frameBackgroundColor);
                        if (y2 != null) {
                            aVar.j(watermarkElement5.getId(), CollectionsKt.listOf(y2));
                        }
                    }
                }
            } else if (i != 3) {
                aVar.g(0);
                aVar.d("color", "#FFFFFF");
                WatermarkMasterStyle watermarkMasterStyle8 = this.c;
                if (!(watermarkMasterStyle8 == null || (textElements4 = watermarkMasterStyle8.getTextElements()) == null)) {
                    for (WatermarkElement watermarkElement6 : textElements4) {
                        aVar.j(watermarkElement6.getId(), CollectionsKt.listOf(WatermarkMasterStyleKt.PURE_COLOR_BLACK));
                        aVar.c(z(watermarkElement6, frameBackgroundColor), watermarkElement6.getId(), "elementTextAlpha");
                    }
                }
                WatermarkMasterStyle watermarkMasterStyle9 = this.c;
                if (!(watermarkMasterStyle9 == null || (shapeElements4 = watermarkMasterStyle9.getShapeElements()) == null)) {
                    for (WatermarkElement watermarkElement7 : shapeElements4) {
                        String y3 = y(watermarkElement7, frameBackgroundColor);
                        if (y3 != null) {
                            aVar.j(watermarkElement7.getId(), CollectionsKt.listOf(y3));
                        }
                    }
                }
            } else {
                aVar.g(2);
                if (!TextUtils.isEmpty(str)) {
                    aVar.d("color", str);
                }
                WatermarkMasterStyle watermarkMasterStyle10 = this.c;
                if (!(watermarkMasterStyle10 == null || (textElements3 = watermarkMasterStyle10.getTextElements()) == null)) {
                    for (WatermarkElement watermarkElement8 : textElements3) {
                        aVar.j(watermarkElement8.getId(), CollectionsKt.listOf("#FFFFFF"));
                        aVar.c(z(watermarkElement8, frameBackgroundColor), watermarkElement8.getId(), "elementTextAlpha");
                    }
                }
                WatermarkMasterStyle watermarkMasterStyle11 = this.c;
                if (!(watermarkMasterStyle11 == null || (shapeElements3 = watermarkMasterStyle11.getShapeElements()) == null)) {
                    for (WatermarkElement watermarkElement9 : shapeElements3) {
                        String y4 = y(watermarkElement9, frameBackgroundColor);
                        if (y4 != null) {
                            aVar.j(watermarkElement9.getId(), CollectionsKt.listOf(y4));
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void p(int i, String str) {
        WatermarkBitmap watermarkBitmap;
        List<WatermarkElement> varyGravityElements;
        List<WatermarkElement> varyGravityElements2;
        List<WatermarkElement> varyGravityElements3;
        List<WatermarkElement> varyGravityElements4;
        List<WatermarkElement> varyGravityElements5;
        List<WatermarkElement> varyGravityElements6;
        List<WatermarkElement> varyGravityElements7;
        WatermarkBitmap.Composite composite;
        Intrinsics.checkNotNullParameter(str, "styleId");
        a aVar = new a();
        Intrinsics.checkNotNullParameter("textPosition", "attr");
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (watermarkMasterStyle != null) {
            watermarkBitmap = watermarkMasterStyle.findBitmapByDirection(4);
        } else {
            watermarkBitmap = null;
        }
        if (watermarkBitmap != null) {
            if (Intrinsics.areEqual("textPosition", "textSize")) {
                WatermarkBitmap.Composite composite2 = watermarkBitmap.getComposite();
                if (composite2 != null) {
                    composite2.setTextSize(i);
                }
            } else if (Intrinsics.areEqual("textPosition", "textPosition") && (composite = watermarkBitmap.getComposite()) != null) {
                composite.setPosition(i);
            }
        }
        switch (i) {
            case 0:
            case 1:
                WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
                if (companion.isNeedAdjustSpace(str)) {
                    v(aVar, i);
                }
                if (companion.isNeedAdjustGravity(str)) {
                    if (i == 0) {
                        aVar.i("leftTop");
                    } else {
                        aVar.i("leftBottom");
                    }
                    WatermarkMasterStyle watermarkMasterStyle2 = this.c;
                    if (!(watermarkMasterStyle2 == null || (varyGravityElements = watermarkMasterStyle2.getVaryGravityElements()) == null)) {
                        for (WatermarkElement watermarkElement : varyGravityElements) {
                            aVar.e(watermarkElement.getId(), MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE, false);
                        }
                    }
                }
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_X);
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_Y);
                return;
            case 2:
                WatermarkMasterStyle.Companion companion2 = WatermarkMasterStyle.Companion;
                if (companion2.isNeedAdjustSpace(str)) {
                    v(aVar, i);
                }
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_X);
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_Y);
                if (companion2.isNeedAdjustGravity(str)) {
                    aVar.i("center");
                    WatermarkMasterStyle watermarkMasterStyle3 = this.c;
                    if (!(watermarkMasterStyle3 == null || (varyGravityElements2 = watermarkMasterStyle3.getVaryGravityElements()) == null)) {
                        for (WatermarkElement watermarkElement2 : varyGravityElements2) {
                            aVar.e(watermarkElement2.getId(), MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE, true);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
            case 6:
                WatermarkMasterStyle.Companion companion3 = WatermarkMasterStyle.Companion;
                if (companion3.isNeedAdjustSpace(str)) {
                    v(aVar, i);
                }
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_X);
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_Y);
                if (companion3.isNeedAdjustGravity(str)) {
                    aVar.i("center");
                    WatermarkMasterStyle watermarkMasterStyle4 = this.c;
                    if (!(watermarkMasterStyle4 == null || (varyGravityElements3 = watermarkMasterStyle4.getVaryGravityElements()) == null)) {
                        for (WatermarkElement watermarkElement3 : varyGravityElements3) {
                            aVar.e(watermarkElement3.getId(), MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE, true);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
            case 5:
                WatermarkMasterStyle.Companion companion4 = WatermarkMasterStyle.Companion;
                if (companion4.isNeedAdjustSpace(str)) {
                    v(aVar, i);
                }
                if (companion4.isNeedAdjustGravity(str)) {
                    if (i == 4) {
                        aVar.i("rightTop");
                    } else {
                        aVar.i("rightBottom");
                    }
                    WatermarkMasterStyle watermarkMasterStyle5 = this.c;
                    if (!(watermarkMasterStyle5 == null || (varyGravityElements4 = watermarkMasterStyle5.getVaryGravityElements()) == null)) {
                        for (WatermarkElement watermarkElement4 : varyGravityElements4) {
                            aVar.e(watermarkElement4.getId(), MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE, false);
                        }
                    }
                }
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_X);
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_Y);
                return;
            case 7:
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_X);
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_Y);
                WatermarkMasterStyle.Companion companion5 = WatermarkMasterStyle.Companion;
                if (companion5.isNeedAdjustSpace(str)) {
                    v(aVar, i);
                }
                if (companion5.isNeedAdjustGravity(str)) {
                    aVar.i("center");
                    WatermarkMasterStyle watermarkMasterStyle6 = this.c;
                    if (!(watermarkMasterStyle6 == null || (varyGravityElements5 = watermarkMasterStyle6.getVaryGravityElements()) == null)) {
                        for (WatermarkElement watermarkElement5 : varyGravityElements5) {
                            aVar.e(watermarkElement5.getId(), MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE, true);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_X);
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_Y);
                WatermarkMasterStyle.Companion companion6 = WatermarkMasterStyle.Companion;
                if (companion6.isNeedAdjustSpace(str)) {
                    v(aVar, i);
                }
                if (companion6.isNeedAdjustGravity(str)) {
                    aVar.i("center");
                    WatermarkMasterStyle watermarkMasterStyle7 = this.c;
                    if (!(watermarkMasterStyle7 == null || (varyGravityElements6 = watermarkMasterStyle7.getVaryGravityElements()) == null)) {
                        for (WatermarkElement watermarkElement6 : varyGravityElements6) {
                            aVar.e(watermarkElement6.getId(), MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE, true);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 9:
                WatermarkMasterStyle.Companion companion7 = WatermarkMasterStyle.Companion;
                if (companion7.isNeedAdjustSpace(str)) {
                    v(aVar, i);
                }
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_X);
                aVar.h(MasterWatermarkJsonReader.PositionChild.BORDER_Y);
                if (companion7.isNeedAdjustGravity(str)) {
                    aVar.i("center");
                    WatermarkMasterStyle watermarkMasterStyle8 = this.c;
                    if (!(watermarkMasterStyle8 == null || (varyGravityElements7 = watermarkMasterStyle8.getVaryGravityElements()) == null)) {
                        for (WatermarkElement watermarkElement7 : varyGravityElements7) {
                            aVar.e(watermarkElement7.getId(), MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE, true);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final WatermarkMasterStyle q() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void r() {
        List<WatermarkElement> fontUrlElements;
        String str;
        String str2;
        a aVar = new a();
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (!(watermarkMasterStyle == null || (fontUrlElements = watermarkMasterStyle.getFontUrlElements()) == null)) {
            for (WatermarkElement watermarkElement : fontUrlElements) {
                WatermarkElement.ElementPaint paint = watermarkElement.getPaint();
                if (paint != null) {
                    str = paint.getFont();
                } else {
                    str = null;
                }
                String C = C(str, false);
                if (C == null || !d61.c(C)) {
                    WatermarkElement.ElementPaint paint2 = watermarkElement.getPaint();
                    if (paint2 != null) {
                        str2 = paint2.getMd5();
                    } else {
                        str2 = null;
                    }
                    String B = B(str2, false);
                    if (B == null || !d61.c(B)) {
                        kg8.l("WatermarkStyleOperator", 3, "[updateAllUrlTextFontPath] styleSource:" + this.f14242a + ", elementId: " + watermarkElement.getId() + " filePath is null", null);
                    } else {
                        aVar.a(watermarkElement.getId(), 0, MasterWatermarkJsonReader.ElementPaintChild.FONT_TYPE);
                        aVar.f(watermarkElement.getId(), MasterWatermarkJsonReader.ElementPaintChild.FONT, B);
                    }
                } else {
                    aVar.a(watermarkElement.getId(), 0, MasterWatermarkJsonReader.ElementPaintChild.FONT_TYPE);
                    aVar.f(watermarkElement.getId(), MasterWatermarkJsonReader.ElementPaintChild.FONT, C);
                }
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:127:0x0073 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:132:0x0089 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:128:0x0073 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:133:0x0089 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v4. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r1v7. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r4v16. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r14v3. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r4v19. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b3, code lost:
        if (r14 != false) goto L_0x00bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00d6, code lost:
        if (r14 != false) goto L_0x00de;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.iqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(com.oplus.aiunit.vision.t90 r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 467
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl.s(com.oplus.aiunit.vision.t90, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void t() {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        Integer bitmapSourceType;
        String styleId;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (watermarkMasterStyle == null || (styleId = watermarkMasterStyle.getStyleId()) == null || (StringsKt__StringsJVMKt.startsWith$default(styleId, WatermarkMasterStyle.TEXT_STYLE_PREFIX, false, 2, null))) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            a aVar = new a();
            WatermarkMasterStyle watermarkMasterStyle2 = this.c;
            if (watermarkMasterStyle2 != null) {
                for (WatermarkElement watermarkElement : watermarkMasterStyle2.getImageElements()) {
                    WatermarkElement.ElementContent content = watermarkElement.getContent();
                    String str2 = null;
                    if (content != null) {
                        str = content.getBitmap();
                    } else {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        if (content == null || (bitmapSourceType = content.getBitmapSourceType()) == null || bitmapSourceType.intValue() != 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            WatermarkMasterStyle watermarkMasterStyle3 = this.c;
                            if (watermarkMasterStyle3 != null) {
                                str2 = watermarkMasterStyle3.getStyleId();
                            }
                            if (str2 != null) {
                                switch (str2.hashCode()) {
                                    case 150138897:
                                        if (str2.equals("text_style_1")) {
                                            aVar.e(watermarkElement.getId(), "visible", true);
                                            aVar.f(watermarkElement.getId(), MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "classic_double_reverse2");
                                            aVar.f(watermarkElement.getId(), "bitmap", "classic_double_reverse2");
                                            break;
                                        } else {
                                            continue;
                                        }
                                    case 150138898:
                                        if (str2.equals("text_style_2")) {
                                            aVar.e(watermarkElement.getId(), "visible", false);
                                            aVar.f(watermarkElement.getId(), MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "classic_double_reverse2");
                                            aVar.f(watermarkElement.getId(), "bitmap", "classic_double_reverse2");
                                            break;
                                        } else {
                                            continue;
                                        }
                                    case 150138899:
                                        if (str2.equals("text_style_3")) {
                                            aVar.e(watermarkElement.getId(), "visible", true);
                                            aVar.f(watermarkElement.getId(), MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "text_style_sign_1");
                                            aVar.f(watermarkElement.getId(), "bitmap", "text_style_sign_1");
                                            break;
                                        } else {
                                            continue;
                                        }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iqa
    public final void u(WatermarkMasterStyle watermarkMasterStyle, boolean z) {
        Intrinsics.checkNotNullParameter(watermarkMasterStyle, TtmlNode.TAG_STYLE);
        this.b = z;
        this.c = watermarkMasterStyle;
        D();
    }

    public final void v(a aVar, int i) {
        List<WatermarkElement> editableSpaceElements;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        if (!(watermarkMasterStyle == null || (editableSpaceElements = watermarkMasterStyle.getEditableSpaceElements()) == null)) {
            for (WatermarkElement watermarkElement : editableSpaceElements) {
                switch (i) {
                    case 0:
                        if (!Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_LEFT_ALIGN) && !Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_TOP_ALIGN)) {
                            aVar.e(watermarkElement.getId(), "visible", false);
                            break;
                        } else {
                            aVar.e(watermarkElement.getId(), "visible", true);
                            break;
                        }
                    case 1:
                        if (!Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_LEFT_ALIGN) && !Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_BOTTOM_ALIGN)) {
                            aVar.e(watermarkElement.getId(), "visible", false);
                            break;
                        } else {
                            aVar.e(watermarkElement.getId(), "visible", true);
                            break;
                        }
                        break;
                    case 2:
                    default:
                        aVar.e(watermarkElement.getId(), "visible", false);
                        break;
                    case 3:
                    case 7:
                        if (Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_BOTTOM_ALIGN)) {
                            aVar.e(watermarkElement.getId(), "visible", true);
                            break;
                        } else {
                            aVar.e(watermarkElement.getId(), "visible", false);
                            break;
                        }
                    case 4:
                        if (!Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_RIGHT_ALIGN) && !Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_TOP_ALIGN)) {
                            aVar.e(watermarkElement.getId(), "visible", false);
                            break;
                        } else {
                            aVar.e(watermarkElement.getId(), "visible", true);
                            break;
                        }
                    case 5:
                        if (!Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_RIGHT_ALIGN) && !Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_BOTTOM_ALIGN)) {
                            aVar.e(watermarkElement.getId(), "visible", false);
                            break;
                        } else {
                            aVar.e(watermarkElement.getId(), "visible", true);
                            break;
                        }
                    case 6:
                    case 8:
                        if (Intrinsics.areEqual(watermarkElement.getSpaceUse(), WatermarkElementKt.SPACE_USE_TOP_ALIGN)) {
                            aVar.e(watermarkElement.getId(), "visible", true);
                            break;
                        } else {
                            aVar.e(watermarkElement.getId(), "visible", false);
                            break;
                        }
                }
            }
        }
    }

    public final void x() {
        String str;
        List<WatermarkBitmap> bitmaps;
        String str2;
        WatermarkMasterStyle watermarkMasterStyle = this.c;
        Context context = zt4.f13129a;
        WatermarkBitmap watermarkBitmap = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (atn.a(context) < 3) {
            if (watermarkMasterStyle != null) {
                str = watermarkMasterStyle.getStyleId();
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "personalize_film_2")) {
                if (watermarkMasterStyle != null) {
                    str2 = watermarkMasterStyle.getStyleId();
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, "personalize_masterSign_3")) {
                    return;
                }
            }
            List<WatermarkElement> elementsFromFirstBitmap = watermarkMasterStyle.getElementsFromFirstBitmap();
            ArrayList arrayList = new ArrayList();
            WatermarkElement watermarkElement = new WatermarkElement();
            watermarkElement.setId(4);
            watermarkElement.setVisible(true);
            watermarkElement.setEditable(false);
            watermarkElement.setSpaceUse(WatermarkElementKt.SPACE_USE_OCCUPY);
            watermarkElement.setContent(watermarkElement.createSpaceElement());
            watermarkElement.setLayoutWeight(1);
            List<WatermarkElement> list = elementsFromFirstBitmap;
            arrayList.addAll(list);
            if ((!list.isEmpty()) && arrayList.size() > 1) {
                arrayList.add(arrayList.size() - 1, watermarkElement);
            }
            WatermarkMasterStyle watermarkMasterStyle2 = this.c;
            if (!(watermarkMasterStyle2 == null || (bitmaps = watermarkMasterStyle2.getBitmaps()) == null)) {
                watermarkBitmap = bitmaps.get(0);
            }
            if (watermarkBitmap != null) {
                watermarkBitmap.setElements(arrayList);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public WatermarkStyleOperatorImpl(szn szn, boolean z) {
        this();
        Intrinsics.checkNotNullParameter(szn, "styleSource");
        this.f14242a = szn;
        this.b = z;
    }
}
