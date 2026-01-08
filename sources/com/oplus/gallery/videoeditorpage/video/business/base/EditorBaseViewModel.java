package com.oplus.gallery.videoeditorpage.video.business.base;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.spa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorBaseViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public class EditorBaseViewModel extends AndroidViewModel {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorBaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public static ipa y(ch6 ch6) {
        spa videoTrack;
        Intrinsics.checkNotNullParameter(ch6, "engine");
        MeicamTimeline t = ch6.t();
        if (t == null || (videoTrack = t.getVideoTrack(0)) == null) {
            return null;
        }
        return videoTrack.q3(ch6.B());
    }
}
