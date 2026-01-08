package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import com.oplus.gallery.photo_page.R$string;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class wef implements uae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoConcisePlaybackSection f11666a;

    /* compiled from: PhotoConcisePlaybackSection.kt */
    /* loaded from: classes8.dex */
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

    /* compiled from: PhotoConcisePlaybackSection.kt */
    /* loaded from: classes8.dex */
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

    public wef(PhotoConcisePlaybackSection photoConcisePlaybackSection) {
        this.f11666a = photoConcisePlaybackSection;
    }

    @Override // com.oplus.aiunit.vision.uae
    public final void a(int i) {
        if (i == 2) {
            kg8.i("PhotoConcisePlaybackSection", a.INSTANCE, 2);
            kim.g(R$string.photopage_playback_failed);
        } else if (i == 3) {
            kg8.i("PhotoConcisePlaybackSection", b.INSTANCE, 2);
            COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
            this.f11666a.g0(true);
        }
    }

    @Override // com.oplus.aiunit.vision.uae
    public final void b() {
        COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
        this.f11666a.f0();
    }
}
