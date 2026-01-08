package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.business_lib.timeline.draw.BlockMeshHelper;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: BlockDrawable.kt */
@SourceDebugExtension({"SMAP\nBlockDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockDrawable.kt\ncom/oplus/gallery/business_lib/timeline/draw/BlockDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,224:1\n1#2:225\n13330#3,2:226\n13404#3,3:228\n*S KotlinDebug\n*F\n+ 1 BlockDrawable.kt\ncom/oplus/gallery/business_lib/timeline/draw/BlockDrawable\n*L\n157#1:226,2\n164#1:228,3\n*E\n"})
/* loaded from: classes8.dex */
public final class z62 extends Drawable {
    public static final float[] p = new float[6432];
    public static final float[] q = new float[6432];
    public static final float[] r = new float[6432];
    public static final int[] s;
    public static final int[] t;

    /* renamed from: a  reason: collision with root package name */
    public final int[] f12857a;
    public final int[] b;
    public int c;
    public int d;
    public final boolean e = false;
    public int f = 255;
    public final Paint g = new Paint();
    public final Paint h = new Paint();
    public final RectF i = new RectF();
    public Bitmap j = null;
    public final float[] k = p;
    public final float[] l = q;
    public int m;
    public int n;
    public int o;

    /* compiled from: BlockDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$value = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("setSlotOffset. invalid value. slotOffset("), this.$value, ") must >= 0.");
        }
    }

    static {
        int[] iArr = new int[6432];
        for (int i = 0; i < 6432; i++) {
            iArr[i] = 0;
        }
        s = iArr;
        int[] iArr2 = new int[6432];
        for (int i2 = 0; i2 < 6432; i2++) {
            iArr2[i2] = 0;
        }
        t = iArr2;
    }

    public z62(int[] iArr, int[] iArr2, int i, int i2) {
        Intrinsics.checkNotNullParameter(iArr, "mapping");
        Intrinsics.checkNotNullParameter(iArr2, "rotations");
        this.f12857a = iArr;
        this.b = iArr2;
        this.c = i;
        this.d = i2;
        this.o = this.c;
    }

    public final void a(int i) {
        this.o = RangesKt.coerceAtMost(i, this.c);
    }

    public final void b(int i) {
        if (i < 0) {
            kg8.s("BlockDrawable", 3, null, new a(i), 4);
        }
        this.n = RangesKt.coerceAtLeast(i, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float[] fArr;
        String str;
        Paint paint;
        int[] iArr;
        String str2;
        float[] fArr2;
        boolean z;
        int[] iArr2;
        float[] fArr3;
        boolean z2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.o;
        if (i <= 0 || i > 804) {
            kg8.l("BlockDrawable", 3, cic.a(new StringBuilder("draw. itemCount out of range. itemCount="), this.o, ", limit=804"), null);
            return;
        }
        Bitmap bitmap = this.j;
        Paint paint2 = this.g;
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                this.j = null;
                paint2.setShader(a42.u(null));
            }
        }
        if (this.j != null) {
            paint2.setAlpha(this.f);
            Paint paint3 = this.h;
            paint3.setAlpha(this.f);
            int[] iArr3 = s;
            float[] fArr4 = this.k;
            if (this.e) {
                StringBuilder sb = new StringBuilder("draw, forceGrayPlaceHolder, index=");
                sb.append(this.d);
                sb.append(", itemCount=");
                ij8.b(sb, this.o, "BlockDrawable", 3);
                canvas.drawVertices(Canvas.VertexMode.TRIANGLES, fArr4.length, fArr4, 0, null, 0, iArr3, (804 - this.n) * 4, BlockMeshHelper.b, 0, this.o * 6, paint2);
                return;
            }
            Bitmap bitmap2 = this.j;
            int i2 = 0;
            int[] iArr4 = this.f12857a;
            if (bitmap2 != null) {
                int[] iArr5 = this.b;
                int coerceAtMost = RangesKt.coerceAtMost(Math.min(iArr5.length, iArr4.length), this.o);
                int i3 = 0;
                while (i3 < coerceAtMost) {
                    short[] sArr = BlockMeshHelper.f13643a;
                    int i4 = iArr5[i3];
                    Intrinsics.checkNotNullParameter(fArr4, "vertices");
                    BlockMeshHelper.SlotRotation slotRotation = BlockMeshHelper.SlotRotation.DEGREE_90;
                    if (i4 != slotRotation.getDegree()) {
                        slotRotation = BlockMeshHelper.SlotRotation.DEGREE_180;
                        if (i4 != slotRotation.getDegree()) {
                            slotRotation = BlockMeshHelper.SlotRotation.DEGREE_270;
                            if (i4 != slotRotation.getDegree()) {
                                slotRotation = BlockMeshHelper.SlotRotation.DEGREE_0;
                            }
                        }
                    }
                    if (slotRotation.getOffset() != 0) {
                        int i5 = i3 * 8;
                        float[] fArr5 = BlockMeshHelper.c;
                        ArraysKt.copyInto(fArr4, fArr5, i2, i5, i5 + 8);
                        while (i2 < 8) {
                            fArr4[i5 + i2] = fArr5[(slotRotation.getOffset() + i2) % 8];
                            i2++;
                        }
                    }
                    i3++;
                    i2 = 0;
                }
                short[] sArr2 = BlockMeshHelper.f13643a;
                float[] fArr6 = r;
                float[] fArr7 = this.l;
                Intrinsics.checkNotNullParameter(fArr7, "inTexCoords");
                Intrinsics.checkNotNullParameter(fArr6, "outTexCoords");
                Intrinsics.checkNotNullParameter(iArr4, "mapping");
                int length = iArr4.length * 8;
                if (fArr7.length < length || 6432 < length) {
                    kg8.o("BlockMeshHelper", yge.a(new StringBuilder("remappingTexCoords. invalid parameter, inTexCoords.size="), fArr7.length, ", outTexCoords.size=6432, required=", length), null);
                } else {
                    int length2 = iArr4.length;
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < length2) {
                        int i8 = iArr4[i6];
                        int i9 = i7 + 1;
                        if (i8 < 0 || i8 >= iArr4.length) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            i8 = i7;
                        }
                        ArraysKt.copyInto(fArr7, fArr6, i7 * 8, i8 * 8, (i8 + 1) * 8);
                        i6++;
                        i7 = i9;
                    }
                }
                int i10 = this.m;
                if (i10 > 0) {
                    fArr3 = fArr6;
                    iArr2 = iArr4;
                    str = "vertices";
                    fArr = fArr4;
                    paint = paint2;
                    canvas.drawVertices(Canvas.VertexMode.TRIANGLES, fArr4.length, fArr4, 0, null, 0, t, (804 - this.n) * 4, BlockMeshHelper.b, 0, i10 * 6, paint3);
                } else {
                    fArr3 = fArr6;
                    iArr2 = iArr4;
                    str = "vertices";
                    fArr = fArr4;
                    paint = paint2;
                }
                Canvas.VertexMode vertexMode = Canvas.VertexMode.TRIANGLES;
                int i11 = this.o;
                canvas.drawVertices(vertexMode, i11 * 8, this.k, this.n * 8, fArr3, 0, null, 0, BlockMeshHelper.b, 0, i11 * 6, paint);
                iArr = iArr2;
            } else {
                str = "vertices";
                fArr = fArr4;
                paint = paint2;
                iArr = iArr4;
            }
            boolean z3 = false;
            for (int i12 : iArr) {
                if (i12 == -1) {
                    z = true;
                } else {
                    z = false;
                }
                z3 |= z;
                if (z3) {
                    break;
                }
            }
            if (z3) {
                int length3 = iArr.length;
                int i13 = 0;
                int i14 = 0;
                while (i14 < length3) {
                    int i15 = i13 + 1;
                    if (iArr[i14] != -1) {
                        short[] sArr3 = BlockMeshHelper.f13643a;
                        str2 = str;
                        fArr2 = fArr;
                        Intrinsics.checkNotNullParameter(fArr2, str2);
                        int i16 = i13 * 8;
                        int i17 = i15 * 8;
                        if (i16 >= 0 && i17 <= fArr2.length) {
                            ArraysKt.fill(fArr2, -1.0f, i16, i17);
                        }
                    } else {
                        str2 = str;
                        fArr2 = fArr;
                    }
                    i14++;
                    fArr = fArr2;
                    i13 = i15;
                    str = str2;
                }
                canvas.drawVertices(Canvas.VertexMode.TRIANGLES, fArr.length, fArr, 0, null, 0, iArr3, (804 - this.n) * 4, BlockMeshHelper.b, 0, this.o * 6, paint);
            }
            RectF rectF = this.i;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            int i18 = this.d;
            TextPaint textPaint = y62.f12423a;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (rfm.b != -1) {
                TextPaint textPaint2 = y62.f12423a;
                textPaint2.setColor(-65536);
                textPaint2.setStrokeWidth(2.0f);
                textPaint2.setStyle(Paint.Style.STROKE);
                float f = (float) 0;
                canvas.drawRect(f, f, (float) width, (float) height, textPaint2);
                textPaint2.setStrokeWidth(5.0f);
                textPaint2.setStyle(Paint.Style.FILL);
                textPaint2.setTextSize(60.0f);
                textPaint2.setColor(-1);
                float f2 = ((float) ((height / 2) + 0)) + 30.0f;
                canvas.drawText(String.valueOf(i18), ((float) ((width / 2) + 0)) - 30.0f, f2, textPaint2);
                textPaint2.setColor(ViewCompat.MEASURED_STATE_MASK);
                canvas.drawText(String.valueOf(i18), f * 1.0f, f2, textPaint2);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.f < 255) {
            return -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
