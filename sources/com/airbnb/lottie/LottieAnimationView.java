package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.a1c;
import com.oplus.aiunit.vision.b1c;
import com.oplus.aiunit.vision.c1c;
import com.oplus.aiunit.vision.d1c;
import com.oplus.aiunit.vision.e1c;
import com.oplus.aiunit.vision.g1c;
import com.oplus.aiunit.vision.hra;
import com.oplus.aiunit.vision.j1c;
import com.oplus.aiunit.vision.jgb;
import com.oplus.aiunit.vision.jra;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.l1c;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.m1c;
import com.oplus.aiunit.vision.m48;
import com.oplus.aiunit.vision.ove;
import com.oplus.aiunit.vision.p0c;
import com.oplus.aiunit.vision.p1c;
import com.oplus.aiunit.vision.q1c;
import com.oplus.aiunit.vision.q9n;
import com.oplus.aiunit.vision.qvl;
import com.oplus.aiunit.vision.r1c;
import com.oplus.aiunit.vision.w0c;
import com.oplus.aiunit.vision.x0c;
import com.oplus.aiunit.vision.xeb;
import com.oplus.aiunit.vision.y0c;
import com.oplus.aiunit.vision.zpk;
import java.io.ByteArrayInputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import javax.net.ssl.SSLException;

/* loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final a t = new a();
    @Nullable
    public j1c<Throwable> c;
    public boolean f;
    public String g;
    @RawRes
    public int h;
    @Nullable
    public p1c<y0c> r;
    @Nullable
    public y0c s;

    /* renamed from: a  reason: collision with root package name */
    public final b f455a = new b();
    public final c b = new c();
    @DrawableRes
    public int d = 0;
    public final g1c e = new g1c();
    public boolean i = false;
    public boolean j = false;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public boolean n = true;
    public RenderMode o = RenderMode.AUTOMATIC;
    public final HashSet p = new HashSet();
    public int q = 0;

    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String animationName;
        int animationResId;
        String imageAssetsFolder;
        boolean isAnimating;
        float progress;
        int repeatCount;
        int repeatMode;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<SavedState> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.animationName);
            parcel.writeFloat(this.progress);
            parcel.writeInt(this.isAnimating ? 1 : 0);
            parcel.writeString(this.imageAssetsFolder);
            parcel.writeInt(this.repeatMode);
            parcel.writeInt(this.repeatCount);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.animationName = parcel.readString();
            this.progress = parcel.readFloat();
            this.isAnimating = parcel.readInt() != 1 ? false : true;
            this.imageAssetsFolder = parcel.readString();
            this.repeatMode = parcel.readInt();
            this.repeatCount = parcel.readInt();
        }
    }

    /* loaded from: classes.dex */
    public class a implements j1c<Throwable> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.j1c
        public final void onResult(Throwable th) {
            boolean z;
            Throwable th2 = th;
            q9n.a aVar = q9n.f8881a;
            if ((th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                p0c.c("Unable to load composition.", th2);
                return;
            }
            throw new IllegalStateException("Unable to parse composition", th2);
        }
    }

    /* loaded from: classes.dex */
    public class b implements j1c<y0c> {
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.j1c
        public final void onResult(y0c y0c) {
            LottieAnimationView.this.setComposition(y0c);
        }
    }

    /* loaded from: classes.dex */
    public class c implements j1c<Throwable> {
        public c() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.j1c
        public final void onResult(Throwable th) {
            Throwable th2 = th;
            LottieAnimationView lottieAnimationView = LottieAnimationView.this;
            int i = lottieAnimationView.d;
            if (i != 0) {
                lottieAnimationView.setImageResource(i);
            }
            j1c j1c = lottieAnimationView.c;
            if (j1c == null) {
                j1c = LottieAnimationView.t;
            }
            j1c.onResult(th2);
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f458a;

        static {
            int[] iArr = new int[RenderMode.values().length];
            f458a = iArr;
            try {
                iArr[RenderMode.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f458a[RenderMode.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f458a[RenderMode.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        init(null, R$attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(p1c<y0c> p1c) {
        this.s = null;
        this.e.c();
        cancelLoaderTask();
        b bVar = this.f455a;
        synchronized (p1c) {
            if (!(p1c.d == null || p1c.d.f7408a == null)) {
                bVar.onResult(p1c.d.f7408a);
            }
            p1c.f8311a.add(bVar);
        }
        c cVar = this.b;
        synchronized (p1c) {
            if (!(p1c.d == null || p1c.d.b == null)) {
                cVar.onResult(p1c.d.b);
            }
            p1c.b.add(cVar);
        }
        this.r = p1c;
    }

    @Override // android.view.View
    public final void buildDrawingCache(boolean z) {
        this.q++;
        super.buildDrawingCache(z);
        if (this.q == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z) == null) {
            setRenderMode(RenderMode.HARDWARE);
        }
        this.q--;
        jgb.a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0025, code lost:
        if (r0 != false) goto L_0x0027;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r4 = this;
            int[] r0 = com.airbnb.lottie.LottieAnimationView.d.f458a
            com.airbnb.lottie.RenderMode r1 = r4.o
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L_0x0027
            if (r0 == r1) goto L_0x0013
            r3 = 3
            if (r0 == r3) goto L_0x0015
        L_0x0013:
            r1 = r2
            goto L_0x0027
        L_0x0015:
            com.oplus.aiunit.vision.y0c r0 = r4.s
            if (r0 == 0) goto L_0x001b
            boolean r3 = r0.n
        L_0x001b:
            if (r0 == 0) goto L_0x0024
            int r0 = r0.o
            r3 = 4
            if (r0 <= r3) goto L_0x0024
            r0 = 0
            goto L_0x0025
        L_0x0024:
            r0 = r2
        L_0x0025:
            if (r0 == 0) goto L_0x0013
        L_0x0027:
            int r0 = r4.getLayerType()
            if (r1 == r0) goto L_0x0031
            r0 = 0
            r4.setLayerType(r1, r0)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.c():void");
    }

    @MainThread
    public final void cancelAnimation() {
        this.k = false;
        this.j = false;
        this.i = false;
        g1c g1c = this.e;
        g1c.g.clear();
        g1c.c.cancel();
        c();
    }

    public final void cancelLoaderTask() {
        p1c<y0c> p1c = this.r;
        if (p1c != null) {
            b bVar = this.f455a;
            synchronized (p1c) {
                p1c.f8311a.remove(bVar);
            }
            p1c<y0c> p1c2 = this.r;
            c cVar = this.b;
            synchronized (p1c2) {
                p1c2.b.remove(cVar);
            }
        }
    }

    @Nullable
    public y0c getComposition() {
        return this.s;
    }

    public long getDuration() {
        y0c y0c = this.s;
        if (y0c != null) {
            return (long) y0c.b();
        }
        return 0;
    }

    public int getFrame() {
        return (int) this.e.c.f;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.e.i;
    }

    public float getMaxFrame() {
        return this.e.c.d();
    }

    public float getMinFrame() {
        return this.e.c.e();
    }

    @Nullable
    public ove getPerformanceTracker() {
        y0c y0c = this.e.b;
        if (y0c != null) {
            return y0c.f12345a;
        }
        return null;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        q1c q1c = this.e.c;
        y0c y0c = q1c.j;
        if (y0c == null) {
            return 0.0f;
        }
        float f = q1c.f;
        float f2 = y0c.k;
        return (f - f2) / (y0c.l - f2);
    }

    public int getRepeatCount() {
        return this.e.c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.e.c.getRepeatMode();
    }

    public float getScale() {
        return this.e.d;
    }

    public float getSpeed() {
        return this.e.c.c;
    }

    public final void init(@Nullable AttributeSet attributeSet, @AttrRes int i) {
        String string;
        boolean z = false;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i, 0);
        this.n = obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        int i2 = R$styleable.LottieAnimationView_lottie_rawRes;
        boolean hasValue = obtainStyledAttributes.hasValue(i2);
        int i3 = R$styleable.LottieAnimationView_lottie_fileName;
        boolean hasValue2 = obtainStyledAttributes.hasValue(i3);
        int i4 = R$styleable.LottieAnimationView_lottie_url;
        boolean hasValue3 = obtainStyledAttributes.hasValue(i4);
        if (!hasValue || !hasValue2) {
            if (hasValue) {
                int resourceId = obtainStyledAttributes.getResourceId(i2, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (hasValue2) {
                String string2 = obtainStyledAttributes.getString(i3);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (hasValue3 && (string = obtainStyledAttributes.getString(i4)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(obtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
            if (obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
                this.k = true;
                this.m = true;
            }
            boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false);
            g1c g1c = this.e;
            if (z2) {
                g1c.c.setRepeatCount(-1);
            }
            int i5 = R$styleable.LottieAnimationView_lottie_repeatMode;
            if (obtainStyledAttributes.hasValue(i5)) {
                setRepeatMode(obtainStyledAttributes.getInt(i5, 1));
            }
            int i6 = R$styleable.LottieAnimationView_lottie_repeatCount;
            if (obtainStyledAttributes.hasValue(i6)) {
                setRepeatCount(obtainStyledAttributes.getInt(i6, -1));
            }
            int i7 = R$styleable.LottieAnimationView_lottie_speed;
            if (obtainStyledAttributes.hasValue(i7)) {
                setSpeed(obtainStyledAttributes.getFloat(i7, 1.0f));
            }
            setImageAssetsFolder(obtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
            setProgress(obtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f));
            boolean z3 = obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false);
            if (g1c.k != z3) {
                g1c.k = z3;
                if (g1c.b != null) {
                    g1c.b();
                }
            }
            int i8 = R$styleable.LottieAnimationView_lottie_colorFilter;
            if (obtainStyledAttributes.hasValue(i8)) {
                g1c.a(new xeb("**"), m1c.E, new r1c(new zpk(AppCompatResources.getColorStateList(getContext(), obtainStyledAttributes.getResourceId(i8, -1)).getDefaultColor())));
            }
            int i9 = R$styleable.LottieAnimationView_lottie_scale;
            if (obtainStyledAttributes.hasValue(i9)) {
                g1c.d = obtainStyledAttributes.getFloat(i9, 1.0f);
            }
            int i10 = R$styleable.LottieAnimationView_lottie_renderMode;
            if (obtainStyledAttributes.hasValue(i10)) {
                RenderMode renderMode = RenderMode.AUTOMATIC;
                int i11 = obtainStyledAttributes.getInt(i10, renderMode.ordinal());
                if (i11 >= RenderMode.values().length) {
                    i11 = renderMode.ordinal();
                }
                setRenderMode(RenderMode.values()[i11]);
            }
            obtainStyledAttributes.recycle();
            Context context = getContext();
            q9n.a aVar = q9n.f8881a;
            if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f) {
                z = true;
            }
            g1c.e = Boolean.valueOf(z).booleanValue();
            c();
            this.f = true;
            return;
        }
        throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
    }

    @Override // android.widget.ImageView, android.graphics.drawable.Drawable.Callback, android.view.View
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        g1c g1c = this.e;
        if (drawable2 == g1c) {
            super.invalidateDrawable(g1c);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final boolean isAnimating() {
        q1c q1c = this.e.c;
        if (q1c == null) {
            return false;
        }
        return q1c.k;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        if (this.m || this.k) {
            playAnimation();
            this.m = false;
            this.k = false;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        if (isAnimating()) {
            cancelAnimation();
            this.k = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.animationName;
        this.g = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.g);
        }
        int i = savedState.animationResId;
        this.h = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(savedState.progress);
        if (savedState.isAnimating) {
            playAnimation();
        }
        this.e.i = savedState.imageAssetsFolder;
        setRepeatMode(savedState.repeatMode);
        setRepeatCount(savedState.repeatCount);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        float f;
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animationName = this.g;
        savedState.animationResId = this.h;
        g1c g1c = this.e;
        q1c q1c = g1c.c;
        y0c y0c = q1c.j;
        if (y0c == null) {
            f = 0.0f;
        } else {
            float f2 = q1c.f;
            float f3 = y0c.k;
            f = (f2 - f3) / (y0c.l - f3);
        }
        savedState.progress = f;
        boolean z2 = false;
        if (q1c == null) {
            z = false;
        } else {
            z = q1c.k;
        }
        if (z || (!ViewCompat.isAttachedToWindow(this) && this.k)) {
            z2 = true;
        }
        savedState.isAnimating = z2;
        savedState.imageAssetsFolder = g1c.i;
        q1c q1c2 = g1c.c;
        savedState.repeatMode = q1c2.getRepeatMode();
        savedState.repeatCount = q1c2.getRepeatCount();
        return savedState;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i) {
        if (this.f) {
            boolean isShown = isShown();
            g1c g1c = this.e;
            if (isShown) {
                if (this.j) {
                    if (isShown()) {
                        g1c.f();
                        c();
                    } else {
                        this.i = false;
                        this.j = true;
                    }
                } else if (this.i) {
                    playAnimation();
                }
                this.j = false;
                this.i = false;
            } else if (isAnimating()) {
                this.m = false;
                this.k = false;
                this.j = false;
                this.i = false;
                g1c.g.clear();
                g1c.c.g(true);
                c();
                this.j = true;
            }
        }
    }

    @MainThread
    public final void playAnimation() {
        if (isShown()) {
            this.e.e();
            c();
            return;
        }
        this.i = true;
    }

    public void setAnimation(@RawRes int i) {
        p1c<y0c> p1c;
        p1c<y0c> p1c2;
        this.h = i;
        this.g = null;
        if (isInEditMode()) {
            p1c = new p1c<>(new w0c(this, i), true);
        } else {
            if (this.n) {
                Context context = getContext();
                String h = a1c.h(i, context);
                p1c2 = a1c.a(h, new d1c(new WeakReference(context), context.getApplicationContext(), i, h));
            } else {
                Context context2 = getContext();
                HashMap hashMap = a1c.f1750a;
                p1c2 = a1c.a(null, new d1c(new WeakReference(context2), context2.getApplicationContext(), i, null));
            }
            p1c = p1c2;
        }
        setCompositionTask(p1c);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(a1c.a(null, new e1c(new ByteArrayInputStream(str.getBytes()))));
    }

    public void setAnimationFromUrl(String str) {
        p1c<y0c> p1c;
        if (this.n) {
            Context context = getContext();
            HashMap hashMap = a1c.f1750a;
            String b2 = lda.b("url_", str);
            p1c = a1c.a(b2, new b1c(context, str, b2));
        } else {
            p1c = a1c.a(null, new b1c(getContext(), str, null));
        }
        setCompositionTask(p1c);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.e.p = z;
    }

    public void setCacheComposition(boolean z) {
        this.n = z;
    }

    public void setComposition(@NonNull y0c y0c) {
        g1c g1c = this.e;
        g1c.setCallback(this);
        this.s = y0c;
        boolean z = true;
        this.l = true;
        if (g1c.b == y0c) {
            z = false;
        } else {
            g1c.r = false;
            g1c.c();
            g1c.b = y0c;
            g1c.b();
            q1c q1c = g1c.c;
            q1c.h(y0c);
            g1c.p(q1c.getAnimatedFraction());
            g1c.d = g1c.d;
            ArrayList<g1c.o> arrayList = g1c.g;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                g1c.o oVar = (g1c.o) it.next();
                if (oVar != null) {
                    oVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            y0c.f12345a.f8244a = g1c.n;
            Drawable.Callback callback = g1c.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(g1c);
            }
        }
        this.l = false;
        c();
        if (getDrawable() != g1c || z) {
            if (!z) {
                boolean isAnimating = isAnimating();
                setImageDrawable(null);
                setImageDrawable(g1c);
                if (isAnimating) {
                    g1c.f();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.p.iterator();
            while (it2.hasNext()) {
                ((l1c) it2.next()).a();
            }
        }
    }

    public void setFailureListener(@Nullable j1c<Throwable> j1c) {
        this.c = j1c;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.d = i;
    }

    public void setFontAssetDelegate(k48 k48) {
        m48 m48 = this.e.j;
    }

    public void setFrame(int i) {
        this.e.g(i);
    }

    public void setImageAssetDelegate(hra hra) {
        jra jra = this.e.h;
    }

    public void setImageAssetsFolder(String str) {
        this.e.i = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        cancelLoaderTask();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        cancelLoaderTask();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        cancelLoaderTask();
        super.setImageResource(i);
    }

    public void setMaxFrame(int i) {
        this.e.h(i);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.e.j(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.e.l(str);
    }

    public void setMinFrame(int i) {
        this.e.m(i);
    }

    public void setMinProgress(float f) {
        this.e.o(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        g1c g1c = this.e;
        if (g1c.o != z) {
            g1c.o = z;
            com.airbnb.lottie.model.layer.b bVar = g1c.l;
            if (bVar != null) {
                bVar.o(z);
            }
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        g1c g1c = this.e;
        g1c.n = z;
        y0c y0c = g1c.b;
        if (y0c != null) {
            y0c.f12345a.f8244a = z;
        }
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.e.p(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.o = renderMode;
        c();
    }

    public void setRepeatCount(int i) {
        this.e.c.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.e.c.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.e.f = z;
    }

    public void setScale(float f) {
        g1c g1c = this.e;
        g1c.d = f;
        if (getDrawable() == g1c) {
            boolean isAnimating = isAnimating();
            setImageDrawable(null);
            setImageDrawable(g1c);
            if (isAnimating) {
                g1c.f();
            }
        }
    }

    public void setSpeed(float f) {
        this.e.c.c = f;
    }

    public void setTextDelegate(qvl qvl) {
        this.e.getClass();
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        g1c g1c;
        boolean z;
        boolean z2 = this.l;
        boolean z3 = false;
        if (!z2 && drawable == (g1c = this.e)) {
            q1c q1c = g1c.c;
            if (q1c == null) {
                z = false;
            } else {
                z = q1c.k;
            }
            if (z) {
                this.m = false;
                this.k = false;
                this.j = false;
                this.i = false;
                g1c.g.clear();
                g1c.c.g(true);
                c();
                super.unscheduleDrawable(drawable);
            }
        }
        if (!z2 && (drawable instanceof g1c)) {
            g1c g1c2 = (g1c) drawable;
            q1c q1c2 = g1c2.c;
            if (q1c2 != null) {
                z3 = q1c2.k;
            }
            if (z3) {
                g1c2.g.clear();
                g1c2.c.g(true);
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.e.i(str);
    }

    public final void setMinAndMaxFrame(int i, int i2) {
        this.e.k(i, i2);
    }

    public void setMinFrame(String str) {
        this.e.n(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public void setAnimation(String str) {
        p1c<y0c> p1c;
        p1c<y0c> p1c2;
        this.g = str;
        this.h = 0;
        if (isInEditMode()) {
            p1c = new p1c<>(new x0c(this, str), true);
        } else {
            if (this.n) {
                Context context = getContext();
                HashMap hashMap = a1c.f1750a;
                String b2 = lda.b("asset_", str);
                p1c2 = a1c.a(b2, new c1c(context.getApplicationContext(), str, b2));
            } else {
                Context context2 = getContext();
                HashMap hashMap2 = a1c.f1750a;
                p1c2 = a1c.a(null, new c1c(context2.getApplicationContext(), str, null));
            }
            p1c = p1c2;
        }
        setCompositionTask(p1c);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }
}
