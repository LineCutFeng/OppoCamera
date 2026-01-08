package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Size;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.util.ArrayList;

/* compiled from: CartoonAttachDraw.java */
/* loaded from: classes11.dex */
public final class i73 implements s3a {

    /* renamed from: a  reason: collision with root package name */
    public Rect f5375a;
    public Rect b;
    public Paint c;
    public Paint d;

    @Override // com.oplus.aiunit.vision.s3a
    public final void a(nc3 nc3, Canvas canvas) {
        ipa ipa;
        ArrayList<BaseVideoClipEffect> X;
        boolean z;
        char c;
        int i = nc3.h;
        if (i == 1 || i == 2) {
            d6a d6a = nc3.i;
            if (!(!(d6a instanceof ipa) || (X = (ipa = (ipa) d6a).X()) == null || X.isEmpty())) {
                if (this.c == null) {
                    Paint paint = new Paint();
                    this.c = paint;
                    paint.setAntiAlias(true);
                    this.c.setDither(true);
                }
                int width = canvas.getWidth();
                int height = canvas.getHeight();
                if (this.f5375a == null) {
                    this.f5375a = new Rect(0, 0, width, height);
                }
                for (BaseVideoClipEffect baseVideoClipEffect : X) {
                    long effectPlayDuration = baseVideoClipEffect.getEffectPlayDuration();
                    long duration = ipa.getDuration();
                    int effectPlayType = baseVideoClipEffect.getEffectPlayType();
                    if (effectPlayDuration >= duration - SDKConfig.CWR_TIME) {
                        baseVideoClipEffect.setEffectPlayDuration(duration);
                        effectPlayDuration = duration;
                    }
                    xmm xmm = xmm.f12190a;
                    Context context = zt4.f13129a;
                    xmm.getClass();
                    int e = (int) xmm.e(effectPlayDuration, context);
                    if (duration <= 0 || effectPlayDuration <= 0) {
                        c = 2;
                        z = true;
                        kg8.o("CartoonAttachDraw", "refreshCartoonCover continue clipDuration:" + duration, null);
                    } else {
                        Size size = new Size(width, height);
                        if (effectPlayType == 0) {
                            c = 2;
                            z = true;
                            this.c.setColor(zt4.f13129a.getColor(R$color.color_90e16060));
                            this.f5375a.set(0, 0, e, size.getHeight());
                            canvas.drawRect(this.f5375a, this.c);
                        } else if (effectPlayType != 1) {
                            c = 2;
                            if (effectPlayType == 2) {
                                this.c.setColor(zt4.f13129a.getColor(R$color.color_904eab9b));
                                this.f5375a.set(0, 0, e, size.getHeight());
                                canvas.drawRect(this.f5375a, this.c);
                            }
                            z = true;
                        } else {
                            c = 2;
                            if (this.d == null) {
                                Paint paint2 = new Paint();
                                this.d = paint2;
                                z = true;
                                paint2.setAntiAlias(true);
                                this.d.setDither(true);
                                this.d.setColor(zt4.f13129a.getColor(R$color.color_906c77dc));
                            } else {
                                z = true;
                            }
                            Rect rect = this.b;
                            if (rect == null) {
                                this.b = new Rect(size.getWidth() - e, 0, size.getWidth(), size.getHeight());
                            } else {
                                rect.set(size.getWidth() - e, 0, size.getWidth(), size.getHeight());
                            }
                            canvas.drawRect(this.b, this.d);
                        }
                    }
                }
            }
        }
    }
}
