package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.abn;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.mapability.network.BaseResponseVO;
import com.oplus.gallery.framework.mapability.network.MapConfigVO;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: CountryCodePositionDecoder.kt */
/* loaded from: classes9.dex */
public final class nw4 implements x41<BaseResponseVO> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pw4 f7802a;
    public final /* synthetic */ Context b;

    public nw4(pw4 pw4, Context context) {
        this.f7802a = pw4;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.x41
    public final void onFailed(int i, String str) {
        kg8.l("CountryCodePositionDecoder", 3, dl2.a("checkUpdateConfigAsync faile code ", i, ", msg ", str), null);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.x41
    public final void onSuccess(BaseResponseVO baseResponseVO) {
        boolean z;
        abn abn;
        BaseResponseVO baseResponseVO2 = baseResponseVO;
        kg8.b("CountryCodePositionDecoder", 3, "checkUpdateConfigAsync onSuccess " + baseResponseVO2);
        if (baseResponseVO2 == null) {
            kg8.G(3, "CountryCodePositionDecoder", "checkUpdateConfigAsync no request return from net");
            return;
        }
        List<MapConfigVO> data = baseResponseVO2.getData();
        List<MapConfigVO> list = data;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.G(3, "CountryCodePositionDecoder", "checkUpdateConfigAsync mapConfigVOList is null or empty from net, return");
            return;
        }
        pw4 pw4 = this.f7802a;
        pw4.getClass();
        List<MapConfigVO> list2 = data;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (MapConfigVO mapConfigVO : list2) {
            String version = mapConfigVO.getVersion();
            if (version == null) {
                version = "";
            }
            arrayList.add(abn.a.a(version));
        }
        List sortedDescending = CollectionsKt.sortedDescending(arrayList);
        if (!sortedDescending.isEmpty()) {
            abn = (abn) sortedDescending.get(0);
        } else {
            abn = null;
        }
        kg8.b("CountryCodePositionDecoder", 3, "getLatestVersion input " + data + " result " + abn);
        for (MapConfigVO mapConfigVO2 : list2) {
            v6c v6c = new v6c(this.b, mapConfigVO2, pw4.e);
            pw4.f8717a.j4(IDownloadAbility.Priority.BACKGROUND, new ow4(v6c, abn, pw4), v6c, true);
        }
    }
}
