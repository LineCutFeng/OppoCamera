package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdStrategy.kt */
/* loaded from: classes10.dex */
public final class ya0 extends qk1 {
    public final Lazy c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final boolean i;
    public final List<doj> j;

    /* compiled from: AihdStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ai_face_hd", false, 6));
        }
    }

    public ya0() {
        int i;
        Lazy lazy = LazyKt.lazy(a.INSTANCE);
        this.c = lazy;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            i = R$string.picture3d_editor_text_ai_face_hd;
        } else {
            i = R$string.picture3d_editor_text_aihd;
        }
        this.d = i;
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = R$id.strategy_rm_specific_image_quality_enhance;
        this.i = true;
        int i2 = PageContainerSection.F;
        doj doj = PageContainerSection.H;
        doj doj2 = NotificationSection.s;
        doj doj3 = NotificationSection.s;
        doj doj4 = OperatingSection.x;
        doj doj5 = OperatingSection.x;
        doj doj6 = PreviewSection.e0;
        doj doj7 = PreviewSection.e0;
        doj doj8 = TransitionSection.y;
        doj doj9 = TransitionSection.y;
        doj doj10 = AihdSection.B;
        this.j = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, AihdSection.B});
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final boolean c() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final int e() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return this.g;
    }
}
