package com.oplus.gallery.videoeditorpage.video.business.music.source.local;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.videoeditorpage.R$string;
import kotlin.Metadata;

/* compiled from: ImportMusicFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/source/local/ImportMusicFragment;", "Lcom/oplus/gallery/videoeditorpage/video/business/music/source/local/BaseNetMusicFragment;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public class ImportMusicFragment extends BaseNetMusicFragment {
    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.local.BaseNetMusicFragment
    public final void T1() {
        Resources resources;
        super.T1();
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            int i = R$string.videoeditor_extract_music;
            S1(-1002, resources.getString(i), resources.getString(i));
            int i2 = R$string.videoeditor_text_music_local;
            S1(-1000, resources.getString(i2), resources.getString(i2));
        }
    }
}
