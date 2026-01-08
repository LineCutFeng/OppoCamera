package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoLnSSection.kt */
@SourceDebugExtension({"SMAP\nPhotoLnSSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoLnSSection.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/PhotoLnSSection$showLnSResultView$5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1429:1\n1#2:1430\n*E\n"})
/* loaded from: classes9.dex */
public final class kzf extends Lambda implements Function1<MotionEvent, Unit> {
    final /* synthetic */ Context $currentContext;
    final /* synthetic */ tkb $launchParams;
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kzf(PhotoLnSSection photoLnSSection, Context context, tkb tkb) {
        super(1);
        this.this$0 = photoLnSSection;
        this.$currentContext = context;
        this.$launchParams = tkb;
    }

    public final void invoke(MotionEvent motionEvent) {
        prb a2;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        tob tob = this.this$0.m;
        if (tob != null) {
            tob.a(200);
        }
        PhotoPagerSection e0 = this.this$0.e0();
        if (e0 != null) {
            e0.B0("lns onLongPressCallback", false);
        }
        VibratorUtils.e(this.$currentContext, VibratorUtils.EffectType.VIBRATE_TYPE_CUSTOMIZED_WEAK, false);
        b K = this.this$0.D().K();
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        Rect rect = this.$launchParams.d;
        K.getClass();
        osb x = b.x(rect, pointF);
        if (x != null) {
            tkb tkb = this.$launchParams;
            PhotoLnSSection photoLnSSection = this.this$0;
            ppb ppb = tkb.c.b;
            if (ppb != null && (a2 = ppb.a(x)) != null) {
                vmb d0 = photoLnSSection.d0();
                d0.getClass();
                Intrinsics.checkNotNullParameter(a2, "lnSResultItem");
                rqb rqb = d0.f11328a;
                rqb.getClass();
                Intrinsics.checkNotNullParameter(a2, "hitItem");
                kg8.i("LnSEffectImpl_Domestic", new uqb(rqb), 2);
                rqb.q = fqb.LONG_PRESS;
                if (rqb.p == EffectState.SHOW) {
                    List<prb> list = rqb.e;
                    int indexOf = list != null ? list.indexOf(a2) : -1;
                    if (indexOf == -1) {
                        kg8.P("LnSEffectImpl_Domestic", null, vqb.INSTANCE, 2);
                        return;
                    }
                    LinkedHashSet linkedHashSet = rqb.f;
                    if (linkedHashSet.contains(Integer.valueOf(indexOf))) {
                        rqb.k(rqb, 0, new kk2(rqb, 1), 1);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(linkedHashSet);
                    linkedHashSet.clear();
                    linkedHashSet.add(Integer.valueOf(indexOf));
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(new COUIEaseInterpolator());
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(arrayList, rqb, indexOf) { // from class: com.oplus.aiunit.vision.zpb

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ ArrayList f13091a;
                        public final /* synthetic */ rqb b;
                        public final /* synthetic */ int c;

                        {
                            this.f13091a = r1;
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Sprite sprite;
                            Sprite sprite2;
                            ArrayList<Number> arrayList2 = this.f13091a;
                            Intrinsics.checkNotNullParameter(arrayList2, "$selectList");
                            rqb rqb2 = this.b;
                            Intrinsics.checkNotNullParameter(rqb2, "this$0");
                            Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float floatValue = ((Float) animatedValue).floatValue();
                            for (Number number : arrayList2) {
                                int intValue = number.intValue();
                                ArrayList<Sprite> arrayList3 = rqb2.b;
                                if (!(arrayList3 == null || (sprite2 = arrayList3.get(intValue)) == null)) {
                                    sprite2.c(((float) 1) - (0.5f * floatValue));
                                }
                            }
                            ArrayList<Sprite> arrayList4 = rqb2.b;
                            if (!(arrayList4 == null || (sprite = arrayList4.get(this.c)) == null)) {
                                sprite.c((floatValue * 0.5f) + 0.5f);
                            }
                            ArrayList<Sprite> arrayList5 = rqb2.b;
                            if (arrayList5 != null) {
                                for (Sprite sprite3 : arrayList5) {
                                    float f = ((float) 1) - floatValue;
                                    sprite3.g = Sprite.a(f);
                                    sprite3.l = f * 0.7f;
                                    sprite3.e();
                                }
                            }
                        }
                    });
                    Intrinsics.checkNotNull(ofFloat);
                    ofFloat.addListener(new xqb(arrayList, rqb));
                    ofFloat.addListener(new wqb(rqb));
                    ofFloat.start();
                    rqb.m = ofFloat;
                }
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
        invoke(motionEvent);
        return Unit.INSTANCE;
    }
}
