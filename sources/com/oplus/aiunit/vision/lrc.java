package com.oplus.aiunit.vision;

import android.content.Context;
import com.meicam.sdk.NvsTimelineCaption;
import com.oplus.gallery.videoeditorpage.R$color;
import java.util.HashMap;

/* compiled from: MeicamVideoSubTitle.java */
/* loaded from: classes11.dex */
public final class lrc {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<NvsTimelineCaption, Integer> f6887a = new HashMap<>();

    public lrc(Context context) {
        new HashMap();
        f6887a.clear();
        context.getColor(R$color.videoeditor_common_list_view_background);
        context.getColor(R$color.videoeditor_watermark_shadow_color);
        context.getColor(R$color.videoeditor_subtitle_shadow_color);
    }
}
