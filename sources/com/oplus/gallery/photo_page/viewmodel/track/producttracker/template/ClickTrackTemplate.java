package com.oplus.gallery.photo_page.viewmodel.track.producttracker.template;

import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.qlc;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.PictureTrackTemplate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClickTrackTemplate.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/ClickTrackTemplate;", "Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate;", "Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate$a;", "pictureTrackEntry", "", "value", "<init>", "(Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate$a;Ljava/lang/String;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ClickTrackTemplate extends PictureTrackTemplate {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ClickTrackTemplate(PictureTrackTemplate.a aVar, String str) {
        super(aVar, str);
        Intrinsics.checkNotNullParameter(aVar, "pictureTrackEntry");
    }

    @Override // com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.PictureTrackTemplate
    public final void b(qlc qlc, Map map) {
        String str;
        Intrinsics.checkNotNullParameter(map, "trackItems");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        String l = hma.l(qlc.w());
        if (qlc.G() == 1) {
            str = "2";
        } else {
            str = "1";
        }
        map.put("touch_event", this.d);
        map.put(ProgressHelper.FILE_TYPE, str);
        map.put(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, l);
        PictureTrackTemplate.a aVar = this.c;
        String str2 = aVar.f14648a;
        if (str2 != null) {
            map.put("back_title", str2);
        }
        String str3 = aVar.c;
        if (str3 != null) {
            map.put("call_package", str3);
        }
        map.put("photo_window_state", aVar.d);
    }
}
