package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import com.oplus.gallery.photo_page.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class c7g extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isCallFromXDRDialog;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ Drawable $preThumbnail;
    final /* synthetic */ x6g this$0;

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ OlivePhotoEditChecker.CheckResult $checkResult;
        final /* synthetic */ boolean $isCallFromXDRDialog;
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ Drawable $preThumbnail;
        final /* synthetic */ x6g this$0;

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.c7g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0126a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f2670a;

            static {
                int[] iArr = new int[OlivePhotoEditChecker.CheckResult.values().length];
                try {
                    iArr[OlivePhotoEditChecker.CheckResult.OVERTIME.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OlivePhotoEditChecker.CheckResult.Pass.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[OlivePhotoEditChecker.CheckResult.Fail.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[OlivePhotoEditChecker.CheckResult.Error.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f2670a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(OlivePhotoEditChecker.CheckResult checkResult, x6g x6g, qlc qlc, Function0<Unit> function0, Drawable drawable, boolean z) {
            super(0);
            this.$checkResult = checkResult;
            this.this$0 = x6g;
            this.$mediaItem = qlc;
            this.$onDone = function0;
            this.$preThumbnail = drawable;
            this.$isCallFromXDRDialog = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            int i = C0126a.f2670a[this.$checkResult.ordinal()];
            if (i == 1 || i == 2) {
                x6g x6g = this.this$0;
                qlc qlc = this.$mediaItem;
                Function0<Unit> function0 = this.$onDone;
                Drawable drawable = this.$preThumbnail;
                boolean z = this.$isCallFromXDRDialog;
                VideoEditSpecHelper videoEditSpecHelper = x6g.z;
                x6g.y(qlc, function0, drawable, z);
            } else if (i == 3) {
                kim.g(R$string.photopage_edit_toast_frame_too_hight);
                this.$onDone.invoke();
            } else if (i == 4) {
                kim.g(R$string.picture3d_editor_olive_photo_error_hint_broken);
                this.$onDone.invoke();
            }
        }
    }

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<OlivePhotoEditChecker.CheckResult> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ x6g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qlc qlc, x6g x6g) {
            super(0);
            this.$mediaItem = qlc;
            this.this$0 = x6g;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OlivePhotoEditChecker.CheckResult invoke() {
            new OlivePhotoEditChecker();
            return OlivePhotoEditChecker.a(x6g.z, this.$mediaItem, this.this$0.l);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c7g(qlc qlc, x6g x6g, Function0<Unit> function0, Drawable drawable, boolean z) {
        super(0);
        this.$mediaItem = qlc;
        this.this$0 = x6g;
        this.$onDone = function0;
        this.$preThumbnail = drawable;
        this.$isCallFromXDRDialog = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        fw4.d(new a((OlivePhotoEditChecker.CheckResult) qi8.b("PhotoMenuEditActionRule.checkOlivePhoto", new b(this.$mediaItem, this.this$0)), this.this$0, this.$mediaItem, this.$onDone, this.$preThumbnail, this.$isCallFromXDRDialog));
    }
}
