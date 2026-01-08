package com.oplus.gallery.videoeditorpage.widget.adapter;

import android.content.Context;
import com.oplus.aiunit.vision.aua;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class BaseThumbNailRecycleAdapter<T> extends BaseRecycleAdapter<T> {
    public final aua g;

    public BaseThumbNailRecycleAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
        this.g = new aua(context);
    }
}
