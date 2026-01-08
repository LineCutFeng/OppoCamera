package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.util.Log;
import android.util.Size;
import android.widget.TextView;
import androidx.graphics.opengl.GLThread;
import com.oplus.aiunit.vision.c85;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$string;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class cg8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2783a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cg8(int i, Object obj, Object obj2) {
        this.f2783a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2;
        int i3 = this.f2783a;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                GLThread.start$lambda$3$lambda$2((Handler) obj2, (GLThread) obj);
                return;
            case 1:
                String[] strArr = zb0.F;
                ((zb0) obj2).D((Set) obj, 1);
                return;
            default:
                Toolkit toolkit = (Toolkit) obj2;
                PaintView.MenuType menuType = (PaintView.MenuType) obj;
                Intrinsics.checkNotNullParameter(toolkit, "this$0");
                Intrinsics.checkNotNullParameter(menuType, "$type");
                c85 c85 = toolkit.getLassoMenuHelper();
                if (c85 != null) {
                    Intrinsics.checkNotNullParameter(menuType, "type");
                    PaintView paintView = c85.b;
                    Context context = paintView.getContext();
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            Log.e("PAINT", "changeMenu return");
                            return;
                        }
                    }
                    int i4 = c85.a.f2679a[menuType.ordinal()];
                    Lazy lazy = c85.c;
                    Lazy lazy2 = c85.e;
                    Lazy lazy3 = c85.f;
                    if (i4 == 1) {
                        b85 b85 = (b85) lazy.getValue();
                        b85.a();
                        PaintView paintView2 = b85.f2254a;
                        if (paintView2.getRotateIconPositionY() < paintView2.getMenuPositionY() - ((float) (paintView2.getMenuHeightValue() / 2))) {
                            f = paintView2.getRotateIconPositionY();
                        } else {
                            f = paintView2.getMenuPositionY() - ((float) (paintView2.getMenuHeightValue() / 2));
                        }
                        Ref.IntRef intRef = new Ref.IntRef();
                        float f7 = b85.b;
                        int i5 = (f > (((float) b85.getHeight()) + f7) ? 1 : (f == (((float) b85.getHeight()) + f7) ? 0 : -1));
                        boolean z2 = b85.e;
                        Size size = b85.d;
                        if (i5 < 0) {
                            if (paintView2.getRotateIconPositionY() > paintView2.getMenuPositionY() + ((float) (paintView2.getMenuHeightValue() / 2))) {
                                f5 = paintView2.getRotateIconPositionY();
                            } else {
                                f5 = paintView2.getMenuPositionY() + ((float) (paintView2.getMenuHeightValue() / 2));
                            }
                            int i6 = (int) (f5 + f7);
                            intRef.element = i6;
                            intRef.element = i6 - paintView2.getHeight();
                            Toolkit toolkit$paint_release = paintView2.getToolkit$paint_release();
                            if (toolkit$paint_release == null || toolkit$paint_release.getOrientation() != 0) {
                                z = false;
                            }
                            if (z) {
                                int i7 = intRef.element;
                                Toolkit toolkit$paint_release2 = paintView2.getToolkit$paint_release();
                                Intrinsics.checkNotNull(toolkit$paint_release2);
                                if (i7 > (-(b85.getHeight() + toolkit$paint_release2.getHeight()))) {
                                    Toolkit toolkit$paint_release3 = paintView2.getToolkit$paint_release();
                                    Intrinsics.checkNotNull(toolkit$paint_release3);
                                    intRef.element = -(b85.getHeight() + toolkit$paint_release3.getHeight());
                                }
                            } else if (intRef.element > (-b85.getHeight())) {
                                intRef.element = -b85.getHeight();
                            }
                            f3 = b85.c;
                            if (z2) {
                                if ((paintView2.getRotateIconPositionX() - ((float) b85.getWidth())) - f3 >= 0.0f) {
                                    i2 = size.getWidth();
                                    f6 = paintView2.getRotateIconPositionX() - f3;
                                } else {
                                    i2 = size.getWidth();
                                    f6 = paintView2.getRotateIconPositionX() + ((float) b85.getWidth()) + f3;
                                }
                                i = -(i2 - ((int) f6));
                                paintView2.post(new Runnable(i, intRef) { // from class: com.oplus.aiunit.vision.a85
                                    public final /* synthetic */ int b;
                                    public final /* synthetic */ Ref.IntRef c;

                                    {
                                        this.b = r2;
                                        this.c = r3;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        b85 b852 = b85.this;
                                        Intrinsics.checkNotNullParameter(b852, "this$0");
                                        Ref.IntRef intRef2 = this.c;
                                        Intrinsics.checkNotNullParameter(intRef2, "$yoff");
                                        b852.showAsDropDown(b852.f2254a, this.b, intRef2.element);
                                    }
                                });
                                ((g85) lazy2.getValue()).dismiss();
                                ((f85) lazy3.getValue()).dismiss();
                                return;
                            } else if ((paintView2.getRotateIconPositionX() - ((float) b85.getWidth())) - f3 >= 0.0f) {
                                f4 = paintView2.getRotateIconPositionX() - ((float) b85.getWidth());
                                f2 = f4 - f3;
                            } else {
                                f2 = paintView2.getRotateIconPositionX() + f3;
                            }
                        } else {
                            intRef.element = (int) (((f - ((float) paintView2.getHeight())) - f7) - ((float) b85.getHeight()));
                            if (z2) {
                                i = (-size.getWidth()) + ((int) paintView2.getMenuPositionX()) + (b85.getWidth() / 2);
                                paintView2.post(new Runnable(i, intRef) { // from class: com.oplus.aiunit.vision.a85
                                    public final /* synthetic */ int b;
                                    public final /* synthetic */ Ref.IntRef c;

                                    {
                                        this.b = r2;
                                        this.c = r3;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        b85 b852 = b85.this;
                                        Intrinsics.checkNotNullParameter(b852, "this$0");
                                        Ref.IntRef intRef2 = this.c;
                                        Intrinsics.checkNotNullParameter(intRef2, "$yoff");
                                        b852.showAsDropDown(b852.f2254a, this.b, intRef2.element);
                                    }
                                });
                                ((g85) lazy2.getValue()).dismiss();
                                ((f85) lazy3.getValue()).dismiss();
                                return;
                            }
                            f4 = paintView2.getMenuPositionX();
                            f3 = (float) (b85.getWidth() / 2);
                            f2 = f4 - f3;
                        }
                        i = (int) f2;
                        paintView2.post(new Runnable(i, intRef) { // from class: com.oplus.aiunit.vision.a85
                            public final /* synthetic */ int b;
                            public final /* synthetic */ Ref.IntRef c;

                            {
                                this.b = r2;
                                this.c = r3;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                b85 b852 = b85.this;
                                Intrinsics.checkNotNullParameter(b852, "this$0");
                                Ref.IntRef intRef2 = this.c;
                                Intrinsics.checkNotNullParameter(intRef2, "$yoff");
                                b852.showAsDropDown(b852.f2254a, this.b, intRef2.element);
                            }
                        });
                        ((g85) lazy2.getValue()).dismiss();
                        ((f85) lazy3.getValue()).dismiss();
                        return;
                    } else if (i4 == 2) {
                        e85 e85 = (e85) c85.d.getValue();
                        PaintView paintView3 = e85.f3575a;
                        e85.showAsDropDown(paintView3, (int) paintView3.getMenuPositionX(), (int) paintView3.getMenuPositionY());
                        return;
                    } else if (i4 == 3) {
                        f85 f85 = (f85) lazy3.getValue();
                        int menuRotateValue = paintView.getMenuRotateValue();
                        PaintView paintView4 = f85.f4031a;
                        String string = paintView4.getContext().getResources().getString(R$string.de_toolkit_rotate_unit);
                        Intrinsics.checkNotNullExpressionValue(string, "paintView.context.resour…g.de_toolkit_rotate_unit)");
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String b = gg8.b(new Object[]{String.valueOf(menuRotateValue)}, 1, string, "format(format, *args)");
                        TextView textView = (TextView) f85.getContentView().findViewById(R$id.tv_rotate);
                        textView.setText(b);
                        textView.setTextDirection(3);
                        int[] iArr = {0, 0};
                        paintView4.getLocationInWindow(iArr);
                        int menuPositionX = ((int) (paintView4.getMenuPositionX() - ((float) (f85.getWidth() / 2)))) + iArr[0];
                        int i8 = iArr[1];
                        int coerceAtLeast = RangesKt.coerceAtLeast((RangesKt.coerceAtMost((int) paintView4.getMenuPositionY(), paintView4.getHeight()) - f85.getHeight()) + i8, i8);
                        f85.showAsDropDown(paintView4, menuPositionX, coerceAtLeast);
                        f85.update(menuPositionX, coerceAtLeast, f85.getWidth(), f85.getHeight());
                        return;
                    } else if (i4 == 4) {
                        g85 g85 = (g85) lazy2.getValue();
                        int menuWidthValue = paintView.getMenuWidthValue();
                        int menuHeightValue = paintView.getMenuHeightValue();
                        PaintView paintView5 = g85.f4459a;
                        Resources resources = paintView5.getContext().getResources();
                        int i9 = R$string.de_toolkit_width_height_unit;
                        String string2 = resources.getString(i9);
                        Intrinsics.checkNotNullExpressionValue(string2, "paintView.context.resour…oolkit_width_height_unit)");
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        String b2 = gg8.b(new Object[]{String.valueOf(menuWidthValue)}, 1, string2, "format(format, *args)");
                        String string3 = paintView5.getContext().getResources().getString(i9);
                        Intrinsics.checkNotNullExpressionValue(string3, "paintView.context.getRes…oolkit_width_height_unit)");
                        String b3 = gg8.b(new Object[]{String.valueOf(menuHeightValue)}, 1, string3, "format(format, *args)");
                        ((TextView) g85.getContentView().findViewById(R$id.tv_width)).setText(b2);
                        ((TextView) g85.getContentView().findViewById(R$id.tv_height)).setText(b3);
                        if (!(g85.b == g85.getWidth() && g85.c == g85.getHeight())) {
                            g85.a();
                            g85.b = g85.getWidth();
                            g85.c = g85.getHeight();
                        }
                        int[] iArr2 = {0, 0};
                        paintView5.getLocationInWindow(iArr2);
                        int menuPositionX2 = ((int) (paintView5.getMenuPositionX() - ((float) (g85.getWidth() / 2)))) + iArr2[0];
                        int i10 = iArr2[1];
                        int coerceAtLeast2 = RangesKt.coerceAtLeast((RangesKt.coerceAtMost((int) paintView5.getMenuPositionY(), paintView5.getHeight()) - g85.getHeight()) + i10, i10);
                        g85.showAsDropDown(paintView5, menuPositionX2, coerceAtLeast2);
                        g85.update(menuPositionX2, coerceAtLeast2, g85.getWidth(), g85.getHeight());
                        return;
                    } else if (i4 == 5) {
                        ((g85) lazy2.getValue()).dismiss();
                        ((f85) lazy3.getValue()).dismiss();
                        ((b85) lazy.getValue()).dismiss();
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
