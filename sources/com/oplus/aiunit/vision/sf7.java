package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.explorepage.R$id;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: ExplorerItemLiveBinding.kt */
/* loaded from: classes8.dex */
public final class sf7 {

    /* renamed from: a  reason: collision with root package name */
    public final View f9899a;
    public final obd b = new obd();

    public sf7(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f9899a = view;
    }

    public final void a(LifecycleOwner lifecycleOwner, tf7 tf7) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(tf7, "data");
        obd obd = this.b;
        obd.c();
        obd.a(tf7.f10322a, new Observer(tf7) { // from class: com.oplus.aiunit.vision.pf7
            public final /* synthetic */ tf7 b;

            {
                this.b = r2;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                sf7 sf7 = sf7.this;
                Intrinsics.checkNotNullParameter(sf7, "this$0");
                tf7 tf72 = this.b;
                Intrinsics.checkNotNullParameter(tf72, "$data");
                ImageView imageView = (ImageView) sf7.f9899a.findViewById(R$id.main_explorer_album_set_item_image);
                imageView.setImageDrawable((Drawable) obj);
                int i = 0;
                bt7.a(null, sf7.f9899a, new COUIPressFeedbackHelper(imageView, 0));
                if (bgi.f2359a) {
                    CharSequence value = tf72.c.getValue();
                    if (value != null) {
                        i = value.length();
                    }
                    if (i > 1 && tf72.f10322a.getValue() != null) {
                        bgi.a("ExplorerTabFragment");
                    }
                }
            }
        });
        obd.a(tf7.b, new Observer() { // from class: com.oplus.aiunit.vision.qf7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                sf7 sf7 = sf7.this;
                Intrinsics.checkNotNullParameter(sf7, "this$0");
                ((TextView) sf7.f9899a.findViewById(R$id.main_explorer_album_set_item_title_text)).setText((CharSequence) obj);
                sf7.b();
            }
        });
        obd.a(tf7.c, new Observer() { // from class: com.oplus.aiunit.vision.rf7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                sf7 sf7 = sf7.this;
                Intrinsics.checkNotNullParameter(sf7, "this$0");
                ((TextView) sf7.f9899a.findViewById(R$id.main_explorer_album_set_item_sub_title_text)).setText((CharSequence) obj);
                sf7.b();
            }
        });
        obd.b(lifecycleOwner);
    }

    public final void b() {
        View view = this.f9899a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new msl((TextView) view.findViewById(R$id.main_explorer_album_set_item_title_text), true, (TextView) this.f9899a.findViewById(R$id.main_explorer_album_set_item_sub_title_text), true, false, false, view, null), 3, null);
    }
}
