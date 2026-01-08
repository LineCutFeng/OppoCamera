package com.oplus.gallery.concisephotopage.ui.section.masktips;

import com.oplus.aiunit.vision.bq4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseMaskTipsSection.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<Boolean> {
    public static final a INSTANCE = new a();

    public a() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_authorizing_on_secondary_display", false, 6));
    }
}
