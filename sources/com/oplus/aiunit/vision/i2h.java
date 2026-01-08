package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTrackViewModel.kt */
/* loaded from: classes8.dex */
public final class i2h extends Lambda implements Function0<String[]> {
    public static final i2h INSTANCE = new i2h();

    public i2h() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String[] invoke() {
        return new String[]{"picked_day_page", "picked_month_page", "picked_year_page"};
    }
}
