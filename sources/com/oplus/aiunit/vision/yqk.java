package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SimpleSlotDrawable.kt */
@SourceDebugExtension({"SMAP\nSimpleSlotDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleSlotDrawable.kt\ncom/oplus/gallery/business_lib/timeline/draw/SimpleSlotDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,67:1\n1#2:68\n66#3,8:69\n*S KotlinDebug\n*F\n+ 1 SimpleSlotDrawable.kt\ncom/oplus/gallery/business_lib/timeline/draw/SimpleSlotDrawable\n*L\n49#1:69,8\n*E\n"})
/* loaded from: classes8.dex */
public final class yqk extends zvk {
    public final Rect e;

    /* compiled from: SimpleSlotDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ yqk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yqk yqk) {
            super(0);
            this.this$0 = yqk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "draw bitmap:" + this.this$0.f13158a + " error:";
        }
    }

    public yqk(Bitmap bitmap, Rect rect) {
        super(bitmap);
        Rect rect2 = new Rect();
        this.e = rect2;
        if (rect != null) {
            rect2.set(rect);
        } else if (bitmap == null) {
        } else {
            if (bitmap.getWidth() > bitmap.getHeight()) {
                int width = (bitmap.getWidth() - bitmap.getHeight()) / 2;
                rect2.set(width, 0, bitmap.getHeight() + width, bitmap.getHeight());
                return;
            }
            int height = (bitmap.getHeight() - bitmap.getWidth()) / 2;
            rect2.set(0, height, bitmap.getWidth(), bitmap.getWidth() + height);
        }
    }

    @Override // com.oplus.aiunit.vision.zvk
    public final Rect a() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Object obj;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.f13158a;
        if (bitmap != null) {
            if (!(!a42.n(bitmap))) {
                bitmap = null;
            }
            if (bitmap != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    int i = this.c;
                    Paint paint = this.b;
                    Rect rect = this.e;
                    if (i != 0) {
                        float f = (float) i;
                        int save = canvas.save();
                        canvas.rotate(f, (float) getBounds().centerX(), (float) getBounds().centerY());
                        canvas.drawBitmap(bitmap, rect, getBounds(), paint);
                        canvas.restoreToCount(save);
                    } else {
                        canvas.drawBitmap(bitmap, rect, getBounds(), paint);
                    }
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r8 = Result.m102exceptionOrNullimpl(obj);
                if (r8 != null) {
                    kg8.m("SimpleSlotDrawable", 3, r8, new a(this));
                }
            }
        }
    }
}
