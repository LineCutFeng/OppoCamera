package com.oplus.gallery.videoeditorpage.resource.data;

import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dea;
import com.oplus.aiunit.vision.f1a;
import com.oplus.aiunit.vision.m0l;
import com.oplus.aiunit.vision.rhe;
import com.oplus.aiunit.vision.sdb;
import com.oplus.aiunit.vision.tdb;
import com.oplus.aiunit.vision.the;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResourceRequest.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0001:\u0001)B#\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0006\u001a\u00020\u00058\u0016XD¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\f8\u0016X\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R4\u0010\u0018\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0017*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00030\u00168\u0016X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c8\u0016X\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006*"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/GetSongByTagRequest;", "Lcom/oplus/gallery/framework/abilities/download/networkrequest/d;", "", "Lcom/oplus/aiunit/vision/uhe;", "Lcom/oplus/gallery/videoeditorpage/resource/data/SongByTagResponseBean;", "", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", MapBundleKey.MapObjKey.OBJ_URL, "getUrl", "", Downloads.Impl.RequestHeaders.COLUMN_HEADER, "Ljava/util/Map;", "getHeader", "()Ljava/util/Map;", "Lcom/oplus/aiunit/vision/sdb;", "requestParam", "Lcom/oplus/aiunit/vision/sdb;", "getRequestParam", "()Lcom/oplus/aiunit/vision/sdb;", "Lcom/oplus/aiunit/vision/tdb;", "kotlin.jvm.PlatformType", "responseConvert", "Lcom/oplus/aiunit/vision/tdb;", "getResponseConvert", "()Lcom/oplus/aiunit/vision/tdb;", "Lcom/oplus/aiunit/vision/the;", "callbackConvert", "Lcom/oplus/aiunit/vision/the;", "getCallbackConvert", "()Lcom/oplus/aiunit/vision/the;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/dea;", "allowRequestRule", "Lcom/oplus/aiunit/vision/m0l;", "requestData", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dea;Lcom/oplus/aiunit/vision/m0l;)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class GetSongByTagRequest extends d<Object, uhe<SongByTagResponseBean>> {
    public static final Companion Companion = new Companion(null);
    private static final String SUB_PATH = "/api/videoeditor/v1/music-resources/get";
    private static final String TAG = "GetSongByTagRequest";
    private final the<SongByTagResponseBean> callbackConvert;
    private final Map<String, String> header;
    private final String logTag;
    private final sdb requestParam;
    private final tdb<uhe<SongByTagResponseBean>> responseConvert;
    private final String url;

    /* compiled from: ResourceRequest.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/GetSongByTagRequest$Companion;", "", "()V", "SUB_PATH", "", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ GetSongByTagRequest(Context context, dea dea, m0l m0l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dea, (i & 4) != 0 ? null : m0l);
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
    public GetSongByTagRequest(Context context, dea dea, m0l m0l) {
        super(context, dea);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dea, "allowRequestRule");
        this.logTag = TAG;
        boolean z = rhe.f9484a;
        rhe.a.f9485a.getClass();
        String a2 = rhe.a(SUB_PATH);
        Intrinsics.checkNotNullExpressionValue(a2, "buildUrl(...)");
        this.url = a2;
        boolean z2 = false;
        if (!bq4.d("is_region_cn", false, true) && y11.i.a()) {
            z2 = true;
        }
        this.header = f1a.a(z2);
        this.requestParam = new sdb(m0l);
        this.responseConvert = new tdb<>(new TypeToken<uhe<SongByTagResponseBean>>() { // from class: com.oplus.gallery.videoeditorpage.resource.data.GetSongByTagRequest$responseConvert$1
        });
        this.callbackConvert = new the<>();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public the<SongByTagResponseBean> getCallbackConvert() {
        return this.callbackConvert;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public sdb getRequestParam() {
        return this.requestParam;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public tdb<uhe<SongByTagResponseBean>> getResponseConvert() {
        return this.responseConvert;
    }
}
