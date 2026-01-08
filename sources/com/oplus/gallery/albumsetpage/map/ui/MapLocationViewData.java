package com.oplus.gallery.albumsetpage.map.ui;

import android.os.Bundle;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.byb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.ssc;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: MapLocationViewData.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001%B\u0001\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0013\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\tH\u0016R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006&"}, d2 = {"Lcom/oplus/gallery/albumsetpage/map/ui/MapLocationViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "Lcom/oplus/aiunit/vision/uln;", "other", "", "isContentEquals", "needUpdateUI", "", "equals", "", "hashCode", "mapCoverLoadState", "I", "getMapCoverLoadState", "()I", "setMapCoverLoadState", "(I)V", "", "id", "position", "modelType", "isMediaAlbum", "", "version", "totalCount", "title", "subTitle", "description", "Lcom/oplus/aiunit/vision/ax1;", "thumbnail", "Landroid/os/Bundle;", "specifiedCount", "supportedAbilities", "albumId", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ax1;Landroid/os/Bundle;Landroid/os/Bundle;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MapLocationViewData extends AlbumViewData {
    public static final a Companion = new a();
    public static final int MAP_COVER_LOAD_STATUS_FAILED = 2;
    public static final int MAP_COVER_LOAD_STATUS_INIT = 0;
    public static final int MAP_COVER_LOAD_STATUS_LOADING = 1;
    public static final int MAP_COVER_LOAD_STATUS_SUC = 3;
    public static final String TAG = "MapLocationViewData";
    private int mapCoverLoadState;

    /* compiled from: MapLocationViewData.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static MapLocationViewData a(wmc wmc, int i, Boolean bool) {
            boolean z;
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(wmc, "mediaSet");
            String fue = wmc.b.toString();
            long j = wmc.f13572a;
            int q = wmc.q();
            String E = wmc.E();
            String G = wmc.G();
            y45.f12397a.getClass();
            String e = y45.e(wmc);
            boolean T = wmc.T();
            Bundle bundle = new Bundle();
            boolean f = MediaSetUtils.f(wmc);
            boolean g = MediaSetUtils.g(wmc);
            bundle.putBoolean("isSupportDelete", f);
            bundle.putBoolean("isSupportRename", g);
            if (bool != null) {
                bundle.putBoolean("isSelected", bool.booleanValue());
            }
            StringBuilder b = nx9.b("createMapLocationViewData ", f, ", ", g, ", ");
            b.append(bool);
            kg8.b(MapLocationViewData.TAG, 3, b.toString());
            int i2 = 1;
            if ((268435456 & wmc.h()) != 0) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("isSupportCreateMemory", z);
            bundle.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, wmc.U());
            bundle.putBoolean(AlbumViewData.SUPPORT_IS_VIRTUAL_ALBUM, wmc.V());
            if (wmc.T()) {
                str = ((shc) wmc).k0();
            } else {
                str = "";
            }
            bundle.putString("bucketPath", str);
            if (wmc instanceof r) {
                r.a aVar = ((r) wmc).C;
                if (!(aVar instanceof r.a)) {
                    aVar = null;
                }
                if (!(aVar == null || (str2 = aVar.e) == null)) {
                    Intrinsics.checkNotNull(str2);
                    Locale locale = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                    String lowerCase = str2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String str3 = oj5.e.f8082a;
                    Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                    String lowerCase2 = str3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (!(StringsKt__StringsJVMKt.startsWith$default(lowerCase, lowerCase2, false, 2, null))) {
                        bundle.putBoolean(AlbumViewData.SUPPORT_IS_THIRD_APP_ALBUM, true);
                    }
                }
            }
            if (wmc instanceof ssc) {
                ssc.a aVar2 = ((ssc) wmc).y;
                if (aVar2 != null) {
                    i2 = aVar2.c;
                }
                bundle.putInt("memoryType", i2);
            }
            if (wmc instanceof byb) {
                bundle.putString(AlbumViewData.SUPPORT_EXTRA_NAMES, ((byb.a) ((byb) wmc).C).i);
            }
            int b2 = MediaSetUtils.b(wmc);
            Intrinsics.checkNotNull(fue);
            return new MapLocationViewData(fue, i, e, T, j, q, E, G, null, null, null, bundle, 0, b2, 5888, null);
        }
    }

    public /* synthetic */ MapLocationViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, z, j, (i5 & 32) != 0 ? 0 : i2, (i5 & 64) != 0 ? null : str3, (i5 & 128) != 0 ? null : str4, (i5 & 256) != 0 ? null : str5, (i5 & 512) != 0 ? null : ax1, (i5 & 1024) != 0 ? null : bundle, (i5 & 2048) != 0 ? null : bundle2, (i5 & 4096) != 0 ? 0 : i3, i4);
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, java.lang.Object
    public boolean equals(Object obj) {
        if (!(obj instanceof MapLocationViewData)) {
            return false;
        }
        return super.equals(obj);
    }

    public final int getMapCoverLoadState() {
        return this.mapCoverLoadState;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, java.lang.Object
    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean isContentEquals(uln uln) {
        boolean z;
        boolean isContentEquals = super.isContentEquals(uln);
        boolean z2 = true;
        if (!(uln instanceof MapLocationViewData) || this.mapCoverLoadState != ((MapLocationViewData) uln).mapCoverLoadState) {
            z = false;
        } else {
            z = true;
        }
        if (!isContentEquals || !z) {
            z2 = false;
        }
        StringBuilder sb = new StringBuilder("isContentEquals result ");
        sb.append(z2);
        sb.append(" other ");
        sb.append(uln);
        sb.append(", this: ");
        sb.append(this);
        sb.append(", supperEquals ");
        sb.append(isContentEquals);
        sb.append(", otherMeet ");
        al2.b(sb, z, TAG, 3);
        return z2;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        boolean z;
        boolean needUpdateUI = super.needUpdateUI(uln);
        boolean z2 = true;
        if (this.mapCoverLoadState == 3) {
            z = true;
        } else {
            z = false;
        }
        if (!needUpdateUI && !z) {
            z2 = false;
        }
        StringBuilder sb = new StringBuilder("needUpdateUI result ");
        sb.append(z2);
        sb.append(" other ");
        sb.append(uln);
        sb.append(", this: ");
        sb.append(this);
        sb.append("， superResult ");
        sb.append(needUpdateUI);
        sb.append(", stateMeet ");
        al2.b(sb, z, TAG, 3);
        return z2;
    }

    public final void setMapCoverLoadState(int i) {
        this.mapCoverLoadState = i;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MapLocationViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, int i3, int i4) {
        super(str, i, str2, z, j, i2, str3, str4, str5, ax1, bundle, bundle2, i4);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        this.mapCoverLoadState = i3;
    }
}
