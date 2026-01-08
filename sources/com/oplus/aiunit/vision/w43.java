package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.pictureeditorpage.app.border.caption.CaptionTextView;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class w43 implements EditableDrawable.a, t51 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f11550a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w43(Object obj, Object obj2) {
        this.f11550a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.t51
    public final boolean a(Path path, SensitiveRegion sensitiveRegion) {
        Canvas canvas = (Canvas) this.f11550a;
        Paint paint = (Paint) this.b;
        Intrinsics.checkNotNullParameter(canvas, "$canvas");
        Intrinsics.checkNotNullParameter(paint, "$paint");
        Intrinsics.checkNotNullParameter(path, "path");
        canvas.drawPath(path, paint);
        return false;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.a
    public final RectF f() {
        RectF rectF = (RectF) this.f11550a;
        CaptionTextView captionTextView = (CaptionTextView) this.b;
        int i = CaptionTextView.w;
        Intrinsics.checkNotNullParameter(captionTextView, "this$0");
        if (rectF != null) {
            return rectF;
        }
        cy8 cy8 = captionTextView.c;
        if (cy8 != null) {
            return cy8.q();
        }
        return null;
    }
}
