package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTrackViewModel.kt */
/* loaded from: classes8.dex */
public final class k2h extends Lambda implements Function0<String[]> {
    public static final k2h INSTANCE = new k2h();

    public k2h() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String[] invoke() {
        return new String[]{"main_album_set_page", "picked_day_page", "picked_month_page", "picked_year_page", "timeline_page", "recommend_page", "from_widget_card", "from_camera", "from_file_manager", "file-manager-recent", "label_album"};
    }
}
