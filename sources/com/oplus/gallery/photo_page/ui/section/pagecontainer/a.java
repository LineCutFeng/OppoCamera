package com.oplus.gallery.photo_page.ui.section.pagecontainer;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.R$id;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailViewModeControl.kt */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14423a = LazyKt.lazy(C0844a.INSTANCE);
    public final MutableLiveData<List<b>> b = new MutableLiveData<>();
    public final HashSet<View> c = new HashSet<>();

    /* compiled from: DetailViewModeControl.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.pagecontainer.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0844a extends Lambda implements Function0<List<? extends Integer>> {
        public static final C0844a INSTANCE = new C0844a();

        public C0844a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.Integer>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends Integer> invoke() {
            return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.fl_playback_container), Integer.valueOf(R$id.iv_proxdr), Integer.valueOf(R$id.iv_text_ocr), Integer.valueOf(R$id.vs_thumb_line), Integer.valueOf(R$id.rv_thumb_line), Integer.valueOf(R$id.hsv_playback_progress_container), Integer.valueOf(R$id.bottom_blur_bg), Integer.valueOf(R$id.top_blur_bg), Integer.valueOf(R$id.navibar_placeholder), Integer.valueOf(R$id.fl_lens)});
        }
    }
}
