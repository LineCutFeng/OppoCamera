package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class thf extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public boolean f10357a;
    public final /* synthetic */ PhotoContainerSection b;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ float $positionOffset;
        final /* synthetic */ thf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, float f, thf thf) {
            super(0);
            this.$position = i;
            this.$positionOffset = f;
            this.this$0 = thf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[pageScrollFinishCallback] onPageScrolled, position: " + this.$position + ", positionOffset: " + this.$positionOffset + ", ifFirstSkipped: " + this.this$0.f10357a;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[pageScrollFinishCallback] enable ItemAnimator";
        }
    }

    public thf(PhotoContainerSection photoContainerSection) {
        this.b = photoContainerSection;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void b(int i, float f, int i2) {
        boolean z;
        kg8.c("PhotoContainerSection", 3, new a(i, f, this));
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!this.f10357a) {
                this.f10357a = true;
                return;
            }
            kg8.c("PhotoContainerSection", 3, b.INSTANCE);
            PhotoContainerSection.b0(this.b);
            this.f10357a = false;
        }
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void c(int i) {
    }
}
