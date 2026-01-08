package com.oplus.gallery.videoeditorpage.resource.manager;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.a;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.bv1;
import com.oplus.aiunit.vision.cv1;
import com.oplus.aiunit.vision.cyl;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.g1b;
import com.oplus.aiunit.vision.ghd;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nae;
import com.oplus.aiunit.vision.nd8;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.oqk;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.t03;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.x41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.videoeditorpage.resource.data.CaptionFontResponseBean;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.utlis.NetworkPermissionHelper;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CaptionFontResourceManager.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001SB\u001b\u0012\u0006\u0010P\u001a\u00020D\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\bQ\u0010RJ\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003H\u0016J>\u0010\f\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n0\u0007H\u0016J>\u0010\r\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n0\u0007H\u0016J \u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fH\u0014J \u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fH\u0014J \u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fH\u0014J\u0014\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00070\u0013H\u0016J(\u0010\u001a\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u0017J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0007H\u0002J\u0016\u0010%\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0002J\u0010\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0015H\u0002J\u001e\u0010)\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0002J\u001e\u0010*\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0002J,\u0010/\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\nH\u0002J$\u00100\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\nH\u0002J$\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u001e2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\nH\u0002J$\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e042\u0006\u00103\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001eH\u0002R\u0016\u00107\u001a\u0004\u0018\u0001068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u00109\u001a\u00020\u001e8\u0016XD¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020=8\u0016X\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020\u001e8\u0016XD¢\u0006\f\n\u0004\bB\u0010:\u001a\u0004\bC\u0010<R\u0014\u0010E\u001a\u00020D8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010FRT\u0010I\u001aB\u0012\u0004\u0012\u00020\u001e\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000f0\n0Gj \u0012\u0004\u0012\u00020\u001e\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000f0\n`H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006T"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/CaptionFontResourceManager;", "Lcom/oplus/aiunit/vision/bv1;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;", "Lcom/oplus/aiunit/vision/nae;", "listener", "", "onLoadNetworkList", "", "newItems", "removeItems", "Lkotlin/Pair;", "updatedItems", "onBuiltinListChanged", "onNetworkListChanged", MapController.ITEM_LAYER_TAG, "Lcom/oplus/aiunit/vision/oae;", "onLoadIcon", "onLoadTextTranslate", "onLoadFile", "Lcom/google/gson/reflect/TypeToken;", "getTypeTokenOfListItem", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;", "captionFonts", "Lkotlin/Function1;", "", "fontNameCB", "requestNameFilesForFonts", "migrateBuiltinIcon", "migrateBuiltinTextTranslate", "migrateBuiltinResource", "", "assetPath", "copyFontAssetsToInternalStorage", "Lcom/oplus/gallery/videoeditorpage/resource/data/CaptionFontResponseBean;", "list", "convert", "items", "clearFile", "fontItem", "", "updateFontDisplayName", "downloadFileAsync", "downloadFile", MapBundleKey.MapObjKey.OBJ_URL, "Lcom/oplus/aiunit/vision/tt7;", BusinessConstants.AI_RECALL_RESOURCE_FILE, "fontData", "downloadAndProcessFontNameFile", "processExistingFontNameIniFile", "filePath", "parseFontNameIniFile", "nameId", "", "processIni", "Landroidx/lifecycle/LifecycleCoroutineScope;", "captionScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "builtinConfigPath", "Ljava/lang/String;", "getBuiltinConfigPath", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/cv1;", "resourceStorage", "Lcom/oplus/aiunit/vision/cv1;", "getResourceStorage", "()Lcom/oplus/aiunit/vision/cv1;", "businessKey", "getBusinessKey", "Landroid/content/Context;", "activityContext", "Landroid/content/Context;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "downloadItemTasks", "Ljava/util/HashMap;", "Lcom/oplus/aiunit/vision/cyl;", "textTranslateStorage", "Lcom/oplus/aiunit/vision/cyl;", "fontNameCallback", "Lkotlin/jvm/functions/Function1;", "context", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleCoroutineScope;)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCaptionFontResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionFontResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/CaptionFontResourceManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,537:1\n29#2:538\n81#3:539\n1855#4,2:540\n1855#4,2:542\n1855#4,2:544\n1855#4,2:546\n1549#4:558\n1620#4,3:559\n1855#4,2:562\n1559#4:564\n1590#4,4:565\n46#5,3:548\n46#5,3:551\n46#5,3:554\n1#6:557\n125#7:569\n152#7,3:570\n125#7:573\n152#7,3:574\n*S KotlinDebug\n*F\n+ 1 CaptionFontResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/CaptionFontResourceManager\n*L\n94#1:538\n94#1:539\n128#1:540,2\n133#1:542,2\n139#1:544,2\n223#1:546,2\n292#1:558\n292#1:559,3\n305#1:562,2\n334#1:564\n334#1:565,4\n238#1:548,3\n245#1:551,3\n256#1:554,3\n462#1:569\n462#1:570,3\n483#1:573\n483#1:574,3\n*E\n"})
/* loaded from: classes11.dex */
public final class CaptionFontResourceManager extends bv1<CaptionFontItem> {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_LANGUAGE = "default";
    private static final String RESOURCE_DIRECTORY = "caption/font";
    private static final String TAG = "CaptionFontResourceManager";
    private final Context activityContext;
    private final String builtinConfigPath;
    private final String businessKey;
    private final LifecycleCoroutineScope captionScope;
    private final HashMap<String, Pair<String, oae<CaptionFontItem>>> downloadItemTasks;
    private Function1<? super Integer, Unit> fontNameCallback;
    private final cv1<CaptionFontItem> resourceStorage;
    private final cyl textTranslateStorage;

    /* compiled from: CaptionFontResourceManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/CaptionFontResourceManager$Companion;", "", "()V", "DEFAULT_LANGUAGE", "", "RESOURCE_DIRECTORY", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ CaptionFontResourceManager(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : lifecycleCoroutineScope);
    }

    private final void clearFile(List<CaptionFontItem> list) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            int a2 = getResourceStorage().a(list);
            if (a2 == list.size()) {
                for (CaptionFontItem captionFontItem : list) {
                    pv7.l(captionFontItem.getLocalPath());
                    pv7.l(captionFontItem.getFontNameResourceLocalPath());
                    this.textTranslateStorage.f(captionFontItem.getFontNameId());
                }
                kg8.c(TAG, 3, new Function0<String>(a2, list) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$clearFile$1$2
                    final /* synthetic */ int $deleteCount;
                    final /* synthetic */ List<CaptionFontItem> $items;

                    {
                        this.$deleteCount = r1;
                        this.$items = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "clearFile success deleteCount: " + this.$deleteCount + " items: " + this.$items;
                    }
                });
            } else {
                kg8.s(TAG, 3, null, new Function0<String>(a2, list) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$clearFile$1$3
                    final /* synthetic */ int $deleteCount;
                    final /* synthetic */ List<CaptionFontItem> $items;

                    {
                        this.$deleteCount = r1;
                        this.$items = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "clearFile error deleteCount: " + this.$deleteCount + " items: " + this.$items;
                    }
                }, 4);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.s(TAG, 3, null, new Function0<String>(r8) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$clearFile$2$1
                final /* synthetic */ Throwable $error;

                {
                    this.$error = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return hb5.b(this.$error, new StringBuilder("clearFile error: "));
                }
            }, 4);
        }
    }

    /* access modifiers changed from: private */
    public final List<CaptionFontItem> convert(List<CaptionFontResponseBean> list) {
        List<CaptionFontResponseBean> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (CaptionFontResponseBean captionFontResponseBean : list2) {
            arrayList.add(captionFontResponseBean.toFontItem());
        }
        return arrayList;
    }

    private final String copyFontAssetsToInternalStorage(String str) {
        return copyAssetsToInternalStorage(str, RESOURCE_DIRECTORY);
    }

    private final void downloadAndProcessFontNameFile(String str, tt7 tt7, Pair<Integer, FontViewData> pair) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            CaptionFontItem fontItem = pair.getSecond().toFontItem();
            String f = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            obj = Result.m99constructorimpl(bv1.downloadNormal$default(this, fontItem, str, f, new oqk<CaptionFontItem>(this, tt7, pair) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$downloadAndProcessFontNameFile$1$1
                final /* synthetic */ tt7 $file;
                final /* synthetic */ Pair<Integer, FontViewData> $fontData;
                final /* synthetic */ CaptionFontResourceManager $this_runCatching;

                {
                    this.$this_runCatching = r1;
                    this.$file = r2;
                    this.$fontData = r3;
                }

                public void onFinish(CaptionFontItem captionFontItem) {
                    Intrinsics.checkNotNullParameter(captionFontItem, MapController.ITEM_LAYER_TAG);
                    CaptionFontResourceManager captionFontResourceManager = this.$this_runCatching;
                    String f2 = this.$file.f();
                    Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                    captionFontResourceManager.parseFontNameIniFile(f2, this.$fontData);
                }
            }, false, 16, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.s(TAG, 3, null, new Function0<String>(r9) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$downloadAndProcessFontNameFile$2$1
                final /* synthetic */ Throwable $e;

                {
                    this.$e = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return hb5.b(this.$e, new StringBuilder("downloadAndProcessFontNameFile error: "));
                }
            }, 4);
        }
    }

    /* access modifiers changed from: private */
    public final void downloadFile(CaptionFontItem captionFontItem, oae<? super CaptionFontItem> oae) {
        boolean z;
        if (!this.downloadItemTasks.containsKey(captionFontItem.getResourceId())) {
            String resourceUrl = captionFontItem.getResourceUrl();
            if (resourceUrl.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                String c = f87.c(resourceUrl);
                Intrinsics.checkNotNullExpressionValue(c, "encryptMD5ToString(...)");
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                tt7 tt7 = new tt7(context.getCacheDir(), c);
                String f = tt7.f();
                Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                String downloadNormal$default = bv1.downloadNormal$default(this, captionFontItem, resourceUrl, f, new oae<CaptionFontItem>(oae, tt7, this) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$downloadFile$1
                    final /* synthetic */ tt7 $file;
                    final /* synthetic */ oae<CaptionFontItem> $listener;
                    final /* synthetic */ CaptionFontResourceManager this$0;

                    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem> */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.$listener = r1;
                        this.$file = r2;
                        this.this$0 = r3;
                    }

                    public void onCancel(CaptionFontItem captionFontItem2) {
                        Intrinsics.checkNotNullParameter(captionFontItem2, MapController.ITEM_LAYER_TAG);
                        this.$listener.onCancel(captionFontItem2);
                    }

                    public void onError(ErrorCode errorCode, CaptionFontItem captionFontItem2) {
                        String resourceId;
                        Intrinsics.checkNotNullParameter(errorCode, "errCode");
                        if (!(captionFontItem2 == null || (resourceId = captionFontItem2.getResourceId()) == null)) {
                            Pair pair = (Pair) this.this$0.downloadItemTasks.remove(resourceId);
                        }
                        this.$listener.onError(errorCode, captionFontItem2);
                    }

                    public void onFinish(CaptionFontItem captionFontItem2) {
                        Intrinsics.checkNotNullParameter(captionFontItem2, MapController.ITEM_LAYER_TAG);
                        String f2 = this.$file.f();
                        Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                        captionFontItem2.setZipLocalPath(f2);
                        this.this$0.downloadItemTasks.remove(captionFontItem2.getResourceId());
                        this.$listener.onFinish(captionFontItem2);
                    }

                    public void onProgress(int i, CaptionFontItem captionFontItem2) {
                        Intrinsics.checkNotNullParameter(captionFontItem2, MapController.ITEM_LAYER_TAG);
                        captionFontItem2.setProgress(i);
                        this.$listener.onProgress(i, captionFontItem2);
                    }
                }, false, 16, null);
                if (downloadNormal$default != null) {
                    this.downloadItemTasks.put(captionFontItem.getResourceId(), new Pair<>(downloadNormal$default, oae));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void downloadFileAsync(CaptionFontItem captionFontItem, oae<? super CaptionFontItem> oae) {
        LifecycleCoroutineScope lifecycleCoroutineScope = this.captionScope;
        if (lifecycleCoroutineScope != null) {
            fw4.f(lifecycleCoroutineScope, Dispatchers.getIO(), new Function0<Unit>(this, captionFontItem, oae) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$downloadFileAsync$1$1
                final /* synthetic */ CaptionFontItem $item;
                final /* synthetic */ oae<CaptionFontItem> $listener;
                final /* synthetic */ CaptionFontResourceManager this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.this$0 = r1;
                    this.$item = r2;
                    this.$listener = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.downloadFile(this.$item, this.$listener);
                }
            });
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0052, code lost:
        if (r0 == true) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void migrateBuiltinIcon(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem r10) {
        /*
            r9 = this;
            java.lang.String r0 = r10.getZhIconUrl()
            int r1 = r0.length()
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L_0x000e
            r1 = r2
            goto L_0x000f
        L_0x000e:
            r1 = r3
        L_0x000f:
            r4 = 0
            java.lang.String r5 = "migrateBuiltinIcon iconPath is empty"
            r6 = 3
            java.lang.String r7 = "CaptionFontResourceManager"
            if (r1 == 0) goto L_0x0031
            java.lang.String r1 = r9.copyFontAssetsToInternalStorage(r0)
            if (r1 == 0) goto L_0x002a
            int r8 = r1.length()
            if (r8 <= 0) goto L_0x0025
            r8 = r2
            goto L_0x0026
        L_0x0025:
            r8 = r3
        L_0x0026:
            if (r8 != r2) goto L_0x002a
            r8 = r2
            goto L_0x002b
        L_0x002a:
            r8 = r3
        L_0x002b:
            if (r8 == 0) goto L_0x0034
            r10.setZhIconUrl(r1)
            goto L_0x0034
        L_0x0031:
            com.oplus.aiunit.vision.kg8.l(r7, r6, r5, r4)
        L_0x0034:
            java.lang.String r1 = r10.getEnIconUrl()
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0040
            r0 = r2
            goto L_0x0041
        L_0x0040:
            r0 = r3
        L_0x0041:
            if (r0 == 0) goto L_0x005c
            java.lang.String r9 = r9.copyFontAssetsToInternalStorage(r1)
            if (r9 == 0) goto L_0x0055
            int r0 = r9.length()
            if (r0 <= 0) goto L_0x0051
            r0 = r2
            goto L_0x0052
        L_0x0051:
            r0 = r3
        L_0x0052:
            if (r0 != r2) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r2 = r3
        L_0x0056:
            if (r2 == 0) goto L_0x005f
            r10.setEnIconUrl(r9)
            goto L_0x005f
        L_0x005c:
            com.oplus.aiunit.vision.kg8.l(r7, r6, r5, r4)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager.migrateBuiltinIcon(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r0 == true) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void migrateBuiltinResource(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem r5) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getLocalPath()
            int r1 = r0.length()
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L_0x000e
            r1 = r2
            goto L_0x000f
        L_0x000e:
            r1 = r3
        L_0x000f:
            if (r1 == 0) goto L_0x002a
            java.lang.String r4 = r4.copyFontAssetsToInternalStorage(r0)
            if (r4 == 0) goto L_0x0023
            int r0 = r4.length()
            if (r0 <= 0) goto L_0x001f
            r0 = r2
            goto L_0x0020
        L_0x001f:
            r0 = r3
        L_0x0020:
            if (r0 != r2) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r2 = r3
        L_0x0024:
            if (r2 == 0) goto L_0x0033
            r5.setLocalPath(r4)
            goto L_0x0033
        L_0x002a:
            r4 = 0
            java.lang.String r5 = "CaptionFontResourceManager"
            r0 = 3
            java.lang.String r1 = "migrateBuiltinResource localPath is empty"
            com.oplus.aiunit.vision.kg8.l(r5, r0, r1, r4)
        L_0x0033:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager.migrateBuiltinResource(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r1 == true) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void migrateBuiltinTextTranslate(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem r5) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getFontNameResourceLocalPath()
            int r1 = r0.length()
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L_0x000e
            r1 = r2
            goto L_0x000f
        L_0x000e:
            r1 = r3
        L_0x000f:
            if (r1 == 0) goto L_0x0031
            java.lang.String r0 = r4.copyFontAssetsToInternalStorage(r0)
            if (r0 == 0) goto L_0x0023
            int r1 = r0.length()
            if (r1 <= 0) goto L_0x001f
            r1 = r2
            goto L_0x0020
        L_0x001f:
            r1 = r3
        L_0x0020:
            if (r1 != r2) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r2 = r3
        L_0x0024:
            if (r2 == 0) goto L_0x003a
            r5.setFontNameResourceLocalPath(r0)
            java.lang.String r5 = r5.getFontNameId()
            r4.processIni(r5, r0)
            goto L_0x003a
        L_0x0031:
            r4 = 0
            java.lang.String r5 = "CaptionFontResourceManager"
            r0 = 3
            java.lang.String r1 = "migrateBuiltinTextTranslate namePath is empty"
            com.oplus.aiunit.vision.kg8.l(r5, r0, r1, r4)
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager.migrateBuiltinTextTranslate(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem):void");
    }

    /* access modifiers changed from: private */
    public final void parseFontNameIniFile(String str, Pair<Integer, FontViewData> pair) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            FontViewData second = pair.getSecond();
            HashMap a2 = g1b.a(str);
            second.setFontNameResourceLocalPath(str);
            ArrayList arrayList = new ArrayList(a2.size());
            for (Map.Entry entry : a2.entrySet()) {
                TextTranslateItem textTranslateItem = new TextTranslateItem();
                textTranslateItem.setId(second.getFontNameId());
                textTranslateItem.setLanguageCode((String) entry.getKey());
                textTranslateItem.setLanguageText((String) entry.getValue());
                arrayList.add(textTranslateItem);
            }
            this.textTranslateStorage.e(arrayList);
            second.setFontDisplayName(this.textTranslateStorage.g(second.getFontNameId()));
            Function1<? super Integer, Unit> function1 = this.fontNameCallback;
            if (function1 != null) {
                function1.invoke(pair.getFirst());
            }
            getResourceStorage().d(second.toFontItem());
        }
    }

    private final void processExistingFontNameIniFile(tt7 tt7, Pair<Integer, FontViewData> pair) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            String f = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            parseFontNameIniFile(f, pair);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.s(TAG, 3, null, new Function0<String>(r2) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$processExistingFontNameIniFile$2$1
                final /* synthetic */ Throwable $error;

                {
                    this.$error = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return hb5.b(this.$error, new StringBuilder("processExistingFontNameIniFile error: "));
                }
            }, 4);
        }
    }

    /* access modifiers changed from: private */
    public final Map<String, String> processIni(String str, String str2) {
        HashMap a2 = g1b.a(str2);
        ArrayList arrayList = new ArrayList(a2.size());
        for (Map.Entry entry : a2.entrySet()) {
            TextTranslateItem textTranslateItem = new TextTranslateItem();
            textTranslateItem.setId(str);
            textTranslateItem.setLanguageCode((String) entry.getKey());
            textTranslateItem.setLanguageText((String) entry.getValue());
            arrayList.add(textTranslateItem);
        }
        this.textTranslateStorage.e(arrayList);
        return a2;
    }

    private final boolean updateFontDisplayName(FontViewData fontViewData) {
        fontViewData.setFontDisplayName(this.textTranslateStorage.g(fontViewData.getFontNameId()));
        if (fontViewData.getFontDisplayName().length() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public String getBuiltinConfigPath() {
        return this.builtinConfigPath;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public String getBusinessKey() {
        return this.businessKey;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public cv1<CaptionFontItem> getResourceStorage() {
        return this.resourceStorage;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public TypeToken<List<CaptionFontItem>> getTypeTokenOfListItem() {
        return new TypeToken<List<? extends CaptionFontItem>>() { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$getTypeTokenOfListItem$1
        };
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: ImmutableList{[java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>, java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>, java.util.List<kotlin.Pair<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem, com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>>]} */
    @Override // com.oplus.aiunit.vision.bv1
    public void onBuiltinListChanged(List<? extends CaptionFontItem> list, List<? extends CaptionFontItem> list2, List<? extends Pair<? extends CaptionFontItem, ? extends CaptionFontItem>> list3) {
        Intrinsics.checkNotNullParameter(list, "newItems");
        Intrinsics.checkNotNullParameter(list2, "removeItems");
        Intrinsics.checkNotNullParameter(list3, "updatedItems");
        for (CaptionFontItem captionFontItem : list) {
            migrateBuiltinIcon(captionFontItem);
            migrateBuiltinResource(captionFontItem);
            migrateBuiltinTextTranslate(captionFontItem);
        }
        for (CaptionFontItem captionFontItem2 : list2) {
            pv7.n(captionFontItem2.getZhIconUrl());
            pv7.n(captionFontItem2.getEnIconUrl());
            pv7.n(captionFontItem2.getLocalPath());
            this.textTranslateStorage.f(captionFontItem2.getFontNameId());
        }
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            CaptionFontItem captionFontItem3 = (CaptionFontItem) pair.getFirst();
            CaptionFontItem captionFontItem4 = (CaptionFontItem) pair.getSecond();
            pv7.n(captionFontItem4.getZhIconUrl());
            pv7.n(captionFontItem4.getEnIconUrl());
            pv7.n(captionFontItem4.getLocalPath());
            this.textTranslateStorage.f(captionFontItem4.getFontNameId());
            migrateBuiltinIcon(captionFontItem3);
            migrateBuiltinResource(captionFontItem3);
            migrateBuiltinTextTranslate(captionFontItem3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.bv1
    public void onLoadNetworkList(nae<? super CaptionFontItem> nae) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(IDownloadAbility.class);
        } else {
            autoCloseable = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
        if (iDownloadAbility != null) {
            try {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = th;
                }
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = th;
                }
                iDownloadAbility.Y(context2, new x41<uhe<List<? extends CaptionFontResponseBean>>>(this, nae) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1
                    final /* synthetic */ nae<CaptionFontItem> $listener;
                    final /* synthetic */ CaptionFontResourceManager this$0;

                    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.nae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem> */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.this$0 = r1;
                        this.$listener = r2;
                    }

                    @Override // com.oplus.aiunit.vision.x41
                    public void onFailed(int i, String str) {
                        kg8.s("CaptionFontResourceManager", 3, null, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000a: INVOKE  
                              ("CaptionFontResourceManager")
                              (3 int)
                              (null java.lang.Throwable)
                              (wrap: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1$onFailed$1 : 0x0002: CONSTRUCTOR  (r0v0 com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1$onFailed$1 A[REMOVE]) = (r5v0 'i' int), (r6v0 'str' java.lang.String) call: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1$onFailed$1.<init>(int, java.lang.String):void type: CONSTRUCTOR)
                              (4 int)
                             type: STATIC call: com.oplus.aiunit.vision.kg8.s(java.lang.String, int, java.lang.Throwable, kotlin.jvm.functions.Function0, int):void in method: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1.onFailed(int, java.lang.String):void, file: classes11.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1$onFailed$1, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                            	... 15 more
                            */
                        /*
                            this = this;
                            com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1$onFailed$1 r0 = new com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1$onFailed$1
                            r0.<init>(r5, r6)
                            r6 = 4
                            java.lang.String r1 = "CaptionFontResourceManager"
                            r2 = 3
                            r3 = 0
                            com.oplus.aiunit.vision.kg8.s(r1, r2, r3, r0, r6)
                            com.oplus.aiunit.vision.nae<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem> r6 = r4.$listener
                            if (r6 == 0) goto L_0x001a
                            com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager r4 = r4.this$0
                            com.oplus.gallery.videoeditorpage.resource.util.ErrorCode r4 = com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager.access$rtnCodeToErrorCode(r4, r5)
                            r6.onError(r4)
                        L_0x001a:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadNetworkList$1$1.onFailed(int, java.lang.String):void");
                    }

                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // com.oplus.aiunit.vision.x41
                    public /* bridge */ /* synthetic */ void onSuccess(uhe<List<? extends CaptionFontResponseBean>> uhe) {
                        onSuccess((uhe<List<CaptionFontResponseBean>>) uhe);
                    }

                    public void onSuccess(uhe<List<CaptionFontResponseBean>> uhe) {
                        List<CaptionFontResponseBean> b;
                        if (uhe != null && (b = uhe.b()) != null) {
                            CaptionFontResourceManager captionFontResourceManager = this.this$0;
                            nae<CaptionFontItem> nae2 = this.$listener;
                            List<? extends CaptionFontItem> list = captionFontResourceManager.convert(b);
                            if (nae2 != null) {
                                nae2.onLoadFinish(list);
                            }
                        }
                    }
                }, new GetCaptionFontsRequest(context3, new ghd()));
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(iDownloadAbility, th);
                }
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: ImmutableList{[java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>, java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>, java.util.List<kotlin.Pair<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem, com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>>]} */
    @Override // com.oplus.aiunit.vision.bv1
    public void onNetworkListChanged(List<? extends CaptionFontItem> list, List<? extends CaptionFontItem> list2, List<? extends Pair<? extends CaptionFontItem, ? extends CaptionFontItem>> list3) {
        Intrinsics.checkNotNullParameter(list, "newItems");
        Intrinsics.checkNotNullParameter(list2, "removeItems");
        Intrinsics.checkNotNullParameter(list3, "updatedItems");
        clearFile(list2);
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            CaptionFontItem captionFontItem = (CaptionFontItem) pair.getFirst();
            CaptionFontItem captionFontItem2 = (CaptionFontItem) pair.getSecond();
            this.textTranslateStorage.f(captionFontItem2.getFontNameId());
            if (Intrinsics.areEqual(captionFontItem.getResourceMd5(), captionFontItem2.getResourceMd5())) {
                captionFontItem.setDownloadState(captionFontItem2.getDownloadState());
                captionFontItem.setLocalPath(captionFontItem2.getLocalPath());
            } else {
                pv7.n(captionFontItem2.getLocalPath());
            }
        }
    }

    public final void requestNameFilesForFonts(List<FontViewData> list, Function1<? super Integer, Unit> function1) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "captionFonts");
        Intrinsics.checkNotNullParameter(function1, "fontNameCB");
        this.fontNameCallback = function1;
        List<FontViewData> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FontViewData fontViewData = (FontViewData) obj;
            if (updateFontDisplayName(fontViewData)) {
                Function1<? super Integer, Unit> function12 = this.fontNameCallback;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            } else {
                String fontNameResourceUrl = fontViewData.getFontNameResourceUrl();
                boolean z2 = true;
                if (fontNameResourceUrl.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    String c = f87.c(fontNameResourceUrl);
                    StringBuilder sb = new StringBuilder();
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    sb.append(context.getFilesDir().getAbsolutePath());
                    sb.append("/caption/fonts/download");
                    tt7 tt7 = new tt7(sb.toString(), c);
                    if (!tt7.e()) {
                        downloadAndProcessFontNameFile(fontNameResourceUrl, tt7, new Pair<>(Integer.valueOf(i), fontViewData));
                    } else {
                        if (fontViewData.getFontNameResourceLocalPath().length() != 0) {
                            z2 = false;
                        }
                        if (z2) {
                            processExistingFontNameIniFile(tt7, new Pair<>(Integer.valueOf(i), fontViewData));
                        }
                    }
                }
            }
            arrayList.add(Unit.INSTANCE);
            i = i2;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CaptionFontResourceManager(Context context, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.captionScope = lifecycleCoroutineScope;
        this.builtinConfigPath = "caption/fonts/fonts.cfg";
        this.resourceStorage = new t03();
        this.businessKey = "caption_font";
        this.activityContext = context;
        this.downloadItemTasks = new HashMap<>();
        this.textTranslateStorage = new cyl();
    }

    public void onLoadFile(CaptionFontItem captionFontItem, oae<? super CaptionFontItem> oae) {
        Intrinsics.checkNotNullParameter(captionFontItem, MapController.ITEM_LAYER_TAG);
        if (!vid.d()) {
            Lazy lazy = NetworkPermissionHelper.f15696a;
            NetworkPermissionHelper.b(this.activityContext, R$string.authorizing_request_network_title, R$string.authorizing_request_network_caption, NetworkPermissionHelper.Scene.CAPTION_ITEM_DOWNLOAD, new Function0<Unit>(oae, this, captionFontItem) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadFile$1
                final /* synthetic */ CaptionFontItem $item;
                final /* synthetic */ oae<CaptionFontItem> $listener;
                final /* synthetic */ CaptionFontResourceManager this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$listener = r1;
                    this.this$0 = r2;
                    this.$item = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    oae<CaptionFontItem> oae2 = this.$listener;
                    if (oae2 != null) {
                        this.this$0.downloadFileAsync(this.$item, oae2);
                    }
                }
            }, null, null);
        } else if (oae != null) {
            downloadFileAsync(captionFontItem, oae);
        }
    }

    public void onLoadIcon(CaptionFontItem captionFontItem, oae<? super CaptionFontItem> oae) {
        Intrinsics.checkNotNullParameter(captionFontItem, MapController.ITEM_LAYER_TAG);
        String zhIconUrl = captionFontItem.getZhIconUrl();
        String str = "loadIcon styleId: " + captionFontItem.getResourceId() + " zhIconUrl is null";
        Context context = null;
        if (zhIconUrl == null) {
            nd8.a("getOrLog: ", str, " is null.", TAG, null);
            zhIconUrl = null;
        }
        if (zhIconUrl != null) {
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            a.e(context2).e().F(zhIconUrl).H();
        }
        String enIconUrl = captionFontItem.getEnIconUrl();
        String str2 = "loadIcon styleId: " + captionFontItem.getResourceId() + " enIconUrl is null";
        if (enIconUrl == null) {
            nd8.a("getOrLog: ", str2, " is null.", TAG, null);
            enIconUrl = null;
        }
        if (enIconUrl != null) {
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            a.e(context).e().F(enIconUrl).H();
        }
        if (oae != null) {
            oae.onFinish(captionFontItem);
        }
    }

    public void onLoadTextTranslate(CaptionFontItem captionFontItem, oae<? super CaptionFontItem> oae) {
        String str;
        Intrinsics.checkNotNullParameter(captionFontItem, MapController.ITEM_LAYER_TAG);
        String fontNameResourceUrl = captionFontItem.getFontNameResourceUrl();
        String str2 = "onLoadTextTranslate fontId: " + captionFontItem.getResourceId() + ' ';
        if (fontNameResourceUrl == null) {
            nd8.a("getOrLog: ", str2, " is null.", TAG, null);
            str = null;
        } else {
            str = fontNameResourceUrl;
        }
        if (str != null) {
            String m = com.oplus.gallery.standard_lib.file.utils.a.m(str);
            Intrinsics.checkNotNullExpressionValue(m, "getDisplayName(...)");
            tt7 tt7 = new tt7(getDownloadPath(RESOURCE_DIRECTORY), m);
            String f = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            bv1.downloadNormal$default(this, captionFontItem, str, f, new oqk<CaptionFontItem>(oae, this, tt7) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager$onLoadTextTranslate$1$1
                final /* synthetic */ tt7 $file;
                final /* synthetic */ oae<CaptionFontItem> $listener;
                final /* synthetic */ CaptionFontResourceManager this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$listener = r1;
                    this.this$0 = r2;
                    this.$file = r3;
                }

                public void onFinish(CaptionFontItem captionFontItem2) {
                    Intrinsics.checkNotNullParameter(captionFontItem2, MapController.ITEM_LAYER_TAG);
                    CaptionFontResourceManager captionFontResourceManager = this.this$0;
                    String fontNameId = captionFontItem2.getFontNameId();
                    String f2 = this.$file.f();
                    Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                    Map unused = captionFontResourceManager.processIni(fontNameId, f2);
                    String f3 = this.$file.f();
                    Intrinsics.checkNotNullExpressionValue(f3, "getAbsolutePath(...)");
                    captionFontItem2.setFontNameResourceLocalPath(f3);
                    if (this.this$0.getResourceStorage().d(captionFontItem2) > 0) {
                        oae<CaptionFontItem> oae2 = this.$listener;
                        if (oae2 != null) {
                            oae2.onFinish(captionFontItem2);
                            return;
                        }
                        return;
                    }
                    kg8.l("CaptionFontResourceManager", 3, "onLoadTextTranslate save error", null);
                    oae<CaptionFontItem> oae3 = this.$listener;
                    if (oae3 != null) {
                        oae3.onError(ErrorCode.DATABASE_UPDATE_ERROR, captionFontItem2);
                    }
                }
            }, false, 16, null);
        }
    }
}
