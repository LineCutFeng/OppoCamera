package com.oplus.gallery.standard_lib.codec.glide.load.resource.gif;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Preconditions;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.a;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class GifDrawable extends Drawable implements a.b, Animatable, Animatable2Compat {

    /* renamed from: a  reason: collision with root package name */
    public final a f15524a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int f;
    public boolean h;
    public Paint i;
    public Rect j;
    public ArrayList k;
    public boolean e = true;
    public final int g = -1;

    /* loaded from: classes10.dex */
    public static final class a extends Drawable.ConstantState {
        @VisibleForTesting

        /* renamed from: a  reason: collision with root package name */
        public final a f15525a;

        public a(a aVar) {
            this.f15525a = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new GifDrawable(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(Resources resources) {
            return new GifDrawable(this);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public GifDrawable(a aVar) {
        this.f15524a = (a) Preconditions.checkNotNull(aVar);
    }

    @Override // com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.a.b
    public final void a() {
        int i;
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        a aVar = this.f15524a.f15525a;
        a.RunnableC1015a aVar2 = aVar.g;
        if (aVar2 != null) {
            i = aVar2.d;
        } else {
            i = -1;
        }
        if (i == aVar.f15527a.e() - 1) {
            this.f++;
        }
        int i2 = this.g;
        if (i2 != -1 && this.f >= i2) {
            ArrayList arrayList = this.k;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((Animatable2Compat.AnimationCallback) this.k.get(i3)).onAnimationEnd(this);
                }
            }
            stop();
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void b() {
        Preconditions.checkArgument(!this.d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        a aVar = this.f15524a;
        if (aVar.f15525a.f15527a.e() == 1) {
            invalidateSelf();
        } else if (!this.b) {
            this.b = true;
            a aVar2 = aVar.f15525a;
            if (!aVar2.h) {
                ArrayList arrayList = aVar2.c;
                if (!arrayList.contains(this)) {
                    boolean isEmpty = arrayList.isEmpty();
                    arrayList.add(this);
                    if (isEmpty && !aVar2.e) {
                        aVar2.e = true;
                        aVar2.h = false;
                        aVar2.a();
                    }
                    invalidateSelf();
                    return;
                }
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void clearAnimationCallbacks() {
        ArrayList arrayList = this.k;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap;
        if (!this.d) {
            if (this.h) {
                int intrinsicWidth = getIntrinsicWidth();
                int intrinsicHeight = getIntrinsicHeight();
                Rect bounds = getBounds();
                if (this.j == null) {
                    this.j = new Rect();
                }
                Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.j);
                this.h = false;
            }
            a aVar = this.f15524a.f15525a;
            a.RunnableC1015a aVar2 = aVar.g;
            if (aVar2 != null) {
                bitmap = aVar2.h;
            } else {
                bitmap = aVar.i;
            }
            if (this.j == null) {
                this.j = new Rect();
            }
            Rect rect = this.j;
            if (this.i == null) {
                this.i = new Paint(2);
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f15524a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f15524a.f15525a.n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f15524a.f15525a.m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.h = true;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void registerAnimationCallback(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        if (animationCallback != null) {
            if (this.k == null) {
                this.k = new ArrayList();
            }
            this.k.add(animationCallback);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.i == null) {
            this.i = new Paint(2);
        }
        this.i.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.i == null) {
            this.i = new Paint(2);
        }
        this.i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"RestrictedApi"})
    public final boolean setVisible(boolean z, boolean z2) {
        Preconditions.checkArgument(!this.d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.e = z;
        if (!z) {
            this.b = false;
            a aVar = this.f15524a.f15525a;
            ArrayList arrayList = aVar.c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                aVar.e = false;
            }
        } else if (this.c) {
            b();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.c = true;
        this.f = 0;
        if (this.e) {
            b();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.c = false;
        this.b = false;
        a aVar = this.f15524a.f15525a;
        ArrayList arrayList = aVar.c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            aVar.e = false;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final boolean unregisterAnimationCallback(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        ArrayList arrayList = this.k;
        if (arrayList == null || animationCallback == null) {
            return false;
        }
        return arrayList.remove(animationCallback);
    }
}
