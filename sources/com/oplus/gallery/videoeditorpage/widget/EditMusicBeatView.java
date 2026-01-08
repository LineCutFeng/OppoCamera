package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xmm;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: EditMusicBeatView.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0013B\u001d\b\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/EditMusicBeatView;", "Landroid/widget/RelativeLayout;", "", "pixelPerMicrosecond", "", "setPixelPerMicrosecond", "", "curPoint", "setCurPoint", "trimIn", "setTrimIn", "trimOut", "setTrimOut", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditMusicBeatView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15874a;
    @ColorInt
    public final int b;
    @ColorInt
    public final int c;
    public ArrayList<Long> d;
    public long e;
    public long f;
    public long g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public a l;
    public final float m;
    public long n;
    public long o;

    /* compiled from: EditMusicBeatView.kt */
    @SourceDebugExtension({"SMAP\nEditMusicBeatView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditMusicBeatView.kt\ncom/oplus/gallery/videoeditorpage/widget/EditMusicBeatView$EditPointLineView\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,255:1\n46#2,3:256\n*S KotlinDebug\n*F\n+ 1 EditMusicBeatView.kt\ncom/oplus/gallery/videoeditorpage/widget/EditMusicBeatView$EditPointLineView\n*L\n212#1:256,3\n*E\n"})
    /* loaded from: classes11.dex */
    public final class a extends View {

        /* renamed from: a  reason: collision with root package name */
        public final Paint f15875a;
        public final /* synthetic */ EditMusicBeatView b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditMusicBeatView editMusicBeatView, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.b = editMusicBeatView;
            Paint paint = new Paint();
            this.f15875a = paint;
            paint.setAntiAlias(true);
            paint.setColor(editMusicBeatView.b);
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            boolean z;
            float f;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            EditMusicBeatView editMusicBeatView = this.b;
            ArrayList<Long> arrayList = editMusicBeatView.d;
            if (arrayList == null) {
                kg8.K("EditMusicBeatView", "getOrLog: onDraw,mBeatList IS NULL is null.", null);
                arrayList = null;
            }
            if (arrayList != null) {
                Iterator<Long> it = arrayList.iterator();
                while (it.hasNext()) {
                    Long next = it.next();
                    Intrinsics.checkNotNull(next);
                    if (next.longValue() > editMusicBeatView.o && next.longValue() <= editMusicBeatView.n) {
                        long longValue = next.longValue() + 100000;
                        long j = editMusicBeatView.g;
                        if (next.longValue() - 100000 > j || j > longValue) {
                            z = false;
                        } else {
                            z = true;
                        }
                        Paint paint = this.f15875a;
                        int i = editMusicBeatView.i;
                        int i2 = editMusicBeatView.k;
                        if (z) {
                            paint.setColor(editMusicBeatView.c);
                            f = (float) i;
                        } else {
                            paint.setColor(editMusicBeatView.b);
                            f = (float) i2;
                        }
                        long longValue2 = next.longValue() - editMusicBeatView.e;
                        xmm xmm = xmm.f12190a;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        xmm.getClass();
                        canvas.drawCircle(((float) xmm.g(longValue2, context)) * editMusicBeatView.m, (float) Math.max(i, i2), f, paint);
                    }
                }
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditMusicBeatView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(ArrayList<Long> arrayList) {
        this.d = arrayList;
        removeAllViews();
        long j = this.e;
        if (j >= 0) {
            long j2 = this.f;
            if (j2 >= 0 && j < j2) {
                xmm.f12190a.getClass();
                Context context = this.f15874a;
                a aVar = new a(this, context);
                ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) xmm.g(j2 - j, context), Math.max(this.j, this.h));
                a aVar2 = this.l;
                if (aVar2 != null) {
                    aVar2.setLayoutParams(layoutParams);
                }
                addView(aVar, layoutParams);
                this.l = aVar;
                return;
            }
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("addMusicBeats,trimIn=%d trimOut=%d", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(this.f)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        kg8.l("EditMusicBeatView", 3, format, null);
    }

    public final void setCurPoint(long j) {
        this.g = j;
        a aVar = this.l;
        if (aVar != null) {
            aVar.invalidate();
        }
    }

    public final void setPixelPerMicrosecond(double d) {
        a(this.d);
    }

    public final void setTrimIn(long j) {
        this.e = j;
        this.o = j + 200000;
        a(this.d);
    }

    public final void setTrimOut(long j) {
        this.f = j;
        this.n = j - 200000;
        a(this.d);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditMusicBeatView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15874a = context;
        this.m = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.EditMusicBeatView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.EditMusicBeatView_item_edit_select_diameter, 0);
            this.h = dimensionPixelSize;
            int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.EditMusicBeatView_item_edit_un_select_diameter, 0);
            this.j = dimensionPixelSize2;
            this.i = dimensionPixelSize / 2;
            this.k = dimensionPixelSize2 / 2;
            this.b = obtainStyledAttributes.getColor(R$styleable.EditMusicBeatView_item_edit_round_color, ContextCompat.getColor(context, R$color.color_8AFFFFFF));
            this.c = e0m.a(context);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
