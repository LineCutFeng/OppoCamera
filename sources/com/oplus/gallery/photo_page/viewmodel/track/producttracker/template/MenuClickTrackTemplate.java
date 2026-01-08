package com.oplus.gallery.photo_page.viewmodel.track.producttracker.template;

import com.oplus.aiunit.vision.qlc;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.PictureTrackTemplate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MenuClickTrackTemplate.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/MenuClickTrackTemplate;", "Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate;", "Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate$a;", "pictureTrackEntry", "", "value", "Lcom/oplus/gallery/foundation/util/collections/ExtraMap;", "extraMap", "<init>", "(Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate$a;Ljava/lang/String;Lcom/oplus/gallery/foundation/util/collections/ExtraMap;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MenuClickTrackTemplate extends PictureTrackTemplate {
    public final ExtraMap e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuClickTrackTemplate(PictureTrackTemplate.a aVar, String str, ExtraMap extraMap) {
        super(aVar, str);
        Intrinsics.checkNotNullParameter(aVar, "pictureTrackEntry");
        this.e = extraMap;
    }

    @Override // com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.PictureTrackTemplate
    public final void b(qlc qlc, Map map) {
        String str;
        Intrinsics.checkNotNullParameter(map, "trackItems");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        String valueOf = String.valueOf(qlc.q());
        String str2 = "1";
        if (qlc.U()) {
            str = "0";
        } else {
            str = str2;
        }
        if (qlc.G() == 1) {
            str2 = "2";
        }
        map.put("item_id", this.d);
        map.put("photo_time", valueOf);
        map.put("photo_address", "");
        map.put(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, "");
        map.put(ProgressHelper.FILE_TYPE, str2);
        map.put("favorite_state", str);
        PictureTrackTemplate.a aVar = this.c;
        map.put("photo_window_state", aVar.d);
        map.put("call_package", aVar.c);
        String str3 = aVar.f14648a;
        if (str3 != null) {
            map.put("back_title", str3);
        }
        ExtraMap extraMap = this.e;
        if (extraMap != null) {
            map.putAll(extraMap);
        }
    }
}
