package com.oplus.gallery.framework.mapability.config;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.abn;
import com.oplus.aiunit.vision.k3f;
import com.oplus.aiunit.vision.k71;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.v6c;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* compiled from: CountryLocationsConfig.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u0015\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0006J\b\u0010\u0010\u001a\u00020\u0006H\u0016R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/framework/mapability/config/CountryLocationsConfig;", "", "Lcom/oplus/aiunit/vision/abn;", "ver", "", "setVersion", "", "configId", "setMapConfigId", "getVersion", "getMapConfigId", "code", "Lcom/oplus/gallery/framework/abilities/map/LatLng;", "getLatLngByCountryCode", "", "getZoomLevelByCountryCode", "toString", "", "Lcom/oplus/gallery/framework/mapability/config/CountryLocationsConfig$CountryDataBean;", "countryList", "Ljava/util/List;", "version", "Lcom/oplus/aiunit/vision/abn;", "mapConfigId", "Ljava/lang/String;", "<init>", "(Ljava/util/List;)V", "Companion", "CountryDataBean", "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCountryLocationsConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CountryLocationsConfig.kt\ncom/oplus/gallery/framework/mapability/config/CountryLocationsConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n766#2:183\n857#2,2:184\n766#2:186\n857#2,2:187\n*S KotlinDebug\n*F\n+ 1 CountryLocationsConfig.kt\ncom/oplus/gallery/framework/mapability/config/CountryLocationsConfig\n*L\n138#1:183\n138#1:184,2\n145#1:186\n145#1:187,2\n*E\n"})
/* loaded from: classes9.dex */
public final class CountryLocationsConfig {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_ASSET_COUNTRY_CONFIG_PATH = "map_country_config.json";
    private static final String DEFAULT_CONFIG_ID = "default_asset_config";
    private static final String TAG = "CountryLocationsConfig";
    private List<CountryDataBean> countryList;
    private transient String mapConfigId;
    private transient abn version;

    /* compiled from: CountryLocationsConfig.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/framework/mapability/config/CountryLocationsConfig$Companion;", "", "Lcom/oplus/aiunit/vision/tt7;", BusinessConstants.AI_RECALL_RESOURCE_FILE, "", "getDownloadConfigData", "Lcom/oplus/gallery/framework/mapability/config/CountryLocationsConfig;", "parseFromAsset", "parseFromFile", "config", "serializeToJsonString", "DEFAULT_ASSET_COUNTRY_CONFIG_PATH", "Ljava/lang/String;", "DEFAULT_CONFIG_ID", "TAG", "<init>", "()V", "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String getDownloadConfigData(tt7 tt7) {
            Object obj;
            FileInputStream fileInputStream;
            byte[] bArr;
            try {
                Result.Companion companion = Result.Companion;
                File file = tt7.b;
                Intrinsics.checkNotNullExpressionValue(file, "getFile(...)");
                fileInputStream = new FileInputStream(file);
                bArr = new byte[fileInputStream.available()];
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (fileInputStream.read(bArr) != -1) {
                Charset forName = Charset.forName(UCHeaderHelperV2.UTF_8);
                Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
                String str = new String(bArr, forName);
                CloseableKt.closeFinally(fileInputStream, null);
                return str;
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                kg8.l(CountryLocationsConfig.TAG, 3, "getAssetData", r5);
            }
            return null;
        }

        public final CountryLocationsConfig parseFromAsset() {
            Object obj;
            Context context = zt4.f13129a;
            CountryLocationsConfig countryLocationsConfig = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String d = k71.d(context.getApplicationContext(), CountryLocationsConfig.DEFAULT_ASSET_COUNTRY_CONFIG_PATH);
            Gson create = new GsonBuilder().setPrettyPrinting().create();
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl((CountryLocationsConfig) create.fromJson(d, (Class<Object>) CountryLocationsConfig.class));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.l(CountryLocationsConfig.TAG, 3, "parseFromJsonString error", r1);
            }
            if (!Result.m105isFailureimpl(obj)) {
                countryLocationsConfig = obj;
            }
            CountryLocationsConfig countryLocationsConfig2 = countryLocationsConfig;
            if (countryLocationsConfig2 != null) {
                countryLocationsConfig2.setVersion(new abn(0, 0));
            }
            if (countryLocationsConfig2 != null) {
                countryLocationsConfig2.setMapConfigId(CountryLocationsConfig.DEFAULT_CONFIG_ID);
            }
            kg8.b(CountryLocationsConfig.TAG, 3, "parseFromAsset result " + countryLocationsConfig2);
            return countryLocationsConfig2;
        }

        public final CountryLocationsConfig parseFromFile(tt7 tt7) {
            Object obj;
            Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            String downloadConfigData = getDownloadConfigData(tt7);
            Gson create = new GsonBuilder().setPrettyPrinting().create();
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl((CountryLocationsConfig) create.fromJson(downloadConfigData, (Class<Object>) CountryLocationsConfig.class));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.l(CountryLocationsConfig.TAG, 3, "parseFromJsonString error", r0);
            }
            String str = null;
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            CountryLocationsConfig countryLocationsConfig = (CountryLocationsConfig) obj;
            String name = tt7.b.getName();
            Intrinsics.checkNotNull(name);
            abn a2 = v6c.a.a(name);
            if (!(a2 == null || countryLocationsConfig == null)) {
                countryLocationsConfig.setVersion(a2);
            }
            Intrinsics.checkNotNullParameter(name, "fileName");
            MatchResult find$default = Regex.find$default(new Regex("^mapconfig_(\\S+)_\\[(\\S+)\\].json"), name, 0, 2, null);
            if (find$default != null && find$default.getGroupValues().size() >= 3) {
                str = find$default.getGroupValues().get(1);
                StringBuilder sb = new StringBuilder("getMapConfigIdFromFileName matchResults ");
                sb.append(find$default);
                sb.append(" fileName ");
                sb.append(name);
                sb.append(", mapConfigId ");
                t58.c(sb, str, "MapConfigLoadingTemplate", 3);
            }
            if (!(str == null || countryLocationsConfig == null)) {
                countryLocationsConfig.setMapConfigId(str);
            }
            kg8.b(CountryLocationsConfig.TAG, 3, "parseFromFile result " + countryLocationsConfig);
            return countryLocationsConfig;
        }

        public final String serializeToJsonString(CountryLocationsConfig countryLocationsConfig) {
            Intrinsics.checkNotNullParameter(countryLocationsConfig, "config");
            String json = new GsonBuilder().setPrettyPrinting().create().toJson(countryLocationsConfig);
            Intrinsics.checkNotNull(json);
            return json;
        }

        private Companion() {
        }
    }

    /* compiled from: CountryLocationsConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u001b\u001a\u00020\u001cJ\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/oplus/gallery/framework/mapability/config/CountryLocationsConfig$CountryDataBean;", "", "code", "", "latitude", "", "longtitue", "zoomLevel", "", "(Ljava/lang/String;DDLjava/lang/Float;)V", "getCode", "()Ljava/lang/String;", "getLatitude", "()D", "getLongtitue", "getZoomLevel", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;DDLjava/lang/Float;)Lcom/oplus/gallery/framework/mapability/config/CountryLocationsConfig$CountryDataBean;", "equals", "", "other", "getLatLng", "Lcom/oplus/gallery/framework/abilities/map/LatLng;", "hashCode", "", "toString", "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class CountryDataBean {
        private final String code;
        @SerializedName("lat")
        private final double latitude;
        @SerializedName("lng")
        private final double longtitue;
        @SerializedName("zoom")
        private final Float zoomLevel;

        public CountryDataBean(String str, double d, double d2, Float f) {
            Intrinsics.checkNotNullParameter(str, "code");
            this.code = str;
            this.latitude = d;
            this.longtitue = d2;
            this.zoomLevel = f;
        }

        public static /* synthetic */ CountryDataBean copy$default(CountryDataBean countryDataBean, String str, double d, double d2, Float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = countryDataBean.code;
            }
            if ((i & 2) != 0) {
                d = countryDataBean.latitude;
            }
            if ((i & 4) != 0) {
                d2 = countryDataBean.longtitue;
            }
            if ((i & 8) != 0) {
                f = countryDataBean.zoomLevel;
            }
            return countryDataBean.copy(str, d, d2, f);
        }

        public final String component1() {
            return this.code;
        }

        public final double component2() {
            return this.latitude;
        }

        public final double component3() {
            return this.longtitue;
        }

        public final Float component4() {
            return this.zoomLevel;
        }

        public final CountryDataBean copy(String str, double d, double d2, Float f) {
            Intrinsics.checkNotNullParameter(str, "code");
            return new CountryDataBean(str, d, d2, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CountryDataBean)) {
                return false;
            }
            CountryDataBean countryDataBean = (CountryDataBean) obj;
            if (Intrinsics.areEqual(this.code, countryDataBean.code) && Double.compare(this.latitude, countryDataBean.latitude) == 0 && Double.compare(this.longtitue, countryDataBean.longtitue) == 0 && Intrinsics.areEqual((Object) this.zoomLevel, (Object) countryDataBean.zoomLevel)) {
                return true;
            }
            return false;
        }

        public final String getCode() {
            return this.code;
        }

        public final LatLng getLatLng() {
            return new LatLng(this.latitude, this.longtitue);
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final double getLongtitue() {
            return this.longtitue;
        }

        public final Float getZoomLevel() {
            return this.zoomLevel;
        }

        public int hashCode() {
            int i;
            int a2 = k3f.a(this.longtitue, k3f.a(this.latitude, this.code.hashCode() * 31, 31), 31);
            Float f = this.zoomLevel;
            if (f == null) {
                i = 0;
            } else {
                i = f.hashCode();
            }
            return a2 + i;
        }

        public String toString() {
            return "CountryDataBean(code=" + this.code + ", latitude=" + this.latitude + ", longtitue=" + this.longtitue + ", zoomLevel=" + this.zoomLevel + ')';
        }
    }

    public CountryLocationsConfig(List<CountryDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "countryList");
        this.countryList = list;
    }

    /* access modifiers changed from: private */
    public final void setMapConfigId(String str) {
        this.mapConfigId = str;
    }

    /* access modifiers changed from: private */
    public final void setVersion(abn abn) {
        this.version = abn;
    }

    public final LatLng getLatLngByCountryCode(String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.countryList) {
            String code = ((CountryDataBean) obj).getCode();
            Locale locale = Locale.ROOT;
            String lowerCase = code.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                arrayList.add(obj);
            }
        }
        CountryDataBean countryDataBean = (CountryDataBean) CollectionsKt.getOrNull(arrayList, 0);
        if (countryDataBean != null) {
            return countryDataBean.getLatLng();
        }
        return null;
    }

    public final String getMapConfigId() {
        return this.mapConfigId;
    }

    public final abn getVersion() {
        return this.version;
    }

    public final float getZoomLevelByCountryCode(String str) {
        Float zoomLevel;
        Intrinsics.checkNotNullParameter(str, "code");
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.countryList) {
            String code = ((CountryDataBean) obj).getCode();
            Locale locale = Locale.ROOT;
            String lowerCase = code.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                arrayList.add(obj);
            }
        }
        CountryDataBean countryDataBean = (CountryDataBean) CollectionsKt.getOrNull(arrayList, 0);
        if (countryDataBean == null || (zoomLevel = countryDataBean.getZoomLevel()) == null) {
            return 3.0f;
        }
        return zoomLevel.floatValue();
    }

    public String toString() {
        return "CountryLocationsConfig(version=" + this.version + ", mapConfigId=" + this.mapConfigId + ", countryListSize=" + this.countryList.size() + ')';
    }
}
