package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.iqd;
import com.oplus.aiunit.vision.yla;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$raw;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveStatusLayout.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000bJ\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveStatusLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/iqd;", "listener", "", "setOLiveStatusChangeListener", "", "isEnable", "setOliveSetCoverViewEnable", "setOliveExportPhotoViewEnable", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOLiveStatusLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveStatusLayout.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveStatusLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,464:1\n262#2,2:465\n262#2,2:467\n260#2:474\n50#3:469\n29#3:470\n81#4:471\n1268#5,2:472\n1270#5:475\n*S KotlinDebug\n*F\n+ 1 OLiveStatusLayout.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveStatusLayout\n*L\n194#1:465,2\n195#1:467,2\n325#1:474\n293#1:469\n293#1:470\n293#1:471\n325#1:472,2\n325#1:475\n*E\n"})
/* loaded from: classes10.dex */
public final class OLiveStatusLayout extends FrameLayout implements View.OnClickListener {
    public static final int m = R$layout.olive_edit_slow_motion_switch_layout;
    public static final int n = R$layout.olive_edit_slow_motion_switch_layout_landscape;

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f14906a;
    public final OliveStatusView b;
    public final OliveStatusView c;
    public final OliveStatusView d;
    public final OliveStatusView e;
    public final OliveStatusView f;
    public boolean g;
    public boolean h;
    public iqd i;
    public final int j;
    public final int k;
    public OLiveSlowMotionState l;

    /* compiled from: OLiveStatusLayout.kt */
    /* loaded from: classes10.dex */
    public final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final OliveStatusView f14907a;
        public final /* synthetic */ OLiveStatusLayout b;

        public a(OLiveStatusLayout oLiveStatusLayout, OliveStatusView oliveStatusView) {
            Intrinsics.checkNotNullParameter(oliveStatusView, "statusView");
            this.b = oLiveStatusLayout;
            this.f14907a = oliveStatusView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            int i = OLiveStatusLayout.m;
            this.b.getClass();
            OliveStatusView oliveStatusView = this.f14907a;
            if (oliveStatusView.getCurrentFrame$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease() == 17) {
                oliveStatusView.b(18, 36);
            } else {
                oliveStatusView.b(0, 17);
            }
            oliveStatusView.setProgress$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(0.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }
    }

    /* compiled from: OLiveStatusLayout.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14908a;

        static {
            int[] iArr = new int[OLiveSlowMotionState.values().length];
            try {
                iArr[OLiveSlowMotionState.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OLiveSlowMotionState.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OLiveSlowMotionState.OPENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14908a = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveStatusLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(int i) {
        String string = getContext().getString(R$string.photoeditorpage_olive_slow_motion_creating, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.d.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string);
    }

    public final void b() {
        this.e.setEnabled(this.g);
        this.f.setEnabled(this.g);
        boolean z = this.g;
        OliveStatusView oliveStatusView = this.d;
        oliveStatusView.setEnabled(z);
        boolean z2 = this.g;
        OliveStatusView oliveStatusView2 = this.c;
        oliveStatusView2.setEnabled(z2);
        boolean z3 = this.g;
        OliveStatusView oliveStatusView3 = this.b;
        if (z3) {
            String string = getResources().getString(R$string.photoeditorpage_olive_switch_off);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            oliveStatusView3.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string);
            if (!oliveStatusView2.b) {
                oliveStatusView2.setAnimation$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(R$raw.lottie_olive_sound_on_off);
                if (this.h) {
                    oliveStatusView2.b(0, 17);
                } else {
                    oliveStatusView2.b(18, 36);
                }
            }
        } else {
            String string2 = getResources().getString(R$string.photoeditorpage_olive_switch_on);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            oliveStatusView3.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string2);
            oliveStatusView2.setImageResource$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(R$drawable.photo_olive_sound_image_selector);
            oliveStatusView2.setSelected(this.h);
        }
        if (this.h) {
            String string3 = getResources().getString(R$string.photoeditorpage_olive_sound_off);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            oliveStatusView2.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string3);
        } else {
            String string4 = getResources().getString(R$string.photoeditorpage_olive_sound_on);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            oliveStatusView2.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string4);
        }
        if (this.g) {
            oliveStatusView.setAnimation$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(R$raw.lottie_olive_slow_motion_on_off);
            if (this.l == OLiveSlowMotionState.CLOSED) {
                oliveStatusView.b(18, 36);
            } else {
                oliveStatusView.b(0, 17);
            }
            oliveStatusView.setProgress$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(0.0f);
            return;
        }
        oliveStatusView.setImageResource$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(R$drawable.photo_olive_slow_motion_image_selector);
        oliveStatusView.setSelected(true);
    }

    /* JADX INFO: finally extract failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        iqd iqd;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        if (!e8k.g()) {
            if (view != null) {
                num = Integer.valueOf(view.getId());
            } else {
                num = null;
            }
            int i = R$id.olive_edit_id_switch;
            boolean z = false;
            if (num != null && num.intValue() == i) {
                this.g = !this.g;
                OliveStatusView oliveStatusView = this.b;
                boolean z2 = oliveStatusView.b;
                EffectiveAnimationView effectiveAnimationView = oliveStatusView.f14917a;
                if (z2) {
                    z = effectiveAnimationView.isAnimating();
                }
                if (!z) {
                    if (oliveStatusView.b) {
                        effectiveAnimationView.playAnimation();
                    }
                    b();
                }
                iqd iqd2 = this.i;
                if (iqd2 != null) {
                    iqd2.b(this.g);
                    return;
                }
                return;
            }
            int i2 = R$id.olive_edit_id_sound;
            if (num != null && num.intValue() == i2) {
                this.h = !this.h;
                OliveStatusView oliveStatusView2 = this.c;
                boolean z3 = oliveStatusView2.b;
                EffectiveAnimationView effectiveAnimationView2 = oliveStatusView2.f14917a;
                if (z3) {
                    z = effectiveAnimationView2.isAnimating();
                }
                if (!z) {
                    if (oliveStatusView2.b) {
                        effectiveAnimationView2.playAnimation();
                    }
                    b();
                }
                iqd iqd3 = this.i;
                if (iqd3 != null) {
                    iqd3.a(this.h);
                    return;
                }
                return;
            }
            int i3 = R$id.olive_edit_id_slow_motion;
            if (num != null && num.intValue() == i3) {
                OLiveSlowMotionState oLiveSlowMotionState = this.l;
                OLiveSlowMotionState oLiveSlowMotionState2 = OLiveSlowMotionState.CLOSED;
                if (oLiveSlowMotionState == oLiveSlowMotionState2) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = null;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = null;
                    }
                    try {
                        yla yla = (yla) autoCloseable;
                        if (yla != null) {
                            yla.Q3();
                        }
                        Unit unit = Unit.INSTANCE;
                        AutoCloseableKt.closeFinally(autoCloseable, null);
                        iqd iqd4 = this.i;
                        if (iqd4 != null) {
                            iqd4.c(OLiveSlowMotionState.OPEN);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AutoCloseableKt.closeFinally(autoCloseable, th);
                            throw th2;
                        }
                    }
                } else {
                    iqd iqd5 = this.i;
                    if (iqd5 != null) {
                        iqd5.c(oLiveSlowMotionState2);
                    }
                }
            } else {
                int i4 = R$id.olive_edit_id_cover;
                if (num != null && num.intValue() == i4) {
                    iqd iqd6 = this.i;
                    if (iqd6 != null) {
                        iqd6.e();
                        return;
                    }
                    return;
                }
                int i5 = R$id.olive_edit_id_export;
                if (num != null && num.intValue() == i5 && (iqd = this.i) != null) {
                    iqd.d();
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        this.b.a();
        this.c.a();
        this.d.a();
        this.e.a();
        this.f.a();
        super.onDetachedFromWindow();
    }

    public final void setOLiveStatusChangeListener(iqd iqd) {
        this.i = iqd;
    }

    public final void setOliveExportPhotoViewEnable(boolean z) {
        OliveStatusView oliveStatusView = this.f;
        if (z) {
            oliveStatusView.setEnabled(this.g);
        } else {
            oliveStatusView.setEnabled(false);
        }
    }

    public final void setOliveSetCoverViewEnable(boolean z) {
        OliveStatusView oliveStatusView = this.e;
        if (z) {
            oliveStatusView.setEnabled(this.g);
        } else {
            oliveStatusView.setEnabled(false);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveStatusLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveStatusLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OLiveStatusLayout(android.content.Context r5, android.util.AttributeSet r6, int r7, int r8) {
        /*
            r4 = this;
            r0 = r8 & 2
            if (r0 == 0) goto L_0x0005
            r6 = 0
        L_0x0005:
            r8 = r8 & 4
            r0 = 0
            if (r8 == 0) goto L_0x000b
            r7 = r0
        L_0x000b:
            java.lang.String r8 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r8)
            r4.<init>(r5, r6, r7, r0)
            r7 = 1
            r4.g = r7
            r4.h = r7
            int r8 = com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout.m
            r4.j = r8
            android.content.res.Resources r8 = r4.getResources()
            int r1 = com.oplus.gallery.photoeditor.R$dimen.photoeditorpage_olive_status_icon_hit_expand
            r8.getDimensionPixelSize(r1)
            com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState r8 = com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState.CLOSED
            r4.l = r8
            int[] r8 = com.oplus.gallery.photoeditor.R$styleable.OliveStatusView
            android.content.res.TypedArray r6 = r5.obtainStyledAttributes(r6, r8)
            java.lang.String r8 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r8)
            int r8 = com.oplus.gallery.photoeditor.R$styleable.OliveStatusView_orientation
            int r8 = r6.getInt(r8, r0)
            r4.k = r8
            if (r8 != r7) goto L_0x0042
            int r8 = com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout.n
            r4.j = r8
        L_0x0042:
            r6.recycle()
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r6 = r4.j
            android.view.View r5 = r5.inflate(r6, r4, r7)
            int r6 = com.oplus.gallery.photoeditor.R$id.olive_status_view
            android.view.View r6 = r5.findViewById(r6)
            java.lang.String r7 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r4.f14906a = r6
            int r6 = com.oplus.gallery.photoeditor.R$id.olive_edit_id_switch
            android.view.View r6 = r5.findViewById(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView r6 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView) r6
            r4.b = r6
            int r8 = com.oplus.gallery.photoeditor.R$id.olive_edit_id_sound
            android.view.View r8 = r5.findViewById(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r7)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView r8 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView) r8
            r4.c = r8
            int r0 = com.oplus.gallery.photoeditor.R$id.olive_edit_id_slow_motion
            android.view.View r0 = r5.findViewById(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView r0 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView) r0
            r4.d = r0
            int r1 = com.oplus.gallery.photoeditor.R$id.olive_edit_id_cover
            android.view.View r1 = r5.findViewById(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView r1 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView) r1
            r4.e = r1
            int r2 = com.oplus.gallery.photoeditor.R$id.olive_edit_id_export
            android.view.View r5 = r5.findViewById(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView r5 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView) r5
            r4.f = r5
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout$a r7 = new com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout$a
            r7.<init>(r4, r8)
            java.lang.String r2 = "animListener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            boolean r3 = r8.b
            if (r3 == 0) goto L_0x00b2
            com.oplus.anim.EffectiveAnimationView r3 = r8.f14917a
            r3.addAnimatorListener(r7)
        L_0x00b2:
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout$a r7 = new com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout$a
            r7.<init>(r4, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            boolean r3 = r6.b
            if (r3 == 0) goto L_0x00c3
            com.oplus.anim.EffectiveAnimationView r3 = r6.f14917a
            r3.addAnimatorListener(r7)
        L_0x00c3:
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout$a r7 = new com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout$a
            r7.<init>(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            boolean r2 = r0.b
            if (r2 == 0) goto L_0x00d4
            com.oplus.anim.EffectiveAnimationView r2 = r0.f14917a
            r2.addAnimatorListener(r7)
        L_0x00d4:
            r6.setOnClickListener(r4)
            r8.setOnClickListener(r4)
            r0.setOnClickListener(r4)
            r1.setOnClickListener(r4)
            r5.setOnClickListener(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
