package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.foundation.tracing.constant.PictureTrackConstant$Value$MenuOperationResult;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuGifActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuGifActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuGifActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGifActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n1#1,363:1\n1#2:364\n127#3:365\n*S KotlinDebug\n*F\n+ 1 PhotoMenuGifActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGifActionRule\n*L\n268#1:365\n*E\n"})
/* loaded from: classes8.dex */
public final class gag extends j3g {
    public final BaseFragment k;
    public final BaseActivity l;
    public boolean n;
    public final String m = "";
    public final Lazy o = LazyKt.lazy(lag.INSTANCE);

    /* compiled from: PhotoMenuGifActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGifActionRule", f = "PhotoMenuGifActionRule.kt", i = {0, 0, 0, 0}, l = {266}, m = "getThumbnailParam", n = {"this", "thumbnail", "constraintDisplayRect", "contentDisplayRect"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* loaded from: classes8.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ gag this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gag gag, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = gag;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.u(this);
        }
    }

    /* compiled from: PhotoMenuGifActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doPrepareEditImageParam] why is containerSection null, no config? CHECK CODE!";
        }
    }

    /* compiled from: PhotoMenuGifActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $requestCode;
        final /* synthetic */ int $resultCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(0);
            this.$requestCode = i;
            this.$resultCode = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleResult], requestCode = " + this.$requestCode + "  resultCode = " + this.$resultCode;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gag(int i, PhotoViewModel photoViewModel, BaseFragment baseFragment, BaseActivity baseActivity, PhotoEditorType photoEditorType, csf csf, int[] iArr) {
        super("PhotoMenuGifActionRule", i, photoViewModel, iArr, csf);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(photoEditorType, "editType");
        Intrinsics.checkNotNullParameter("", "invokerToken");
        this.k = baseFragment;
        this.l = baseActivity;
    }

    public static final void r(Map map, Function0 function0, gag gag) {
        gag.getClass();
        if (!ypc.c().a().booleanValue()) {
            kim.g(R$string.photopage_menu_can_not_create_multiple_editor_and_export);
            kg8.b("PhotoMenuGifActionRule", 3, "[doEnterGifEdit] have exist a video engine, can't enter. ignore!");
            function0.invoke();
            return;
        }
        e.b bVar = new e.b(new e.a(null, new w9g(new x9g(map, function0, gag)), 15), false, Float.valueOf(0.6f), null, 8);
        PhotoPageManagementViewModel S = gag.c.S();
        S.getClass();
        Intrinsics.checkNotNullParameter(bVar, "photoDecorationState");
        PhotoPageManagementViewModel.I(S.z, bVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object s(com.oplus.aiunit.vision.gag r7, com.oplus.aiunit.vision.qlc r8, kotlin.coroutines.Continuation r9) {
        /*
        // Method dump skipped, instructions count: 255
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gag.s(com.oplus.aiunit.vision.gag, com.oplus.aiunit.vision.qlc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00cd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object t(com.oplus.aiunit.vision.gag r7, com.oplus.aiunit.vision.qlc r8, kotlin.coroutines.Continuation r9) {
        /*
        // Method dump skipped, instructions count: 250
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gag.t(com.oplus.aiunit.vision.gag, com.oplus.aiunit.vision.qlc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        boolean z;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "29", null, null, 6);
        ynm.c(kom.b, "2006011007", "2006011", null, false, new ey4(0, 2, -1), 12);
        if (a(photoItemViewData, qlc)) {
            kg8.c("PhotoMenuGifActionRule", 3, eag.INSTANCE);
            kim.g(com.oplus.gallery.basebiz.R$string.base_loading_photo_tip);
            function0.invoke();
            return;
        }
        PhotoViewModel photoViewModel = this.c;
        Boolean bool = (Boolean) ((LiveData) photoViewModel.S().l.getValue()).getValue();
        if (bool == null) {
            z = false;
        } else {
            Intrinsics.checkNotNull(bool);
            z = bool.booleanValue();
        }
        this.n = z;
        int f = bq4.f("editor_olive_to_gif_max_duration", 0);
        if (m65.I(qlc.n())) {
            GifSynthesisSpecificationChecker gifSynthesisSpecificationChecker = GifSynthesisSpecificationChecker.f13557a;
            CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(photoViewModel);
            long n = qlc.n();
            y9g y9g = y9g.INSTANCE;
            z9g z9g = new z9g(this, qlc, function0);
            gifSynthesisSpecificationChecker.getClass();
            GifSynthesisSpecificationChecker.b(viewModelScope, n, y9g, z9g);
        } else if (vlc.r(qlc)) {
            photoViewModel.D().j(this.l, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_GIF_SYNTHESIS, new aag(function0), new bag(this, qlc, f, function0));
        }
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void i(int i, int i2, Intent intent) {
        PictureTrackConstant$Value$MenuOperationResult pictureTrackConstant$Value$MenuOperationResult;
        Unit unit;
        kg8.i("PhotoMenuGifActionRule", new c(i, i2), 2);
        PhotoViewModel photoViewModel = this.c;
        if (i == 7 && i2 == -1) {
            kg8.e("PhotoMenuGifActionRule", "handleResultRefresh", null);
            if (intent != null) {
                PhotoInputArgumentsViewModel.t(photoViewModel.J(), intent, new Function4<Intent, Boolean, fue, fue, Unit>(this) { // from class: com.oplus.aiunit.vision.hag
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Intent intent2, Boolean bool, fue fue, fue fue2) {
                        invoke(intent2, bool.booleanValue(), fue, fue2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Intent intent2, boolean z, fue fue, fue fue2) {
                        Integer num;
                        Intrinsics.checkNotNullParameter(intent2, "p0");
                        Intrinsics.checkNotNullParameter(fue, "p2");
                        Intrinsics.checkNotNullParameter(fue2, "p3");
                        gag gag = (gag) this.receiver;
                        PhotoViewModel photoViewModel2 = gag.c;
                        if (z) {
                            Bundle extras = intent2.getExtras();
                            Bundle bundle = extras != null ? new Bundle(extras) : new Bundle();
                            bundle.putString("media-set-path", fue2.toString());
                            bundle.putString("media-item-path", fue.toString());
                            bundle.putString("media_model_type", "/Local/LocalAlbum");
                            bundle.putBoolean("not_display_cshot_btn", true);
                            bundle.putBoolean("from_timeline_page", true);
                            bundle.putCharSequence("navigate_title_text", null);
                            PhotoInputArgumentsViewModel.c value = photoViewModel2.J().n.getValue();
                            if (!(value == null || (num = value.s) == null)) {
                                bundle.putInt("init_screen_orientation", num.intValue());
                            }
                            bundle.putBoolean("display_set_cover_menu", photoViewModel2.H().w());
                            kg8.P("PhotoMenuGifActionRule", null, jag.INSTANCE, 2);
                            tjf E = photoViewModel2.E();
                            E.getClass();
                            kg8.x("PhotoContentLoadingViewModel", 3, new qkf(true));
                            E.s = true;
                            oxc oxc = gag.e;
                            if (oxc != null) {
                                oxc.b(e65.c(gag.l), bundle);
                                return;
                            }
                            return;
                        }
                        kg8.P("PhotoMenuGifActionRule", null, kag.INSTANCE, 2);
                        PhotoInputArgumentsViewModel.r(photoViewModel2.J(), 0, fue.toString(), intent2.getData(), intent2.getType(), 1);
                    }
                });
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.P("PhotoMenuGifActionRule", null, iag.INSTANCE, 2);
            }
        }
        PhotoPageManagementViewModel.n(photoViewModel.S(), false, null, 6);
        if (i2 == -1) {
            pictureTrackConstant$Value$MenuOperationResult = PictureTrackConstant$Value$MenuOperationResult.SUCCESS;
        } else if (i2 != 0) {
            pictureTrackConstant$Value$MenuOperationResult = PictureTrackConstant$Value$MenuOperationResult.FAIL;
        } else {
            pictureTrackConstant$Value$MenuOperationResult = PictureTrackConstant$Value$MenuOperationResult.CANCEL;
        }
        ExtraMap extraMap = new ExtraMap();
        extraMap.putString("oper_result", pictureTrackConstant$Value$MenuOperationResult.getResultCode());
        j3g.p(this, "34", extraMap, null, 4);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v6, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v8, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v14, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v15, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v16, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00db  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object u(kotlin.coroutines.Continuation<? super kotlin.Triple<? extends android.graphics.drawable.Drawable, android.graphics.Rect, android.graphics.Rect>> r15) {
        /*
        // Method dump skipped, instructions count: 239
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gag.u(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
