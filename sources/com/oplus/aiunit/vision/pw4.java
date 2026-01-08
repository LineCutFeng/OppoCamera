package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.mapability.config.CountryLocationsConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CountryCodePositionDecoder.kt */
@SourceDebugExtension({"SMAP\nCountryCodePositionDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CountryCodePositionDecoder.kt\ncom/oplus/gallery/framework/mapability/location/CountryCodePositionDecoder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n1855#2,2:277\n1549#2:279\n1620#2,3:280\n*S KotlinDebug\n*F\n+ 1 CountryCodePositionDecoder.kt\ncom/oplus/gallery/framework/mapability/location/CountryCodePositionDecoder\n*L\n190#1:277,2\n238#1:279\n238#1:280,3\n*E\n"})
/* loaded from: classes9.dex */
public final class pw4 {

    /* renamed from: a  reason: collision with root package name */
    public final IDownloadAbility f8717a;
    public final boolean b;
    public volatile CountryLocationsConfig c;
    public volatile CountryLocationsConfig d;
    public final f7c e = new f7c();

    public pw4(IDownloadAbility iDownloadAbility, boolean z) {
        Intrinsics.checkNotNullParameter(iDownloadAbility, "downloadAbility");
        this.f8717a = iDownloadAbility;
        this.b = z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0169  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r19) {
        /*
        // Method dump skipped, instructions count: 432
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pw4.a(boolean):void");
    }

    @WorkerThread
    public final void b() {
        abn abn;
        abn abn2;
        if (this.d == null) {
            this.d = CountryLocationsConfig.Companion.parseFromAsset();
            StringBuilder sb = new StringBuilder("initDefaultConfigFromAsset ");
            CountryLocationsConfig countryLocationsConfig = this.d;
            if (countryLocationsConfig != null) {
                abn2 = countryLocationsConfig.getVersion();
            } else {
                abn2 = null;
            }
            sb.append(abn2);
            kg8.e("CountryCodePositionDecoder", sb.toString(), null);
            return;
        }
        StringBuilder sb2 = new StringBuilder("initDefaultConfigFromAsset default not null, ");
        CountryLocationsConfig countryLocationsConfig2 = this.d;
        if (countryLocationsConfig2 != null) {
            abn = countryLocationsConfig2.getVersion();
        } else {
            abn = null;
        }
        sb2.append(abn);
        kg8.e("CountryCodePositionDecoder", sb2.toString(), null);
    }
}
