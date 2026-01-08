package com.oua.classifier.decoder;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes4.dex */
public abstract class a implements Decoder {
    public Context context;
    public Handler decoderHandler;

    public a(Context context, Handler handler) {
        this.context = context;
        this.decoderHandler = handler;
    }
}
