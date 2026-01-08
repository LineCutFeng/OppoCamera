package com.oplus.aiunit.vision;

import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PhotoPageThemeManager.kt */
/* loaded from: classes8.dex */
public final class llg {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f6827a;
    public boolean c;
    public final MutableStateFlow<klg> b = StateFlowKt.MutableStateFlow(a());
    public final Lazy d = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PhotoPageThemeManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_local_hdr_only", false, 6));
        }
    }

    public llg(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.f6827a = photoViewModel;
    }

    public final klg a() {
        if (!COUIDarkModeUtil.isNightMode(this.f6827a.getContext())) {
            boolean z = false;
            if (!this.c) {
                z = bq4.e("feature_is_support_photo_page_light_theme", false, 6);
            }
            if (z) {
                return klg.i;
            }
        }
        return klg.j;
    }
}
