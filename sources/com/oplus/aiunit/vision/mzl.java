package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.graphics.lowlatency.TextureProducer;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class mzl implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7393a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mzl(int i, Object obj, Object obj2) {
        this.f7393a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7393a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                TextureProducer.release$lambda$6((TextureProducer) obj2, (Function0) obj);
                return;
            default:
                TrackLayout trackLayout = (TrackLayout) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ImageView imageView = (ImageView) trackLayout.l.findViewById(R$id.cover);
                TextView textView = (TextView) trackLayout.l.findViewById(R$id.cover_text);
                if (bitmap == null) {
                    imageView.setImageResource(R$color.transparent);
                    textView.setBackgroundResource(R$color.videoeditor_bg_settings_cover_btn_color);
                    return;
                }
                imageView.setImageBitmap(bitmap);
                textView.setBackgroundResource(R$color.videoeditor_settings_cover_bitmap_color);
                return;
        }
    }
}
