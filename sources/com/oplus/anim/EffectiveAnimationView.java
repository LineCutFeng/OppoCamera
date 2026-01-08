package com.oplus.anim;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.RequiresApi;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.aiunit.vision.a07;
import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.bz6;
import com.oplus.aiunit.vision.cz6;
import com.oplus.aiunit.vision.drk;
import com.oplus.aiunit.vision.dz6;
import com.oplus.aiunit.vision.ez6;
import com.oplus.aiunit.vision.gra;
import com.oplus.aiunit.vision.ira;
import com.oplus.aiunit.vision.iz6;
import com.oplus.aiunit.vision.j48;
import com.oplus.aiunit.vision.jz6;
import com.oplus.aiunit.vision.ky6;
import com.oplus.aiunit.vision.l0c;
import com.oplus.aiunit.vision.l48;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.mz6;
import com.oplus.aiunit.vision.nz6;
import com.oplus.aiunit.vision.pve;
import com.oplus.aiunit.vision.pvl;
import com.oplus.aiunit.vision.s9n;
import com.oplus.aiunit.vision.sz6;
import com.oplus.aiunit.vision.uz6;
import com.oplus.aiunit.vision.vz6;
import com.oplus.aiunit.vision.web;
import com.oplus.aiunit.vision.ypk;
import com.oplus.aiunit.vision.yz6;
import com.oplus.aiunit.vision.zz6;
import com.oplus.anim.EffectiveAnimationView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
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
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;

/* loaded from: classes7.dex */
public class EffectiveAnimationView extends AppCompatImageView {
    private static final String TAG = "EffectiveAnimationView";
    private String animationName;
    @RawRes
    private int animationResId;
    @Nullable
    private ky6 composition;
    @Nullable
    private ez6<ky6> compositionTask;
    @Nullable
    private bz6<Throwable> failureListener;
    private String createCallers = "";
    private final bz6<Throwable> DEFAULT_FAILURE_LISTENER = new iz6(this);
    private final bz6<ky6> loadedListener = new jz6(this);
    private final bz6<Throwable> wrappedFailureListener = new a();
    @DrawableRes
    private int fallbackResource = 0;
    private final az6 effectiveDrawable = new az6();
    private boolean ignoreUnschedule = false;
    private boolean autoPlay = false;
    private boolean cacheComposition = true;
    private final Set<c> userActionsTaken = new HashSet();
    private final Set<yz6> effectiveOnCompositionLoadedListeners = new HashSet();

    /* loaded from: classes7.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String animationName;
        int animationResId;
        String imageAssetsFolder;
        boolean isAnimating;
        float progress;
        int repeatCount;
        int repeatMode;

        /* loaded from: classes7.dex */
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

    /* loaded from: classes7.dex */
    public class a implements bz6<Throwable> {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.bz6
        public final void onResult(Throwable th) {
            Throwable th2 = th;
            EffectiveAnimationView effectiveAnimationView = EffectiveAnimationView.this;
            if (effectiveAnimationView.fallbackResource != 0) {
                effectiveAnimationView.setImageResource(effectiveAnimationView.fallbackResource);
            }
            (effectiveAnimationView.failureListener == null ? effectiveAnimationView.DEFAULT_FAILURE_LISTENER : effectiveAnimationView.failureListener).onResult(th2);
        }
    }

    /* loaded from: classes7.dex */
    public class b extends a07<T> {
        @Override // com.oplus.aiunit.vision.a07
        public final T a(uz6<T> uz6) {
            throw null;
        }
    }

    /* loaded from: classes7.dex */
    public enum c {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public EffectiveAnimationView(Context context) {
        super(context);
        init(null, R$attr.effectiveAnimationViewStyle);
    }

    private void cancelLoaderTask() {
        ez6<ky6> ez6 = this.compositionTask;
        if (ez6 != null) {
            bz6<ky6> bz6 = this.loadedListener;
            synchronized (ez6) {
                ez6.f3901a.remove(bz6);
            }
            ez6<ky6> ez62 = this.compositionTask;
            bz6<Throwable> bz62 = this.wrappedFailureListener;
            synchronized (ez62) {
                ez62.b.remove(bz62);
            }
        }
    }

    private void clearComposition() {
        this.composition = null;
        this.effectiveDrawable.d();
    }

    private ez6<ky6> fromAssets(String str) {
        if (isInEditMode()) {
            return new ez6<>(new Callable(str) { // from class: com.oplus.aiunit.vision.gz6
                public final /* synthetic */ String b;

                {
                    this.b = r2;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return EffectiveAnimationView.this.lambda$fromAssets$2(this.b);
                }
            }, true);
        }
        if (this.cacheComposition) {
            Context context = getContext();
            HashMap hashMap = sz6.f10151a;
            String b2 = lda.b("asset_", str);
            return sz6.a(b2, new Callable(context.getApplicationContext(), str, b2) { // from class: com.oplus.aiunit.vision.oz6

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Context f8279a;
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;

                {
                    this.f8279a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return sz6.b(this.f8279a, this.b, this.c);
                }
            });
        }
        Context context2 = getContext();
        HashMap hashMap2 = sz6.f10151a;
        return sz6.a(null, new Callable(context2.getApplicationContext(), str, null) { // from class: com.oplus.aiunit.vision.oz6

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f8279a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.f8279a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return sz6.b(this.f8279a, this.b, this.c);
            }
        });
    }

    private ez6<ky6> fromRawRes(@RawRes int i) {
        if (isInEditMode()) {
            return new ez6<>(new Callable(i) { // from class: com.oplus.aiunit.vision.hz6
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return EffectiveAnimationView.this.lambda$fromRawRes$1(this.b);
                }
            }, true);
        }
        if (this.cacheComposition) {
            Context context = getContext();
            String i2 = sz6.i(i, context);
            return sz6.a(i2, new nz6(new WeakReference(context), context.getApplicationContext(), i, i2));
        }
        Context context2 = getContext();
        HashMap hashMap = sz6.f10151a;
        return sz6.a(null, new nz6(new WeakReference(context2), context2.getApplicationContext(), i, null));
    }

    private void init(@Nullable AttributeSet attributeSet, @AttrRes int i) {
        String string;
        boolean z = false;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.EffectiveAnimationView, i, 0);
        this.cacheComposition = obtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_cacheComposition, true);
        int i2 = R$styleable.EffectiveAnimationView_anim_rawRes;
        boolean hasValue = obtainStyledAttributes.hasValue(i2);
        int i3 = R$styleable.EffectiveAnimationView_anim_fileName;
        boolean hasValue2 = obtainStyledAttributes.hasValue(i3);
        int i4 = R$styleable.EffectiveAnimationView_anim_url;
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
            setFallbackResource(obtainStyledAttributes.getResourceId(R$styleable.EffectiveAnimationView_anim_fallbackRes, 0));
            if (obtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_autoPlay, false)) {
                this.autoPlay = true;
            }
            if (obtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_loop, false)) {
                this.effectiveDrawable.b.setRepeatCount(-1);
            }
            int i5 = R$styleable.EffectiveAnimationView_anim_repeatMode;
            if (obtainStyledAttributes.hasValue(i5)) {
                setRepeatMode(obtainStyledAttributes.getInt(i5, 1));
            }
            int i6 = R$styleable.EffectiveAnimationView_anim_repeatCount;
            if (obtainStyledAttributes.hasValue(i6)) {
                setRepeatCount(obtainStyledAttributes.getInt(i6, -1));
            }
            int i7 = R$styleable.EffectiveAnimationView_anim_speed;
            if (obtainStyledAttributes.hasValue(i7)) {
                setSpeed(obtainStyledAttributes.getFloat(i7, 1.0f));
            }
            int i8 = R$styleable.EffectiveAnimationView_anim_clipToCompositionBounds;
            if (obtainStyledAttributes.hasValue(i8)) {
                setClipToCompositionBounds(obtainStyledAttributes.getBoolean(i8, true));
            }
            int i9 = R$styleable.EffectiveAnimationView_anim_defaultFontFileExtension;
            if (obtainStyledAttributes.hasValue(i9)) {
                setDefaultFontFileExtension(obtainStyledAttributes.getString(i9));
            }
            setImageAssetsFolder(obtainStyledAttributes.getString(R$styleable.EffectiveAnimationView_anim_imageAssetsFolder));
            int i10 = R$styleable.EffectiveAnimationView_anim_progress;
            setProgressInternal(obtainStyledAttributes.getFloat(i10, 0.0f), obtainStyledAttributes.hasValue(i10));
            enableMergePathsForKitKatAndAbove(obtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_enableMergePathsForKitKatAndAbove, false));
            int i11 = R$styleable.EffectiveAnimationView_anim_colorFilter;
            if (obtainStyledAttributes.hasValue(i11)) {
                addValueCallback(new web("**"), (web) cz6.K, (a07<web>) new a07(new ypk(AppCompatResources.getColorStateList(getContext(), obtainStyledAttributes.getResourceId(i11, -1)).getDefaultColor())));
            }
            int i12 = R$styleable.EffectiveAnimationView_anim_renderMode;
            if (obtainStyledAttributes.hasValue(i12)) {
                RenderMode renderMode = RenderMode.AUTOMATIC;
                int i13 = obtainStyledAttributes.getInt(i12, renderMode.ordinal());
                if (i13 >= RenderMode.values().length) {
                    i13 = renderMode.ordinal();
                }
                setRenderMode(RenderMode.values()[i13]);
            }
            setIgnoreDisabledSystemAnimations(obtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_ignoreDisabledSystemAnimations, false));
            int i14 = R$styleable.EffectiveAnimationView_anim_useCompositionFrameRate;
            if (obtainStyledAttributes.hasValue(i14)) {
                setUseCompositionFrameRate(obtainStyledAttributes.getBoolean(i14, false));
            }
            obtainStyledAttributes.recycle();
            az6 az6 = this.effectiveDrawable;
            Context context = getContext();
            s9n.a aVar = s9n.f9815a;
            if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f) {
                z = true;
            }
            Boolean valueOf = Boolean.valueOf(z);
            az6.getClass();
            az6.c = valueOf.booleanValue();
            this.createCallers = s9n.d();
            return;
        }
        throw new IllegalArgumentException("anim_rawRes and anim_fileName cannot be used at the same time. Please use only one at once.");
    }

    /* access modifiers changed from: private */
    public dz6 lambda$fromAssets$2(String str) {
        if (!this.cacheComposition) {
            return sz6.b(getContext(), str, null);
        }
        Context context = getContext();
        HashMap hashMap = sz6.f10151a;
        return sz6.b(context, str, "asset_" + str);
    }

    /* access modifiers changed from: private */
    public dz6 lambda$fromRawRes$1(int i) {
        if (!this.cacheComposition) {
            return sz6.e(getContext(), i, null);
        }
        Context context = getContext();
        return sz6.e(context, i, sz6.i(i, context));
    }

    /* access modifiers changed from: private */
    public void lambda$new$0(Throwable th) {
        boolean z;
        s9n.a aVar = s9n.f9815a;
        if ((th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            l0c.c("Unable to load composition.", th);
            return;
        }
        String str = TAG;
        Log.d(str, "Unable to parse composition callers:" + this.createCallers);
        throw new IllegalStateException("Unable to parse composition", th);
    }

    private void setCompositionTask(ez6<ky6> ez6) {
        this.userActionsTaken.add(c.SET_ANIMATION);
        clearComposition();
        cancelLoaderTask();
        ez6.b(this.loadedListener);
        ez6.a(this.wrappedFailureListener);
        this.compositionTask = ez6;
    }

    private void setEffectiveAnimationDrawable() {
        boolean isAnimating = isAnimating();
        setImageDrawable(null);
        setImageDrawable(this.effectiveDrawable);
        if (isAnimating) {
            this.effectiveDrawable.n();
        }
    }

    private void setProgressInternal(@FloatRange(from = 0.0d, to = 1.0d) float f, boolean z) {
        if (z) {
            this.userActionsTaken.add(c.SET_PROGRESS);
        }
        this.effectiveDrawable.z(f);
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.effectiveDrawable.b.addListener(animatorListener);
    }

    @RequiresApi(api = 19)
    public void addAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.effectiveDrawable.b.addPauseListener(animatorPauseListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.effectiveDrawable.b.addUpdateListener(animatorUpdateListener);
    }

    public boolean addEffectiveOnCompositionLoadedListener(@NonNull yz6 yz6) {
        ky6 ky6 = this.composition;
        if (ky6 != null) {
            yz6.a(ky6);
        }
        return this.effectiveOnCompositionLoadedListeners.add(yz6);
    }

    public <T> void addValueCallback(web web, T t, a07<T> a07) {
        this.effectiveDrawable.a(web, t, a07);
    }

    @MainThread
    public void cancelAnimation() {
        this.userActionsTaken.add(c.PLAY_OPTION);
        az6 az6 = this.effectiveDrawable;
        az6.g.clear();
        az6.b.cancel();
        if (!az6.isVisible()) {
            az6.f = az6.c.NONE;
        }
    }

    @Deprecated
    public void disableExtraScaleModeInFitXY() {
        this.effectiveDrawable.getClass();
    }

    public void enableMergePathsForKitKatAndAbove(boolean z) {
        az6 az6 = this.effectiveDrawable;
        if (az6.n != z) {
            az6.n = z;
            if (az6.f2156a != null) {
                az6.c();
            }
        }
    }

    public boolean getClipToCompositionBounds() {
        return this.effectiveDrawable.p;
    }

    @Nullable
    public ky6 getComposition() {
        return this.composition;
    }

    public long getDuration() {
        ky6 ky6 = this.composition;
        if (ky6 != null) {
            return (long) ky6.b();
        }
        return 0;
    }

    public int getFrame() {
        return (int) this.effectiveDrawable.b.i;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.effectiveDrawable.j;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.effectiveDrawable.o;
    }

    public float getMaxFrame() {
        return this.effectiveDrawable.b.e();
    }

    public float getMinFrame() {
        return this.effectiveDrawable.b.f();
    }

    @Nullable
    public pve getPerformanceTracker() {
        ky6 ky6 = this.effectiveDrawable.f2156a;
        if (ky6 != null) {
            return ky6.f6532a;
        }
        return null;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        zz6 zz6 = this.effectiveDrawable.b;
        ky6 ky6 = zz6.m;
        if (ky6 == null) {
            return 0.0f;
        }
        float f = zz6.i;
        float f2 = ky6.k;
        return (f - f2) / (ky6.l - f2);
    }

    public RenderMode getRenderMode() {
        if (this.effectiveDrawable.w) {
            return RenderMode.SOFTWARE;
        }
        return RenderMode.HARDWARE;
    }

    public int getRepeatCount() {
        return this.effectiveDrawable.b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.effectiveDrawable.b.getRepeatMode();
    }

    public float getSpeed() {
        return this.effectiveDrawable.b.e;
    }

    public boolean hasMasks() {
        com.oplus.anim.model.layer.b bVar = this.effectiveDrawable.q;
        if (bVar == null || !bVar.t()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean hasMatte() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.az6 r5 = r5.effectiveDrawable
            com.oplus.anim.model.layer.b r5 = r5.q
            r0 = 0
            if (r5 == 0) goto L_0x0048
            java.lang.Boolean r1 = r5.H
            r2 = 1
            if (r1 != 0) goto L_0x003f
            com.oplus.anim.model.layer.a r1 = r5.s
            if (r1 == 0) goto L_0x0012
            r1 = r2
            goto L_0x0013
        L_0x0012:
            r1 = r0
        L_0x0013:
            if (r1 == 0) goto L_0x001a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5.H = r1
            goto L_0x0036
        L_0x001a:
            java.util.ArrayList r1 = r5.D
            int r3 = r1.size()
            int r3 = r3 - r2
        L_0x0021:
            if (r3 < 0) goto L_0x003b
            java.lang.Object r4 = r1.get(r3)
            com.oplus.anim.model.layer.a r4 = (com.oplus.anim.model.layer.a) r4
            com.oplus.anim.model.layer.a r4 = r4.s
            if (r4 == 0) goto L_0x002f
            r4 = r2
            goto L_0x0030
        L_0x002f:
            r4 = r0
        L_0x0030:
            if (r4 == 0) goto L_0x0038
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5.H = r1
        L_0x0036:
            r5 = r2
            goto L_0x0045
        L_0x0038:
            int r3 = r3 + -1
            goto L_0x0021
        L_0x003b:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.H = r1
        L_0x003f:
            java.lang.Boolean r5 = r5.H
            boolean r5 = r5.booleanValue()
        L_0x0045:
            if (r5 == 0) goto L_0x0048
            r0 = r2
        L_0x0048:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.EffectiveAnimationView.hasMatte():boolean");
    }

    @Override // android.view.View
    public void invalidate() {
        RenderMode renderMode;
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof az6) {
            if (((az6) drawable).w) {
                renderMode = RenderMode.SOFTWARE;
            } else {
                renderMode = RenderMode.HARDWARE;
            }
            if (renderMode == RenderMode.SOFTWARE) {
                this.effectiveDrawable.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.graphics.drawable.Drawable.Callback, android.view.View
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        az6 az6 = this.effectiveDrawable;
        if (drawable2 == az6) {
            super.invalidateDrawable(az6);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean isAnimating() {
        zz6 zz6 = this.effectiveDrawable.b;
        if (zz6 == null) {
            return false;
        }
        return zz6.n;
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.effectiveDrawable.n;
    }

    @Deprecated
    public void loop(boolean z) {
        int i;
        az6 az6 = this.effectiveDrawable;
        if (z) {
            i = -1;
        } else {
            i = 0;
        }
        az6.b.setRepeatCount(i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.autoPlay) {
            this.effectiveDrawable.k();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.animationName = savedState.animationName;
        Set<c> set = this.userActionsTaken;
        c cVar = c.SET_ANIMATION;
        if (!set.contains(cVar) && !TextUtils.isEmpty(this.animationName)) {
            setAnimation(this.animationName);
        }
        this.animationResId = savedState.animationResId;
        if (!this.userActionsTaken.contains(cVar) && (i = this.animationResId) != 0) {
            setAnimation(i);
        }
        if (!this.userActionsTaken.contains(c.SET_PROGRESS)) {
            setProgressInternal(savedState.progress, false);
        }
        if (!this.userActionsTaken.contains(c.PLAY_OPTION) && savedState.isAnimating) {
            playAnimation();
        }
        if (!this.userActionsTaken.contains(c.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.imageAssetsFolder);
        }
        if (!this.userActionsTaken.contains(c.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.repeatMode);
        }
        if (!this.userActionsTaken.contains(c.SET_REPEAT_COUNT)) {
            setRepeatCount(savedState.repeatCount);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        float f;
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animationName = this.animationName;
        savedState.animationResId = this.animationResId;
        az6 az6 = this.effectiveDrawable;
        zz6 zz6 = az6.b;
        ky6 ky6 = zz6.m;
        if (ky6 == null) {
            f = 0.0f;
        } else {
            float f2 = zz6.i;
            float f3 = ky6.k;
            f = (f2 - f3) / (ky6.l - f3);
        }
        savedState.progress = f;
        if (az6.isVisible()) {
            z = az6.b.n;
        } else {
            az6.c cVar = az6.f;
            if (cVar == az6.c.PLAY || cVar == az6.c.RESUME) {
                z = true;
            } else {
                z = false;
            }
        }
        savedState.isAnimating = z;
        az6 az62 = this.effectiveDrawable;
        savedState.imageAssetsFolder = az62.j;
        savedState.repeatMode = az62.b.getRepeatMode();
        savedState.repeatCount = this.effectiveDrawable.b.getRepeatCount();
        return savedState;
    }

    @MainThread
    public void pauseAnimation() {
        this.autoPlay = false;
        this.effectiveDrawable.j();
    }

    @MainThread
    public void playAnimation() {
        this.userActionsTaken.add(c.PLAY_OPTION);
        this.effectiveDrawable.k();
    }

    public void removeAllAnimatorListeners() {
        this.effectiveDrawable.b.removeAllListeners();
    }

    public void removeAllEffectiveOnCompositionLoadedListener() {
        this.effectiveOnCompositionLoadedListeners.clear();
    }

    public void removeAllUpdateListeners() {
        az6 az6 = this.effectiveDrawable;
        zz6 zz6 = az6.b;
        zz6.removeAllUpdateListeners();
        zz6.addUpdateListener(az6.h);
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.effectiveDrawable.b.removeListener(animatorListener);
    }

    @RequiresApi(api = 19)
    public void removeAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.effectiveDrawable.b.removePauseListener(animatorPauseListener);
    }

    public boolean removeEffectiveOnCompositionLoadedListener(@NonNull yz6 yz6) {
        return this.effectiveOnCompositionLoadedListeners.remove(yz6);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.effectiveDrawable.b.removeUpdateListener(animatorUpdateListener);
    }

    public List<web> resolveKeyPath(web web) {
        return this.effectiveDrawable.m(web);
    }

    @MainThread
    public void resumeAnimation() {
        this.userActionsTaken.add(c.PLAY_OPTION);
        this.effectiveDrawable.n();
    }

    public void reverseAnimationSpeed() {
        zz6 zz6 = this.effectiveDrawable.b;
        zz6.e = -zz6.e;
    }

    public void setAnimation(InputStream inputStream, @Nullable String str) {
        setCompositionTask(sz6.a(str, new Callable(inputStream, str) { // from class: com.oplus.aiunit.vision.lz6

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ InputStream f6982a;
            public final /* synthetic */ String b;

            {
                this.f6982a = r1;
                this.b = r2;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return sz6.c(this.f6982a, this.b);
            }
        }));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromUrl(String str) {
        ez6<ky6> ez6;
        if (this.cacheComposition) {
            Context context = getContext();
            HashMap hashMap = sz6.f10151a;
            String b2 = lda.b("url_", str);
            ez6 = sz6.a(b2, new mz6(context, str, b2));
        } else {
            ez6 = sz6.a(null, new mz6(getContext(), str, null));
        }
        setCompositionTask(ez6);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.effectiveDrawable.u = z;
    }

    public void setCacheComposition(boolean z) {
        this.cacheComposition = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        az6 az6 = this.effectiveDrawable;
        if (z != az6.p) {
            az6.p = z;
            com.oplus.anim.model.layer.b bVar = az6.q;
            if (bVar != null) {
                bVar.J = z;
            }
            az6.invalidateSelf();
        }
    }

    public void setComposition(@NonNull ky6 ky6) {
        this.effectiveDrawable.setCallback(this);
        this.composition = ky6;
        boolean z = true;
        this.ignoreUnschedule = true;
        az6 az6 = this.effectiveDrawable;
        if (az6.f2156a == ky6) {
            z = false;
        } else {
            az6.P = true;
            az6.d();
            az6.f2156a = ky6;
            az6.c();
            zz6 zz6 = az6.b;
            zz6.l(ky6);
            az6.z(zz6.getAnimatedFraction());
            ArrayList<az6.b> arrayList = az6.g;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                az6.b bVar = (az6.b) it.next();
                if (bVar != null) {
                    bVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            ky6.f6532a.f8710a = az6.s;
            az6.e();
            Drawable.Callback callback = az6.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(az6);
            }
        }
        this.ignoreUnschedule = false;
        if (getDrawable() != this.effectiveDrawable || z) {
            if (!z) {
                setEffectiveAnimationDrawable();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            for (yz6 yz6 : this.effectiveOnCompositionLoadedListeners) {
                yz6.a(ky6);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        az6 az6 = this.effectiveDrawable;
        az6.m = str;
        l48 h = az6.h();
        if (h != null) {
            h.e = str;
        }
    }

    public void setFailureListener(@Nullable bz6<Throwable> bz6) {
        this.failureListener = bz6;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.fallbackResource = i;
    }

    public void setFontAssetDelegate(j48 j48) {
        l48 l48 = this.effectiveDrawable.k;
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        az6 az6 = this.effectiveDrawable;
        if (map != az6.l) {
            az6.l = map;
            az6.invalidateSelf();
        }
    }

    public void setFrame(int i) {
        this.effectiveDrawable.o(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.effectiveDrawable.d = z;
    }

    public void setImageAssetDelegate(gra gra) {
        ira ira = this.effectiveDrawable.i;
    }

    public void setImageAssetsFolder(String str) {
        this.effectiveDrawable.j = str;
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

    public void setMaintainOriginalImageBounds(boolean z) {
        this.effectiveDrawable.o = z;
    }

    public void setMaxFrame(int i) {
        this.effectiveDrawable.p(i);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.effectiveDrawable.r(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.effectiveDrawable.t(str);
    }

    public void setMinAndMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.effectiveDrawable.v(f, f2);
    }

    public void setMinFrame(int i) {
        this.effectiveDrawable.w(i);
    }

    public void setMinProgress(float f) {
        this.effectiveDrawable.y(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        az6 az6 = this.effectiveDrawable;
        if (az6.t != z) {
            az6.t = z;
            com.oplus.anim.model.layer.b bVar = az6.q;
            if (bVar != null) {
                bVar.r(z);
            }
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        az6 az6 = this.effectiveDrawable;
        az6.s = z;
        ky6 ky6 = az6.f2156a;
        if (ky6 != null) {
            ky6.f6532a.f8710a = z;
        }
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        setProgressInternal(f, true);
    }

    public void setRenderMode(RenderMode renderMode) {
        az6 az6 = this.effectiveDrawable;
        az6.v = renderMode;
        az6.e();
    }

    public void setRepeatCount(int i) {
        this.userActionsTaken.add(c.SET_REPEAT_COUNT);
        this.effectiveDrawable.b.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.userActionsTaken.add(c.SET_REPEAT_MODE);
        this.effectiveDrawable.b.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.effectiveDrawable.e = z;
    }

    public void setSpeed(float f) {
        this.effectiveDrawable.b.e = f;
    }

    public void setTextDelegate(pvl pvl) {
        this.effectiveDrawable.getClass();
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.effectiveDrawable.b.o = z;
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        az6 az6;
        boolean z;
        boolean z2 = this.ignoreUnschedule;
        boolean z3 = false;
        if (!z2 && drawable == (az6 = this.effectiveDrawable)) {
            zz6 zz6 = az6.b;
            if (zz6 == null) {
                z = false;
            } else {
                z = zz6.n;
            }
            if (z) {
                pauseAnimation();
                super.unscheduleDrawable(drawable);
            }
        }
        if (!z2 && (drawable instanceof az6)) {
            az6 az62 = (az6) drawable;
            zz6 zz62 = az62.b;
            if (zz62 != null) {
                z3 = zz62.n;
            }
            if (z3) {
                az62.j();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    @Nullable
    public Bitmap updateBitmap(String str, @Nullable Bitmap bitmap) {
        az6 az6 = this.effectiveDrawable;
        ira i = az6.i();
        Bitmap bitmap2 = null;
        if (i == null) {
            l0c.b("Cannot update bitmap. Most likely the drawable is not added to a View which prevents EffectiveAnimation from getting a Context.");
        } else {
            Map<String, vz6> map = i.c;
            if (bitmap == null) {
                vz6 vz6 = map.get(str);
                Bitmap bitmap3 = vz6.d;
                vz6.d = null;
                bitmap2 = bitmap3;
            } else {
                bitmap2 = map.get(str).d;
                i.a(bitmap, str);
            }
            az6.invalidateSelf();
        }
        return bitmap2;
    }

    public <T> void addValueCallback(web web, T t, drk<T> drk) {
        this.effectiveDrawable.a(web, t, new b());
    }

    public void setAnimationFromJson(String str, @Nullable String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.effectiveDrawable.q(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z) {
        this.effectiveDrawable.u(str, str2, z);
    }

    public void setMinFrame(String str) {
        this.effectiveDrawable.x(str);
    }

    public void setAnimation(@RawRes int i) {
        this.animationResId = i;
        this.animationName = null;
        setCompositionTask(fromRawRes(i));
    }

    public void setMinAndMaxFrame(int i, int i2) {
        this.effectiveDrawable.s(i, i2);
    }

    public void setAnimation(String str) {
        this.animationName = str;
        this.animationResId = 0;
        setCompositionTask(fromAssets(str));
    }

    public void setAnimationFromUrl(String str, @Nullable String str2) {
        setCompositionTask(sz6.a(str2, new mz6(getContext(), str, str2)));
    }

    public EffectiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, R$attr.effectiveAnimationViewStyle);
    }

    public EffectiveAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }
}
