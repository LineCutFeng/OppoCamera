package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SaveInformationInitTask.kt */
/* loaded from: classes11.dex */
public final class tbj {

    /* renamed from: a  reason: collision with root package name */
    public final ITimeline f10281a;
    public final wcj b;

    public tbj(ITimeline iTimeline, wcj wcj) {
        Intrinsics.checkNotNullParameter(iTimeline, "timeline");
        Intrinsics.checkNotNullParameter(wcj, "saveVideoData");
        this.f10281a = iTimeline;
        this.b = wcj;
    }

    public final void a() {
        String str;
        ITimeline iTimeline = this.f10281a;
        if (iTimeline instanceof MeicamTimeline) {
            MeicamTimeline meicamTimeline = (MeicamTimeline) iTimeline;
            Intrinsics.checkNotNullParameter(meicamTimeline, "mCurrentTimeline");
            Iterator<? extends spa> it = meicamTimeline.getVideoTrackList().iterator();
            String str2 = null;
            String str3 = null;
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                spa spa = (spa) it.next();
                if (Intrinsics.areEqual(str, str3)) {
                    break;
                }
                for (ipa ipa : spa.s()) {
                    String filePath = ipa.getFilePath();
                    ubj.f10744a = filePath;
                    if (str3 == null) {
                        str3 = ubj.c(filePath);
                    } else if (!Intrinsics.areEqual(str3, str)) {
                        String c = ubj.c(ubj.f10744a);
                        if (c != null) {
                            List list = StringsKt__StringsKt.split$default(str3, new String[]{"+"}, false, 0, 6, (Object) null);
                            List list2 = StringsKt__StringsKt.split$default(str3, new String[]{"+"}, false, 0, 6, (Object) null);
                            boolean z = false;
                            if (str3.length() >= 2 && c.length() >= 2) {
                                try {
                                    double parseDouble = Double.parseDouble((String) list.get(0));
                                    double parseDouble2 = Double.parseDouble((String) list.get(1));
                                    double parseDouble3 = Double.parseDouble((String) list2.get(0));
                                    double parseDouble4 = Double.parseDouble((String) list2.get(1));
                                    if (Math.abs(parseDouble - parseDouble3) < 0.001d && Math.abs(parseDouble2 - parseDouble4) < 0.001d) {
                                        z = true;
                                    }
                                } catch (NumberFormatException unused) {
                                    kg8.l("SaveInformationUtils", 3, "[isLocationNearly] firstLatLongitude: " + list + " , secondLatLongitude: " + list2 + " , mCurrentUri: " + ubj.f10744a, null);
                                }
                            }
                            if (!z) {
                                str3 = str;
                            }
                        }
                    }
                }
            }
            if (str3 == null) {
                str3 = str;
            }
            wcj wcj = this.b;
            wcj.getClass();
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            wcj.g = str3;
            Intrinsics.checkNotNullParameter(meicamTimeline, "mCurrentTimeline");
            for (spa spa2 : meicamTimeline.getVideoTrackList()) {
                if (Intrinsics.areEqual(str, str2)) {
                    break;
                }
                for (ipa ipa2 : spa2.s()) {
                    String filePath2 = ipa2.getFilePath();
                    ubj.f10744a = filePath2;
                    if (str2 == null) {
                        str2 = ubj.e(filePath2);
                    } else if (!Intrinsics.areEqual(str2, str)) {
                        String e = ubj.e(ubj.f10744a);
                        if (e != null && !Intrinsics.areEqual(e, str2)) {
                            str2 = str;
                        }
                    }
                }
            }
            if (str2 != null) {
                str = str2;
            }
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            wcj.h = str;
        }
    }
}
