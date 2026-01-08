package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateQueuingExperienceInterceptor.kt */
/* loaded from: classes10.dex */
public final class fb extends um1<Bundle> {
    public final Context e;
    public final Lazy f = LazyKt.lazy(e.INSTANCE);

    /* compiled from: AIEliminateQueuingExperienceInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a implements c3a<ai5> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fb f4059a;

        public a(fb fbVar) {
            this.f4059a = fbVar;
        }

        @Override // com.oplus.aiunit.vision.c3a
        public final void a(ai5 ai5) {
            Intrinsics.checkNotNullParameter(ai5, "alert");
            AISettings.startLLMGuidePage(this.f4059a.e);
        }
    }

    /* compiled from: AIEliminateQueuingExperienceInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b implements d3a<ai5> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fb f4060a;

        public b(fb fbVar) {
            this.f4060a = fbVar;
        }

        @Override // com.oplus.aiunit.vision.d3a
        public final void a(y2a y2a) {
            ai5 ai5 = (ai5) y2a;
            Intrinsics.checkNotNullParameter(ai5, "alert");
            z2a z2a = this.f4060a.b;
            if (z2a != null) {
                z2a.a(ai5.d);
            }
        }
    }

    /* compiled from: AIEliminateQueuingExperienceInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class c implements b3a<ai5> {
        @Override // com.oplus.aiunit.vision.b3a
        public final void a(y2a y2a) {
            Intrinsics.checkNotNullParameter((ai5) y2a, "alert");
        }
    }

    /* compiled from: AIEliminateQueuingExperienceInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class d implements pca<ai5> {
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
            if (r4.getAction() == 1) goto L_0x0016;
         */
        @Override // com.oplus.aiunit.vision.pca
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean a(com.oplus.aiunit.vision.y2a r2, int r3, android.view.KeyEvent r4) {
            /*
                r1 = this;
                com.oplus.aiunit.vision.ai5 r2 = (com.oplus.aiunit.vision.ai5) r2
                java.lang.String r1 = "alert"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                r1 = 4
                r0 = 0
                if (r3 != r1) goto L_0x001b
                if (r4 == 0) goto L_0x0015
                int r1 = r4.getAction()
                r3 = 1
                if (r1 != r3) goto L_0x0015
                goto L_0x0016
            L_0x0015:
                r3 = r0
            L_0x0016:
                if (r3 == 0) goto L_0x001b
                r2.dismiss()
            L_0x001b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fb.d.a(com.oplus.aiunit.vision.y2a, int, android.view.KeyEvent):boolean");
        }
    }

    /* compiled from: AIEliminateQueuingExperienceInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("ai_eliminate_detect_state", 0));
        }
    }

    public fb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean z;
        if (e() == 8 || e() == 9 || e() == 10) {
            z = true;
        } else {
            z = false;
        }
        nl.f("[shouldIntercept] isQueued:", z, "AIEliminateQueuingExperienceInterceptor", null);
        return z;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        String str;
        String str2;
        String str3;
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        int attrColor = COUIContextUtil.getAttrColor(this.e, R$attr.gColorPrimary, 0);
        if (e() == 9) {
            str = d().getString(R$string.picture3d_editor_text_eliminate_queuing_tips_title_already);
        } else {
            str = d().getString(R$string.picture3d_editor_text_eliminate_queuing_tips_title);
        }
        Intrinsics.checkNotNull(str);
        if (e() == 9) {
            str2 = d().getString(R$string.picture3d_editor_text_eliminate_queuing_tips_desc_already);
        } else {
            str2 = d().getString(R$string.picture3d_editor_text_eliminate_queuing_tips_desc);
        }
        Intrinsics.checkNotNull(str2);
        if (e() == 9) {
            str3 = d().getString(R$string.picture3d_editor_text_eliminate_queuing_tips_btn_look_progress);
        } else {
            str3 = d().getString(R$string.picture3d_editor_text_eliminate_queuing_tips_btn_queue_to_experience);
        }
        Intrinsics.checkNotNull(str3);
        String string = d().getString(R$string.picture3d_editor_text_eliminate_queuing_tips_btn_use_current_version);
        String string2 = d().getString(com.oplus.gallery.basebiz.R$string.common_cancel);
        a aVar = new a(this);
        b bVar = new b(this);
        c cVar = new c();
        d dVar = new d();
        ai5 ai5 = new ai5(context, str, str2, 11, string2, string, str3, attrColor);
        ai5.i = cVar;
        ai5.j = bVar;
        ai5.k = aVar;
        ai5.l = dVar;
        return ai5;
    }

    public final Resources d() {
        return this.e.getResources();
    }

    public final int e() {
        return ((Number) this.f.getValue()).intValue();
    }
}
