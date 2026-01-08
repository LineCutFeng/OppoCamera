package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.gallery.foundation.tracing.constant.AIEditGalleryError;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceStatus;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageQualityEnhanceVM.kt */
@SourceDebugExtension({"SMAP\nImageQualityEnhanceVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageQualityEnhanceVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceVM$checkAndExecute$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1060:1\n1#2:1061\n*E\n"})
/* loaded from: classes10.dex */
public final class kwa extends Lambda implements Function2<Boolean, ImageQualityEnhanceStatus, Unit> {
    final /* synthetic */ fwa this$0;

    /* compiled from: ImageQualityEnhanceVM.kt */
    @SourceDebugExtension({"SMAP\nImageQualityEnhanceVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageQualityEnhanceVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceVM$checkAndExecute$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1060:1\n1#2:1061\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ fwa this$0;

        /* compiled from: ImageQualityEnhanceVM.kt */
        /* renamed from: com.oplus.aiunit.vision.kwa$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0296a extends Lambda implements Function0<String> {
            public static final C0296a INSTANCE = new C0296a();

            public C0296a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkAndExecute] error, can't not previewBitmap";
            }
        }

        /* compiled from: ImageQualityEnhanceVM.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<checkAndExecute> isCurImageMayDeterioration=" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fwa fwa) {
            super(1);
            this.this$0 = fwa;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Size size;
            Size size2;
            boolean z;
            qlc qlc;
            mth mth;
            qlc qlc2;
            fwa fwa = this.this$0;
            if (!fwa.e) {
                if (bitmap == null) {
                    fwa.r(ImageQualityEnhanceStatus.UNKNOWN_ERROR);
                    kg8.s("ImageQualityEnhanceVM", 3, null, C0296a.INSTANCE, 4);
                    fwa fwa2 = this.this$0;
                    qlc qlc3 = fwa2.y;
                    if (qlc3 != null) {
                        cwa cwa = fwa2.v;
                        Intrinsics.checkNotNullParameter(qlc3, "mediaItem");
                        AIEditGalleryError aIEditGalleryError = AIEditGalleryError.ERROR_DOWNLOAD_PREVIEW_BITMAP;
                        if (cwa != null) {
                            sh6.a(EditExceptionType.PHOTO_EXCEPTION.ordinal(), aIEditGalleryError.getCode(), aIEditGalleryError.getMsg(), cwa.f3019a, qlc3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                k8i<Boolean> k8i = fwa.x;
                if (k8i != null) {
                    boolean z2 = false;
                    xpa xpa = fwa.c;
                    if (xpa == null || (qlc2 = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null) {
                        size = new Size(0, 0);
                    } else {
                        size = new Size(qlc2.R(), qlc2.y());
                    }
                    boolean z3 = fwa.q(0) || fwa.q(1);
                    kg8.c("ImageQualityEnhanceVM", 5, new wwa(z3));
                    if (xpa == null || (mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties")) == null) {
                        size2 = new Size(0, 0);
                    } else {
                        size2 = new Size(mth.b(), mth.a());
                    }
                    if (!(xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null)) {
                        Intrinsics.checkNotNullParameter(qlc, "<this>");
                        if (((qlc.u() >> 38) & 3) == 3) {
                            z = true;
                            kg8.c("ImageQualityEnhanceVM", 3, new xwa(size, z3, size2, z));
                            if ((z3 || Math.max(size2.getWidth(), size2.getHeight()) > 4096) && !z && Math.max(size.getWidth(), size.getHeight()) > 4096) {
                                z2 = true;
                            }
                            Boolean valueOf = Boolean.valueOf(z2);
                            kg8.c("ImageQualityEnhanceVM", 3, new b(valueOf.booleanValue()));
                            k8i.a(valueOf);
                        }
                    }
                    z = false;
                    kg8.c("ImageQualityEnhanceVM", 3, new xwa(size, z3, size2, z));
                    if (z3) {
                    }
                    z2 = true;
                    Boolean valueOf = Boolean.valueOf(z2);
                    kg8.c("ImageQualityEnhanceVM", 3, new b(valueOf.booleanValue()));
                    k8i.a(valueOf);
                }
                fwa fwa3 = this.this$0;
                fwa3.getClass();
                cwa cwa2 = new cwa();
                fwa3.v = cwa2;
                e9a h = fwa3.h();
                Integer valueOf2 = h != null ? Integer.valueOf(h.e()) : null;
                Intrinsics.checkNotNullParameter(cwa2, "imageQualityEnhanceTrackInfo");
                Intrinsics.checkNotNullParameter(bitmap, "inputBitmap");
                cwa2.b = (long) (bitmap.getHeight() * bitmap.getWidth());
                cwa2.f3019a = valueOf2 != null ? valueOf2.intValue() : -1;
                fwa fwa4 = this.this$0;
                fwa4.getClass();
                kg8.e("ImageQualityEnhanceVM", "execute.", null);
                k8i<Bitmap> k8i2 = fwa4.t;
                if (k8i2 != null) {
                    k8i2.a(bitmap);
                }
                fw4.a(fwa4, new pwa(fwa4));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kwa(fwa fwa) {
        super(2);
        this.this$0 = fwa;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, ImageQualityEnhanceStatus imageQualityEnhanceStatus) {
        invoke(bool.booleanValue(), imageQualityEnhanceStatus);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, ImageQualityEnhanceStatus imageQualityEnhanceStatus) {
        fwa fwa = this.this$0;
        if (!fwa.e) {
            if (z) {
                a aVar = new a(fwa);
                long currentTimeMillis = System.currentTimeMillis();
                xpa xpa = fwa.c;
                if (xpa != null) {
                    han.j(xpa, "PreviewVM/PreviewLoaded", new owa(fwa, aVar, currentTimeMillis));
                }
            } else if (imageQualityEnhanceStatus != null) {
                fwa.r(imageQualityEnhanceStatus);
            }
        }
    }
}
