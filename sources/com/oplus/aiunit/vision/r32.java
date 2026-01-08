package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* compiled from: BitmapDrawableEncoder.java */
/* loaded from: classes5.dex */
public final class r32 implements oxi<BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    public final u42 f9259a;
    public final oxi<Bitmap> b;

    public r32(u42 u42, t32 t32) {
        this.f9259a = u42;
        this.b = t32;
    }

    @Override // com.oplus.aiunit.vision.oxi
    @NonNull
    public final EncodeStrategy a(@NonNull uie uie) {
        return this.b.a(uie);
    }

    @Override // com.oplus.aiunit.vision.l77
    public final boolean b(@NonNull Object obj, @NonNull File file, @NonNull uie uie) {
        return this.b.b(new h52(((BitmapDrawable) ((zwi) obj).get()).getBitmap(), this.f9259a), file, uie);
    }
}
