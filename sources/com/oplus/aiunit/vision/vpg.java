package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackOverlay.kt */
/* loaded from: classes9.dex */
public final class vpg implements uae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackOverlay f11368a;

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[playIfPrepared] invalidate player";
        }
    }

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[playIfPrepared] player preparing,pls waiting";
        }
    }

    public vpg(PhotoPlaybackOverlay photoPlaybackOverlay) {
        this.f11368a = photoPlaybackOverlay;
    }

    @Override // com.oplus.aiunit.vision.uae
    public final void a(int i) {
        if (i == 2) {
            kg8.i("PhotoPlaybackOverlay", a.INSTANCE, 2);
            kim.g(R$string.photopage_playback_failed);
        } else if (i == 3) {
            kg8.i("PhotoPlaybackOverlay", b.INSTANCE, 2);
            PhotoPlaybackOverlay photoPlaybackOverlay = this.f11368a;
            photoPlaybackOverlay.i(false);
            photoPlaybackOverlay.h(true);
        }
    }

    @Override // com.oplus.aiunit.vision.uae
    public final void b() {
        this.f11368a.g();
    }
}
