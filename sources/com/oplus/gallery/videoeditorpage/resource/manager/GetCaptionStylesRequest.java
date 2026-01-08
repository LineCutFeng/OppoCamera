package com.oplus.gallery.videoeditorpage.resource.manager;

import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.am4;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dea;
import com.oplus.aiunit.vision.f1a;
import com.oplus.aiunit.vision.rhe;
import com.oplus.aiunit.vision.tdb;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import com.oplus.gallery.videoeditorpage.resource.data.CaptionStyleResponseBeans;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionStyleResourceManager.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 &2\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001&B+\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\b\u0010\u0005\u001a\u00020\u0004H\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0016XD¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000e8\u0016X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rR4\u0010\u0017\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0016*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00020\u00158\u0016X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR&\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u001b8\u0016X\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006'"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/GetCaptionStylesRequest;", "Lcom/oplus/gallery/framework/abilities/download/networkrequest/a;", "Lcom/oplus/aiunit/vision/uhe;", "Lcom/oplus/gallery/videoeditorpage/resource/data/CaptionStyleResponseBeans;", "", "getCaptionStyleApi", "", "pageNum", "I", "pageSize", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "", Downloads.Impl.RequestHeaders.COLUMN_HEADER, "Ljava/util/Map;", "getHeader", "()Ljava/util/Map;", MapBundleKey.MapObjKey.OBJ_URL, "getUrl", "Lcom/oplus/aiunit/vision/tdb;", "kotlin.jvm.PlatformType", "responseConvert", "Lcom/oplus/aiunit/vision/tdb;", "getResponseConvert", "()Lcom/oplus/aiunit/vision/tdb;", "Lcom/oplus/aiunit/vision/am4;", "callbackConvert", "Lcom/oplus/aiunit/vision/am4;", "getCallbackConvert", "()Lcom/oplus/aiunit/vision/am4;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/dea;", "allowRequestRule", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dea;II)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class GetCaptionStylesRequest extends a<uhe<CaptionStyleResponseBeans>> {
    private static final String CONTENT_TYPE_JSON = "application/json; charset=utf-8";
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_PAGE_NUM = 1;
    private static final int DEFAULT_PAGE_SIZE = 200;
    private static final String STYLE_API = "/api/videoeditor/v1/style-config/get";
    private static final String TAG = "GetCaptionStylesRequest";
    private final am4<uhe<CaptionStyleResponseBeans>> callbackConvert;
    private final Map<String, String> header;
    private final String logTag;
    private final int pageNum;
    private final int pageSize;
    private final tdb<uhe<CaptionStyleResponseBeans>> responseConvert;
    private final String url;

    /* compiled from: CaptionStyleResourceManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/GetCaptionStylesRequest$Companion;", "", "()V", "CONTENT_TYPE_JSON", "", "DEFAULT_PAGE_NUM", "", "DEFAULT_PAGE_SIZE", "STYLE_API", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ GetCaptionStylesRequest(Context context, dea dea, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dea, (i3 & 4) != 0 ? 1 : i, (i3 & 8) != 0 ? 200 : i2);
    }

    private final String getCaptionStyleApi() {
        return "/api/videoeditor/v1/style-config/get?pageNum=" + this.pageNum + "&pageSize=" + this.pageSize;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public Map<String, String> getHeader() {
        return this.header;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public String getLogTag() {
        return this.logTag;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public String getUrl() {
        return this.url;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GetCaptionStylesRequest(Context context, dea dea, int i, int i2) {
        super(context, dea, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dea, "allowRequestRule");
        this.pageNum = i;
        this.pageSize = i2;
        this.logTag = TAG;
        boolean z = false;
        if (!bq4.d("is_region_cn", false, true) && y11.i.a()) {
            z = true;
        }
        LinkedHashMap a2 = f1a.a(z);
        a2.put("content-type", "application/json; charset=utf-8");
        this.header = a2;
        rhe rhe = rhe.a.f9485a;
        String captionStyleApi = getCaptionStyleApi();
        rhe.getClass();
        String a3 = rhe.a(captionStyleApi);
        Intrinsics.checkNotNullExpressionValue(a3, "buildUrl(...)");
        this.url = a3;
        this.responseConvert = new tdb<>(new TypeToken<uhe<CaptionStyleResponseBeans>>() { // from class: com.oplus.gallery.videoeditorpage.resource.manager.GetCaptionStylesRequest$responseConvert$1
        });
        this.callbackConvert = new am4<>();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public am4<uhe<CaptionStyleResponseBeans>> getCallbackConvert() {
        return this.callbackConvert;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public tdb<uhe<CaptionStyleResponseBeans>> getResponseConvert() {
        return this.responseConvert;
    }
}
