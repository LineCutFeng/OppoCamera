package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.oplus.aiunit.vision.ula;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection;
import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class r54 implements yda, ula.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9282a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r54(Object obj, Object obj2, Object obj3) {
        this.f9282a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // com.oplus.aiunit.vision.yda
    public final void i() {
        kg8.m("CodecHelper", 3, null, new Function0((Rect) this.f9282a, (BitmapFactory.Options) this.b, (String) this.c) { // from class: com.oplus.aiunit.vision.d64

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Rect f3124a;
            public final /* synthetic */ BitmapFactory.Options b;
            public final /* synthetic */ String c;

            {
                this.f3124a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StringBuilder sb = new StringBuilder("decodeThumbnailForSpecialRatio: err,,rect=");
                sb.append(this.f3124a);
                sb.append(",options=");
                sb.append(g42.a(this.b));
                return q62.a(que.b, this.c, sb);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ula.a
    public final void onSuccess(PicPrivacyParser.InitResult initResult) {
        PreviewMosaicSection previewMosaicSection = (PreviewMosaicSection) this.f9282a;
        g4j g4j = (g4j) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        Intrinsics.checkNotNullParameter(previewMosaicSection, "this$0");
        Intrinsics.checkNotNullParameter(g4j, "$topState");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        if (initResult == null || initResult.skillVersion != 2) {
            fyj fyj = previewMosaicSection.g;
            if (fyj != null) {
                Context applicationContext = previewMosaicSection.e.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                fyj.b(applicationContext, bitmap, new PreviewMosaicSection.a(previewMosaicSection, g4j));
                return;
            }
            return;
        }
        previewMosaicSection.n(true, g4j);
    }
}
