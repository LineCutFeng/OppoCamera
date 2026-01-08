package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.tjl;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.voe;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.IntelliFuncTrackDataHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FuncPresent.kt */
/* loaded from: classes9.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14403a = LazyKt.lazy(m.INSTANCE);

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends c {
        public final PhotoViewModel b;
        public final String c = "AiLighting";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final C0842a f;

        /* compiled from: FuncPresent.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.intelliRecommend.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0842a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0842a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_ai_lighting, false, null, 6);
                IntelliFuncTrackDataHelper.b(IntelliFuncTrackDataHelper.RecommendType.AI_LIGHTING);
            }
        }

        public a(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_ai_lighting_v2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_ai_lighting);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_ai_lighting_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new C0842a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends c {
        public final PhotoViewModel b;
        public final String c = "BestTake";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_ai_best_take, false, null, 6);
            }
        }

        public b(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_ai_best_take);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_menu_group_best_take);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_menu_group_best_take_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.intelliRecommend.c$c  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0843c extends c {
        public final PhotoViewModel b;
        public final String c = "DeBluring";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.intelliRecommend.c$c$a */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ C0843c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0843c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_ai_repair_deblur, false, null, 6);
                IntelliFuncTrackDataHelper.b(IntelliFuncTrackDataHelper.RecommendType.DE_BLUR);
            }
        }

        public C0843c(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_ai_repair_blur);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_debluring);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_debluring_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class d extends c {
        public final PhotoViewModel b;
        public final String c = "DeReflectiveLight";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar) {
                super(0);
                this.this$0 = dVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_ai_repair_dereflection, false, null, 6);
                IntelliFuncTrackDataHelper.b(IntelliFuncTrackDataHelper.RecommendType.DE_REFLECTION);
            }
        }

        public d(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_ai_repair_deReflection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_dereflection);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_dereflection_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class e extends c {
        public final PhotoViewModel b;
        public final String c = "GooglePassScan";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ e this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar) {
                super(0);
                this.this$0 = eVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.b.L().u(R$id.action_google_pass_scan, uic.a("add_to_google_wallet_click_source", 2), false);
            }
        }

        public e(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_google_pass_scan);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_google_wallet_scan);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_google_wallet_scan_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class f extends c {
        public final PhotoViewModel b;
        public final String c = "GroupPhoto";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ f this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(f fVar) {
                super(0);
                this.this$0 = fVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_group_photo, false, null, 6);
            }
        }

        public f(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(com.oplus.gallery.photo_page.R$string.photopage_photomenu_talkback_group_photo);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_menu_group_best_take);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_menu_group_best_take_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class g extends c {
        public final PhotoViewModel b;
        public final String c = "ImageQualityEnhance";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(g gVar) {
                super(0);
                this.this$0 = gVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_image_quality_enhance, false, null, 6);
                IntelliFuncTrackDataHelper.b(IntelliFuncTrackDataHelper.RecommendType.IMAGE_QUALITY_ENHANCE);
            }
        }

        public g(PhotoViewModel photoViewModel) {
            int i;
            Pair<? extends Drawable, ? extends Drawable> pair;
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            boolean e = bq4.e("is_realme_brand", false, 6);
            Context context = photoViewModel.getContext();
            if (e) {
                i = R$string.realme_image_quality_enhance_title;
            } else {
                i = R$string.image_quality_enhance_title;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            if (e) {
                Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_image_quality_enhance_realme);
                drawable = drawable == null ? b() : drawable;
                Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_image_quality_enhance_realme_night);
                pair = new Pair<>(drawable, drawable2 == null ? b() : drawable2);
            } else {
                Drawable drawable3 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_image_quality_enhance);
                drawable3 = drawable3 == null ? b() : drawable3;
                Drawable drawable4 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_image_quality_enhance_night);
                pair = new Pair<>(drawable3, drawable4 == null ? b() : drawable4);
            }
            this.e = pair;
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class h extends c {
        public final PhotoViewModel b;
        public final String c = "OcrScanner";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar) {
                super(0);
                this.this$0 = hVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_to_ocr_scanner, false, null, 6);
                ynm.c(kom.b, "2006007060", "2006007", null, false, new tjl(false), 12);
                IntelliFuncTrackDataHelper.b(IntelliFuncTrackDataHelper.RecommendType.TEXT_OCR);
            }
        }

        public h(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_text_ocr_scanner);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_ai_scanned);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_ai_scanned_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class i extends c {
        public final PhotoViewModel b;
        public final String c = "PasserbyEliminate";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ i this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(i iVar) {
                super(0);
                this.this$0 = iVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_passerby_eliminate, false, null, 6);
                IntelliFuncTrackDataHelper.b(IntelliFuncTrackDataHelper.RecommendType.PASSERBY);
            }
        }

        public i(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_ai_eliminate_passers);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_passerby_eliminate);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_passerby_eliminate_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class j extends c {
        public final PhotoViewModel b;
        public final String c = "PrivacyWatermark";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ j this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(j jVar) {
                super(0);
                this.this$0 = jVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_privacy_watermark, false, null, 6);
            }
        }

        public j(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_privacy_watermark);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_privacy_watermark);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_privacy_watermark_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class k extends c {
        public final PhotoViewModel b;
        public final String c = "TextOcr";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(k kVar) {
                super(0);
                this.this$0 = kVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                boolean z;
                if (!bq4.e("is_region_cn", false, 6) || TextUtils.isEmpty(y11.f.f())) {
                    z = false;
                } else if (csd.b(37)) {
                    z = true;
                } else {
                    z = Intrinsics.areEqual(voe.d(y11.f.f(), "support_super_text"), Boolean.TRUE);
                }
                if (z) {
                    PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_to_ocr_scanner_super_text, false, null, 6);
                } else {
                    PhotoMenuControlViewModel.v(this.this$0.b.L(), R$id.action_supertext, false, null, 6);
                }
                ynm.c(kom.b, "2006007060", "2006007", null, false, new tjl(false), 12);
                IntelliFuncTrackDataHelper.b(IntelliFuncTrackDataHelper.RecommendType.TEXT_OCR);
            }
        }

        public k(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_text_ocr);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_text_ocr);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_text_ocr_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class l extends c {
        public final PhotoViewModel b;
        public final String c = "TextTranslate";
        public final String d;
        public final Pair<? extends Drawable, ? extends Drawable> e;
        public final a f;

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ l this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(l lVar) {
                super(0);
                this.this$0 = lVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (y11.f.e().length() == 0) {
                    kg8.K(this.this$0.c, "clickFunc, translate package is not exit", null);
                } else {
                    String str = this.this$0.c;
                    kg8.e(str, "clickFunc, translate package is " + y11.f.e(), null);
                    this.this$0.b.I().h(false, true);
                    Intent intent = new Intent("oplus.intent.action.GLOBAL_TRANSLATION");
                    intent.setPackage(y11.f.e());
                    intent.putExtra("extra_from_package", this.this$0.b.getContext().getPackageName());
                    intent.putExtra("type", 1);
                    this.this$0.b.getContext().startForegroundService(intent);
                }
                ynm.c(kom.b, "2006007060", "2006007", null, false, new tjl(false), 12);
            }
        }

        public l(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.b = photoViewModel;
            String string = photoViewModel.getContext().getString(R$string.title_text_translate);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            Drawable drawable = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_text_translate);
            drawable = drawable == null ? b() : drawable;
            Intrinsics.checkNotNull(drawable);
            Drawable drawable2 = ContextCompat.getDrawable(photoViewModel.getContext(), R$drawable.photopage_ic_text_translate_night);
            drawable2 = drawable2 == null ? b() : drawable2;
            Intrinsics.checkNotNull(drawable2);
            this.e = new Pair<>(drawable, drawable2);
            this.f = new a(this);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Function0<Unit> a() {
            return this.f;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final Pair<Drawable, Drawable> c() {
            return this.e;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String d() {
            return this.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
        public final String e() {
            return this.d;
        }
    }

    /* compiled from: FuncPresent.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<a> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }

        /* compiled from: FuncPresent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Drawable {
            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
            }

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
            }
        }
    }

    public abstract Function0<Unit> a();

    public final Drawable b() {
        return (Drawable) this.f14403a.getValue();
    }

    public abstract Pair<Drawable, Drawable> c();

    public abstract String d();

    public abstract String e();
}
