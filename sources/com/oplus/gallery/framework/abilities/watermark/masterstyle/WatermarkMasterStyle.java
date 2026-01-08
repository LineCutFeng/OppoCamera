package com.oplus.gallery.framework.abilities.watermark.masterstyle;

import android.content.Context;
import android.graphics.RectF;
import android.icu.text.DateFormat;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.oplus.aiunit.vision.atn;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.f3j;
import com.oplus.aiunit.vision.h2j;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.n2j;
import com.oplus.aiunit.vision.p2j;
import com.oplus.aiunit.vision.p90;
import com.oplus.aiunit.vision.pll;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.q90;
import com.oplus.aiunit.vision.r90;
import com.oplus.aiunit.vision.s1j;
import com.oplus.aiunit.vision.s90;
import com.oplus.aiunit.vision.st7;
import com.oplus.aiunit.vision.t2j;
import com.oplus.aiunit.vision.t90;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xtn;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.z1j;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkBitmapUserConfig;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkCompositeUserConfig;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkElementUserConfig;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkStyleUserConfig;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkBitmap;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: WatermarkMasterStyle.kt */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\u0018\u0000 ¹\u00012\u00020\u0001:\u0010º\u0001¹\u0001»\u0001¼\u0001½\u0001¾\u0001¿\u0001À\u0001B\t¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0014\u0010\u0005\u001a\b\u0018\u00010\u0004R\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\b\u001a\u0004\u0018\u00010\u0006J\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\r\u001a\u00020\fJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\u0006\u0010\u0015\u001a\u00020\u0014J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\u0010\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\fJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010!\u001a\u00020\fJ\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020#J\u0006\u0010&\u001a\u00020#J\u0010\u0010)\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010'J\u0006\u0010+\u001a\u00020*J\u000e\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0002J\u0006\u0010.\u001a\u00020-J\u0006\u00100\u001a\u00020/J\u0006\u00101\u001a\u00020\u0000J\u000e\u00102\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0002J\u000e\u00104\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0002J\n\u00106\u001a\u000605R\u00020\u0000J\u0006\u00107\u001a\u00020\fJ\b\u00108\u001a\u00020\u0002H\u0016J\u000e\u0010;\u001a\u00020\u00142\u0006\u0010:\u001a\u000209J\u000e\u0010=\u001a\u00020#2\u0006\u0010<\u001a\u00020#J\u0010\u0010?\u001a\u00020\u00142\b\b\u0002\u0010>\u001a\u00020#J.\u0010E\u001a\u00020#2\u0006\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#2\u0006\u0010C\u001a\u00020#2\u0006\u0010D\u001a\u00020#J\u0010\u0010G\u001a\u00020#2\b\b\u0002\u0010F\u001a\u00020#J\u000f\u0010H\u001a\u0004\u0018\u00010#¢\u0006\u0004\bH\u0010IJ;\u0010N\u001a\u0014\u0012\b\u0012\u00060MR\u00020\u0000\u0012\u0004\u0012\u00020\f\u0018\u00010L2\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bN\u0010OJ\u0006\u0010P\u001a\u00020#J\u000e\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0002J\u000e\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002J\u0010\u0010U\u001a\u00020\u00142\u0006\u0010T\u001a\u00020SH\u0002J\b\u0010V\u001a\u00020\u0014H\u0002JB\u0010W\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020L0\u000e2\u0006\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#2\u0006\u0010C\u001a\u00020#2\u0006\u0010D\u001a\u00020#H\u0002J\b\u0010X\u001a\u00020#H\u0002J*\u0010\\\u001a\u00020\u00142\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140ZH\u0002J\u0012\u0010^\u001a\u00020#2\b\u0010]\u001a\u0004\u0018\u00010\u0002H\u0002R\"\u0010_\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010e\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\be\u0010I\"\u0004\bg\u0010hR$\u0010i\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bi\u0010f\u001a\u0004\bi\u0010I\"\u0004\bj\u0010hR\u0016\u0010k\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u001a\u0010o\u001a\u00060nR\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001a\u0010q\u001a\u000605R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010`R\u0018\u0010t\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010`R$\u0010u\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bu\u0010`\u001a\u0004\bv\u0010b\"\u0004\bw\u0010dR$\u0010x\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bx\u0010`\u001a\u0004\by\u0010b\"\u0004\bz\u0010dR*\u0010|\u001a\b\u0018\u00010{R\u00020\u00008\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\"\u0006\b\u0001\u0010\u0001R(\u0010\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010`\u001a\u0005\b\u0001\u0010b\"\u0005\b\u0001\u0010dR(\u0010\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010`\u001a\u0005\b\u0001\u0010b\"\u0005\b\u0001\u0010dR(\u0010\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010`\u001a\u0005\b\u0001\u0010b\"\u0005\b\u0001\u0010dR(\u0010\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010`\u001a\u0005\b\u0001\u0010b\"\u0005\b\u0001\u0010dR$\u0010\u0001\u001a\r\u0012\t\u0012\u00070\u0001R\u00020\u00000\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001RQ\u0010\u0001\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0001R\u00020\u00000\u0001j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0001R\u00020\u0000`\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R0\u0010\u0001\u001a\t\u0018\u00010\u0001R\u00020\u00008\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R0\u0010 \u0001\u001a\t\u0018\u00010\u0001R\u00020\u00008\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010\u0001\u001a\u0006\b¡\u0001\u0010\u0001\"\u0006\b¢\u0001\u0010\u0001R0\u0010£\u0001\u001a\t\u0018\u00010\u0001R\u00020\u00008\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010\u0001\u001a\u0006\b¤\u0001\u0010\u0001\"\u0006\b¥\u0001\u0010\u0001R1\u0010¦\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R/\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u00108\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010\u0001\u001a\u0006\b¬\u0001\u0010¨\u0001\"\u0006\b­\u0001\u0010ª\u0001R3\u0010®\u0001\u001a\f\u0012\b\u0012\u00060\u0004R\u00020\u00000\u000e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010\u0001\u001a\u0006\b¯\u0001\u0010¨\u0001\"\u0006\b°\u0001\u0010ª\u0001R3\u0010±\u0001\u001a\f\u0012\b\u0012\u00060MR\u00020\u00000\u000e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010\u0001\u001a\u0006\b²\u0001\u0010¨\u0001\"\u0006\b³\u0001\u0010ª\u0001R0\u0010´\u0001\u001a\t\u0018\u00010\u0001R\u00020\u00008\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010\u0001\u001a\u0006\bµ\u0001\u0010\u0001\"\u0006\b¶\u0001\u0010\u0001¨\u0006Á\u0001"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;", "", "", "themeLogoResName", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$StyleLogo;", "getStyleLogoByBitmapResName", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkElement;", "getFirstModelTextElements", "getDefaultModelTextElements", "getExtendModelElements", "getFilterTextElements", "getLogoElements", "", "finalElementId", "", "getContainsElementIdTextElements", "", "getTextElements", "getElementsFromFirstBitmap", "getMergedEditableTextElements", "", "createBackgroundIfNull", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkBitmap;", "getGradientColorsBitmap", "getShapeElements", "getEditableSpaceElements", "getVaryGravityElements", "getImageElements", "getFontUrlElements", "getImageUrlElements", "getImageFilePathElements", "elementId", "findElementById", MasterWatermarkJsonReader.BitmapChild.DIRECTION, "findBitmapByDirection", "", "isOnlyOverlay", "isOnlyFrameWatermark", "isFrameAndOverlayWatermark", "Ljava/util/Date;", FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, "isWithinTheValidTime", "Lorg/json/JSONObject;", "toJsonObject", "jsonString", "Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkStyleUserConfig;", "exportWatermarkStyleUserConfig", "Lcom/oplus/aiunit/vision/t90;", "exportExtInfo", "deepCopy", "jsonStringToWatermarkMasterStyle", "location", "updateStyleIfFromCamera", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$FrameSize;", "getFrameSize", "getBaseImageSize", "toString", "Landroid/content/Context;", "context", "updateTitleAndDescByLanguageType", "isP3ColorGamut", "isSupportP3ColorGamut", "onlyUpdateEmpty", "updateStyleDefaultGreeting", "isOppo", "isRealme", "isOnePlus", "isExport", "isSupportLumo", "isStyleAvailable", UploadParams.Request.IS_FROM_CAMERA, "isIpuSupportFeature", "isBgUseP3GradientColors", "()Ljava/lang/Boolean;", "colors", "orientation", "Lkotlin/Pair;", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$SupportBackground;", "getBgItemAndIndexByGradientInfo", "(Ljava/util/List;Ljava/lang/Integer;)Lkotlin/Pair;", "isRestrictStyleDownloadComplete", "getEditableTextElements", "getContainerElements", "Lcom/google/gson/JsonObject;", "jsonObj", "removeXpanFieldsRecursively", "getTitlesAndDescWord", "getAllBuiltInStyles", "isFrameLayout", "elements", "Lkotlin/Function1;", TrackHelper.KEY_ACTION_NAME, "traverseElements", MapBundleKey.MapObjKey.OBJ_URL, "isUrlDownloadComplete", "styleId", "Ljava/lang/String;", "getStyleId", "()Ljava/lang/String;", "setStyleId", "(Ljava/lang/String;)V", "isSupportCameraShoot", "Ljava/lang/Boolean;", "setSupportCameraShoot", "(Ljava/lang/Boolean;)V", "isNeedShootingInfo", "setNeedShootingInfo", MasterWatermarkJsonReader.BASE_IMAGE_SIZE, "I", "version", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$ImageOffset;", "imageOffset", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$ImageOffset;", "size", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$FrameSize;", "cityCode", AreaHostServiceKt.COUNTRY_CODE, "publishTime", "getPublishTime", "setPublishTime", "offlineTime", "getOfflineTime", "setOfflineTime", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Background;", MeicamBackgroundStoryboard.JSON_TYPE_NAME, "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Background;", "getBackground", "()Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Background;", "setBackground", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Background;)V", "title", "getTitle", "setTitle", "description", "getDescription", "setDescription", "descr1", "getDescr1", "setDescr1", "descr2", "getDescr2", "setDescr2", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$WatermarkTitle;", "titles", "Ljava/util/List;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "titlesMap", "Ljava/util/HashMap;", "getTitlesMap", "()Ljava/util/HashMap;", "setTitlesMap", "(Ljava/util/HashMap;)V", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Thumbnail;", "thumbnail", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Thumbnail;", GalleryOpenProvider.GET_THUMBNAIL, "()Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Thumbnail;", "setThumbnail", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Thumbnail;)V", "largeThumbnail", "getLargeThumbnail", "setLargeThumbnail", "cameraThumbnail", "getCameraThumbnail", "setCameraThumbnail", "greetings", "getGreetings", "()Ljava/util/List;", "setGreetings", "(Ljava/util/List;)V", "bitmaps", "getBitmaps", "setBitmaps", "supportLogos", "getSupportLogos", "setSupportLogos", "supportBg", "getSupportBg", "setSupportBg", "previewImage", "getPreviewImage", "setPreviewImage", "<init>", "()V", "Companion", "Background", "FrameSize", "ImageOffset", "StyleLogo", "SupportBackground", "Thumbnail", "WatermarkTitle", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkMasterStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterStyle.kt\ncom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AiWatermarkElementExtInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkElementExtInfo$Companion\n+ 5 AiWatermarkBitmapExtInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkBitmapExtInfo$Companion\n+ 6 AiWatermarkFileExtendInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkFileExtendInfo$Companion\n*L\n1#1,2102:1\n1855#2:2103\n288#2,2:2104\n1856#2:2106\n766#2:2107\n857#2,2:2108\n766#2:2111\n857#2,2:2112\n766#2:2114\n857#2,2:2115\n766#2:2117\n857#2,2:2118\n1855#2:2120\n766#2:2121\n857#2,2:2122\n1856#2:2124\n766#2:2125\n857#2,2:2126\n766#2:2128\n857#2,2:2129\n1045#2:2131\n1855#2,2:2132\n766#2:2134\n857#2,2:2135\n766#2:2137\n857#2,2:2138\n1855#2,2:2140\n1855#2,2:2142\n288#2,2:2144\n1855#2,2:2146\n1855#2,2:2148\n1855#2,2:2150\n766#2:2152\n857#2,2:2153\n1855#2,2:2155\n1855#2,2:2157\n1855#2,2:2159\n1855#2,2:2161\n1855#2,2:2163\n1855#2,2:2165\n1855#2,2:2167\n1855#2,2:2169\n1855#2,2:2171\n1855#2,2:2173\n1855#2,2:2175\n1855#2:2177\n1855#2,2:2178\n1856#2:2180\n1855#2:2181\n1855#2,2:2182\n1856#2:2184\n1855#2:2185\n1856#2:2187\n1855#2,2:2190\n1726#2,3:2192\n1855#2,2:2195\n1855#2,2:2197\n1864#2,3:2199\n1855#2,2:2202\n1855#2,2:2204\n1855#2,2:2206\n1855#2:2208\n1855#2,2:2209\n1856#2:2211\n1#3:2110\n118#4:2186\n158#5:2188\n194#6:2189\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterStyle.kt\ncom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle\n*L\n180#1:2103\n185#1:2104,2\n180#1:2106\n199#1:2107\n199#1:2108,2\n207#1:2111\n207#1:2112,2\n215#1:2114\n215#1:2115,2\n223#1:2117\n223#1:2118,2\n244#1:2120\n245#1:2121\n245#1:2122,2\n244#1:2124\n256#1:2125\n256#1:2126,2\n257#1:2128\n257#1:2129,2\n261#1:2131\n274#1:2132,2\n294#1:2134\n294#1:2135,2\n309#1:2137\n309#1:2138,2\n310#1:2140,2\n328#1:2142,2\n364#1:2144,2\n369#1:2146,2\n382#1:2148,2\n395#1:2150,2\n398#1:2152\n398#1:2153,2\n408#1:2155,2\n421#1:2157,2\n435#1:2159,2\n450#1:2161,2\n465#1:2163,2\n481#1:2165,2\n499#1:2167,2\n512#1:2169,2\n526#1:2171,2\n540#1:2173,2\n609#1:2175,2\n611#1:2177\n620#1:2178,2\n611#1:2180\n659#1:2181\n673#1:2182,2\n659#1:2184\n710#1:2185\n710#1:2187\n776#1:2190,2\n1742#1:2192,3\n1758#1:2195,2\n1811#1:2197,2\n1872#1:2199,3\n1885#1:2202,2\n1908#1:2204,2\n1928#1:2206,2\n1935#1:2208\n1937#1:2209,2\n1935#1:2211\n711#1:2186\n725#1:2188\n743#1:2189\n*E\n"})
/* loaded from: classes9.dex */
public final class WatermarkMasterStyle {
    private static final String ASSET_DIR = "watermark_master_styles/";
    private static final int BASIC_DESIGN_PIC_SIZE = 360;
    private static final String BRAND_SERIES_PREFIX = "personalize_brand_";
    private static final int BRAND_SERIES_STYLE_NUMS = 3;
    public static final String COLOR_CARD = "color_card";
    private static final int DEFAULT_VERSION = 0;
    private static final String EXCLUSIVE_MEMORY_SERIES_PREFIX = "realme_brand_imprint_exclusiveMemory_";
    private static final int EXCLUSIVE_MEMORY_STYLE_NUMS = 3;
    private static final String FILM_SERIES_PREFIX = "personalize_film_";
    private static final int FILM_SERIES_STYLE_NUMS = 2;
    private static final int HASSEL_FRAME_STYLE_NUM = 4;
    private static final String HASSEL_FRAME_STYLE_PREFIX = "hassel_style_";
    private static final int HASSEL_TEXT_STYLE_NUM = 2;
    private static final String HASSEL_TEXT_STYLE_PREFIX = "hassel_text_style_";
    private static final int HASSEL_XPAN_STYLE_NUM = 1;
    private static final String HASSEL_XPAN_STYLE_PREFIX = "hassel_style_xpan_";
    private static final String INSPIRATION_PHOTO_SERIES_PREFIX = "realme_brand_imprint_inspirationPhoto_";
    private static final int INSPIRATION_PHOTO_SERIES_STYLE_NUMS = 3;
    private static final String JSON_FILE_SUFFIX = ".json";
    private static final String MASTER_SIGN_SERIES_PREFIX = "personalize_masterSign_";
    private static final int MASTER_SIGN_SERIES_STYLE_NUMS = 4;
    public static final float MAX_XPAN_SCALE = 2.75f;
    private static final int MIN_TEXT_ELEMENT_COUNT = 3;
    public static final float MIN_XPAN_SCALE = 2.65f;
    private static final String PERSONALIZE_STYLE_PREFIX = "personalize_";
    private static final String REALME_BRAND_IMPRINT_PREFIX = "realme_brand_imprint_";
    private static final String REALME_BRAND_SERIES_PREFIX = "realme_brand_imprint_brand_";
    private static final int REALME_BRAND_SERIES_STYLE_NUMS = 3;
    private static final String REALME_FILM_SERIES_PREFIX = "personalize_film_realme_";
    private static final int REALME_FILM_SERIES_STYLE_NUMS = 2;
    private static final int REALME_MASTER_SIGN_SERIES_STYLE_NUMS = 3;
    private static final int REALME_RETRO_CAMERA_SERIES_STYLE_NUMS = 5;
    public static final String RESTRICT_LOCAL_STYLE_PREFIX = "restrict_local_";
    public static final String RESTRICT_STYLE_PREFIX = "restrict_";
    private static final String RETRO_CAMERA_SERIES_PREFIX = "personalize_retroCamera_";
    private static final int RETRO_CAMERA_SERIES_STYLE_NUMS = 5;
    private static final String SONGKRAN_STYLE_1_SUFFIX = "songkran_holiday_2025_style_1";
    private static final String TAG = "WatermarkMasterStyle";
    private static final int TEXT_STYLE_NUMS = 3;
    public static final String TEXT_STYLE_PREFIX = "text_style_";
    public static final int TYPE_HASSEL_FRAME = 0;
    public static final int TYPE_HASSEL_TEXT = 1;
    public static final int TYPE_INVALID = -1;
    public static final int TYPE_PERSONALIZE_FRAME = 2;
    public static final int TYPE_PRIVACY = 4;
    public static final int TYPE_REALME_BRAND = 6;
    public static final int TYPE_RESTRICT = 5;
    public static final String TYPE_STYLE_NONE = "none";
    public static final int TYPE_TEXT = 3;
    public static final String VIDEO_TEXT_STYLE_PREFIX = "video_";
    private Background background;
    private Thumbnail cameraThumbnail;
    private String cityCode;
    private String countryCode;
    private String descr1;
    private String descr2;
    private String description;
    private List<String> greetings;
    private Boolean isSupportCameraShoot;
    private Thumbnail largeThumbnail;
    private String offlineTime;
    private Thumbnail previewImage;
    private String publishTime;
    private Thumbnail thumbnail;
    private String title;
    private int version;
    public static final Companion Companion = new Companion(null);
    public static final String SERIES_MASTER_SIGN = "master_sign_series";
    public static final String SERIES_RETRO_CAMERA = "retro_camera_series";
    public static final String SERIES_FILM = "film_series";
    public static final String SERIES_BRAND = "brand_series";
    private static final String[] SERIES_ARRAY = {SERIES_MASTER_SIGN, SERIES_RETRO_CAMERA, SERIES_FILM, SERIES_BRAND};
    public static final String REALME_SERIES_BRAND = "realme_brand_series";
    public static final String REALME_INSPIRATION_PHOTO = "realme_inspiration_photo";
    public static final String REALME_EXCLUSIVE_MEMORY = "realme_exclusive_memory";
    private static final String[] REALME_BRAND_ARRAY = {REALME_SERIES_BRAND, REALME_INSPIRATION_PHOTO, REALME_EXCLUSIVE_MEMORY};
    private String styleId = "";
    private Boolean isNeedShootingInfo = Boolean.FALSE;
    private int baseImageSize = 360;
    private ImageOffset imageOffset = new ImageOffset();
    private FrameSize size = new FrameSize();
    private List<WatermarkTitle> titles = new ArrayList();
    private HashMap<String, WatermarkTitle> titlesMap = new HashMap<>();
    private List<WatermarkBitmap> bitmaps = new ArrayList();
    private List<StyleLogo> supportLogos = new ArrayList();
    private List<SupportBackground> supportBg = new ArrayList();

    /* compiled from: WatermarkMasterStyle.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b3\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010F\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0G2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020J2\u0006\u0010M\u001a\u00020J2\u0006\u0010N\u001a\u00020JH\u0002J8\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0P2\u0006\u0010I\u001a\u00020J2\u0006\u0010L\u001a\u00020J2\u0006\u0010M\u001a\u00020J2\u0006\u0010N\u001a\u00020JJ \u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0P2\u0006\u0010R\u001a\u00020JJ\"\u0010S\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0P2\b\b\u0002\u0010T\u001a\u00020JJ\u0018\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJ\u0018\u0010V\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJ \u0010W\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0P2\u0006\u0010K\u001a\u00020JJ\u0018\u0010X\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJJ\u0010Y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0P2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020J2\u0006\u0010M\u001a\u00020J2\u0006\u0010N\u001a\u00020J2\b\b\u0002\u0010Z\u001a\u00020JJ \u0010[\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0P2\u0006\u0010\\\u001a\u00020JJ\u0018\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJ\u0018\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJ \u0010_\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0P2\u0006\u0010K\u001a\u00020JJ\u0018\u0010`\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJ\u0018\u0010a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJ\u0018\u0010b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJ\u0018\u0010c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040H0PJ\u0016\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00060P2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0012\u0010f\u001a\u0004\u0018\u00010\u00042\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u000e\u0010g\u001a\u00020\u00042\u0006\u0010e\u001a\u00020\u0004J\u000e\u0010h\u001a\u00020\u00062\u0006\u0010e\u001a\u00020\u0004J\u0010\u0010i\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J6\u0010j\u001a\u00020J2\u0006\u0010e\u001a\u00020\u00042\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020J2\u0006\u0010M\u001a\u00020J2\u0006\u0010N\u001a\u00020JJ\u0012\u0010k\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010l\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010m\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010n\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010o\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010p\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010q\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010r\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010s\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010t\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010u\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010v\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010w\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010x\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010y\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010z\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010{\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010|\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010}\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0012\u0010~\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0011\u0010\u0001\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0011\u0010\u0001\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004J\u0011\u0010\u0001\u001a\u00020J2\b\u0010e\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0019\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040 ¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u000e\u0010$\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u0019\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040 ¢\u0006\n\n\u0002\u0010#\u001a\u0004\b3\u0010\"R\u000e\u00104\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Companion;", "", "()V", "ASSET_DIR", "", "BASIC_DESIGN_PIC_SIZE", "", "BRAND_SERIES_PREFIX", "BRAND_SERIES_STYLE_NUMS", "COLOR_CARD", "DEFAULT_VERSION", "EXCLUSIVE_MEMORY_SERIES_PREFIX", "EXCLUSIVE_MEMORY_STYLE_NUMS", "FILM_SERIES_PREFIX", "FILM_SERIES_STYLE_NUMS", "HASSEL_FRAME_STYLE_NUM", "HASSEL_FRAME_STYLE_PREFIX", "HASSEL_TEXT_STYLE_NUM", "HASSEL_TEXT_STYLE_PREFIX", "HASSEL_XPAN_STYLE_NUM", "HASSEL_XPAN_STYLE_PREFIX", "INSPIRATION_PHOTO_SERIES_PREFIX", "INSPIRATION_PHOTO_SERIES_STYLE_NUMS", "JSON_FILE_SUFFIX", "MASTER_SIGN_SERIES_PREFIX", "MASTER_SIGN_SERIES_STYLE_NUMS", "MAX_XPAN_SCALE", "", "MIN_TEXT_ELEMENT_COUNT", "MIN_XPAN_SCALE", "PERSONALIZE_STYLE_PREFIX", "REALME_BRAND_ARRAY", "", "getREALME_BRAND_ARRAY", "()[Ljava/lang/String;", "[Ljava/lang/String;", "REALME_BRAND_IMPRINT_PREFIX", "REALME_BRAND_SERIES_PREFIX", "REALME_BRAND_SERIES_STYLE_NUMS", "REALME_EXCLUSIVE_MEMORY", "REALME_FILM_SERIES_PREFIX", "REALME_FILM_SERIES_STYLE_NUMS", "REALME_INSPIRATION_PHOTO", "REALME_MASTER_SIGN_SERIES_STYLE_NUMS", "REALME_RETRO_CAMERA_SERIES_STYLE_NUMS", "REALME_SERIES_BRAND", "RESTRICT_LOCAL_STYLE_PREFIX", "RESTRICT_STYLE_PREFIX", "RETRO_CAMERA_SERIES_PREFIX", "RETRO_CAMERA_SERIES_STYLE_NUMS", "SERIES_ARRAY", "getSERIES_ARRAY", "SERIES_BRAND", "SERIES_FILM", "SERIES_MASTER_SIGN", "SERIES_RETRO_CAMERA", "SONGKRAN_STYLE_1_SUFFIX", "TAG", "TEXT_STYLE_NUMS", "TEXT_STYLE_PREFIX", "TYPE_HASSEL_FRAME", "TYPE_HASSEL_TEXT", "TYPE_INVALID", "TYPE_PERSONALIZE_FRAME", "TYPE_PRIVACY", "TYPE_REALME_BRAND", "TYPE_RESTRICT", "TYPE_STYLE_NONE", "TYPE_TEXT", "VIDEO_TEXT_STYLE_PREFIX", "getAllBuiltInStyles", "", "Lkotlin/Pair;", "isOppo", "", "isRealme", "isOnePlus", "isExport", "isSupportLumo", "getBuiltInBrandStyles", "", "getBuiltInFilmStyles", "isRealmeBrand", "getBuiltInHasselStyles", "isShowXpanHasselStyle", "getBuiltInHasselTextStyles", "getBuiltInInspationStyles", "getBuiltInMasterSignStyles", "getBuiltInMemoryStyles", "getBuiltInPersonalStyles", "isNeedBrandStyle", "getBuiltInRealmeBrandStyles", "isSupportWatermarkMaster", "getBuiltInRealmeMomentStyles", "getBuiltInRestrictStyles", "getBuiltInRetroCameraStyles", "getBuiltInTextStyles", "getBuiltInVideoHasselTextStyles", "getBuiltInVideoTextStyles", "getHasselXpanStyles", "getOverlayStyleSupportCompositePosition", "styleId", "getSeries", "getStyleFileNameById", "getStyleType", "isBrandSeriesStyle", "isBuiltInStyle", "isBuiltinRestrictStyle", "isFilmSeriesStyle", "isHasselFrame", "isHasselText", "isHasselVideoStyle", "isHasselXPANFrame", "isMasterSignSeriesStyle", "isNeedAdjustGravity", "isNeedAdjustSpace", "isNeedToAdjustTextSizeAndMargin", "isOnlyFrameStyle", "isOnlyOverlayStyle", "isPersonalizeFrame", "isRealmeBrandImprint", "isRealmeInspiration", "isRealmeMemory", "isRealmeMoment", "isRemoteRestrictStyle", "isRestrictStyle", "isRestrictStyleInternal", "isRetroCameraStyle", "isSupportLogoEdit", "isTextStyle", "isVideoStyle", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWatermarkMasterStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterStyle.kt\ncom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2102:1\n1#2:2103\n1855#3,2:2104\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterStyle.kt\ncom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Companion\n*L\n1654#1:2104,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final List<Pair<String, String>> getAllBuiltInStyles(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) getBuiltInHasselStyles$default(this, false, 1, null), (Iterable) getBuiltInTextStyles()), (Iterable) getBuiltInPersonalStyles$default(this, z, z2, z3, z4, z5, false, 32, null)), (Iterable) getBuiltInRestrictStyles());
        }

        public static /* synthetic */ List getBuiltInHasselStyles$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return companion.getBuiltInHasselStyles(z);
        }

        public static /* synthetic */ List getBuiltInPersonalStyles$default(Companion companion, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
            if ((i & 32) != 0) {
                z6 = true;
            }
            return companion.getBuiltInPersonalStyles(z, z2, z3, z4, z5, z6);
        }

        private final boolean isBuiltinRestrictStyle(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.RESTRICT_LOCAL_STYLE_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        private final boolean isRestrictStyleInternal(String str) {
            if (isRemoteRestrictStyle(str) || isBuiltinRestrictStyle(str)) {
                return true;
            }
            return false;
        }

        public final List<Pair<String, String>> getBuiltInBrandStyles(boolean z, boolean z2, boolean z3, boolean z4) {
            ArrayList arrayList = new ArrayList();
            if (z4) {
                arrayList.add(new Pair("personalize_brand_6", getStyleFileNameById("personalize_brand_6")));
            }
            if (z2) {
                if (z3) {
                    arrayList.add(new Pair("personalize_brand_2", getStyleFileNameById("personalize_brand_2")));
                    arrayList.add(new Pair("personalize_brand_3", getStyleFileNameById("personalize_brand_3")));
                } else {
                    int i = 0;
                    while (i < 3) {
                        StringBuilder sb = new StringBuilder(WatermarkMasterStyle.BRAND_SERIES_PREFIX);
                        i++;
                        sb.append(i);
                        arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.BRAND_SERIES_PREFIX, i, this)));
                    }
                }
            } else if (z) {
                arrayList.add(new Pair("personalize_brand_2", getStyleFileNameById("personalize_brand_2")));
                arrayList.add(new Pair("personalize_brand_5", getStyleFileNameById("personalize_brand_5")));
                arrayList.add(new Pair("personalize_brand_1", getStyleFileNameById("personalize_brand_1")));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInFilmStyles(boolean z) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (z) {
                while (i < 2) {
                    StringBuilder sb = new StringBuilder(WatermarkMasterStyle.REALME_FILM_SERIES_PREFIX);
                    i++;
                    sb.append(i);
                    arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.REALME_FILM_SERIES_PREFIX, i, this)));
                }
            } else {
                while (i < 2) {
                    StringBuilder sb2 = new StringBuilder(WatermarkMasterStyle.FILM_SERIES_PREFIX);
                    i++;
                    sb2.append(i);
                    arrayList.add(new Pair(sb2.toString(), xtn.a(WatermarkMasterStyle.FILM_SERIES_PREFIX, i, this)));
                }
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInHasselStyles(boolean z) {
            ArrayList arrayList = new ArrayList();
            if (z) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, getHasselXpanStyles());
            }
            int i = 0;
            int i2 = 0;
            while (i2 < 4) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.HASSEL_FRAME_STYLE_PREFIX);
                i2++;
                sb.append(i2);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.HASSEL_FRAME_STYLE_PREFIX, i2, this)));
            }
            while (i < 2) {
                StringBuilder sb2 = new StringBuilder(WatermarkMasterStyle.HASSEL_TEXT_STYLE_PREFIX);
                i++;
                sb2.append(i);
                arrayList.add(new Pair(sb2.toString(), xtn.a(WatermarkMasterStyle.HASSEL_TEXT_STYLE_PREFIX, i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInHasselTextStyles() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < 2) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.HASSEL_TEXT_STYLE_PREFIX);
                i++;
                sb.append(i);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.HASSEL_TEXT_STYLE_PREFIX, i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInInspationStyles() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < 3) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.INSPIRATION_PHOTO_SERIES_PREFIX);
                i++;
                sb.append(i);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.INSPIRATION_PHOTO_SERIES_PREFIX, i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInMasterSignStyles(boolean z) {
            int i;
            ArrayList arrayList = new ArrayList();
            if (z) {
                i = 3;
            } else {
                i = 4;
            }
            int i2 = 0;
            while (i2 < i) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.MASTER_SIGN_SERIES_PREFIX);
                i2++;
                sb.append(i2);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.MASTER_SIGN_SERIES_PREFIX, i2, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInMemoryStyles() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < 3) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.EXCLUSIVE_MEMORY_SERIES_PREFIX);
                i++;
                sb.append(i);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.EXCLUSIVE_MEMORY_SERIES_PREFIX, i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInPersonalStyles(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (z2) {
                int i2 = 0;
                while (i2 < 3) {
                    StringBuilder sb = new StringBuilder(WatermarkMasterStyle.MASTER_SIGN_SERIES_PREFIX);
                    i2++;
                    sb.append(i2);
                    arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.MASTER_SIGN_SERIES_PREFIX, i2, this)));
                }
                int i3 = 0;
                while (i3 < 5) {
                    StringBuilder sb2 = new StringBuilder(WatermarkMasterStyle.RETRO_CAMERA_SERIES_PREFIX);
                    i3++;
                    sb2.append(i3);
                    arrayList.add(new Pair(sb2.toString(), xtn.a(WatermarkMasterStyle.RETRO_CAMERA_SERIES_PREFIX, i3, this)));
                }
                while (i < 2) {
                    StringBuilder sb3 = new StringBuilder(WatermarkMasterStyle.REALME_FILM_SERIES_PREFIX);
                    i++;
                    sb3.append(i);
                    arrayList.add(new Pair(sb3.toString(), xtn.a(WatermarkMasterStyle.REALME_FILM_SERIES_PREFIX, i, this)));
                }
            } else {
                int i4 = 0;
                while (i4 < 4) {
                    StringBuilder sb4 = new StringBuilder(WatermarkMasterStyle.MASTER_SIGN_SERIES_PREFIX);
                    i4++;
                    sb4.append(i4);
                    arrayList.add(new Pair(sb4.toString(), xtn.a(WatermarkMasterStyle.MASTER_SIGN_SERIES_PREFIX, i4, this)));
                }
                int i5 = 0;
                while (i5 < 5) {
                    StringBuilder sb5 = new StringBuilder(WatermarkMasterStyle.RETRO_CAMERA_SERIES_PREFIX);
                    i5++;
                    sb5.append(i5);
                    arrayList.add(new Pair(sb5.toString(), xtn.a(WatermarkMasterStyle.RETRO_CAMERA_SERIES_PREFIX, i5, this)));
                }
                while (i < 2) {
                    StringBuilder sb6 = new StringBuilder(WatermarkMasterStyle.FILM_SERIES_PREFIX);
                    i++;
                    sb6.append(i);
                    arrayList.add(new Pair(sb6.toString(), xtn.a(WatermarkMasterStyle.FILM_SERIES_PREFIX, i, this)));
                }
                if (z6) {
                    arrayList.addAll(getBuiltInBrandStyles(z, z3, z4, z5));
                }
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInRealmeBrandStyles(boolean z) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            int i2 = 0;
            while (i2 < 3) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.REALME_BRAND_SERIES_PREFIX);
                i2++;
                sb.append(i2);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.REALME_BRAND_SERIES_PREFIX, i2, this)));
            }
            if (z) {
                int i3 = 0;
                while (i3 < 3) {
                    StringBuilder sb2 = new StringBuilder(WatermarkMasterStyle.INSPIRATION_PHOTO_SERIES_PREFIX);
                    i3++;
                    sb2.append(i3);
                    arrayList.add(new Pair(sb2.toString(), xtn.a(WatermarkMasterStyle.INSPIRATION_PHOTO_SERIES_PREFIX, i3, this)));
                }
            }
            while (i < 3) {
                StringBuilder sb3 = new StringBuilder(WatermarkMasterStyle.EXCLUSIVE_MEMORY_SERIES_PREFIX);
                i++;
                sb3.append(i);
                arrayList.add(new Pair(sb3.toString(), xtn.a(WatermarkMasterStyle.EXCLUSIVE_MEMORY_SERIES_PREFIX, i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInRealmeMomentStyles() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < 3) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.REALME_BRAND_SERIES_PREFIX);
                i++;
                sb.append(i);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.REALME_BRAND_SERIES_PREFIX, i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInRestrictStyles() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("restrict_local_songkran_holiday_2025_style_1", getStyleFileNameById("restrict_local_songkran_holiday_2025_style_1")));
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInRetroCameraStyles(boolean z) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < 5) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.RETRO_CAMERA_SERIES_PREFIX);
                i++;
                sb.append(i);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.RETRO_CAMERA_SERIES_PREFIX, i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInTextStyles() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < 3) {
                StringBuilder sb = new StringBuilder(WatermarkMasterStyle.TEXT_STYLE_PREFIX);
                i++;
                sb.append(i);
                arrayList.add(new Pair(sb.toString(), xtn.a(WatermarkMasterStyle.TEXT_STYLE_PREFIX, i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInVideoHasselTextStyles() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < 2) {
                StringBuilder sb = new StringBuilder("video_hassel_text_style_");
                i++;
                sb.append(i);
                arrayList.add(new Pair(sb.toString(), xtn.a("video_hassel_text_style_", i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getBuiltInVideoTextStyles() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < 3) {
                StringBuilder sb = new StringBuilder("video_text_style_");
                i++;
                sb.append(i);
                arrayList.add(new Pair(sb.toString(), xtn.a("video_text_style_", i, this)));
            }
            return arrayList;
        }

        public final List<Pair<String, String>> getHasselXpanStyles() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair(bic.a(WatermarkMasterStyle.HASSEL_XPAN_STYLE_PREFIX, 1), xtn.a(WatermarkMasterStyle.HASSEL_XPAN_STYLE_PREFIX, 1, this)));
            return arrayList;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
            if (r8.equals("text_style_1") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x003d, code lost:
            if (r8.equals("hassel_text_style_2") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0047, code lost:
            if (r8.equals("hassel_text_style_1") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0052, code lost:
            if (r8.equals("video_text_style_3") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0056, code lost:
            r7.add(7);
            r7.add(9);
            r7.add(8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0079, code lost:
            if (r8.equals("video_text_style_2") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x007d, code lost:
            r7.add(0);
            r7.add(1);
            r7.add(2);
            r7.add(3);
            r7.add(4);
            r7.add(5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x00af, code lost:
            if (r8.equals("video_text_style_1") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x00b2, code lost:
            r7.add(0);
            r7.add(1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x00c8, code lost:
            if (r8.equals("video_hassel_text_style_2") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00cb, code lost:
            r7.add(0);
            r7.add(1);
            r7.add(2);
            r7.add(3);
            r7.add(4);
            r7.add(5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00fd, code lost:
            if (r8.equals("video_hassel_text_style_1") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0100, code lost:
            r7.add(2);
            r7.add(3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
            if (r8.equals("text_style_3") == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
            if (r8.equals("text_style_2") == false) goto L_0x010e;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<java.lang.Integer> getOverlayStyleSupportCompositePosition(java.lang.String r8) {
            /*
                r7 = this;
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                if (r8 == 0) goto L_0x010e
                int r0 = r8.hashCode()
                r1 = 5
                r2 = 4
                r3 = 1
                r4 = 0
                r5 = 3
                r6 = 2
                switch(r0) {
                    case -1502432084: goto L_0x00f6;
                    case -1502432083: goto L_0x00c1;
                    case -1137531563: goto L_0x00a8;
                    case -1137531562: goto L_0x0072;
                    case -1137531561: goto L_0x004b;
                    case -502784400: goto L_0x0041;
                    case -502784399: goto L_0x0037;
                    case 150138897: goto L_0x002c;
                    case 150138898: goto L_0x0021;
                    case 150138899: goto L_0x0016;
                    default: goto L_0x0014;
                }
            L_0x0014:
                goto L_0x010e
            L_0x0016:
                java.lang.String r0 = "text_style_3"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x0056
                goto L_0x010e
            L_0x0021:
                java.lang.String r0 = "text_style_2"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x007d
                goto L_0x010e
            L_0x002c:
                java.lang.String r0 = "text_style_1"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x00b2
                goto L_0x010e
            L_0x0037:
                java.lang.String r0 = "hassel_text_style_2"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x00cb
                goto L_0x010e
            L_0x0041:
                java.lang.String r0 = "hassel_text_style_1"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x0100
                goto L_0x010e
            L_0x004b:
                java.lang.String r0 = "video_text_style_3"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x0056
                goto L_0x010e
            L_0x0056:
                r8 = 7
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r7.add(r8)
                r8 = 9
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r7.add(r8)
                r8 = 8
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r7.add(r8)
                goto L_0x010e
            L_0x0072:
                java.lang.String r0 = "video_text_style_2"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x007d
                goto L_0x010e
            L_0x007d:
                java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
                r7.add(r8)
                goto L_0x010e
            L_0x00a8:
                java.lang.String r0 = "video_text_style_1"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x00b2
                goto L_0x010e
            L_0x00b2:
                java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
                r7.add(r8)
                goto L_0x010e
            L_0x00c1:
                java.lang.String r0 = "video_hassel_text_style_2"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x00cb
                goto L_0x010e
            L_0x00cb:
                java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
                r7.add(r8)
                goto L_0x010e
            L_0x00f6:
                java.lang.String r0 = "video_hassel_text_style_1"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L_0x0100
                goto L_0x010e
            L_0x0100:
                java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
                r7.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
                r7.add(r8)
            L_0x010e:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.Companion.getOverlayStyleSupportCompositePosition(java.lang.String):java.util.List");
        }

        public final String[] getREALME_BRAND_ARRAY() {
            return WatermarkMasterStyle.REALME_BRAND_ARRAY;
        }

        public final String[] getSERIES_ARRAY() {
            return WatermarkMasterStyle.SERIES_ARRAY;
        }

        public final String getSeries(String str) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7 = true;
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.RETRO_CAMERA_SERIES_PREFIX, false, 2, null))) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return WatermarkMasterStyle.SERIES_RETRO_CAMERA;
            }
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.FILM_SERIES_PREFIX, false, 2, null))) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return WatermarkMasterStyle.SERIES_FILM;
            }
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.BRAND_SERIES_PREFIX, false, 2, null))) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                return WatermarkMasterStyle.SERIES_BRAND;
            }
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.MASTER_SIGN_SERIES_PREFIX, false, 2, null))) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4) {
                return WatermarkMasterStyle.SERIES_MASTER_SIGN;
            }
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.INSPIRATION_PHOTO_SERIES_PREFIX, false, 2, null))) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                return WatermarkMasterStyle.REALME_INSPIRATION_PHOTO;
            }
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.EXCLUSIVE_MEMORY_SERIES_PREFIX, false, 2, null))) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z6) {
                return WatermarkMasterStyle.REALME_EXCLUSIVE_MEMORY;
            }
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.REALME_BRAND_SERIES_PREFIX, false, 2, null))) {
                z7 = false;
            }
            if (z7) {
                return WatermarkMasterStyle.REALME_SERIES_BRAND;
            }
            return null;
        }

        public final String getStyleFileNameById(String str) {
            Intrinsics.checkNotNullParameter(str, "styleId");
            return WatermarkMasterStyle.ASSET_DIR + str + WatermarkMasterStyle.JSON_FILE_SUFFIX;
        }

        public final int getStyleType(String str) {
            Intrinsics.checkNotNullParameter(str, "styleId");
            if (StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.HASSEL_FRAME_STYLE_PREFIX, false, 2, null)) {
                return 0;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.HASSEL_TEXT_STYLE_PREFIX, false, 2, null)) {
                return 1;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.PERSONALIZE_STYLE_PREFIX, false, 2, null)) {
                return 2;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.TEXT_STYLE_PREFIX, false, 2, null)) {
                return 3;
            }
            if (isRestrictStyleInternal(str)) {
                return 5;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.REALME_BRAND_IMPRINT_PREFIX, false, 2, null)) {
                return 6;
            }
            return -1;
        }

        public final boolean isBrandSeriesStyle(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.BRAND_SERIES_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isBuiltInStyle(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            Intrinsics.checkNotNullParameter(str, "styleId");
            Iterator<T> it = getAllBuiltInStyles(z, z2, z3, z4, z5).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Pair) it.next()).getFirst(), str)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isFilmSeriesStyle(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.FILM_SERIES_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isHasselFrame(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.HASSEL_FRAME_STYLE_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isHasselText(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.HASSEL_TEXT_STYLE_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isHasselVideoStyle(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, "video_hassel_text_style_", false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isHasselXPANFrame(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.HASSEL_XPAN_STYLE_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isMasterSignSeriesStyle(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.MASTER_SIGN_SERIES_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isNeedAdjustGravity(String str) {
            if (Intrinsics.areEqual(str, "hassel_text_style_1") || Intrinsics.areEqual(str, "video_hassel_text_style_1") || Intrinsics.areEqual(str, "text_style_2") || Intrinsics.areEqual(str, "video_text_style_2") || Intrinsics.areEqual(str, "text_style_1") || Intrinsics.areEqual(str, "video_31") || Intrinsics.areEqual(str, "hassel_text_style_2") || Intrinsics.areEqual(str, "video_hassel_text_style_2")) {
                return true;
            }
            return false;
        }

        public final boolean isNeedAdjustSpace(String str) {
            if (Intrinsics.areEqual(str, "text_style_2") || Intrinsics.areEqual(str, "video_text_style_2") || Intrinsics.areEqual(str, "hassel_text_style_2") || Intrinsics.areEqual(str, "video_hassel_style_2") || Intrinsics.areEqual(str, "text_style_1") || Intrinsics.areEqual(str, "video_text_style_1")) {
                return true;
            }
            return false;
        }

        public final boolean isNeedToAdjustTextSizeAndMargin(String str) {
            if (Intrinsics.areEqual(str, "personalize_retroCamera_1") || Intrinsics.areEqual(str, "personalize_retroCamera_4")) {
                return true;
            }
            return false;
        }

        public final boolean isOnlyFrameStyle(String str) {
            if (isHasselFrame(str) || isPersonalizeFrame(str) || isRestrictStyleInternal(str) || isRealmeBrandImprint(str)) {
                return true;
            }
            return false;
        }

        public final boolean isOnlyOverlayStyle(String str) {
            if (isHasselText(str) || isTextStyle(str) || isVideoStyle(str)) {
                return true;
            }
            return false;
        }

        public final boolean isPersonalizeFrame(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.PERSONALIZE_STYLE_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isRealmeBrandImprint(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.REALME_BRAND_IMPRINT_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isRealmeInspiration(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.INSPIRATION_PHOTO_SERIES_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isRealmeMemory(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.EXCLUSIVE_MEMORY_SERIES_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isRealmeMoment(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.REALME_BRAND_SERIES_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isRemoteRestrictStyle(String str) {
            boolean z;
            if (isBuiltinRestrictStyle(str)) {
                return false;
            }
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.RESTRICT_STYLE_PREFIX, false, 2, null))) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return true;
            }
            return false;
        }

        public final boolean isRestrictStyle(String str) {
            if (str == null || WatermarkMasterStyle.Companion.getStyleType(str) != 5) {
                return false;
            }
            return true;
        }

        public final boolean isRetroCameraStyle(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.RETRO_CAMERA_SERIES_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isSupportLogoEdit(String str) {
            boolean z;
            if (isHasselText(str) || isHasselFrame(str) || isHasselVideoStyle(str) || isRealmeMemory(str)) {
                z = true;
            } else {
                z = false;
            }
            return !z;
        }

        public final boolean isTextStyle(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.TEXT_STYLE_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        public final boolean isVideoStyle(String str) {
            if (str == null || !(StringsKt__StringsJVMKt.startsWith$default(str, WatermarkMasterStyle.VIDEO_TEXT_STYLE_PREFIX, false, 2, null))) {
                return false;
            }
            return true;
        }

        private Companion() {
        }
    }

    /* compiled from: WatermarkMasterStyle.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$FrameSize;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;)V", "bottomMargin", "", "getBottomMargin", "()F", "setBottomMargin", "(F)V", "leftMargin", "getLeftMargin", "setLeftMargin", "rightMargin", "getRightMargin", "setRightMargin", "topMargin", "getTopMargin", "setTopMargin", "toString", "", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class FrameSize {
        private float bottomMargin;
        private float leftMargin;
        private float rightMargin;
        private float topMargin;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public FrameSize() {
        }

        public final float getBottomMargin() {
            return this.bottomMargin;
        }

        public final float getLeftMargin() {
            return this.leftMargin;
        }

        public final float getRightMargin() {
            return this.rightMargin;
        }

        public final float getTopMargin() {
            return this.topMargin;
        }

        public final void setBottomMargin(float f) {
            this.bottomMargin = f;
        }

        public final void setLeftMargin(float f) {
            this.leftMargin = f;
        }

        public final void setRightMargin(float f) {
            this.rightMargin = f;
        }

        public final void setTopMargin(float f) {
            this.topMargin = f;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("FrameSize(leftMargin=");
            sb.append(this.leftMargin);
            sb.append(", topMargin=");
            sb.append(this.topMargin);
            sb.append(", rightMargin=");
            sb.append(this.rightMargin);
            sb.append(", bottomMargin=");
            return tue.b(sb, this.bottomMargin, ')');
        }
    }

    /* compiled from: WatermarkMasterStyle.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$ImageOffset;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;)V", MasterWatermarkJsonReader.OffsetChild.START_X, "", MasterWatermarkJsonReader.OffsetChild.START_Y, "toString", "", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class ImageOffset {
        private float startX;
        private float startY;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public ImageOffset() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ImageOffset(startX=");
            sb.append(this.startX);
            sb.append(", startY=");
            return tue.b(sb, this.startY, ')');
        }
    }

    /* compiled from: WatermarkMasterStyle.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u00102\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R&\u0010\u0019\u001a\u000e\u0012\b\u0012\u00060\u0000R\u00020\u001b\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\bR\u001c\u0010#\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR\u001c\u0010&\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR\u001c\u0010)\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR\u001c\u0010,\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\bR\u001c\u0010/\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0006\"\u0004\b1\u0010\b¨\u00063"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$StyleLogo;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;)V", "bitmap", "", "getBitmap", "()Ljava/lang/String;", "setBitmap", "(Ljava/lang/String;)V", "bitmapBackgroundColor", "getBitmapBackgroundColor", "setBitmapBackgroundColor", "bitmapMd5", "getBitmapMd5", "setBitmapMd5", MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "getBitmapResName", "setBitmapResName", MasterWatermarkJsonReader.ElementContentChild.BITMAP_SOURCE_TYPE, "", "getBitmapSourceType", "()Ljava/lang/Integer;", "setBitmapSourceType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "themeLogos", "", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;", "getThemeLogos", "()Ljava/util/List;", "setThemeLogos", "(Ljava/util/List;)V", "thumbnailMd5", "getThumbnailMd5", "setThumbnailMd5", "thumbnailPath", "getThumbnailPath", "setThumbnailPath", "thumbnailResName", "getThumbnailResName", "setThumbnailResName", "titleId", "getTitleId", "setTitleId", "titleMd5", "getTitleMd5", "setTitleMd5", "titleUrl", "getTitleUrl", "setTitleUrl", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class StyleLogo {
        private String bitmap;
        private String bitmapBackgroundColor;
        private String bitmapMd5;
        private String bitmapResName;
        private Integer bitmapSourceType;
        private List<StyleLogo> themeLogos = new ArrayList();
        private String thumbnailMd5;
        private String thumbnailPath;
        private String thumbnailResName;
        private String titleId;
        private String titleMd5;
        private String titleUrl;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public StyleLogo() {
        }

        public final String getBitmap() {
            return this.bitmap;
        }

        public final String getBitmapBackgroundColor() {
            return this.bitmapBackgroundColor;
        }

        public final String getBitmapMd5() {
            return this.bitmapMd5;
        }

        public final String getBitmapResName() {
            return this.bitmapResName;
        }

        public final Integer getBitmapSourceType() {
            return this.bitmapSourceType;
        }

        public final List<StyleLogo> getThemeLogos() {
            return this.themeLogos;
        }

        public final String getThumbnailMd5() {
            return this.thumbnailMd5;
        }

        public final String getThumbnailPath() {
            return this.thumbnailPath;
        }

        public final String getThumbnailResName() {
            return this.thumbnailResName;
        }

        public final String getTitleId() {
            return this.titleId;
        }

        public final String getTitleMd5() {
            return this.titleMd5;
        }

        public final String getTitleUrl() {
            return this.titleUrl;
        }

        public final void setBitmap(String str) {
            this.bitmap = str;
        }

        public final void setBitmapBackgroundColor(String str) {
            this.bitmapBackgroundColor = str;
        }

        public final void setBitmapMd5(String str) {
            this.bitmapMd5 = str;
        }

        public final void setBitmapResName(String str) {
            this.bitmapResName = str;
        }

        public final void setBitmapSourceType(Integer num) {
            this.bitmapSourceType = num;
        }

        public final void setThemeLogos(List<StyleLogo> list) {
            this.themeLogos = list;
        }

        public final void setThumbnailMd5(String str) {
            this.thumbnailMd5 = str;
        }

        public final void setThumbnailPath(String str) {
            this.thumbnailPath = str;
        }

        public final void setThumbnailResName(String str) {
            this.thumbnailResName = str;
        }

        public final void setTitleId(String str) {
            this.titleId = str;
        }

        public final void setTitleMd5(String str) {
            this.titleMd5 = str;
        }

        public final void setTitleUrl(String str) {
            this.titleUrl = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("WatermarkLogo(bitmap='");
            sb.append(this.bitmap);
            sb.append("', bitmapResName='");
            sb.append(this.bitmapResName);
            sb.append("', bitmapSourceType='");
            sb.append(this.bitmapSourceType);
            sb.append("', titleId='");
            sb.append(this.titleId);
            sb.append("', titleUrl='");
            sb.append(this.titleUrl);
            sb.append("', titleMd5='");
            return vdo.a(sb, this.titleMd5, "')");
        }
    }

    /* compiled from: WatermarkMasterStyle.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010J\u001a\u00020K2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004J'\u0010L\u001a\u00020K2\u000e\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010 2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010OJ\b\u0010P\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR\"\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\"\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R\"\u0010/\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%R\u001e\u00102\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b3\u0010\u0012\"\u0004\b4\u0010\u0014R\"\u00105\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%R\u001c\u00108\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0006\"\u0004\b:\u0010\bR\u001c\u0010;\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0006\"\u0004\b=\u0010\bR\u001c\u0010>\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0006\"\u0004\b@\u0010\bR\u001c\u0010A\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0006\"\u0004\bC\u0010\bR\u001c\u0010D\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0006\"\u0004\bF\u0010\bR\u001c\u0010G\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0006\"\u0004\bI\u0010\b¨\u0006Q"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$SupportBackground;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;)V", "backgroundMd5", "", "getBackgroundMd5", "()Ljava/lang/String;", "setBackgroundMd5", "(Ljava/lang/String;)V", MasterWatermarkJsonReader.Background.BACKGROUND_PATH, "getBackgroundPath", "setBackgroundPath", "backgroundResName", "getBackgroundResName", "setBackgroundResName", MasterWatermarkJsonReader.Background.BACKGROUND_TYPE, "", "getBackgroundType", "()Ljava/lang/Integer;", "setBackgroundType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "color", "getColor", "setColor", "colorNormal", "getColorNormal", "setColorNormal", "colorP3", "getColorP3", "setColorP3", MasterWatermarkJsonReader.ElementPaintChild.COLOR_POSITION, "", "", "getColorPositions", "()Ljava/util/List;", "setColorPositions", "(Ljava/util/List;)V", "colorTheme", "getColorTheme", "setColorTheme", WatermarkMasterStyleKt.COLORS_NORMAL_GAMUT, "getColorsNormal", "setColorsNormal", WatermarkMasterStyleKt.COLORS_P3_GAMUT, "getColorsP3", "setColorsP3", MasterWatermarkJsonReader.ElementPaintChild.COORDINATE_ARRAY, "getCoordinateArray", "setCoordinateArray", MasterWatermarkJsonReader.BitmapChild.GRADIENT_ORIENTATION, "getGradientOrientation", "setGradientOrientation", "logoTheme", "getLogoTheme", "setLogoTheme", "thumbnailMd5", "getThumbnailMd5", "setThumbnailMd5", "thumbnailPath", "getThumbnailPath", "setThumbnailPath", "thumbnailResName", "getThumbnailResName", "setThumbnailResName", "titleId", "getTitleId", "setTitleId", "titleMd5", "getTitleMd5", "setTitleMd5", "titleUrl", "getTitleUrl", "setTitleUrl", "isColorMatched", "", "isColorsMatched", "colors", "orientation", "(Ljava/util/List;Ljava/lang/Integer;)Z", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class SupportBackground {
        private String backgroundMd5;
        private String backgroundPath;
        private String backgroundResName;
        private Integer backgroundType;
        private String color;
        private String colorNormal;
        private String colorP3;
        private List<Float> colorPositions;
        private String colorTheme;
        private List<String> colorsNormal;
        private List<String> colorsP3;
        private List<Float> coordinateArray;
        private String thumbnailMd5;
        private String thumbnailPath;
        private String thumbnailResName;
        private String titleId;
        private String titleMd5;
        private String titleUrl;
        private List<String> logoTheme = new ArrayList();
        private Integer gradientOrientation = 1;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public SupportBackground() {
        }

        public static /* synthetic */ boolean isColorsMatched$default(SupportBackground supportBackground, List list, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = 1;
            }
            return supportBackground.isColorsMatched(list, num);
        }

        public final String getBackgroundMd5() {
            return this.backgroundMd5;
        }

        public final String getBackgroundPath() {
            return this.backgroundPath;
        }

        public final String getBackgroundResName() {
            return this.backgroundResName;
        }

        public final Integer getBackgroundType() {
            return this.backgroundType;
        }

        public final String getColor() {
            return this.color;
        }

        public final String getColorNormal() {
            return this.colorNormal;
        }

        public final String getColorP3() {
            return this.colorP3;
        }

        public final List<Float> getColorPositions() {
            return this.colorPositions;
        }

        public final String getColorTheme() {
            return this.colorTheme;
        }

        public final List<String> getColorsNormal() {
            return this.colorsNormal;
        }

        public final List<String> getColorsP3() {
            return this.colorsP3;
        }

        public final List<Float> getCoordinateArray() {
            return this.coordinateArray;
        }

        public final Integer getGradientOrientation() {
            return this.gradientOrientation;
        }

        public final List<String> getLogoTheme() {
            return this.logoTheme;
        }

        public final String getThumbnailMd5() {
            return this.thumbnailMd5;
        }

        public final String getThumbnailPath() {
            return this.thumbnailPath;
        }

        public final String getThumbnailResName() {
            return this.thumbnailResName;
        }

        public final String getTitleId() {
            return this.titleId;
        }

        public final String getTitleMd5() {
            return this.titleMd5;
        }

        public final String getTitleUrl() {
            return this.titleUrl;
        }

        public final boolean isColorMatched(String str) {
            if (str == null) {
                return false;
            }
            if (Intrinsics.areEqual(this.colorNormal, str) || Intrinsics.areEqual(this.colorP3, str) || Intrinsics.areEqual(str, this.color)) {
                return true;
            }
            return false;
        }

        public final boolean isColorsMatched(List<String> list, Integer num) {
            if (list == null) {
                return false;
            }
            if ((Intrinsics.areEqual(this.colorsNormal, list) || Intrinsics.areEqual(this.colorsP3, list)) && Intrinsics.areEqual(num, this.gradientOrientation)) {
                return true;
            }
            return false;
        }

        public final void setBackgroundMd5(String str) {
            this.backgroundMd5 = str;
        }

        public final void setBackgroundPath(String str) {
            this.backgroundPath = str;
        }

        public final void setBackgroundResName(String str) {
            this.backgroundResName = str;
        }

        public final void setBackgroundType(Integer num) {
            this.backgroundType = num;
        }

        public final void setColor(String str) {
            this.color = str;
        }

        public final void setColorNormal(String str) {
            this.colorNormal = str;
        }

        public final void setColorP3(String str) {
            this.colorP3 = str;
        }

        public final void setColorPositions(List<Float> list) {
            this.colorPositions = list;
        }

        public final void setColorTheme(String str) {
            this.colorTheme = str;
        }

        public final void setColorsNormal(List<String> list) {
            this.colorsNormal = list;
        }

        public final void setColorsP3(List<String> list) {
            this.colorsP3 = list;
        }

        public final void setCoordinateArray(List<Float> list) {
            this.coordinateArray = list;
        }

        public final void setGradientOrientation(Integer num) {
            this.gradientOrientation = num;
        }

        public final void setLogoTheme(List<String> list) {
            this.logoTheme = list;
        }

        public final void setThumbnailMd5(String str) {
            this.thumbnailMd5 = str;
        }

        public final void setThumbnailPath(String str) {
            this.thumbnailPath = str;
        }

        public final void setThumbnailResName(String str) {
            this.thumbnailResName = str;
        }

        public final void setTitleId(String str) {
            this.titleId = str;
        }

        public final void setTitleMd5(String str) {
            this.titleMd5 = str;
        }

        public final void setTitleUrl(String str) {
            this.titleUrl = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SupportBgTexture(backgroundResName='");
            sb.append(this.backgroundResName);
            sb.append("', backgroundPath='");
            sb.append(this.backgroundPath);
            sb.append("', titleId='");
            sb.append(this.titleId);
            sb.append("', titleUrl='");
            sb.append(this.titleUrl);
            sb.append("', titleMd5='");
            return vdo.a(sb, this.titleMd5, "')");
        }
    }

    /* compiled from: WatermarkMasterStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$WatermarkTitle;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;)V", "description", "", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "description1", "getDescription1", "setDescription1", "description2", "getDescription2", "setDescription2", "languageType", "getLanguageType", "setLanguageType", "title", "getTitle", "setTitle", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class WatermarkTitle {
        private String title = "";
        private String description = "";
        private String description1 = "";
        private String description2 = "";
        private String languageType = "zh-CN";

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public WatermarkTitle() {
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getDescription1() {
            return this.description1;
        }

        public final String getDescription2() {
            return this.description2;
        }

        public final String getLanguageType() {
            return this.languageType;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setDescription(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.description = str;
        }

        public final void setDescription1(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.description1 = str;
        }

        public final void setDescription2(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.description2 = str;
        }

        public final void setLanguageType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.languageType = str;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("WatermarkTitle(title='");
            sb.append(this.title);
            sb.append("', description='");
            sb.append(this.description);
            sb.append("', description1='");
            sb.append(this.description1);
            sb.append("', description2='");
            sb.append(this.description2);
            sb.append("', languageType='");
            return vdo.a(sb, this.languageType, "')");
        }
    }

    private final List<Pair<String, String>> getAllBuiltInStyles(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Companion companion = Companion;
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) Companion.getBuiltInHasselStyles$default(companion, false, 1, null), (Iterable) companion.getBuiltInTextStyles()), (Iterable) Companion.getBuiltInPersonalStyles$default(companion, z, z2, z3, z4, z5, false, 32, null)), (Iterable) companion.getBuiltInRestrictStyles()), (Iterable) companion.getBuiltInRealmeBrandStyles(true)), (Iterable) companion.getBuiltInVideoHasselTextStyles()), (Iterable) companion.getBuiltInVideoTextStyles());
    }

    public static /* synthetic */ Pair getBgItemAndIndexByGradientInfo$default(WatermarkMasterStyle watermarkMasterStyle, List list, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = 1;
        }
        return watermarkMasterStyle.getBgItemAndIndexByGradientInfo(list, num);
    }

    private final List<WatermarkElement> getContainerElements() {
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            arrayList.addAll(watermarkBitmap.findContainerElements());
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final boolean getContainsElementIdTextElements$lambda$14$lambda$13(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final List<WatermarkElement> getEditableTextElements() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : getTextElements()) {
            if (((WatermarkElement) obj).getEditable()) {
                arrayList.add(obj);
            }
        }
        return TypeIntrinsics.asMutableList(arrayList);
    }

    private final void getTitlesAndDescWord() {
        boolean z;
        String str;
        p2j p2j = (p2j) CollectionsKt.firstOrNull((List<? extends Object>) n2j.f7416a.e(this.styleId));
        if (p2j != null) {
            t2j.f10193a.getClass();
            String c = t2j.c(p2j.b);
            String c2 = t2j.c(p2j.c);
            String c3 = t2j.c(p2j.d);
            String c4 = t2j.c(p2j.e);
            boolean z2 = false;
            if (c == null || StringsKt.isBlank(c)) {
                z = true;
            } else {
                z = false;
            }
            if (Boolean.valueOf(!z).booleanValue()) {
                str = c;
            } else {
                str = null;
            }
            if (str == null) {
                str = this.title;
            }
            this.title = str;
            if (c == null || StringsKt.isBlank(c)) {
                z2 = true;
            }
            if (!(!z2)) {
                c = null;
            }
            if (c != null) {
                this.title = c;
                this.description = c2;
                this.descr1 = c3;
                this.descr2 = c4;
            }
        }
    }

    private final boolean isFrameLayout() {
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            Integer layout = watermarkBitmap.getLayout();
            if (layout != null && layout.intValue() == 1) {
                return true;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            List<WatermarkElement> elements = watermarkBitmap.getElements();
            if (elements != null) {
                traverseElements(elements, new Function1<WatermarkElement, Unit>(booleanRef) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isFrameLayout$1$1$1
                    final /* synthetic */ Ref.BooleanRef $foundFrameLayout;

                    {
                        this.$foundFrameLayout = r1;
                    }

                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(WatermarkElement watermarkElement) {
                        invoke(watermarkElement);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(WatermarkElement watermarkElement) {
                        Intrinsics.checkNotNullParameter(watermarkElement, "element");
                        Integer innerLayout = watermarkElement.getInnerLayout();
                        if (innerLayout != null && innerLayout.intValue() == 1) {
                            this.$foundFrameLayout.element = true;
                        }
                    }
                });
            }
            if (booleanRef.element) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean isIpuSupportFeature$default(WatermarkMasterStyle watermarkMasterStyle, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return watermarkMasterStyle.isIpuSupportFeature(z);
    }

    private final boolean isUrlDownloadComplete(String str) {
        f3j m;
        if (str == null || (m = h2j.m(h2j.f4894a, str)) == null || !new st7(m.f).b.exists()) {
            return false;
        }
        return true;
    }

    private final void removeXpanFieldsRecursively(JsonObject jsonObject) {
        for (String str : WatermarkMasterStyleKt.access$getXPAN_STYLE_FIELDS()) {
            jsonObject.remove(str);
        }
        Set<Map.Entry<String, JsonElement>> entrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "entrySet(...)");
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            JsonElement jsonElement = (JsonElement) ((Map.Entry) it.next()).getValue();
            if (jsonElement.isJsonObject()) {
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                removeXpanFieldsRecursively(asJsonObject);
            } else if (jsonElement.isJsonArray()) {
                JsonArray asJsonArray = jsonElement.getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                for (JsonElement jsonElement2 : asJsonArray) {
                    if (jsonElement2 != null && jsonElement2.isJsonObject()) {
                        JsonObject asJsonObject2 = jsonElement2.getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                        removeXpanFieldsRecursively(asJsonObject2);
                    }
                }
            }
        }
    }

    private final void traverseElements(List<WatermarkElement> list, Function1<? super WatermarkElement, Unit> function1) {
        for (WatermarkElement watermarkElement : list) {
            function1.invoke(watermarkElement);
            List<WatermarkElement> elements = watermarkElement.getElements();
            if (elements != null) {
                traverseElements(elements, function1);
            }
        }
    }

    public static /* synthetic */ void updateStyleDefaultGreeting$default(WatermarkMasterStyle watermarkMasterStyle, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        watermarkMasterStyle.updateStyleDefaultGreeting(z);
    }

    public final void createBackgroundIfNull() {
        if (this.background == null) {
            this.background = new Background();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final WatermarkMasterStyle deepCopy() {
        Gson gson = new Gson();
        Object fromJson = gson.fromJson(gson.toJson(this), (Class<Object>) WatermarkMasterStyle.class);
        Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
        return (WatermarkMasterStyle) fromJson;
    }

    public final t90 exportExtInfo() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer bitmapSourceType;
        Integer textSource;
        p90 p90 = new p90();
        Background background = this.background;
        if (background != null) {
            p90.f8388a = (short) Integer.valueOf(background.getBackgroundType()).intValue();
        }
        Background background2 = this.background;
        if (background2 != null) {
            str = background2.getColor();
        } else {
            str = null;
        }
        String valueOf = String.valueOf(str);
        Intrinsics.checkNotNullParameter(valueOf, "<set-?>");
        p90.b = valueOf;
        Background background3 = this.background;
        if (background3 != null) {
            str2 = background3.getBackgroundPath();
        } else {
            str2 = null;
        }
        String valueOf2 = String.valueOf(str2);
        Intrinsics.checkNotNullParameter(valueOf2, "<set-?>");
        p90.c = valueOf2;
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            List plus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) watermarkBitmap.findSpecificTypeElements("text"), (Iterable) watermarkBitmap.findSpecificTypeElements("image")), (Iterable) watermarkBitmap.findGroupElements()), (Iterable) watermarkBitmap.findSpecificTypeElements("shape"));
            ArrayList arrayList2 = new ArrayList();
            Iterator it = plus.iterator();
            while (true) {
                short s = 0;
                if (!it.hasNext()) {
                    break;
                }
                WatermarkElement watermarkElement = (WatermarkElement) it.next();
                s90.a aVar = new s90.a();
                aVar.f9804a = watermarkElement.getId();
                WatermarkElement.ElementContent content = watermarkElement.getContent();
                if (!(content == null || (textSource = content.getTextSource()) == null)) {
                    aVar.b = (short) textSource.intValue();
                }
                WatermarkElement.ElementContent content2 = watermarkElement.getContent();
                if (content2 == null || (str3 = content2.getContent()) == null) {
                    str3 = "";
                }
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                aVar.c = str3;
                WatermarkElement.ElementContent content3 = watermarkElement.getContent();
                if (content3 == null || (str4 = content3.getAiContent()) == null) {
                    str4 = "";
                }
                Intrinsics.checkNotNullParameter(str4, "<set-?>");
                aVar.d = str4;
                WatermarkElement.ElementContent content4 = watermarkElement.getContent();
                if (content4 == null || (str5 = content4.getBitmapResName()) == null) {
                    str5 = "";
                }
                Intrinsics.checkNotNullParameter(str5, "<set-?>");
                aVar.e = str5;
                WatermarkElement.ElementContent content5 = watermarkElement.getContent();
                if (!(content5 == null || (bitmapSourceType = content5.getBitmapSourceType()) == null)) {
                    s = (short) bitmapSourceType.intValue();
                }
                aVar.f = s;
                WatermarkElement.ElementContent content6 = watermarkElement.getContent();
                if (content6 == null || (str6 = content6.getBitmap()) == null) {
                    str6 = "";
                }
                Intrinsics.checkNotNullParameter(str6, "<set-?>");
                aVar.g = str6;
                aVar.h = watermarkElement.getVisible();
                arrayList2.add(new s90(aVar));
            }
            q90.a aVar2 = new q90.a();
            aVar2.f8867a = arrayList2.size();
            aVar2.b = arrayList2;
            RectF rectF = new RectF();
            Intrinsics.checkNotNullParameter(rectF, "<set-?>");
            aVar2.c = rectF;
            aVar2.d = 0;
            aVar2.e = null;
            aVar2.f = 0;
            aVar2.g = null;
            if (watermarkBitmap.getComposite() == null || watermarkBitmap.getDirection() != 4) {
                r90 r90 = new r90(-1, -1);
                Intrinsics.checkNotNullParameter(r90, "<set-?>");
                aVar2.h = r90;
            } else {
                WatermarkBitmap.Composite composite = watermarkBitmap.getComposite();
                if (composite != null) {
                    r90 r902 = new r90((short) composite.getTextSize(), (short) composite.getPosition());
                    Intrinsics.checkNotNullParameter(r902, "<set-?>");
                    aVar2.h = r902;
                }
            }
            arrayList.add(new q90(aVar2));
        }
        t90.a aVar3 = t90.h;
        Intrinsics.checkNotNullParameter("", "bgColor");
        Intrinsics.checkNotNullParameter("", MasterWatermarkJsonReader.Background.BACKGROUND_PATH);
        RectF rectF2 = new RectF();
        String str7 = this.styleId;
        Intrinsics.checkNotNullParameter(str7, "<set-?>");
        Intrinsics.checkNotNullParameter(p90, "<set-?>");
        return new t90(1.0f, str7, p90, (short) arrayList.size(), arrayList, rectF2, null);
    }

    public final WatermarkStyleUserConfig exportWatermarkStyleUserConfig() {
        Integer num;
        Integer num2;
        int i;
        String str;
        String str2;
        String str3;
        String aiContent;
        Integer textSource;
        String str4;
        int i2;
        String str5;
        WatermarkStyleUserConfig watermarkStyleUserConfig = new WatermarkStyleUserConfig();
        watermarkStyleUserConfig.setStyleId(this.styleId);
        WatermarkBitmap gradientColorsBitmap = getGradientColorsBitmap();
        Background background = this.background;
        if (background != null || gradientColorsBitmap == null) {
            if (background != null) {
                str4 = background.getBackgroundPath();
            } else {
                str4 = null;
            }
            watermarkStyleUserConfig.setBackgroundPath(str4);
            Background background2 = this.background;
            if (background2 != null) {
                i2 = background2.getBackgroundType();
            } else {
                i2 = 0;
            }
            watermarkStyleUserConfig.setBackgroundType(i2);
            Background background3 = this.background;
            if (background3 != null) {
                str5 = background3.getColor();
            } else {
                str5 = null;
            }
            watermarkStyleUserConfig.setBackgroundColor(str5);
        } else {
            watermarkStyleUserConfig.setBackgroundType(4);
            watermarkStyleUserConfig.setBackgroundPath("[\"" + CollectionsKt___CollectionsKt.joinToString$default(gradientColorsBitmap.getColors(), "\",\"", null, null, 0, null, null, 62, null) + "\"];" + gradientColorsBitmap.getOrientation());
        }
        watermarkStyleUserConfig.setBitmapUserConfigs(new ArrayList());
        if (this.bitmaps.isEmpty()) {
            return watermarkStyleUserConfig;
        }
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            WatermarkBitmapUserConfig watermarkBitmapUserConfig = new WatermarkBitmapUserConfig();
            watermarkBitmapUserConfig.setDirection(watermarkBitmap.getDirection());
            WatermarkCompositeUserConfig watermarkCompositeUserConfig = new WatermarkCompositeUserConfig();
            WatermarkBitmap.Composite composite = watermarkBitmap.getComposite();
            if (composite != null) {
                num = Integer.valueOf(composite.getTextSize());
            } else {
                num = null;
            }
            watermarkCompositeUserConfig.setTextSize(num);
            WatermarkBitmap.Composite composite2 = watermarkBitmap.getComposite();
            if (composite2 != null) {
                num2 = Integer.valueOf(composite2.getPosition());
            } else {
                num2 = null;
            }
            watermarkCompositeUserConfig.setTextPosition(num2);
            watermarkBitmapUserConfig.setOverlayCompositeUserConfig(watermarkCompositeUserConfig);
            List<WatermarkElement> plus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) watermarkBitmap.findSpecificTypeElements("text"), (Iterable) watermarkBitmap.findSpecificTypeElements("image")), (Iterable) watermarkBitmap.findGroupElements());
            ArrayList arrayList2 = new ArrayList();
            for (WatermarkElement watermarkElement : plus) {
                WatermarkElementUserConfig watermarkElementUserConfig = new WatermarkElementUserConfig();
                watermarkElementUserConfig.setId(watermarkElement.getId());
                WatermarkElement.ElementContent content = watermarkElement.getContent();
                if (content == null || (textSource = content.getTextSource()) == null) {
                    i = 0;
                } else {
                    i = textSource.intValue();
                }
                watermarkElementUserConfig.setTextSource(i);
                WatermarkElement.ElementContent content2 = watermarkElement.getContent();
                String str6 = "";
                if (content2 == null || (str = content2.getContent()) == null) {
                    str = str6;
                }
                watermarkElementUserConfig.setContent(str);
                WatermarkElement.ElementContent content3 = watermarkElement.getContent();
                if (!(content3 == null || (aiContent = content3.getAiContent()) == null)) {
                    str6 = aiContent;
                }
                watermarkElementUserConfig.setAiContent(str6);
                WatermarkElement.ElementContent content4 = watermarkElement.getContent();
                if (content4 != null) {
                    str2 = content4.getBitmap();
                } else {
                    str2 = null;
                }
                watermarkElementUserConfig.setBitmap(str2);
                WatermarkElement.ElementContent content5 = watermarkElement.getContent();
                if (content5 != null) {
                    str3 = content5.getBitmapResName();
                } else {
                    str3 = null;
                }
                watermarkElementUserConfig.setBitmapResName(str3);
                watermarkElementUserConfig.setVisible(watermarkElement.getVisible());
                arrayList2.add(watermarkElementUserConfig);
            }
            watermarkBitmapUserConfig.setElements(new ArrayList());
            List<WatermarkElementUserConfig> elements = watermarkBitmapUserConfig.getElements();
            if (elements != null) {
                elements.addAll(arrayList2);
            }
            arrayList.add(watermarkBitmapUserConfig);
        }
        watermarkStyleUserConfig.setBitmapUserConfigs(new ArrayList());
        List<WatermarkBitmapUserConfig> bitmapUserConfigs = watermarkStyleUserConfig.getBitmapUserConfigs();
        if (bitmapUserConfigs != null) {
            bitmapUserConfigs.addAll(arrayList);
        }
        return watermarkStyleUserConfig;
    }

    public final WatermarkBitmap findBitmapByDirection(int i) {
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            if (watermarkBitmap.getDirection() == i) {
                return watermarkBitmap;
            }
        }
        return null;
    }

    public final WatermarkElement findElementById(int i) {
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            WatermarkElement findElementById = watermarkBitmap.findElementById(i);
            if (findElementById != null) {
                return findElementById;
            }
            kg8.G(3, TAG, "[findElementById] not found");
        }
        return null;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final int getBaseImageSize() {
        return this.baseImageSize;
    }

    public final Pair<SupportBackground, Integer> getBgItemAndIndexByGradientInfo(List<String> list, Integer num) {
        if (list == null) {
            return null;
        }
        int i = 0;
        for (Object obj : this.supportBg) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SupportBackground supportBackground = (SupportBackground) obj;
            if (supportBackground.isColorsMatched(list, num)) {
                return TuplesKt.to(supportBackground, Integer.valueOf(i));
            }
            i = i2;
        }
        return null;
    }

    public final List<WatermarkBitmap> getBitmaps() {
        return this.bitmaps;
    }

    public final Thumbnail getCameraThumbnail() {
        return this.cameraThumbnail;
    }

    public final List<WatermarkElement> getContainsElementIdTextElements(int i) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : watermarkBitmap.findSpecificTypeElements("text")) {
                if (((WatermarkElement) obj).getAffinityId() != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.stream().anyMatch(new pll(new Function1<WatermarkElement, Boolean>(i) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$getContainsElementIdTextElements$1$1
                final /* synthetic */ int $finalElementId;

                {
                    this.$finalElementId = r1;
                }

                public final Boolean invoke(WatermarkElement watermarkElement) {
                    return Boolean.valueOf(watermarkElement.getId() == this.$finalElementId);
                }
            }, 1))) {
                arrayList.addAll(arrayList2);
            }
        }
        kg8.b(TAG, 3, "getContainsElementIdTextElements textElements:" + arrayList.size());
        if (arrayList.size() < 3) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((WatermarkElement) obj2).getVisible()) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!((WatermarkElement) obj3).getVisible()) {
                arrayList4.add(obj3);
            }
        }
        kg8.b(TAG, 3, "getContainsElementIdTextElements  visibleElements:" + arrayList3.size() + ", hiddenElements:" + arrayList4.size());
        if (arrayList3.size() > arrayList4.size()) {
            return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$getContainsElementIdTextElements$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(!((WatermarkElement) t).getVisible()), Boolean.valueOf(!((WatermarkElement) t2).getVisible()));
                }
            });
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        if (r4 != false) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement getDefaultModelTextElements() {
        /*
            r6 = this;
            java.util.List r6 = r6.getTextElements()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x000f:
            boolean r1 = r6.hasNext()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0052
            java.lang.Object r1 = r6.next()
            r4 = r1
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement r4 = (com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement) r4
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement$ElementContent r5 = r4.getContent()
            if (r5 == 0) goto L_0x0033
            java.lang.Integer r5 = r5.getTextSource()
            if (r5 != 0) goto L_0x002b
            goto L_0x0033
        L_0x002b:
            int r5 = r5.intValue()
            if (r5 != 0) goto L_0x0033
            r5 = r2
            goto L_0x0034
        L_0x0033:
            r5 = r3
        L_0x0034:
            if (r5 == 0) goto L_0x004b
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement$ElementContent r4 = r4.getContent()
            if (r4 == 0) goto L_0x0047
            java.lang.Boolean r4 = r4.isExtendModel()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            goto L_0x0048
        L_0x0047:
            r4 = r3
        L_0x0048:
            if (r4 == 0) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r2 = r3
        L_0x004c:
            if (r2 == 0) goto L_0x000f
            r0.add(r1)
            goto L_0x000f
        L_0x0052:
            boolean r6 = r0.isEmpty()
            r6 = r6 ^ r2
            r1 = 0
            if (r6 == 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r0 = r1
        L_0x005c:
            if (r0 == 0) goto L_0x0065
            java.lang.Object r6 = r0.get(r3)
            r1 = r6
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement r1 = (com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement) r1
        L_0x0065:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.getDefaultModelTextElements():com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement");
    }

    public final String getDescr1() {
        return this.descr1;
    }

    public final String getDescr2() {
        return this.descr2;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<WatermarkElement> getEditableSpaceElements() {
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            arrayList.addAll(watermarkBitmap.findSpecificTypeElements("space"));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((WatermarkElement) obj).getEditable()) {
                arrayList2.add(obj);
            }
        }
        return TypeIntrinsics.asMutableList(arrayList2);
    }

    public final List<WatermarkElement> getElementsFromFirstBitmap() {
        List<WatermarkElement> elements;
        ArrayList arrayList = new ArrayList();
        if ((!this.bitmaps.isEmpty()) && (elements = this.bitmaps.get(0).getElements()) != null) {
            arrayList.addAll(elements);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        if (r4 != false) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement getExtendModelElements() {
        /*
            r6 = this;
            java.util.List r6 = r6.getTextElements()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x000f:
            boolean r1 = r6.hasNext()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0052
            java.lang.Object r1 = r6.next()
            r4 = r1
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement r4 = (com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement) r4
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement$ElementContent r5 = r4.getContent()
            if (r5 == 0) goto L_0x0033
            java.lang.Integer r5 = r5.getTextSource()
            if (r5 != 0) goto L_0x002b
            goto L_0x0033
        L_0x002b:
            int r5 = r5.intValue()
            if (r5 != 0) goto L_0x0033
            r5 = r2
            goto L_0x0034
        L_0x0033:
            r5 = r3
        L_0x0034:
            if (r5 == 0) goto L_0x004b
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement$ElementContent r4 = r4.getContent()
            if (r4 == 0) goto L_0x0047
            java.lang.Boolean r4 = r4.isExtendModel()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            goto L_0x0048
        L_0x0047:
            r4 = r3
        L_0x0048:
            if (r4 == 0) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r2 = r3
        L_0x004c:
            if (r2 == 0) goto L_0x000f
            r0.add(r1)
            goto L_0x000f
        L_0x0052:
            boolean r6 = r0.isEmpty()
            r6 = r6 ^ r2
            r1 = 0
            if (r6 == 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r0 = r1
        L_0x005c:
            if (r0 == 0) goto L_0x0065
            java.lang.Object r6 = r0.get(r3)
            r1 = r6
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement r1 = (com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement) r1
        L_0x0065:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.getExtendModelElements():com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement");
    }

    public final WatermarkElement getFilterTextElements() {
        Integer textSource;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = getTextElements().iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            WatermarkElement.ElementContent content = ((WatermarkElement) next).getContent();
            if (content == null || (textSource = content.getTextSource()) == null || textSource.intValue() != 7) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            return (WatermarkElement) arrayList.get(0);
        }
        return null;
    }

    public final WatermarkElement getFirstModelTextElements() {
        Integer textSource;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = getTextElements().iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            WatermarkElement.ElementContent content = ((WatermarkElement) next).getContent();
            if (content == null || (textSource = content.getTextSource()) == null || textSource.intValue() != 0) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            return (WatermarkElement) arrayList.get(0);
        }
        return null;
    }

    public final List<WatermarkElement> getFontUrlElements() {
        String str;
        ArrayList arrayList = new ArrayList();
        for (WatermarkElement watermarkElement : getTextElements()) {
            WatermarkElement.ElementPaint paint = watermarkElement.getPaint();
            boolean z = false;
            if (paint != null && paint.getFontType() == 2) {
                z = true;
            }
            if (z) {
                WatermarkElement.ElementPaint paint2 = watermarkElement.getPaint();
                if (paint2 != null) {
                    str = paint2.getFont();
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(watermarkElement);
                }
            }
        }
        return arrayList;
    }

    public final FrameSize getFrameSize() {
        return this.size;
    }

    public final WatermarkBitmap getGradientColorsBitmap() {
        Object obj;
        boolean z;
        Iterator<T> it = this.bitmaps.iterator();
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
        return (WatermarkBitmap) obj;
    }

    public final List<String> getGreetings() {
        return this.greetings;
    }

    public final List<WatermarkElement> getImageElements() {
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            arrayList.addAll(watermarkBitmap.findSpecificTypeElements("image"));
        }
        return arrayList;
    }

    public final List<WatermarkElement> getImageFilePathElements() {
        String str;
        Integer bitmapSourceType;
        ArrayList arrayList = new ArrayList();
        for (WatermarkElement watermarkElement : getImageElements()) {
            WatermarkElement.ElementContent content = watermarkElement.getContent();
            if (content != null) {
                str = content.getBitmap();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                WatermarkElement.ElementContent content2 = watermarkElement.getContent();
                boolean z = false;
                if (!(content2 == null || (bitmapSourceType = content2.getBitmapSourceType()) == null || bitmapSourceType.intValue() != 1)) {
                    z = true;
                }
                if (z) {
                    arrayList.add(watermarkElement);
                }
            }
        }
        return arrayList;
    }

    public final List<WatermarkElement> getImageUrlElements() {
        String str;
        Integer bitmapSourceType;
        ArrayList arrayList = new ArrayList();
        for (WatermarkElement watermarkElement : getImageElements()) {
            WatermarkElement.ElementContent content = watermarkElement.getContent();
            if (content != null) {
                str = content.getBitmap();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                WatermarkElement.ElementContent content2 = watermarkElement.getContent();
                boolean z = false;
                if (!(content2 == null || (bitmapSourceType = content2.getBitmapSourceType()) == null || bitmapSourceType.intValue() != 2)) {
                    z = true;
                }
                if (z && watermarkElement.getVisible()) {
                    arrayList.add(watermarkElement);
                }
            }
        }
        return arrayList;
    }

    public final Thumbnail getLargeThumbnail() {
        return this.largeThumbnail;
    }

    public final WatermarkElement getLogoElements() {
        List<WatermarkElement> imageElements = getImageElements();
        if (!(!imageElements.isEmpty())) {
            imageElements = null;
        }
        if (imageElements != null) {
            return imageElements.get(0);
        }
        return null;
    }

    public final List<WatermarkElement> getMergedEditableTextElements() {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList<WatermarkElement> arrayList2 = new ArrayList();
        Iterator<T> it = getContainerElements().iterator();
        while (true) {
            boolean z3 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            WatermarkElement watermarkElement = (WatermarkElement) next;
            if (!Intrinsics.areEqual(watermarkElement.getAsGroup(), Boolean.TRUE) || !watermarkElement.getEditable()) {
                z3 = false;
            }
            if (z3) {
                arrayList2.add(next);
            }
        }
        for (WatermarkElement watermarkElement2 : arrayList2) {
            Integer replaceId = watermarkElement2.getReplaceId();
            if (replaceId != null) {
                WatermarkElement findElementById = findElementById(replaceId.intValue());
                if (watermarkElement2.getVisible()) {
                    arrayList.add(watermarkElement2);
                } else {
                    if (findElementById == null || !findElementById.getVisible()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        arrayList.add(findElementById);
                    } else if (findElementById != null) {
                        arrayList.add(findElementById);
                    }
                }
            }
        }
        for (WatermarkElement watermarkElement3 : getEditableTextElements()) {
            Integer replaceId2 = watermarkElement3.getReplaceId();
            if (replaceId2 == null || replaceId2.intValue() < 0) {
                arrayList.add(watermarkElement3);
            } else {
                WatermarkElement findElementById2 = findElementById(replaceId2.intValue());
                if (!watermarkElement3.getVisible() || arrayList.contains(watermarkElement3)) {
                    if (findElementById2 == null || !findElementById2.getVisible()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        if (!arrayList.contains(watermarkElement3)) {
                            arrayList.add(watermarkElement3);
                        }
                    } else if (!arrayList.contains(findElementById2)) {
                        arrayList.add(findElementById2);
                    }
                } else {
                    arrayList.add(watermarkElement3);
                }
            }
        }
        return arrayList;
    }

    public final String getOfflineTime() {
        return this.offlineTime;
    }

    public final Thumbnail getPreviewImage() {
        return this.previewImage;
    }

    public final String getPublishTime() {
        return this.publishTime;
    }

    public final List<WatermarkElement> getShapeElements() {
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            arrayList.addAll(watermarkBitmap.findSpecificTypeElements("shape"));
        }
        return arrayList;
    }

    public final String getStyleId() {
        return this.styleId;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final StyleLogo getStyleLogoByBitmapResName(String str) {
        StyleLogo styleLogo;
        Intrinsics.checkNotNullParameter(str, "themeLogoResName");
        Iterator<T> it = this.supportLogos.iterator();
        while (true) {
            styleLogo = null;
            if (!it.hasNext()) {
                break;
            }
            StyleLogo styleLogo2 = (StyleLogo) it.next();
            if (Intrinsics.areEqual(styleLogo2.getBitmapResName(), str)) {
                return styleLogo2;
            }
            List<StyleLogo> themeLogos = styleLogo2.getThemeLogos();
            if (themeLogos != null) {
                Iterator<T> it2 = themeLogos.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((StyleLogo) next).getBitmapResName(), str)) {
                        styleLogo = next;
                        break;
                    }
                }
                styleLogo = styleLogo;
                if (styleLogo != null) {
                    if (styleLogo.getTitleId() == null) {
                        styleLogo.setTitleId(styleLogo2.getTitleId());
                    }
                }
            }
        }
        return styleLogo;
    }

    public final List<SupportBackground> getSupportBg() {
        return this.supportBg;
    }

    public final List<StyleLogo> getSupportLogos() {
        return this.supportLogos;
    }

    public final List<WatermarkElement> getTextElements() {
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            arrayList.addAll(watermarkBitmap.findSpecificTypeElements("text"));
        }
        return arrayList;
    }

    public final Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final HashMap<String, WatermarkTitle> getTitlesMap() {
        return this.titlesMap;
    }

    public final List<WatermarkElement> getVaryGravityElements() {
        ArrayList arrayList = new ArrayList();
        for (WatermarkBitmap watermarkBitmap : this.bitmaps) {
            arrayList.addAll(watermarkBitmap.findVaryGravityElements());
        }
        return arrayList;
    }

    public final Boolean isBgUseP3GradientColors() {
        WatermarkBitmap gradientColorsBitmap = getGradientColorsBitmap();
        if (gradientColorsBitmap == null) {
            return null;
        }
        List<String> colors = gradientColorsBitmap.getColors();
        if (Intrinsics.areEqual(colors, gradientColorsBitmap.getColorsP3())) {
            return Boolean.TRUE;
        }
        if (Intrinsics.areEqual(colors, gradientColorsBitmap.getColorsNormal())) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final boolean isFrameAndOverlayWatermark() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.bitmaps.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            if (((WatermarkBitmap) it.next()).getDirection() != 4) {
                z = false;
            }
            arrayList.add(Boolean.valueOf(z));
        }
        Boolean bool = Boolean.TRUE;
        if (!arrayList.contains(bool) || Collections.frequency(arrayList, bool) == arrayList.size()) {
            return false;
        }
        return true;
    }

    public final boolean isIpuSupportFeature(boolean z) {
        if ((!z || ((Number) atn.b.getValue()).intValue() >= 3) && this.version <= 3) {
            return true;
        }
        return false;
    }

    public final Boolean isNeedShootingInfo() {
        return this.isNeedShootingInfo;
    }

    public final boolean isOnlyFrameWatermark() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.bitmaps.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                return !arrayList.contains(Boolean.TRUE);
            }
            if (((WatermarkBitmap) it.next()).getDirection() != 4) {
                z = false;
            }
            arrayList.add(Boolean.valueOf(z));
        }
    }

    public final boolean isOnlyOverlay() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.bitmaps.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            if (((WatermarkBitmap) it.next()).getDirection() != 4) {
                z = false;
            }
            arrayList.add(Boolean.valueOf(z));
        }
        if (Collections.frequency(arrayList, Boolean.TRUE) == arrayList.size()) {
            return true;
        }
        return false;
    }

    public final boolean isRestrictStyleDownloadComplete() {
        boolean z;
        Background background = this.background;
        if (background != null) {
            if (background.getBackgroundType() != 3 || TextUtils.isEmpty(background.getBackgroundPath())) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                background = null;
            }
            if (background != null) {
                return false;
            }
        }
        for (SupportBackground supportBackground : this.supportBg) {
            Integer backgroundType = supportBackground.getBackgroundType();
            if (backgroundType != null && backgroundType.intValue() == 3 && !isUrlDownloadComplete(supportBackground.getBackgroundPath())) {
                return false;
            }
        }
        for (StyleLogo styleLogo : this.supportLogos) {
            if (!isUrlDownloadComplete(styleLogo.getBitmap())) {
                return false;
            }
            List<StyleLogo> themeLogos = styleLogo.getThemeLogos();
            if (themeLogos != null) {
                for (StyleLogo styleLogo2 : themeLogos) {
                    if (!isUrlDownloadComplete(styleLogo2.getBitmap())) {
                        return false;
                    }
                }
                continue;
            }
        }
        return getImageUrlElements().isEmpty();
    }

    public final boolean isStyleAvailable(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Iterator<T> it = getAllBuiltInStyles(z, z2, z3, z4, z5).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Pair) it.next()).getFirst(), this.styleId)) {
                return true;
            }
        }
        if (!Companion.isRemoteRestrictStyle(this.styleId)) {
            return false;
        }
        return isRestrictStyleDownloadComplete();
    }

    public final Boolean isSupportCameraShoot() {
        return this.isSupportCameraShoot;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isSupportP3ColorGamut(boolean r8) {
        /*
            r7 = this;
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isSupportP3ColorGamut$1 r0 = new com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isSupportP3ColorGamut$1
            r0.<init>(r8)
            java.lang.String r1 = "WatermarkMasterStyle"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            r0 = 0
            if (r8 != 0) goto L_0x000f
            return r0
        L_0x000f:
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkBitmap r8 = r7.getGradientColorsBitmap()
            r3 = 1
            if (r8 == 0) goto L_0x001f
            java.util.List r8 = r8.getColorsP3()
            if (r8 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r8 = r0
            goto L_0x0020
        L_0x001f:
            r8 = r3
        L_0x0020:
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$Background r4 = r7.background
            r5 = 0
            if (r4 == 0) goto L_0x0041
            if (r4 == 0) goto L_0x002f
            int r4 = r4.getBackgroundType()
            if (r4 != 0) goto L_0x002f
            r4 = r3
            goto L_0x0030
        L_0x002f:
            r4 = r0
        L_0x0030:
            if (r4 == 0) goto L_0x0041
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$Background r4 = r7.background
            if (r4 == 0) goto L_0x003b
            java.lang.String r4 = r4.getColorP3()
            goto L_0x003c
        L_0x003b:
            r4 = r5
        L_0x003c:
            if (r4 == 0) goto L_0x003f
            goto L_0x0041
        L_0x003f:
            r4 = r0
            goto L_0x0042
        L_0x0041:
            r4 = r3
        L_0x0042:
            java.util.List r7 = r7.getTextElements()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r6 = r7 instanceof java.util.Collection
            if (r6 == 0) goto L_0x0057
            r6 = r7
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0057
        L_0x0055:
            r7 = r3
            goto L_0x007b
        L_0x0057:
            java.util.Iterator r7 = r7.iterator()
        L_0x005b:
            boolean r6 = r7.hasNext()
            if (r6 == 0) goto L_0x0055
            java.lang.Object r6 = r7.next()
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement r6 = (com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement) r6
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement$ElementPaint r6 = r6.getPaint()
            if (r6 == 0) goto L_0x0072
            java.util.List r6 = r6.getColorsP3()
            goto L_0x0073
        L_0x0072:
            r6 = r5
        L_0x0073:
            if (r6 == 0) goto L_0x0077
            r6 = r3
            goto L_0x0078
        L_0x0077:
            r6 = r0
        L_0x0078:
            if (r6 != 0) goto L_0x005b
            r7 = r0
        L_0x007b:
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isSupportP3ColorGamut$2 r5 = new com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isSupportP3ColorGamut$2
            r5.<init>(r8, r4, r7)
            com.oplus.aiunit.vision.kg8.c(r1, r2, r5)
            if (r8 == 0) goto L_0x008a
            if (r4 == 0) goto L_0x008a
            if (r7 == 0) goto L_0x008a
            r0 = r3
        L_0x008a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.isSupportP3ColorGamut(boolean):boolean");
    }

    public final boolean isWithinTheValidTime(Date date) {
        String str = this.publishTime;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (str == null) {
            kg8.c(TAG, 3, new Function0<String>(this) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isWithinTheValidTime$startTime$2$1
                final /* synthetic */ WatermarkMasterStyle $this_run;

                {
                    this.$this_run = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[isWithinTheValidTime] styleId: " + this.$this_run.getStyleId() + ", publishTime is empty";
                }
            });
            return true;
        }
        String str2 = this.offlineTime;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            kg8.c(TAG, 3, new Function0<String>(this) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isWithinTheValidTime$endTime$2$1
                final /* synthetic */ WatermarkMasterStyle $this_run;

                {
                    this.$this_run = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[isWithinTheValidTime] styleId: " + this.$this_run.getStyleId() + ", offlineTime is empty";
                }
            });
            return true;
        } else if (date == null) {
            kg8.c(TAG, 3, new Function0<String>(this) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isWithinTheValidTime$1
                final /* synthetic */ WatermarkMasterStyle this$0;

                {
                    this.this$0 = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[isWithinTheValidTime] styleId: " + this.this$0.getStyleId() + ", date is empty";
                }
            });
            return false;
        } else {
            DateFormat d = uam.d("yyyy-MM-dd", null);
            Date parse = d.parse(str);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            Date b = cj0.b(parse);
            Date parse2 = d.parse(str2);
            Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
            Date b2 = cj0.b(parse2);
            kg8.x(TAG, 3, new Function0<String>(b, b2) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isWithinTheValidTime$2
                final /* synthetic */ Date $endDate;
                final /* synthetic */ Date $startDate;

                {
                    this.$startDate = r1;
                    this.$endDate = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "startDate " + this.$startDate + ", endDate " + this.$endDate;
                }
            });
            kg8.c(TAG, 3, new Function0<String>(this, date, str, str2) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$isWithinTheValidTime$3
                final /* synthetic */ Date $date;
                final /* synthetic */ String $endTime;
                final /* synthetic */ String $startTime;
                final /* synthetic */ WatermarkMasterStyle this$0;

                {
                    this.this$0 = r1;
                    this.$date = r2;
                    this.$startTime = r3;
                    this.$endTime = r4;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[isWithinTheValidTime] styleId: ");
                    sb.append(this.this$0.getStyleId());
                    sb.append(", date: ");
                    sb.append(this.$date);
                    sb.append(", timeInterval: [");
                    sb.append(this.$startTime);
                    sb.append(", ");
                    return q15.a(sb, this.$endTime, ']');
                }
            });
            if (date.before(b) || date.after(b2)) {
                return false;
            }
            return true;
        }
    }

    public final WatermarkMasterStyle jsonStringToWatermarkMasterStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "jsonString");
        Object fromJson = new Gson().fromJson(str, (Class<Object>) WatermarkMasterStyle.class);
        Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
        return (WatermarkMasterStyle) fromJson;
    }

    public final void setBackground(Background background) {
        this.background = background;
    }

    public final void setBitmaps(List<WatermarkBitmap> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bitmaps = list;
    }

    public final void setCameraThumbnail(Thumbnail thumbnail) {
        this.cameraThumbnail = thumbnail;
    }

    public final void setDescr1(String str) {
        this.descr1 = str;
    }

    public final void setDescr2(String str) {
        this.descr2 = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setGreetings(List<String> list) {
        this.greetings = list;
    }

    public final void setLargeThumbnail(Thumbnail thumbnail) {
        this.largeThumbnail = thumbnail;
    }

    public final void setNeedShootingInfo(Boolean bool) {
        this.isNeedShootingInfo = bool;
    }

    public final void setOfflineTime(String str) {
        this.offlineTime = str;
    }

    public final void setPreviewImage(Thumbnail thumbnail) {
        this.previewImage = thumbnail;
    }

    public final void setPublishTime(String str) {
        this.publishTime = str;
    }

    public final void setStyleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.styleId = str;
    }

    public final void setSupportBg(List<SupportBackground> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.supportBg = list;
    }

    public final void setSupportCameraShoot(Boolean bool) {
        this.isSupportCameraShoot = bool;
    }

    public final void setSupportLogos(List<StyleLogo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.supportLogos = list;
    }

    public final void setThumbnail(Thumbnail thumbnail) {
        this.thumbnail = thumbnail;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitlesMap(HashMap<String, WatermarkTitle> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.titlesMap = hashMap;
    }

    public final JSONObject toJsonObject() {
        String str;
        Object obj;
        Gson create = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(new TypeToken<HashMap<String, String>>() { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$toJsonObject$gson$1
        }.getType(), new JsonMapDeserializer()).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        if (!Companion.isHasselXPANFrame(this.styleId)) {
            JsonElement jsonTree = create.toJsonTree(this);
            if (jsonTree.isJsonObject()) {
                try {
                    Result.Companion companion = Result.Companion;
                    JsonObject asJsonObject = jsonTree.getAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                    removeXpanFieldsRecursively(asJsonObject);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r3 = Result.m102exceptionOrNullimpl(obj);
                if (r3 != null) {
                    kg8.s(TAG, 3, null, new Function0<String>(r3) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$toJsonObject$styleString$2$1
                        final /* synthetic */ Throwable $it;

                        {
                            this.$it = r1;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return hb5.b(this.$it, new StringBuilder("[removeXpanFieldsRecursively] error: "));
                        }
                    }, 4);
                }
                create.toJson(this);
                Result.m105isFailureimpl(obj);
            } else {
                create.toJson(this);
            }
            str = jsonTree.toString();
        } else {
            str = create.toJson(this);
        }
        return new JSONObject(str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkMasterStyle(styleId='");
        sb.append(this.styleId);
        sb.append("', baseImageSize=");
        sb.append(this.baseImageSize);
        sb.append(", imageOffset=");
        sb.append(this.imageOffset);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", cityCode=");
        sb.append(this.cityCode);
        sb.append(", countryCode=");
        sb.append(this.countryCode);
        sb.append(", publishTime=");
        sb.append(this.publishTime);
        sb.append(", offlineTime=");
        sb.append(this.offlineTime);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", thumbnail=");
        sb.append(this.thumbnail);
        sb.append(", largeThumbnail=");
        sb.append(this.largeThumbnail);
        sb.append(", cameraThumbnail=");
        sb.append(this.cameraThumbnail);
        sb.append(", bitmaps=");
        sb.append(this.bitmaps);
        sb.append(", greetings=");
        sb.append(this.greetings);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", titles=");
        sb.append(this.titles);
        sb.append(", previewImage = ");
        sb.append(this.previewImage);
        sb.append(", version=");
        return kj1.a(sb, this.version, ')');
    }

    public final void updateStyleDefaultGreeting(boolean z) {
        Integer textSource;
        Unit unit;
        boolean z2;
        for (WatermarkElement watermarkElement : getTextElements()) {
            WatermarkElement.ElementContent content = watermarkElement.getContent();
            if (!(content == null || (textSource = content.getTextSource()) == null || textSource.intValue() != 5)) {
                if (z) {
                    String aiContent = content.getAiContent();
                    if (aiContent == null || StringsKt.isBlank(aiContent)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        continue;
                    }
                }
                z1j z1j = z1j.f12808a;
                String str = this.styleId;
                z1j.getClass();
                s1j b = z1j.b(str);
                if (b != null) {
                    t2j.f10193a.getClass();
                    String c = t2j.c(b.b);
                    if (c != null) {
                        List list = StringsKt__StringsKt.split$default(c, new String[]{"|"}, false, 0, 6, (Object) null);
                        int aiContentIndex = content.getAiContentIndex();
                        if (aiContentIndex >= 0 && list.size() > aiContentIndex) {
                            content.setAiContent((String) list.get(aiContentIndex));
                        } else if (list.size() > 0) {
                            content.setAiContent((String) list.get(0));
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.s(TAG, 3, null, new Function0<String>(b, this) { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$updateStyleDefaultGreeting$1$2$1
                            final /* synthetic */ s1j $greetingEntity;
                            final /* synthetic */ WatermarkMasterStyle $this_run;

                            {
                                this.$greetingEntity = r1;
                                this.$this_run = r2;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final String invoke() {
                                StringBuilder sb = new StringBuilder("[updateStyleDefaultGreeting] not found greeting trans by locale: ");
                                Context context = zt4.f13129a;
                                if (context == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context = null;
                                }
                                sb.append(xxb.a(context).toLanguageTag());
                                sb.append(", textId: ");
                                sb.append(this.$greetingEntity.b);
                                sb.append(", styleId: ");
                                sb.append(this.$this_run.getStyleId());
                                return sb.toString();
                            }
                        }, 4);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final WatermarkMasterStyle updateStyleIfFromCamera(String str) {
        boolean z;
        Integer textSource;
        Integer textSource2;
        Intrinsics.checkNotNullParameter(str, "location");
        WatermarkMasterStyle deepCopy = deepCopy();
        for (WatermarkElement watermarkElement : deepCopy.getTextElements()) {
            WatermarkElement.ElementContent content = watermarkElement.getContent();
            boolean z2 = true;
            if (content == null || (textSource2 = content.getTextSource()) == null || textSource2.intValue() != 4) {
                z = false;
            } else {
                z = true;
            }
            if (!z || !watermarkElement.getVisible()) {
                WatermarkElement.ElementContent content2 = watermarkElement.getContent();
                if (content2 == null || (textSource = content2.getTextSource()) == null || textSource.intValue() != 2) {
                    z2 = false;
                }
                if (z2 && watermarkElement.getVisible()) {
                    StringBuilder sb = new StringBuilder();
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    sb.append(uam.t(System.currentTimeMillis(), context));
                    sb.append(' ');
                    sb.append(str);
                    String sb2 = sb.toString();
                    WatermarkElement.ElementContent content3 = watermarkElement.getContent();
                    if (content3 != null) {
                        content3.setTextSource(6);
                    }
                    WatermarkElement.ElementContent content4 = watermarkElement.getContent();
                    if (content4 != null) {
                        content4.setContent(sb2);
                    }
                }
            } else {
                WatermarkElement.ElementContent content5 = watermarkElement.getContent();
                if (content5 != null) {
                    content5.setTextSource(6);
                }
                WatermarkElement.ElementContent content6 = watermarkElement.getContent();
                if (content6 != null) {
                    content6.setContent(str);
                }
            }
        }
        return deepCopy;
    }

    public final void updateTitleAndDescByLanguageType(Context context) {
        WatermarkTitle watermarkTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.titles.isEmpty()) {
            if (this.titlesMap.isEmpty()) {
                for (WatermarkTitle watermarkTitle2 : this.titles) {
                    this.titlesMap.put(watermarkTitle2.getLanguageType(), watermarkTitle2);
                }
            }
            if (!this.titlesMap.isEmpty()) {
                if (xxb.j(context)) {
                    watermarkTitle = this.titlesMap.get("zh-CN");
                } else if (xxb.e(context)) {
                    watermarkTitle = this.titlesMap.get("zh-TW");
                } else if (xxb.k(context)) {
                    watermarkTitle = this.titlesMap.get("zh-HK");
                } else if (xxb.h(context) || xxb.g(context)) {
                    watermarkTitle = this.titlesMap.get("en-US");
                } else {
                    watermarkTitle = this.titlesMap.get(xxb.a(context).toLanguageTag());
                }
                if (watermarkTitle != null) {
                    this.title = watermarkTitle.getTitle();
                    this.description = watermarkTitle.getDescription();
                    this.descr1 = watermarkTitle.getDescription1();
                    this.descr2 = watermarkTitle.getDescription2();
                    return;
                }
                return;
            }
            return;
        }
        getTitlesAndDescWord();
    }

    public final JSONObject toJsonObject(String str) {
        Intrinsics.checkNotNullParameter(str, "jsonString");
        return new JSONObject(str);
    }

    /* compiled from: WatermarkMasterStyle.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010&\u001a\u00020!2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004J\b\u0010'\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u00020\rX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR\u001a\u0010 \u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Background;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;)V", MasterWatermarkJsonReader.Background.BACKGROUND_PATH, "", "getBackgroundPath", "()Ljava/lang/String;", "setBackgroundPath", "(Ljava/lang/String;)V", "backgroundResName", "getBackgroundResName", "setBackgroundResName", MasterWatermarkJsonReader.Background.BACKGROUND_TYPE, "", "getBackgroundType$annotations", "()V", "getBackgroundType", "()I", "setBackgroundType", "(I)V", "color", "getColor", "setColor", "colorNormal", "getColorNormal", "setColorNormal", "colorP3", "getColorP3", "setColorP3", "md5", "getMd5", "setMd5", MasterWatermarkJsonReader.Background.BACKGROUND_SYNC_BITMAP, "", "getNeedSyncBitmap", "()Z", "setNeedSyncBitmap", "(Z)V", "isColorMatched", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class Background {
        private String backgroundPath;
        private String backgroundResName;
        private int backgroundType;
        private String color;
        private String colorNormal;
        private String colorP3;
        private String md5;
        private boolean needSyncBitmap;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public Background() {
        }

        public final String getBackgroundPath() {
            return this.backgroundPath;
        }

        public final String getBackgroundResName() {
            return this.backgroundResName;
        }

        public final int getBackgroundType() {
            return this.backgroundType;
        }

        public final String getColor() {
            return this.color;
        }

        public final String getColorNormal() {
            return this.colorNormal;
        }

        public final String getColorP3() {
            return this.colorP3;
        }

        public final String getMd5() {
            return this.md5;
        }

        public final boolean getNeedSyncBitmap() {
            return this.needSyncBitmap;
        }

        public final boolean isColorMatched(String str) {
            if (Intrinsics.areEqual(str, this.colorNormal) || Intrinsics.areEqual(str, this.colorP3)) {
                return true;
            }
            return false;
        }

        public final void setBackgroundPath(String str) {
            this.backgroundPath = str;
        }

        public final void setBackgroundResName(String str) {
            this.backgroundResName = str;
        }

        public final void setBackgroundType(int i) {
            this.backgroundType = i;
        }

        public final void setColor(String str) {
            this.color = str;
        }

        public final void setColorNormal(String str) {
            this.colorNormal = str;
        }

        public final void setColorP3(String str) {
            this.colorP3 = str;
        }

        public final void setMd5(String str) {
            this.md5 = str;
        }

        public final void setNeedSyncBitmap(boolean z) {
            this.needSyncBitmap = z;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Background(backgroundType=");
            sb.append(this.backgroundType);
            sb.append(", color=");
            sb.append(this.color);
            sb.append(", colorP3=");
            sb.append(this.colorP3);
            sb.append(", colorNormal=");
            sb.append(this.colorNormal);
            sb.append(", backgroundResName=");
            sb.append(this.backgroundResName);
            sb.append(", backgroundPath=");
            sb.append(this.backgroundPath);
            sb.append(", md5=");
            sb.append(this.md5);
            sb.append(", needSyncBitmap=");
            return lg2.c(sb, this.needSyncBitmap, ')');
        }

        public static /* synthetic */ void getBackgroundType$annotations() {
        }
    }

    /* compiled from: WatermarkMasterStyle.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0016\n\u0002\u0010\u0017\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle$Thumbnail;", "", "(Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;)V", "bitmap", "", "getBitmap", "()Ljava/lang/String;", "setBitmap", "(Ljava/lang/String;)V", MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "getBitmapResName", "setBitmapResName", "md5", "getMd5", "setMd5", "sourceType", "", "getSourceType$annotations", "()V", "getSourceType", "()Ljava/lang/Integer;", "setSourceType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public final class Thumbnail {
        private String bitmap;
        private String bitmapResName;
        private String md5;
        private Integer sourceType;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public Thumbnail() {
        }

        public final String getBitmap() {
            return this.bitmap;
        }

        public final String getBitmapResName() {
            return this.bitmapResName;
        }

        public final String getMd5() {
            return this.md5;
        }

        public final Integer getSourceType() {
            return this.sourceType;
        }

        public final void setBitmap(String str) {
            this.bitmap = str;
        }

        public final void setBitmapResName(String str) {
            this.bitmapResName = str;
        }

        public final void setMd5(String str) {
            this.md5 = str;
        }

        public final void setSourceType(Integer num) {
            this.sourceType = num;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Thumbnail(sourceType=");
            sb.append(this.sourceType);
            sb.append(", bitmap=");
            sb.append(this.bitmap);
            sb.append(", md5=");
            sb.append(this.md5);
            sb.append(", bitmapResName=");
            return q15.a(sb, this.bitmapResName, ')');
        }

        public static /* synthetic */ void getSourceType$annotations() {
        }
    }
}
